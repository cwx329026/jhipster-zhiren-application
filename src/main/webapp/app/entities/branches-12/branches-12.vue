<template>
  <div>
    <h2 id="page-heading" data-cy="Branches12Heading">
      <span id="branches-12">Branches 12s</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon> <span>Refresh list</span>
        </button>
        <router-link :to="{ name: 'Branches12Create' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-branches-12"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>创建新 Branches 12</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && branches12s?.length === 0">
      <span>No Branches 12s found</span>
    </div>
    <div class="table-responsive" v-if="branches12s?.length > 0">
      <table class="table table-striped" aria-describedby="branches12s">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('name')">
              <span>ID</span> <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('seqNo')">
              <span>Seq No</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'seqNo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fiveElement')">
              <span>Five Element</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fiveElement'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('solarName')">
              <span>Solar Name</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'solarName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('hiddenStems')">
              <span>Hidden Stems</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'hiddenStems'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('boneWeight')">
              <span>Bone Weight</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'boneWeight'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="branches12 in branches12s" :key="branches12.name" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'Branches12View', params: { branches12Id: branches12.name } }">{{ branches12.name }}</router-link>
            </td>
            <td>{{ branches12.seqNo }}</td>
            <td>{{ branches12.fiveElement }}</td>
            <td>{{ branches12.solarName }}</td>
            <td>{{ branches12.hiddenStems }}</td>
            <td>{{ branches12.boneWeight }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'Branches12View', params: { branches12Id: branches12.name } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">查看</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'Branches12Edit', params: { branches12Id: branches12.name } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">编辑</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(branches12)"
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
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="daliurenApp.branches12.delete.question" data-cy="branches12DeleteDialogHeading">确认删除</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-branches12-heading">你确定要删除 Branches 12 {{ removeId }} 吗？</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">取消</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-branches12"
            data-cy="entityConfirmDeleteButton"
            @click="removeBranches12"
          >
            删除
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="branches12s?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./branches-12.component.ts"></script>
