-- I1. Phim dành cho khán giả từ 16 tuổi hoặc 18 tuổi (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
select title,age_rating,duration_min
from movies
where age_rating >= 16 AND age_rating <= 18
order by title asc;