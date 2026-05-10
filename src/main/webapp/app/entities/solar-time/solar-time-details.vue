<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarTime">
        <h2 class="jh-entity-heading" data-cy="solarTimeDetailsHeading"><span>Solar TimeSolarTime</span> {{ solarTime.id }}</h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>Seq No</span>
          </dt>
          <dd>
            <span>{{ solarTime.seqNo }}</span>
          </dd>
          <dt>
            <span>Solar Name</span>
          </dt>
          <dd>
            <span>{{ solarTime.solarName }}</span>
          </dd>
          <dt>
            <span>Solar Time</span>
          </dt>
          <dd>
            <span>{{ solarTime.solarTime }}</span>
          </dd>
          <dt>
            <span>Lunar Time</span>
          </dt>
          <dd>
            <span>{{ solarTime.lunarTime }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>返回</span>
        </button>
        <router-link
          v-if="solarTime.id"
          :to="{ name: 'SolarTimeEdit', params: { solarTimeId: solarTime.id } }"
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

<script lang="ts" src="./solar-time-details.component.ts"></script>
