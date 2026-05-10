import { defineComponent, provide } from 'vue';

import UserService from '@/entities/user/user.service';

import Branches12Service from './branches-12/branches-12.service';
import SolarTimeService from './solar-time/solar-time.service';
import Stems10Service from './stems-10/stems-10.service';
// jhipster-needle-add-entity-service-to-entities-component-import - JHipster will import entities services here

export default defineComponent({
  name: 'Entities',
  setup() {
    provide('userService', () => new UserService());
    provide('stems10Service', () => new Stems10Service());
    provide('branches12Service', () => new Branches12Service());
    provide('solarTimeService', () => new SolarTimeService());
    // jhipster-needle-add-entity-service-to-entities-component - JHipster will import entities services here
  },
});
