-- 196. Delete Duplicate Emails
-- https://leetcode.com/problems/delete-duplicate-emails/
-- Easy | MySQL | Accepted 2026-12-22
-- Runtime 819 ms | Memory 0B

# Write your MySQL query statement below
DELETE p1
FROM Person p1
INNER JOIN Person p2
WHERE p1.email = p2.email
AND p1.id>p2.id
