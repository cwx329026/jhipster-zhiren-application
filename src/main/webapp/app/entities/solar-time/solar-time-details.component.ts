import { type Ref, defineComponent, inject, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type ISolarTime } from '@/shared/model/solar-time.model';

import SolarTimeService from './solar-time.service';

export default defineComponent({
  name: 'SolarTimeDetails',
  setup() {
    const solarTimeService = inject('solarTimeService', () => new SolarTimeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarTime: Ref<ISolarTime> = ref({});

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

    return {
      alertService,
      solarTime,

      previousState,
    };
  },
});
