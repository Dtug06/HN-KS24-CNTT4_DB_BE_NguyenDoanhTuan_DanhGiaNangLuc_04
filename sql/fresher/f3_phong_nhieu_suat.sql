select r.name as room_name, count(s.id) as so_suat, sum(s.available_seats) as tong_ghe_trong
from rooms r
            join showtimes s on s.room_id = r.id
group by r.name
having count(s.id) >= 3
order by so_suat desc, room_name asc;