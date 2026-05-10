import axios from 'axios';

import { type ISolarTime } from '@/shared/model/solar-time.model';
import buildPaginationQueryOpts from '@/shared/sort/sorts';

const baseApiUrl = 'api/solar-times';

export default class SolarTimeService {
  find(solarName: string): Promise<ISolarTime> {
    return new Promise<ISolarTime>((resolve, reject) => {
      axios
        .get(`${baseApiUrl}/${solarName}`)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  retrieve(paginationQuery?: any): Promise<any> {
    return new Promise<any>((resolve, reject) => {
      axios
        .get(`${baseApiUrl}?${buildPaginationQueryOpts(paginationQuery)}`)
        .then(res => {
          resolve(res);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  delete(solarName: string): Promise<any> {
    return new Promise<any>((resolve, reject) => {
      axios
        .delete(`${baseApiUrl}/${solarName}`)
        .then(res => {
          resolve(res);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  create(entity: ISolarTime): Promise<ISolarTime> {
    return new Promise<ISolarTime>((resolve, reject) => {
      axios
        .post(baseApiUrl, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  update(entity: ISolarTime): Promise<ISolarTime> {
    return new Promise<ISolarTime>((resolve, reject) => {
      axios
        .put(`${baseApiUrl}/${entity.solarName}`, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  partialUpdate(entity: ISolarTime): Promise<ISolarTime> {
    return new Promise<ISolarTime>((resolve, reject) => {
      axios
        .patch(`${baseApiUrl}/${entity.solarName}`, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }
}
