package jp.co.kokou.issuetracker.features.home.viewmodel;

import jp.co.kokou.issuetracker.shared.viewmodel.HasCurrentMenu;

public record TitleViewModel(String currentMenu, String title) implements HasCurrentMenu {}
