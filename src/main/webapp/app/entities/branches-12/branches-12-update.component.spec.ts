import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import Branches12Update from './branches-12-update.vue';
import Branches12Service from './branches-12.service';

type Branches12UpdateComponentType = InstanceType<typeof Branches12Update>;

let route: Partial<RouteLocation>;
const routerGoMock = vitest.fn();

vitest.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const branches12Sample = { name: 'ABC' };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<Branches12UpdateComponentType>['global'];
  let alertService: AlertService;

  describe('Branches12 Management Update Component', () => {
    let comp: Branches12UpdateComponentType;
    let branches12ServiceStub: SinonStubbedInstance<Branches12Service>;

    beforeEach(() => {
      route = {};
      branches12ServiceStub = sinon.createStubInstance<Branches12Service>(Branches12Service);
      branches12ServiceStub.retrieve.onFirstCall().resolves(Promise.resolve([]));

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
          branches12Service: () => branches12ServiceStub,
        },
      };
    });

    afterEach(() => {
      vitest.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(Branches12Update, { global: mountOptions });
        comp = wrapper.vm;
        comp.branches12 = branches12Sample;
        branches12ServiceStub.update.resolves(branches12Sample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(branches12ServiceStub.update.calledWith(branches12Sample)).toBeTruthy();
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        branches12ServiceStub.create.resolves(entity);
        const wrapper = shallowMount(Branches12Update, { global: mountOptions });
        comp = wrapper.vm;
        comp.branches12 = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(branches12ServiceStub.create.calledWith(entity)).toBeTruthy();
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        branches12ServiceStub.find.resolves(branches12Sample);
        branches12ServiceStub.retrieve.resolves([branches12Sample]);

        // WHEN
        route = {
          params: {
            branches12Id: `${branches12Sample.name}`,
          },
        };
        const wrapper = shallowMount(Branches12Update, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.branches12).toMatchObject(branches12Sample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        branches12ServiceStub.find.resolves(branches12Sample);
        const wrapper = shallowMount(Branches12Update, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
