<template>
  <div>
    <h2 id="page-heading" data-cy="SolarTimeHeading">
      <span id="solar-time">Solar Times</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon> <span>Refresh list</span>
        </button>
        <router-link :to="{ name: 'SolarTimeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-time"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>创建新 Solar Time</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarTimes?.length === 0">
      <span>No Solar Times found</span>
    </div>
    <div class="table-responsive" v-if="solarTimes?.length > 0">
      <table class="table table-striped" aria-describedby="solarTimes">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>ID</span> <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('seqNo')">
              <span>Seq No</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'seqNo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('solarName')">
              <span>Solar Name</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'solarName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('solarTime')">
              <span>Solar Time</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'solarTime'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lunarTime')">
              <span>Lunar Time</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lunarTime'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarTime in solarTimes" :key="solarTime.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarTimeView', params: { solarTimeId: solarTime.id } }">{{ solarTime.id }}</router-link>
            </td>
            <td>{{ solarTime.seqNo }}</td>
            <td>{{ solarTime.solarName }}</td>
            <td>{{ solarTime.solarTime }}</td>
            <td>{{ solarTime.lunarTime }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'SolarTimeView', params: { solarTimeId: solarTime.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">查看</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'SolarTimeEdit', params: { solarTimeId: solarTime.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">编辑</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(solarTime)"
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
        <span id="daliurenApp.solarTime.delete.question" data-cy="solarTimeDeleteDialogHeading">确认删除</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarTime-heading">你确定要删除 Solar Time {{ removeId }} 吗？</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">取消</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarTime"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarTime"
          >
            删除
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarTimes?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-time.component.ts"></script>
