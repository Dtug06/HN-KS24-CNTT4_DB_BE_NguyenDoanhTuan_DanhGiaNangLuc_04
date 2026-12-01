package vn.rikkei.cinemabox.customer;

import java.sql.SQLException;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.rikkei.cinemabox.common.BadRequestException;
import vn.rikkei.cinemabox.common.PageResponse;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CustomerResponse create(CreateCustomerRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException();
        }

        Customer customer = new Customer();
        customer.setFullName(request.fullName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setMemberLevel(request.memberLevel());

        try {
            return CustomerResponse.from(repository.saveAndFlush(customer));
        } catch (DataIntegrityViolationException ex) {
            // CSDL kiểm tra UNIQUE nếu hai yêu cầu dùng cùng email.
            if (ex.getMostSpecificCause() instanceof SQLException sqlError
                    && "23505".equals(sqlError.getSQLState())) {
                throw new DuplicateEmailException();
            }
            throw ex;
        }
    }

    @Transactional(readOnly = true)
    public CustomerResponse getById(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng id=" + id));
        return CustomerResponse.from(customer);
    }

    @Transactional(readOnly = true)
    public PageResponse<CustomerResponse> list(int page, int size, String memberLevel) {
        if (page < 0) {
            throw new BadRequestException("page phải lớn hơn hoặc bằng 0");
        }
        if (size < 1 || size > 25) {
            throw new BadRequestException("size phải từ 1 đến 25");
        }
        if (memberLevel != null && !memberLevel.equals("STANDARD") && !memberLevel.equals("GOLD")) {
            throw new BadRequestException("memberLevel phải là STANDARD hoặc GOLD");
        }

        // Giữ kết quả trang rỗng khi vị trí bắt đầu vượt số nguyên mà JPA hỗ trợ.
        if ((long) page * size > Integer.MAX_VALUE) {
            long total = memberLevel == null ? repository.count() : repository.countByMemberLevel(memberLevel);
            int totalPages = (int) Math.ceil((double) total / size);
            return new PageResponse<>(List.of(), page, size, total, totalPages);
        }

        PageRequest pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Customer> result = memberLevel == null
                ? repository.findAll(pageable)
                : repository.findByMemberLevel(memberLevel, pageable);
        return PageResponse.from(result.map(CustomerResponse::from));
    }
}
