# Write your MySQL query statement below
SELECT Users.name, SUM(Transactions.amount) AS balance
FROM Users
INNER JOIN Transactions
ON Users.account = Transactions.account
GROUP BY Users.account, Users.name
HAVING SUM(Transactions.amount) > 10000;