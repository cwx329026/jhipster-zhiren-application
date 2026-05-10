import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import Stems10Details from './stems-10-details.vue';
import Stems10Service from './stems-10.service';

type Stems10DetailsComponentType = InstanceType<typeof Stems10Details>;

let route: Partial<RouteLocation>;
const routerGoMock = vitest.fn();

vitest.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const stems10Sample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vitest.resetAllMocks();
  });

  describe('Stems10 Management Detail Component', () => {
    let stems10ServiceStub: SinonStubbedInstance<Stems10Service>;
    let mountOptions: MountingOptions<Stems10DetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      stems10ServiceStub = sinon.createStubInstance<Stems10Service>(Stems10Service);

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
          stems10Service: () => stems10ServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        stems10ServiceStub.find.resolves(stems10Sample);
        route = {
          params: {
            stems10Id: `${123}`,
          },
        };
        const wrapper = shallowMount(Stems10Details, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.stems10).toMatchObject(stems10Sample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        stems10ServiceStub.find.resolves(stems10Sample);
        const wrapper = shallowMount(Stems10Details, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
