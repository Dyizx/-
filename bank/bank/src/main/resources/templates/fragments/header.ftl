<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>${title!"Management System"}</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
</head>

<style>
    body {
        font-family: Arial;
        background: #e0e0e0;
    }

    .content {
        width: 90%;
        margin: 20px auto;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        background: white;
    }

    th {
        background: #cccccc;
    }

    td, th {
        border: 1px solid black;
        padding: 6px;
    }

    tr:nth-child(even) {
        background: #f2f2f2;
    }

    a {
        color: blue;
        text-decoration: underline;
    }
</style>

<body>

<header class="navbar">
    <div class="navbar-top">
    </div>

    <nav class="nav-links">
        <a href="/">Главная</a>
        <a href="/web/accounts">Accounts</a>
        <a href="/web/transactions">Transactions</a>
        <a href="/web/clients">Clients</a>
    </nav>
</header>

<main class="page">
    <div class="page-card">