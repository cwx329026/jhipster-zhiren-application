<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="stems10">
        <h2 class="jh-entity-heading" data-cy="stems10DetailsHeading"><span>Stems 10Stems10</span> {{ stems10.id }}</h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>Seq No</span>
          </dt>
          <dd>
            <span>{{ stems10.seqNo }}</span>
          </dd>
          <dt>
            <span>Name</span>
          </dt>
          <dd>
            <span>{{ stems10.name }}</span>
          </dd>
          <dt>
            <span>Emolument</span>
          </dt>
          <dd>
            <span>{{ stems10.emolument }}</span>
          </dd>
          <dt>
            <span>Lodging</span>
          </dt>
          <dd>
            <span>{{ stems10.lodging }}</span>
          </dd>
          <dt>
            <span>Five Element</span>
          </dt>
          <dd>
            <span>{{ stems10.fiveElement }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>返回</span>
        </button>
        <router-link v-if="stems10.id" :to="{ name: 'Stems10Edit', params: { stems10Id: stems10.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>编辑</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./stems-10-details.component.ts"></script>
