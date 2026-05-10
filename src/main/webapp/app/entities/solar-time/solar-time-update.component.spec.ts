import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import SolarTimeUpdate from './solar-time-update.vue';
import SolarTimeService from './solar-time.service';

type SolarTimeUpdateComponentType = InstanceType<typeof SolarTimeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vitest.fn();

vitest.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarTimeSample = { solarName: 'ABC' };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<SolarTimeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('SolarTime Management Update Component', () => {
    let comp: SolarTimeUpdateComponentType;
    let solarTimeServiceStub: SinonStubbedInstance<SolarTimeService>;

    beforeEach(() => {
      route = {};
      solarTimeServiceStub = sinon.createStubInstance<SolarTimeService>(SolarTimeService);
      solarTimeServiceStub.retrieve.onFirstCall().resolves(Promise.resolve([]));

      alertService = new AlertService({
        toast: {
          show: vitest.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'b-input-group': true,
          'b-input-group-prepend': true,
          'b-form-datepicker': true,
          'b-form-input': true,
        },
        provide: {
          alertService,
          solarTimeService: () => solarTimeServiceStub,
        },
      };
    });

    afterEach(() => {
      vitest.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(SolarTimeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.solarTime = solarTimeSample;
        solarTimeServiceStub.update.resolves(solarTimeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(solarTimeServiceStub.update.calledWith(solarTimeSample)).toBeTruthy();
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        solarTimeServiceStub.create.resolves(entity);
        const wrapper = shallowMount(SolarTimeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.solarTime = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(solarTimeServiceStub.create.calledWith(entity)).toBeTruthy();
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        solarTimeServiceStub.find.resolves(solarTimeSample);
        solarTimeServiceStub.retrieve.resolves([solarTimeSample]);

        // WHEN
        route = {
          params: {
            solarTimeId: `${solarTimeSample.solarName}`,
          },
        };
        const wrapper = shallowMount(SolarTimeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.solarTime).toMatchObject(solarTimeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarTimeServiceStub.find.resolves(solarTimeSample);
        const wrapper = shallowMount(SolarTimeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
