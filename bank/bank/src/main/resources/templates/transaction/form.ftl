<#include "../fragments/header.ftl">

<h1>Transaction Form</h1>

<form action="${action}" method="post">
    <label>From Account ID:</label>
    <input type="number" name="fromAccountId" value="${transaction.fromAccountId!}">

    <label>To Account ID:</label>
    <input type="number" name="toAccountId" value="${transaction.toAccountId!}">

    <label>Amount:</label>
    <input type="number" step="0.01" name="amount" value="${transaction.amount!}">

    <button type="submit">Save</button>
</form>

<#include "../fragments/footer.ftl">