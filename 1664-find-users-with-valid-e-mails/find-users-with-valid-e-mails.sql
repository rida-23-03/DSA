# Write your MySQL query statement below
select * from Users
where regexp_like(mail,'^[A-Z a-z][A-Z,a-z0-9_./-]*@leetcode[.]com$','c')