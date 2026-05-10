import { Authority } from '@/shared/jhipster/constants';
const Entities = () => import('@/entities/entities.vue');

const Stems10 = () => import('@/entities/stems-10/stems-10.vue');
const Stems10Update = () => import('@/entities/stems-10/stems-10-update.vue');
const Stems10Details = () => import('@/entities/stems-10/stems-10-details.vue');

const Branches12 = () => import('@/entities/branches-12/branches-12.vue');
const Branches12Update = () => import('@/entities/branches-12/branches-12-update.vue');
const Branches12Details = () => import('@/entities/branches-12/branches-12-details.vue');

const SolarTime = () => import('@/entities/solar-time/solar-time.vue');
const SolarTimeUpdate = () => import('@/entities/solar-time/solar-time-update.vue');
const SolarTimeDetails = () => import('@/entities/solar-time/solar-time-details.vue');

// jhipster-needle-add-entity-to-router-import - JHipster will import entities to the router here

export default {
  path: '/',
  component: Entities,
  children: [
    {
      path: 'stems-10',
      name: 'Stems10',
      component: Stems10,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stems-10/new',
      name: 'Stems10Create',
      component: Stems10Update,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stems-10/:stems10Id/edit',
      name: 'Stems10Edit',
      component: Stems10Update,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stems-10/:stems10Id/view',
      name: 'Stems10View',
      component: Stems10Details,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'branches-12',
      name: 'Branches12',
      component: Branches12,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'branches-12/new',
      name: 'Branches12Create',
      component: Branches12Update,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'branches-12/:branches12Id/edit',
      name: 'Branches12Edit',
      component: Branches12Update,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'branches-12/:branches12Id/view',
      name: 'Branches12View',
      component: Branches12Details,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-time',
      name: 'SolarTime',
      component: SolarTime,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-time/new',
      name: 'SolarTimeCreate',
      component: SolarTimeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-time/:solarTimeId/edit',
      name: 'SolarTimeEdit',
      component: SolarTimeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-time/:solarTimeId/view',
      name: 'SolarTimeView',
      component: SolarTimeDetails,
      meta: { authorities: [Authority.USER] },
    },
    // jhipster-needle-add-entity-to-router - JHipster will add entities to the router here
  ],
};
