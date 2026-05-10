import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useValidation } from '@/shared/composables';
import { type ISolarTime, SolarTime } from '@/shared/model/solar-time.model';

import SolarTimeService from './solar-time.service';

export default defineComponent({
  name: 'SolarTimeUpdate',
  setup() {
    const solarTimeService = inject('solarTimeService', () => new SolarTimeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarTime: Ref<ISolarTime> = ref(new SolarTime());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'zh-cn'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarTime = async solarTimeSolarName => {
      try {
        const res = await solarTimeService().find(solarTimeSolarName);
        solarTime.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarTimeId) {
      retrieveSolarTime(route.params.solarTimeId);
    }

    const validations = useValidation();
    const validationRules = {
      seqNo: {},
      solarTime: {},
      lunarTime: {},
    };
    const v$ = useVuelidate(validationRules, solarTime as any);
    v$.value.$validate();

    return {
      solarTimeService,
      alertService,
      solarTime,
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
      if (this.solarTime.solarName) {
        this.solarTimeService()
          .update(this.solarTime)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(`A SolarTime is updated with identifier ${param.solarName}`);
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarTimeService()
          .create(this.solarTime)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(`A SolarTime is created with identifier ${param.solarName}`);
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
