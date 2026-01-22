CREATE TABLE customers
(
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    city  VARCHAR(50)
);

CREATE TABLE products
(
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    price INTEGER      NOT NULL,
    stock INTEGER DEFAULT 0
);

CREATE TABLE orders
(
    id          SERIAL PRIMARY KEY,
    customer_id INTEGER REFERENCES customers (id),
    product_id  INTEGER REFERENCES products (id),
    quantity    INTEGER NOT NULL,
    order_date  DATE DEFAULT CURRENT_DATE
);

insert into customers (name, email, city)
values ('Esme McFarlane', 'emcfarlane0@jiathis.com', 'Nangaroro'),
       ('Dyane MacCosty', 'dmaccosty1@unesco.org', 'Prakhon Chai'),
       ('Freddie Anespie', 'fanespie2@cyberchimps.com', 'Erie'),
       ('Ailyn Merle', 'amerle3@statcounter.com', 'Popayán'),
       ('Kit Draude', 'kdraude4@wp.com', 'Cachoeiras de Macacu'),
       ('Douglass Renihan', 'drenihan5@live.com', 'Ahmadpur Siāl'),
       ('Yolanda Spaughton', 'yspaughton6@vimeo.com', 'Palmira'),
       ('Randell Dowdle', 'rdowdle7@last.fm', 'Bukal'),
       ('Ivor Motten', 'imotten8@biglobe.ne.jp', 'Nīca'),
       ('Celia Gossage', 'cgossage9@ebay.com', 'Zelenogorsk'),
       ('Haskell Evetts', 'hevettsa@opensource.org', 'Maodian'),
       ('Rasia Domney', 'rdomneyb@ftc.gov', 'Xujiaqiao'),
       ('Yettie Greenland', 'ygreenlandc@bizjournals.com', 'Pamplona/Iruña'),
       ('Cosetta Calliss', 'ccallissd@cornell.edu', 'Arnhem'),
       ('Miguela Sarfat', 'msarfate@linkedin.com', 'Koszyce Wielkie'),
       ('Cahra McLuckie', 'cmcluckief@va.gov', 'Usarin'),
       ('Diane MacLaig', 'dmaclaigg@japanpost.jp', 'Xiali'),
       ('Andrey Trematick', 'atrematickh@wufoo.com', 'Kalāt-e Nāderī'),
       ('Lin Shoosmith', 'lshoosmithi@cargocollective.com', 'Jiru'),
       ('Briano Tomasutti', 'btomasuttij@nature.com', 'Numeto');


insert into products (name, price, stock)
values ('Saffron Rice Mix', 2.99, 624),
       ('Photo Album', 24.99, 685),
       ('Raspberry Vanilla Greek Yogurt', 3.49, 490),
       ('Lentil Soup (canned)', 1.99, 217),
       ('Caramel Apple Chips', 3.49, 221),
       ('Vegetable Medley', 2.99, 398),
       ('Lemon Garlic Marinade', 4.29, 81),
       ('Mixed Nuts', 5.99, 40),
       ('Electric Stool Heater', 29.99, 300),
       ('Electric Wax Warmer', 22.99, 569),
       ('Outdoor Picnic Blanket', 34.99, 832),
       ('Buffalo Stilton Cheese', 8.99, 63),
       ('Memory Card', 15.99, 600),
       ('Wireless Charger', 24.99, 398),
       ('Wine Decanter', 34.99, 568),
       ('Professional Chef Knife', 89.99, 383),
       ('Classic Baseball Cap', 24.99, 926),
       ('Thai Peanut Noodles', 4.99, 60),
       ('Personal Security Alarm Keychain', 10.99, 587),
       ('Almond Butter', 6.49, 687);


insert into orders(customer_id, product_id, quantity)
VALUES (11, 1, 2),
       (12, 4, 1),
       (13, 6, 3),
       (14, 8, 2),
       (15, 15, 1);

insert into orders(customer_id, product_id, quantity)
VALUES (14, 20, 2),
       (2, 8, 1),
       (2, 20, 1);


select *
from customers;
select *
from products;
select *
from orders;

-- memperbarui harga photo album
update products
set price = price + products.price * 0.1
where name = 'Photo Album';

-- menghapus data
insert into customers(name, email)
values ('Denis', 'denis@mail.com');
delete
from customers
where id = 21;

