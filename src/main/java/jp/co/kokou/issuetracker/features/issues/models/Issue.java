package jp.co.kokou.issuetracker.features.issues.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class Issue {
    @NonNull private final UUID id;
    @NonNull private final String summary;
    @Nullable private String description;
}
