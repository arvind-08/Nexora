CREATE TYPE "auth_provider" AS ENUM (
  'LOCAL',
  'GOOGLE'
);

CREATE TYPE "content_type" AS ENUM (
  'BOOK',
  'PAPER'
);

CREATE TABLE "roles" (
  "id" uuid PRIMARY KEY,
  "name" varchar(50) UNIQUE NOT NULL,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "users" (
  "id" uuid PRIMARY KEY,
  "name" varchar(100) NOT NULL,
  "email" varchar(255) UNIQUE NOT NULL,
  "password_hash" text,
  "auth_provider" auth_provider NOT NULL,
  "role_id" uuid,
  "profile_image" text,
  "is_active" boolean DEFAULT true,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "categories" (
  "id" uuid PRIMARY KEY,
  "name" varchar(100) UNIQUE NOT NULL,
  "description" text,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "content" (
  "id" uuid PRIMARY KEY,
  "title" varchar(255) NOT NULL,
  "slug" varchar(255) UNIQUE NOT NULL,
  "description" text,
  "content_type" content_type NOT NULL,
  "author_name" varchar(255),
  "publisher" varchar(255),
  "language" varchar(50),
  "thumbnail_url" text,
  "file_url" text NOT NULL,
  "preview_pages" integer DEFAULT 5,
  "total_pages" integer,
  "category_id" uuid,
  "uploaded_by" uuid,
  "visibility" boolean DEFAULT true,
  "is_featured" boolean DEFAULT false,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "tags" (
  "id" uuid PRIMARY KEY,
  "name" varchar(100) UNIQUE NOT NULL,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "content_tags" (
  "content_id" uuid,
  "tag_id" uuid
);

CREATE TABLE "reading_progress" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid,
  "content_id" uuid,
  "last_page" integer DEFAULT 0,
  "progress_percentage" double DEFAULT 0,
  "last_read_at" timestamp,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "bookmarks" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid,
  "content_id" uuid,
  "page_number" integer NOT NULL,
  "note" text,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "user_library" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid,
  "content_id" uuid,
  "saved_at" timestamp
);

CREATE TABLE "reading_history" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid,
  "content_id" uuid,
  "opened_at" timestamp
);

CREATE TABLE "notification_preferences" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid,
  "weekly_digest" boolean DEFAULT true,
  "email_enabled" boolean DEFAULT true,
  "created_at" timestamp,
  "updated_at" timestamp
);

CREATE TABLE "notification_history" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid,
  "notification_type" varchar(100),
  "status" varchar(50),
  "sent_at" timestamp
);

CREATE UNIQUE INDEX ON "content_tags" ("content_id", "tag_id");

CREATE UNIQUE INDEX ON "reading_progress" ("user_id", "content_id");

CREATE UNIQUE INDEX ON "user_library" ("user_id", "content_id");

ALTER TABLE "users" ADD FOREIGN KEY ("role_id") REFERENCES "roles" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "content" ADD FOREIGN KEY ("category_id") REFERENCES "categories" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "content" ADD FOREIGN KEY ("uploaded_by") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "content_tags" ADD FOREIGN KEY ("content_id") REFERENCES "content" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "content_tags" ADD FOREIGN KEY ("tag_id") REFERENCES "tags" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "reading_progress" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "reading_progress" ADD FOREIGN KEY ("content_id") REFERENCES "content" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "bookmarks" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "bookmarks" ADD FOREIGN KEY ("content_id") REFERENCES "content" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "user_library" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "user_library" ADD FOREIGN KEY ("content_id") REFERENCES "content" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "reading_history" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "reading_history" ADD FOREIGN KEY ("content_id") REFERENCES "content" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "notification_preferences" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "notification_history" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;
