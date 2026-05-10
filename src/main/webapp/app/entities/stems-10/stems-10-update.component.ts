import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useValidation } from '@/shared/composables';
import { type IStems10, Stems10 } from '@/shared/model/stems-10.model';

import Stems10Service from './stems-10.service';

export default defineComponent({
  name: 'Stems10Update',
  setup() {
    const stems10Service = inject('stems10Service', () => new Stems10Service());
    const alertService = inject('alertService', () => useAlertService(), true);

    const stems10: Ref<IStems10> = ref(new Stems10());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'zh-cn'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveStems10 = async stems10Id => {
      try {
        const res = await stems10Service().find(stems10Id);
        stems10.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.stems10Id) {
      retrieveStems10(route.params.stems10Id);
    }

    const validations = useValidation();
    const validationRules = {
      seqNo: {},
      name: {},
      emolument: {},
      lodging: {},
      fiveElement: {},
    };
    const v$ = useVuelidate(validationRules, stems10 as any);
    v$.value.$validate();

    return {
      stems10Service,
      alertService,
      stems10,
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
      if (this.stems10.id) {
        this.stems10Service()
          .update(this.stems10)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(`A Stems10 is updated with identifier ${param.id}`);
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.stems10Service()
          .create(this.stems10)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(`A Stems10 is created with identifier ${param.id}`);
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
