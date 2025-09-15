# =======================================
# Stage 1: Build the Angular Application
# =======================================
ARG NODE_VERSION=20-alpine
ARG NGINX_VERSION=stable-alpine

FROM node:${NODE_VERSION} AS builder

WORKDIR /usr/local/app

COPY package*.json  ./

RUN npm ci

COPY . .

# Build the project
RUN npm run build

# =======================================
# Stage 2: Prepare the Nginx Server
# =======================================
FROM nginx:${NGINX_VERSION}

COPY --from=builder /usr/local/app/dist/angular-frontend/browser /usr/share/nginx/html

EXPOSE 80
