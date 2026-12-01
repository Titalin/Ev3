FROM node:22-alpine AS build

WORKDIR /app

COPY package*.json ./

RUN npm ci

COPY . .

RUN npm run build

FROM nginx:alpine

COPY default.conf.template /etc/nginx/templates/default.conf.template

COPY --from=build /app/dist/admin-microservices-ui/browser /usr/share/nginx/html

ENV PORT=80

EXPOSE 80
