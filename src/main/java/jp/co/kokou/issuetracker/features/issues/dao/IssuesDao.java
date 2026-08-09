package jp.co.kokou.issuetracker.features.issues.dao;

import jp.co.kokou.issuetracker.features.issues.rows.IssueRow;
import jp.co.kokou.issuetracker.shared.sql.SqlLoader;

import lombok.RequiredArgsConstructor;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class IssuesDao {
    private final JdbcClient client;
    private final SqlLoader sql;

    public List<IssueRow> selectAll() {
        var queryText = sql.load("issues/select_all.sql");

        return client.sql(queryText).query(IssueRow.class).list();
    }
}
