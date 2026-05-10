<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="daliurenApp.stems10.home.createOrEditLabel" data-cy="Stems10CreateUpdateHeading">创建或编辑 Stems 10</h2>
        <div>
          <div class="mb-3" v-if="stems10.id">
            <label for="id">ID</label>
            <input type="text" class="form-control" id="id" name="id" v-model="stems10.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stems-10">Seq No</label>
            <input
              type="number"
              class="form-control"
              name="seqNo"
              id="stems-10-seqNo"
              data-cy="seqNo"
              :class="{ valid: !v$.seqNo.$invalid, invalid: v$.seqNo.$invalid }"
              v-model.number="v$.seqNo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stems-10">Name</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="stems-10-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stems-10">Emolument</label>
            <input
              type="text"
              class="form-control"
              name="emolument"
              id="stems-10-emolument"
              data-cy="emolument"
              :class="{ valid: !v$.emolument.$invalid, invalid: v$.emolument.$invalid }"
              v-model="v$.emolument.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stems-10">Lodging</label>
            <input
              type="text"
              class="form-control"
              name="lodging"
              id="stems-10-lodging"
              data-cy="lodging"
              :class="{ valid: !v$.lodging.$invalid, invalid: v$.lodging.$invalid }"
              v-model="v$.lodging.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stems-10">Five Element</label>
            <input
              type="text"
              class="form-control"
              name="fiveElement"
              id="stems-10-fiveElement"
              data-cy="fiveElement"
              :class="{ valid: !v$.fiveElement.$invalid, invalid: v$.fiveElement.$invalid }"
              v-model="v$.fiveElement.$model"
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
<script lang="ts" src="./stems-10-update.component.ts"></script>
