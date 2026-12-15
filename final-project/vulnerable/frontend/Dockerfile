FROM node:24-alpine
ARG APP
WORKDIR /app
COPY server.js .
COPY ${APP} ./site
# "node" user; numeric so platforms can verify it is not root
USER 1000:1000
CMD ["node", "server.js"]
