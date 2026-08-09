package jp.co.kokou.issuetracker.features.issues.rows;

import java.util.UUID;

public record IssueRow(UUID id, String summary, String description) {}
