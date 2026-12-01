select m.title, r.name as room_name, s.start_time
from showtimes s
         join movies m on m.id = s.movie_id
         join rooms r on r.id = s.room_id
where m.genre = 'ACTION'
  and s.start_time >= '2026-12-04 00:00:00'
  and s.start_time < '2026-12-07 00:00:00'
order by s.start_time asc, room_name asc;
