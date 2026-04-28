<#include "../fragments/header.ftl">

<h2>Account Form</h2>

<#if error??>
    <p style="color:red;">${error}</p>
</#if>

<form action="${action}" method="post">
    <p>Owner</p>
    <input type="text" name="owner" value="${account.owner!}">

    <p>Balance</p>
    <input type="number" step="0.01" name="balance" value="${account.balance!}">

    <p>Client ID</p>
    <input type="number" name="clientId" value="${account.clientId!}">

    <br><br>
    <button type="submit">Save</button>
    <a href="/web/accounts">Back</a>
</form>

<#include "../fragments/footer.ftl">