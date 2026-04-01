CREATE SCHEMA IF NOT EXISTS healenium;
ALTER SCHEMA healenium OWNER TO healenium_user;
GRANT ALL PRIVILEGES ON SCHEMA healenium TO healenium_user;
ALTER USER healenium_user SET search_path TO healenium, public;
