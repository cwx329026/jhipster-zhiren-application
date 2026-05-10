<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="branches12">
        <h2 class="jh-entity-heading" data-cy="branches12DetailsHeading"><span>Branches 12Branches12</span> {{ branches12.id }}</h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>Seq No</span>
          </dt>
          <dd>
            <span>{{ branches12.seqNo }}</span>
          </dd>
          <dt>
            <span>Name</span>
          </dt>
          <dd>
            <span>{{ branches12.name }}</span>
          </dd>
          <dt>
            <span>Five Element</span>
          </dt>
          <dd>
            <span>{{ branches12.fiveElement }}</span>
          </dd>
          <dt>
            <span>Solar Name</span>
          </dt>
          <dd>
            <span>{{ branches12.solarName }}</span>
          </dd>
          <dt>
            <span>Hidden Stems</span>
          </dt>
          <dd>
            <span>{{ branches12.hiddenStems }}</span>
          </dd>
          <dt>
            <span>Bone Weight</span>
          </dt>
          <dd>
            <span>{{ branches12.boneWeight }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>返回</span>
        </button>
        <router-link
          v-if="branches12.id"
          :to="{ name: 'Branches12Edit', params: { branches12Id: branches12.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>编辑</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./branches-12-details.component.ts"></script>
