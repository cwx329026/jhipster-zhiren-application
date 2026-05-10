<template>
  <div>
    <h2 id="page-heading" data-cy="Stems10Heading">
      <span id="stems-10">Stems 10s</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon> <span>Refresh list</span>
        </button>
        <router-link :to="{ name: 'Stems10Create' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-stems-10"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>创建新 Stems 10</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && stems10s?.length === 0">
      <span>No Stems 10s found</span>
    </div>
    <div class="table-responsive" v-if="stems10s?.length > 0">
      <table class="table table-striped" aria-describedby="stems10s">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>ID</span> <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('seqNo')">
              <span>Seq No</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'seqNo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>Name</span> <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'name'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('emolument')">
              <span>Emolument</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'emolument'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lodging')">
              <span>Lodging</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lodging'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fiveElement')">
              <span>Five Element</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fiveElement'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="stems10 in stems10s" :key="stems10.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'Stems10View', params: { stems10Id: stems10.id } }">{{ stems10.id }}</router-link>
            </td>
            <td>{{ stems10.seqNo }}</td>
            <td>{{ stems10.name }}</td>
            <td>{{ stems10.emolument }}</td>
            <td>{{ stems10.lodging }}</td>
            <td>{{ stems10.fiveElement }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'Stems10View', params: { stems10Id: stems10.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">查看</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'Stems10Edit', params: { stems10Id: stems10.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">编辑</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(stems10)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                  v-b-modal.removeEntity
                >
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">删除</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
        <span ref="infiniteScrollEl"></span>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="daliurenApp.stems10.delete.question" data-cy="stems10DeleteDialogHeading">确认删除</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-stems10-heading">你确定要删除 Stems 10 {{ removeId }} 吗？</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">取消</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-stems10"
            data-cy="entityConfirmDeleteButton"
            @click="removeStems10"
          >
            删除
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./stems-10.component.ts"></script>
