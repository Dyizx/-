<#include "../fragments/header.ftl">

<h1>Client Form</h1>

<form action="${action}" method="post">
    <label>Name:</label>
    <input type="text" name="name" value="${client.name!}">

    <label>Email:</label>
    <input type="text" name="email" value="${client.email!}">

    <button type="submit">Save</button>
</form>

<#include "../fragments/footer.ftl">