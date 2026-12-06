package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z41 extends yb4 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z41(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.yb4
    public final void a(ke2 ke2Var) throws IOException {
        switch (this.c) {
            case 0:
                ke2Var.getClass();
                m35.y(ke2Var);
                m35.K(ke2Var);
                break;
            case 1:
                ke2Var.getClass();
                m35.y(ke2Var);
                m35.K(ke2Var);
                break;
            case 2:
                ke2Var.getClass();
                ke2Var.n("CREATE TABLE IF NOT EXISTS `song_play_stats` (\n    `trackKey` TEXT NOT NULL PRIMARY KEY,\n    `title` TEXT NOT NULL DEFAULT '',\n    `artist` TEXT NOT NULL DEFAULT '',\n    `videoId` TEXT,\n    `artworkUrl` TEXT,\n    `totalPlayTimeMs` INTEGER NOT NULL DEFAULT 0,\n    `playCount` INTEGER NOT NULL DEFAULT 0,\n    `skipCount` INTEGER NOT NULL DEFAULT 0,\n    `lastPlayedAtMillis` INTEGER NOT NULL DEFAULT 0\n)");
                break;
            case 3:
                ke2Var.getClass();
                ke2Var.n("CREATE TABLE IF NOT EXISTS `related_graph_edges` (\n    `sourceVideoId` TEXT NOT NULL,\n    `relatedVideoId` TEXT NOT NULL,\n    `title` TEXT NOT NULL DEFAULT '',\n    `artist` TEXT NOT NULL DEFAULT '',\n    `album` TEXT,\n    `artworkUrl` TEXT,\n    `durationSeconds` INTEGER,\n    `seenCount` INTEGER NOT NULL DEFAULT 1,\n    `firstSeenAtMillis` INTEGER NOT NULL,\n    `lastSeenAtMillis` INTEGER NOT NULL,\n    PRIMARY KEY(`sourceVideoId`, `relatedVideoId`)\n)");
                ke2Var.n("CREATE INDEX IF NOT EXISTS `index_related_graph_edges_relatedVideoId` ON `related_graph_edges` (`relatedVideoId`)");
                ke2Var.n("CREATE INDEX IF NOT EXISTS `index_related_graph_edges_lastSeenAtMillis` ON `related_graph_edges` (`lastSeenAtMillis`)");
                break;
            case 4:
                ke2Var.getClass();
                ke2Var.n("ALTER TABLE saved_playlists ADD COLUMN customCoverUri TEXT");
                break;
            case 5:
                ke2Var.getClass();
                break;
            case 6:
                ke2Var.getClass();
                ke2Var.n("ALTER TABLE saved_playlists ADD COLUMN isPinned INTEGER NOT NULL DEFAULT 0");
                break;
            case 7:
                ke2Var.getClass();
                ke2Var.n("CREATE TABLE IF NOT EXISTS downloaded_tracks (\n                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                    title TEXT NOT NULL,\n                    artist TEXT NOT NULL,\n                    album TEXT NOT NULL,\n                    artworkUrl TEXT,\n                    filePath TEXT NOT NULL,\n                    mediaStoreUri TEXT,\n                    fileSizeBytes INTEGER NOT NULL,\n                    formatBadge TEXT NOT NULL,\n                    durationMs INTEGER NOT NULL,\n                    bitrateKbps INTEGER,\n                    isLossless INTEGER NOT NULL,\n                    hasLyrics INTEGER NOT NULL,\n                    syncedLyrics TEXT,\n                    plainLyrics TEXT,\n                    lrcFilePath TEXT,\n                    downloadedAtMillis INTEGER NOT NULL\n                )");
                break;
            case 8:
                ke2Var.getClass();
                ke2Var.n("DROP TABLE IF EXISTS seen_tracks");
                ke2Var.n("CREATE TABLE saved_playlists_without_completion (\n                    id INTEGER NOT NULL,\n                    title TEXT NOT NULL,\n                    subtitle TEXT NOT NULL,\n                    mode TEXT NOT NULL,\n                    tracksJson TEXT NOT NULL,\n                    createdAtMillis INTEGER NOT NULL,\n                    discoverSignature TEXT,\n                    customCoverUri TEXT,\n                    isPinned INTEGER NOT NULL,\n                    PRIMARY KEY(id)\n                )");
                ke2Var.n("INSERT INTO saved_playlists_without_completion\n                    (id, title, subtitle, mode, tracksJson, createdAtMillis,\n                     discoverSignature, customCoverUri, isPinned)\n                    SELECT id, title, subtitle, mode, tracksJson, createdAtMillis,\n                           discoverSignature, customCoverUri, isPinned\n                    FROM saved_playlists");
                ke2Var.n("DROP TABLE saved_playlists");
                ke2Var.n("ALTER TABLE saved_playlists_without_completion RENAME TO saved_playlists");
                ke2Var.n("CREATE TABLE IF NOT EXISTS recommendation_exclusions (\n                    trackKey TEXT NOT NULL,\n                    excludedAtMillis INTEGER NOT NULL,\n                    PRIMARY KEY(trackKey)\n                )");
                break;
            case 9:
                ke2Var.getClass();
                ke2Var.n("ALTER TABLE recommendation_exclusions ADD COLUMN trackName TEXT NOT NULL DEFAULT ''");
                ke2Var.n("ALTER TABLE recommendation_exclusions ADD COLUMN artistName TEXT NOT NULL DEFAULT ''");
                break;
            case 10:
                ke2Var.n("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                ke2Var.n("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
                ke2Var.n("DROP TABLE IF EXISTS alarmInfo");
                ke2Var.n("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
                break;
            case 11:
                ke2Var.n("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
                break;
            case 12:
                ke2Var.n("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
                ke2Var.n("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
                break;
            case 13:
                ke2Var.n("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                break;
            case 14:
                ke2Var.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
                break;
            case 15:
                ke2Var.n("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
                break;
            default:
                ke2Var.n("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
                break;
        }
    }
}
