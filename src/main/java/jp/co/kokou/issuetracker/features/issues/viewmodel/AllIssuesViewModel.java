package jp.co.kokou.issuetracker.features.issues.viewmodel;

import jp.co.kokou.issuetracker.features.issues.models.Issue;
import jp.co.kokou.issuetracker.shared.viewmodel.HasCurrentMenu;

import java.util.List;

public record AllIssuesViewModel(String currentMenu, List<Issue> issues)
        implements HasCurrentMenu {}
