<#include "../fragments/header.ftl">

<div class="page-header">
    <div>
        <h1 class="page-title">Transactions</h1>
        <p class="page-description">Журнал созданных транзакций.</p>
    </div>
    <a class="btn btn-primary" href="/web/transactions/new">+ Add Transaction</a>
</div>

<#if transactions?has_content>
    <div class="table-wrapper">
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>From Account</th>
                <th>To Account</th>
                <th>Amount</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <#list transactions as transaction>
                <tr>
                    <td>${transaction.id!"—"}</td>
                    <td>${transaction.fromAccount.id!"—"}</td>
                    <td>${transaction.toAccount.id!"—"}</td>
                    <td>${transaction.amount!"—"}</td>
                    <td>
                        <div class="actions">
                            <a class="btn btn-secondary" href="/web/transactions/edit/${transaction.id}">Edit</a>
                            <a class="btn btn-danger"
                               href="/web/transactions/delete/${transaction.id}"
                               onclick="return confirm('Удалить transaction #${transaction.id}?')">
                                Delete
                            </a>
                        </div>
                    </td>
                </tr>
            </#list>
            </tbody>
        </table>
    </div>
<#else>
    <div class="empty-state">
        Транзакции пока отсутствуют.
    </div>
</#if>

<#include "../fragments/footer.ftl">