-- product harga dibawah 10 dollar
select *
from products
where price < 10.0;


-- refining selections
-- pencarian dengan keyword case sensitif
select *
from products
where name like 'El%';

-- case insensitif
select *
from products
where name ilike 'el%';

-- mencaridata unik
select distinct customers.city
from customers;

-- order by
select *
from products
order by price desc
limit 1 offset 1;

select *
from products
order by price;

-- STRING FUNCTION
select name,
       -- membuat kapital
       upper(name)                       as nama_kapital,
       --membuat kapitil
       lower(city)                       as kota_kapitil,
       -- concat - menggabungkan string
       concat('Yth. ', name, ' di ', city),
       -- length - menghitung karakter
       length(name)                      as panjang_nama,
       -- substring
       substring(name, 1, 3)             as inisial,
       replace(city, 'Nangaroro', 'NGR') as kota_inisial
from customers;


-- AGGREGATE FUNCTION
select count(*)   as total_produk,
       sum(stock) as total_stok,
       avg(price) as rata_rata_harga,
       max(price) as harga_termahal,
       min(price) as harga_termurah
from products;

-- GROUP BY - mengelompokkan data
-- berapa jumlah customer di setiap kata

select city,
       count(id) as jumlah_customer
from customers
group by city;

-- HAVING - memfilter hasil group by
-- kota yang punya lebih dari 1 customer
select city,
       count(id) as jumlah_customer
from customers
group by city
having count(id) > 1;

-- JOIN
-- 1. apa yang mau diliat
-- 2. cari sumber data
-- 3. cari jembatan

-- siapa aja yang sudah pernah belanja
select c.name as pembeli
from orders o
         inner join customers c on o.customer_id = c.id
group by c.name;

-- siapa aja yang sudah pernah belanja, belanja apa, dan berapa banyak
select c.name as pembeli,
       p.name as barang,
       o.quantity
from orders o
         join customers c on o.customer_id = c.id
         join products p on o.product_id = p.id;

-- LEFT JOIN
-- tampilkan customer yang belum pernah belanja
-- 1. ambil semua data customer
-- 2.  ambil irisan dengan data orders
-- 3. cek: jika ada pasangan -> tampilkan data
--          jika tidak pasangan -> null
-- cari yang order_id nya NULL -> customer yang belum pernah belanja

select c.name
from customers c
         left join orders o on c.id = o.customer_id
where o.id is null;

-- RIGHT JOIN
-- sama dengan left join hanya menukar posisi tabel
select c.name
from orders o
         right join customers c on o.customer_id = c.id
where o.id is null;

-- TUGAS
-- 1.
select sum(p.price *
           o.quantity) as omset
from orders o
         join products p on o.product_id = p.id;

-- 2.
select p.name
from products p
         left join orders o on p.id = o.product_id
where o.product_id is null;

-- 3.
select c.city,
       max(p.price * o.quantity) as omset_kota_terbesar
from orders o
         join products p on o.product_id = p.id
         join customers c on o.customer_id = c.id
group by c.city
limit 1;

-- 4. yang pernah beli mixed nuts dan almond butter
select c.name as nama,
       p.name as produk
from orders o
         join customers c on o.customer_id = c.id
         join products p on o.product_id = p.id
where p.name in ('Mixed Nuts', 'Almond Butter')
group by c.name, p.name;


select c.name as nama,
       p.name as produk
from orders o
         join customers c on o.customer_id = c.id
         join products p on o.product_id = p.id
group by c.name, p.name
having p.name in ('Mixed Nuts', 'Almond Butter');


select name
from customers
where id in (select customer_id
             from orders o
                      join products p on o.product_id = p.id
             where p.name = 'Mixed Nuts'
             intersect
             select customer_id
             from orders o
                      join products p on o.product_id = p.id
             where p.name = 'Almond Butter');


--- ACID
-- ATOMICITY

-- memulai transaksi
begin;

update products
set stock = stock - 100
where name = 'Photo Album';

-- pencatatan order yang error
insert into orders (customer_id, product_id, quantity)
values (2, 1000, 100);

-- pencatatan order yang benar
insert into orders (customer_id, product_id, quantity)
values (2, 2, 100);

rollback;

commit;