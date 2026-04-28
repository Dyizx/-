<#include "../fragments/header.ftl">

<h1>Clients</h1>

<a class="button" href="/web/clients/new">Add Client</a>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Actions</th>
    </tr>
    <#list clients as client>
        <tr>
            <td>${client.id}</td>
            <td>${client.name}</td>
            <td>${client.email}</td>
            <td>
                <a class="button" href="/web/clients/edit/${client.id}">Edit</a>
                <a class="button delete" href="/web/clients/delete/${client.id}">Delete</a>
            </td>
        </tr>
    </#list>
</table>

<#include "../fragments/footer.ftl">