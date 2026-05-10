import { type Ref, defineComponent, inject, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type IBranches12 } from '@/shared/model/branches-12.model';

import Branches12Service from './branches-12.service';

export default defineComponent({
  name: 'Branches12Details',
  setup() {
    const branches12Service = inject('branches12Service', () => new Branches12Service());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const branches12: Ref<IBranches12> = ref({});

    const retrieveBranches12 = async branches12Name => {
      try {
        const res = await branches12Service().find(branches12Name);
        branches12.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.branches12Id) {
      retrieveBranches12(route.params.branches12Id);
    }

    return {
      alertService,
      branches12,

      previousState,
    };
  },
});
