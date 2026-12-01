select date(s.start_time) as ngay, count(b.id) as so_luot_dat, sum(b.total_amount) as doanh_thu
from bookings b
         join showtimes s on s.id = b.showtime_id
where b.status = 'CONFIRMED'
group by date(s.start_time)
order by ngay asc;

