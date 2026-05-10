import axios from 'axios';

import { type IBranches12 } from '@/shared/model/branches-12.model';
import buildPaginationQueryOpts from '@/shared/sort/sorts';

const baseApiUrl = 'api/branches-12-s';

export default class Branches12Service {
  find(name: string): Promise<IBranches12> {
    return new Promise<IBranches12>((resolve, reject) => {
      axios
        .get(`${baseApiUrl}/${name}`)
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

  delete(name: string): Promise<any> {
    return new Promise<any>((resolve, reject) => {
      axios
        .delete(`${baseApiUrl}/${name}`)
        .then(res => {
          resolve(res);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  create(entity: IBranches12): Promise<IBranches12> {
    return new Promise<IBranches12>((resolve, reject) => {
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

  update(entity: IBranches12): Promise<IBranches12> {
    return new Promise<IBranches12>((resolve, reject) => {
      axios
        .put(`${baseApiUrl}/${entity.name}`, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  partialUpdate(entity: IBranches12): Promise<IBranches12> {
    return new Promise<IBranches12>((resolve, reject) => {
      axios
        .patch(`${baseApiUrl}/${entity.name}`, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }
}
