import request from '../utils/request'

export function getSystemInfo() {
  return request({
    url: '/api/test/info',
    method: 'get'
  })
}

export function testRedis() {
  return request({
    url: '/api/test/redis',
    method: 'get'
  })
}

export function sayHello(name) {
  return request({
    url: '/api/test/hello',
    method: 'get',
    params: { name }
  })
}

export function echoData(data) {
  return request({
    url: '/api/test/echo',
    method: 'post',
    data
  })
}
