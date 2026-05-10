import { beforeEach, describe, expect, it, vitest } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import Stems10Update from './stems-10-update.vue';
import Stems10Service from './stems-10.service';

type Stems10UpdateComponentType = InstanceType<typeof Stems10Update>;

let route: Partial<RouteLocation>;
const routerGoMock = vitest.fn();

vitest.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const stems10Sample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<Stems10UpdateComponentType>['global'];
  let alertService: AlertService;

  describe('Stems10 Management Update Component', () => {
    let comp: Stems10UpdateComponentType;
    let stems10ServiceStub: SinonStubbedInstance<Stems10Service>;

    beforeEach(() => {
      route = {};
      stems10ServiceStub = sinon.createStubInstance<Stems10Service>(Stems10Service);
      stems10ServiceStub.retrieve.onFirstCall().resolves(Promise.resolve([]));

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
          stems10Service: () => stems10ServiceStub,
        },
      };
    });

    afterEach(() => {
      vitest.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(Stems10Update, { global: mountOptions });
        comp = wrapper.vm;
        comp.stems10 = stems10Sample;
        stems10ServiceStub.update.resolves(stems10Sample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(stems10ServiceStub.update.calledWith(stems10Sample)).toBeTruthy();
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        stems10ServiceStub.create.resolves(entity);
        const wrapper = shallowMount(Stems10Update, { global: mountOptions });
        comp = wrapper.vm;
        comp.stems10 = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(stems10ServiceStub.create.calledWith(entity)).toBeTruthy();
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        stems10ServiceStub.find.resolves(stems10Sample);
        stems10ServiceStub.retrieve.resolves([stems10Sample]);

        // WHEN
        route = {
          params: {
            stems10Id: `${stems10Sample.id}`,
          },
        };
        const wrapper = shallowMount(Stems10Update, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.stems10).toMatchObject(stems10Sample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        stems10ServiceStub.find.resolves(stems10Sample);
        const wrapper = shallowMount(Stems10Update, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
