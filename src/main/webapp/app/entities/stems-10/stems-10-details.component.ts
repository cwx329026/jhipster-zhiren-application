import { type Ref, defineComponent, inject, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type IStems10 } from '@/shared/model/stems-10.model';

import Stems10Service from './stems-10.service';

export default defineComponent({
  name: 'Stems10Details',
  setup() {
    const stems10Service = inject('stems10Service', () => new Stems10Service());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const stems10: Ref<IStems10> = ref({});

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

    return {
      alertService,
      stems10,

      previousState,
    };
  },
});
