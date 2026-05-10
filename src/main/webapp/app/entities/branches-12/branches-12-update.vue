<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="daliurenApp.branches12.home.createOrEditLabel" data-cy="Branches12CreateUpdateHeading">创建或编辑 Branches 12</h2>
        <div>
          <div class="mb-3" v-if="branches12.id">
            <label for="id">ID</label>
            <input type="text" class="form-control" id="id" name="id" v-model="branches12.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="branches-12">Seq No</label>
            <input
              type="number"
              class="form-control"
              name="seqNo"
              id="branches-12-seqNo"
              data-cy="seqNo"
              :class="{ valid: !v$.seqNo.$invalid, invalid: v$.seqNo.$invalid }"
              v-model.number="v$.seqNo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="branches-12">Name</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="branches-12-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="branches-12">Five Element</label>
            <input
              type="text"
              class="form-control"
              name="fiveElement"
              id="branches-12-fiveElement"
              data-cy="fiveElement"
              :class="{ valid: !v$.fiveElement.$invalid, invalid: v$.fiveElement.$invalid }"
              v-model="v$.fiveElement.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="branches-12">Solar Name</label>
            <input
              type="text"
              class="form-control"
              name="solarName"
              id="branches-12-solarName"
              data-cy="solarName"
              :class="{ valid: !v$.solarName.$invalid, invalid: v$.solarName.$invalid }"
              v-model="v$.solarName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="branches-12">Hidden Stems</label>
            <input
              type="text"
              class="form-control"
              name="hiddenStems"
              id="branches-12-hiddenStems"
              data-cy="hiddenStems"
              :class="{ valid: !v$.hiddenStems.$invalid, invalid: v$.hiddenStems.$invalid }"
              v-model="v$.hiddenStems.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="branches-12">Bone Weight</label>
            <input
              type="number"
              class="form-control"
              name="boneWeight"
              id="branches-12-boneWeight"
              data-cy="boneWeight"
              :class="{ valid: !v$.boneWeight.$invalid, invalid: v$.boneWeight.$invalid }"
              v-model.number="v$.boneWeight.$model"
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
<script lang="ts" src="./branches-12-update.component.ts"></script>
