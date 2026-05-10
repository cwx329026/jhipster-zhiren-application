import { beforeEach, describe, expect, it, vitest } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import sinon, { type SinonStubbedInstance } from 'sinon';

import AlertService from '@/shared/alert/alert.service';

import Branches12Service from './branches-12.service';
import Branches12 from './branches-12.vue';

type Branches12ComponentType = InstanceType<typeof Branches12>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('Branches12 Management Component', () => {
    let branches12ServiceStub: SinonStubbedInstance<Branches12Service>;
    let mountOptions: MountingOptions<Branches12ComponentType>['global'];

    beforeEach(() => {
      branches12ServiceStub = sinon.createStubInstance<Branches12Service>(Branches12Service);
      branches12ServiceStub.retrieve.resolves({ headers: {} });

      alertService = new AlertService({
        toast: {
          show: vitest.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          jhiItemCount: true,
          bPagination: true,
          bModal: bModalStub as any,
          'font-awesome-icon': true,
          'b-badge': true,
          'jhi-sort-indicator': true,
          'b-button': true,
          'router-link': true,
        },
        directives: {
          'b-modal': {},
        },
        provide: {
          alertService,
          branches12Service: () => branches12ServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        branches12ServiceStub.retrieve.resolves({ headers: {}, data: [{ name: 'ABC' }] });

        // WHEN
        const wrapper = shallowMount(Branches12, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(branches12ServiceStub.retrieve.calledOnce).toBeTruthy();
        expect(comp.branches12s[0]).toEqual(expect.objectContaining({ name: 'ABC' }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(Branches12, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(branches12ServiceStub.retrieve.lastCall.firstArg).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: Branches12ComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(Branches12, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        branches12ServiceStub.retrieve.reset();
        branches12ServiceStub.retrieve.resolves({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        branches12ServiceStub.retrieve.resolves({ headers: {}, data: [{ name: 'ABC' }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(branches12ServiceStub.retrieve.called).toBeTruthy();
        expect(comp.branches12s[0]).toEqual(expect.objectContaining({ name: 'ABC' }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(branches12ServiceStub.retrieve.called).toBeFalsy();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        branches12ServiceStub.retrieve.reset();
        branches12ServiceStub.retrieve.resolves({ headers: {}, data: [{ name: 'ABC' }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(branches12ServiceStub.retrieve.callCount).toEqual(1);
        expect(comp.branches12s[0]).toEqual(expect.objectContaining({ name: 'ABC' }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(branches12ServiceStub.retrieve.lastCall.firstArg).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        branches12ServiceStub.delete.resolves({});

        // WHEN
        comp.prepareRemove({ name: 'ABC' });

        comp.removeBranches12();
        await comp.$nextTick(); // clear components

        // THEN
        expect(branches12ServiceStub.delete.called).toBeTruthy();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(branches12ServiceStub.retrieve.callCount).toEqual(1);
      });
    });
  });
});
