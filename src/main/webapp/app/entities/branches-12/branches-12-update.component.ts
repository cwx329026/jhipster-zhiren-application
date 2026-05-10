import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useValidation } from '@/shared/composables';
import { Branches12, type IBranches12 } from '@/shared/model/branches-12.model';

import Branches12Service from './branches-12.service';

export default defineComponent({
  name: 'Branches12Update',
  setup() {
    const branches12Service = inject('branches12Service', () => new Branches12Service());
    const alertService = inject('alertService', () => useAlertService(), true);

    const branches12: Ref<IBranches12> = ref(new Branches12());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'zh-cn'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveBranches12 = async branches12Id => {
      try {
        const res = await branches12Service().find(branches12Id);
        branches12.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.branches12Id) {
      retrieveBranches12(route.params.branches12Id);
    }

    const validations = useValidation();
    const validationRules = {
      seqNo: {},
      name: {},
      fiveElement: {},
      solarName: {},
      hiddenStems: {},
      boneWeight: {},
    };
    const v$ = useVuelidate(validationRules, branches12 as any);
    v$.value.$validate();

    return {
      branches12Service,
      alertService,
      branches12,
      previousState,
      isSaving,
      currentLanguage,
      v$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.branches12.id) {
        this.branches12Service()
          .update(this.branches12)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(`A Branches12 is updated with identifier ${param.id}`);
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.branches12Service()
          .create(this.branches12)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(`A Branches12 is created with identifier ${param.id}`);
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
