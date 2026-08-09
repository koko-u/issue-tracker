-- migrate:up
CREATE TABLE IF NOT EXISTS "issues"
(
    "id"          uuid         NOT NULL DEFAULT uuidv7(),
    "summary"     VARCHAR(255) NOT NULL,
    "description" TEXT         NULL,
    "created_at"  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    "updated_at"  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT "pkey_issues" PRIMARY KEY ("id")
);

CREATE INDEX IF NOT EXISTS "idx_issues_summary" ON "issues" ("summary");
CREATE INDEX IF NOT EXISTS "idx_issues_summary_like" ON "issues" USING gin ("summary" gin_trgm_ops);

CREATE OR REPLACE TRIGGER "tgr_issues_updated_at"
    BEFORE UPDATE
    ON "issues"
    FOR EACH ROW
EXECUTE PROCEDURE moddatetime("updated_at");

-- migrate:down
DROP TABLE IF EXISTS "issues";
