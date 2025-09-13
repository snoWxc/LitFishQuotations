import request from '../utils/request'

export function getQuotationList(query) {
  return request({
    url: '/quotation/getQuotation',
    method: 'post',
    params: query,
  })
}
