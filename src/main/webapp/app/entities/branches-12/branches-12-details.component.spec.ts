import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import Branches12Details from './branches-12-details.vue';
import Branches12Service from './branches-12.service';

type Branches12DetailsComponentType = InstanceType<typeof Branches12Details>;

let route: Partial<RouteLocation>;
const routerGoMock = vitest.fn();

vitest.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const branches12Sample = { name: 'ABC' };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vitest.resetAllMocks();
  });

  describe('Branches12 Management Detail Component', () => {
    let branches12ServiceStub: SinonStubbedInstance<Branches12Service>;
    let mountOptions: MountingOptions<Branches12DetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      branches12ServiceStub = sinon.createStubInstance<Branches12Service>(Branches12Service);

      alertService = new AlertService({
        toast: {
          show: vitest.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'router-link': true,
        },
        provide: {
          alertService,
          branches12Service: () => branches12ServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        branches12ServiceStub.find.resolves(branches12Sample);
        route = {
          params: {
            branches12Id: '' + 'ABC',
          },
        };
        const wrapper = shallowMount(Branches12Details, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.branches12).toMatchObject(branches12Sample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        branches12ServiceStub.find.resolves(branches12Sample);
        const wrapper = shallowMount(Branches12Details, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
