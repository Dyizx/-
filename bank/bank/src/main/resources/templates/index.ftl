<#include "fragments/header.ftl">

<div class="page-header">
    <div>
        <h1 class="page-title">Главная страница</h1>
        <p class="page-description">
            Выберите сущность для просмотра, добавления, редактирования и удаления данных.
        </p>
    </div>
</div>

<div class="form-grid">
    <div class="page-card" style="box-shadow:none; border:1px solid #e5e7eb;">
        <h3>Accounts</h3>
        <p class="page-description">Управление счетами пользователей.</p>
        <a class="btn btn-primary" href="/web/accounts">Открыть</a>
    </div>

    <div class="page-card" style="box-shadow:none; border:1px solid #e5e7eb;">
        <h3>Transactions</h3>
        <p class="page-description">Просмотр и управление транзакциями.</p>
        <a class="btn btn-primary" href="/web/transactions">Открыть</a>
    </div>

    <div class="page-card" style="box-shadow:none; border:1px solid #e5e7eb;">
        <h3>Clients</h3>
        <p class="page-description">Работа с клиентами системы.</p>
        <a class="btn btn-primary" href="/web/clients">Открыть</a>
    </div>

</div>

<#include "fragments/footer.ftl">