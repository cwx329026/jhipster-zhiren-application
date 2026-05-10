<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="daliurenApp.solarTime.home.createOrEditLabel" data-cy="SolarTimeCreateUpdateHeading">创建或编辑 Solar Time</h2>
        <div>
          <div class="mb-3" v-if="solarTime.id">
            <label for="id">ID</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarTime.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-time">Seq No</label>
            <input
              type="number"
              class="form-control"
              name="seqNo"
              id="solar-time-seqNo"
              data-cy="seqNo"
              :class="{ valid: !v$.seqNo.$invalid, invalid: v$.seqNo.$invalid }"
              v-model.number="v$.seqNo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-time">Solar Name</label>
            <input
              type="text"
              class="form-control"
              name="solarName"
              id="solar-time-solarName"
              data-cy="solarName"
              :class="{ valid: !v$.solarName.$invalid, invalid: v$.solarName.$invalid }"
              v-model="v$.solarName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-time">Solar Time</label>
            <input
              type="text"
              class="form-control"
              name="solarTime"
              id="solar-time-solarTime"
              data-cy="solarTime"
              :class="{ valid: !v$.solarTime.$invalid, invalid: v$.solarTime.$invalid }"
              v-model="v$.solarTime.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-time">Lunar Time</label>
            <input
              type="text"
              class="form-control"
              name="lunarTime"
              id="solar-time-lunarTime"
              data-cy="lunarTime"
              :class="{ valid: !v$.lunarTime.$invalid, invalid: v$.lunarTime.$invalid }"
              v-model="v$.lunarTime.$model"
            />
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>取消</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>保存</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./solar-time-update.component.ts"></script>
