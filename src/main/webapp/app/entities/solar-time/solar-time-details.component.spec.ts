import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import SolarTimeDetails from './solar-time-details.vue';
import SolarTimeService from './solar-time.service';

type SolarTimeDetailsComponentType = InstanceType<typeof SolarTimeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vitest.fn();

vitest.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarTimeSample = { solarName: 'ABC' };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vitest.resetAllMocks();
  });

  describe('SolarTime Management Detail Component', () => {
    let solarTimeServiceStub: SinonStubbedInstance<SolarTimeService>;
    let mountOptions: MountingOptions<SolarTimeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarTimeServiceStub = sinon.createStubInstance<SolarTimeService>(SolarTimeService);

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
          solarTimeService: () => solarTimeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarTimeServiceStub.find.resolves(solarTimeSample);
        route = {
          params: {
            solarTimeId: '' + 'ABC',
          },
        };
        const wrapper = shallowMount(SolarTimeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarTime).toMatchObject(solarTimeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarTimeServiceStub.find.resolves(solarTimeSample);
        const wrapper = shallowMount(SolarTimeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
