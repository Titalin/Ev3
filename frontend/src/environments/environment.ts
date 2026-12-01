export const environment = {
  production: true,

  // API Gateway RATE
  apiBaseUrl:
    'https://ev3-production-c80cecf8.up.railway.app/api',

  // Authorization Server
  authServerUrl:
    'https://ev4-production.up.railway.app',

  clientId: 'frontend-client',

  // Dirección pública del frontend Angular
  redirectUri:
    'https://ev3-production-52b26df1.up.railway.app/',

  postLogoutRedirectUri:
    'https://ev3-production-52b26df1.up.railway.app/',

  scope:
    'openid profile entity-a.read entity-a.write entity-b.read entity-b.write'
};
