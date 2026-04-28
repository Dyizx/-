<#include "../fragments/header.ftl">

<h1>Accounts</h1>

<a class="button" href="/web/accounts/new">Add Account</a>

<table>
    <tr>
        <th>ID</th>
        <th>Owner</th>
        <th>Balance</th>
        <th>Actions</th>
    </tr>
    <#list accounts as account>
        <tr>
            <td>${account.id}</td>
            <td>${account.owner}</td>
            <td>${account.balance!"—"}</td>
            <td>${(account.client.name)!"—"}</td>
            <td>
                <a class="button" href="/web/accounts/edit/${account.id}">Edit</a>
                <a class="button delete" href="/web/accounts/delete/${account.id}">Delete</a>
            </td>
        </tr>
    </#list>
</table>

<#include "../fragments/footer.ftl">