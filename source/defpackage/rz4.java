package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz4 {
    public int a;
    public final Object b;
    public final Object c;

    public rz4(fs5 fs5Var) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = fs5Var;
    }

    public static rz4 b(fs5 fs5Var, int i) {
        if (i == 0) {
            return new qz4(fs5Var, (byte) 0);
        }
        byte b = 1;
        if (i == 1) {
            return new qz4(fs5Var, b);
        }
        ed0.j("invalid orientation");
        return null;
    }

    public void a(uz5 uz5Var) {
        uz5Var.getClass();
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS `artwork_cache` (`cacheKey` TEXT NOT NULL, `url` TEXT NOT NULL, `provider` TEXT NOT NULL, `timestampMillis` INTEGER NOT NULL, PRIMARY KEY(`cacheKey`))");
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS `recommendation_exclusions` (`trackKey` TEXT NOT NULL, `excludedAtMillis` INTEGER NOT NULL, `trackName` TEXT NOT NULL, `artistName` TEXT NOT NULL, PRIMARY KEY(`trackKey`))");
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS `saved_playlists` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `subtitle` TEXT NOT NULL, `mode` TEXT NOT NULL, `tracksJson` TEXT NOT NULL, `createdAtMillis` INTEGER NOT NULL, `discoverSignature` TEXT, `customCoverUri` TEXT, `isPinned` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS `downloaded_tracks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trackKey` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `album` TEXT NOT NULL, `artworkUrl` TEXT, `filePath` TEXT NOT NULL, `mediaStoreUri` TEXT, `fileSizeBytes` INTEGER NOT NULL, `formatBadge` TEXT NOT NULL, `durationMs` INTEGER NOT NULL, `bitrateKbps` INTEGER, `isLossless` INTEGER NOT NULL, `hasLyrics` INTEGER NOT NULL, `syncedLyrics` TEXT, `plainLyrics` TEXT, `lrcFilePath` TEXT, `downloadedAtMillis` INTEGER NOT NULL)");
        nc1.r(uz5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_downloaded_tracks_trackKey` ON `downloaded_tracks` (`trackKey`)");
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS `song_play_stats` (`trackKey` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `videoId` TEXT, `artworkUrl` TEXT, `totalPlayTimeMs` INTEGER NOT NULL, `playCount` INTEGER NOT NULL, `skipCount` INTEGER NOT NULL, `lastPlayedAtMillis` INTEGER NOT NULL, PRIMARY KEY(`trackKey`))");
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS `related_graph_edges` (`sourceVideoId` TEXT NOT NULL, `relatedVideoId` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `album` TEXT, `artworkUrl` TEXT, `durationSeconds` INTEGER, `seenCount` INTEGER NOT NULL, `firstSeenAtMillis` INTEGER NOT NULL, `lastSeenAtMillis` INTEGER NOT NULL, PRIMARY KEY(`sourceVideoId`, `relatedVideoId`))");
        nc1.r(uz5Var, "CREATE INDEX IF NOT EXISTS `index_related_graph_edges_relatedVideoId` ON `related_graph_edges` (`relatedVideoId`)");
        nc1.r(uz5Var, "CREATE INDEX IF NOT EXISTS `index_related_graph_edges_lastSeenAtMillis` ON `related_graph_edges` (`lastSeenAtMillis`)");
        nc1.r(uz5Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        nc1.r(uz5Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '76a1de834ca4d54b4057535203b23900')");
    }

    public void c(uz5 uz5Var) {
        uz5Var.getClass();
        nc1.r(uz5Var, "DROP TABLE IF EXISTS `artwork_cache`");
        nc1.r(uz5Var, "DROP TABLE IF EXISTS `recommendation_exclusions`");
        nc1.r(uz5Var, "DROP TABLE IF EXISTS `saved_playlists`");
        nc1.r(uz5Var, "DROP TABLE IF EXISTS `downloaded_tracks`");
        nc1.r(uz5Var, "DROP TABLE IF EXISTS `song_play_stats`");
        nc1.r(uz5Var, "DROP TABLE IF EXISTS `related_graph_edges`");
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o(View view);

    public abstract int p(View view);

    public abstract void q(int i);

    public void r(uz5 uz5Var) {
        uz5Var.getClass();
    }

    public void s(uz5 uz5Var) {
        uz5Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public void t(uz5 uz5Var) {
        uz5Var.getClass();
    }

    public void u(uz5 uz5Var) {
        uz5Var.getClass();
        ta3.y(uz5Var);
    }

    public uy5 v(uz5 uz5Var) {
        uz5Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cacheKey", new o17(1, 1, "cacheKey", "TEXT", null, true));
        linkedHashMap.put("url", new o17(0, 1, "url", "TEXT", null, true));
        linkedHashMap.put("provider", new o17(0, 1, "provider", "TEXT", null, true));
        linkedHashMap.put("timestampMillis", new o17(0, 1, "timestampMillis", "INTEGER", null, true));
        r17 r17Var = new r17("artwork_cache", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        r17 r17VarH = dk6.h(uz5Var, "artwork_cache");
        if (!r17Var.equals(r17VarH)) {
            return new uy5(false, "artwork_cache(com.auditive.app.data.local.db.ArtworkCacheEntity).\n Expected:\n" + r17Var + "\n Found:\n" + r17VarH);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("trackKey", new o17(1, 1, "trackKey", "TEXT", null, true));
        linkedHashMap2.put("excludedAtMillis", new o17(0, 1, "excludedAtMillis", "INTEGER", null, true));
        linkedHashMap2.put("trackName", new o17(0, 1, "trackName", "TEXT", null, true));
        linkedHashMap2.put("artistName", new o17(0, 1, "artistName", "TEXT", null, true));
        r17 r17Var2 = new r17("recommendation_exclusions", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        r17 r17VarH2 = dk6.h(uz5Var, "recommendation_exclusions");
        if (!r17Var2.equals(r17VarH2)) {
            return new uy5(false, "recommendation_exclusions(com.auditive.app.data.local.db.RecommendationExclusionEntity).\n Expected:\n" + r17Var2 + "\n Found:\n" + r17VarH2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new o17(1, 1, "id", "INTEGER", null, true));
        linkedHashMap3.put("title", new o17(0, 1, "title", "TEXT", null, true));
        linkedHashMap3.put("subtitle", new o17(0, 1, "subtitle", "TEXT", null, true));
        linkedHashMap3.put("mode", new o17(0, 1, "mode", "TEXT", null, true));
        linkedHashMap3.put("tracksJson", new o17(0, 1, "tracksJson", "TEXT", null, true));
        linkedHashMap3.put("createdAtMillis", new o17(0, 1, "createdAtMillis", "INTEGER", null, true));
        linkedHashMap3.put("discoverSignature", new o17(0, 1, "discoverSignature", "TEXT", null, false));
        linkedHashMap3.put("customCoverUri", new o17(0, 1, "customCoverUri", "TEXT", null, false));
        linkedHashMap3.put("isPinned", new o17(0, 1, "isPinned", "INTEGER", null, true));
        r17 r17Var3 = new r17("saved_playlists", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        r17 r17VarH3 = dk6.h(uz5Var, "saved_playlists");
        if (!r17Var3.equals(r17VarH3)) {
            return new uy5(false, "saved_playlists(com.auditive.app.data.local.db.SavedPlaylistEntity).\n Expected:\n" + r17Var3 + "\n Found:\n" + r17VarH3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new o17(1, 1, "id", "INTEGER", null, true));
        linkedHashMap4.put("trackKey", new o17(0, 1, "trackKey", "TEXT", null, true));
        linkedHashMap4.put("title", new o17(0, 1, "title", "TEXT", null, true));
        linkedHashMap4.put("artist", new o17(0, 1, "artist", "TEXT", null, true));
        linkedHashMap4.put("album", new o17(0, 1, "album", "TEXT", null, true));
        linkedHashMap4.put("artworkUrl", new o17(0, 1, "artworkUrl", "TEXT", null, false));
        linkedHashMap4.put("filePath", new o17(0, 1, "filePath", "TEXT", null, true));
        linkedHashMap4.put("mediaStoreUri", new o17(0, 1, "mediaStoreUri", "TEXT", null, false));
        linkedHashMap4.put("fileSizeBytes", new o17(0, 1, "fileSizeBytes", "INTEGER", null, true));
        linkedHashMap4.put("formatBadge", new o17(0, 1, "formatBadge", "TEXT", null, true));
        linkedHashMap4.put("durationMs", new o17(0, 1, "durationMs", "INTEGER", null, true));
        linkedHashMap4.put("bitrateKbps", new o17(0, 1, "bitrateKbps", "INTEGER", null, false));
        linkedHashMap4.put("isLossless", new o17(0, 1, "isLossless", "INTEGER", null, true));
        linkedHashMap4.put("hasLyrics", new o17(0, 1, "hasLyrics", "INTEGER", null, true));
        linkedHashMap4.put("syncedLyrics", new o17(0, 1, "syncedLyrics", "TEXT", null, false));
        linkedHashMap4.put("plainLyrics", new o17(0, 1, "plainLyrics", "TEXT", null, false));
        linkedHashMap4.put("lrcFilePath", new o17(0, 1, "lrcFilePath", "TEXT", null, false));
        linkedHashMap4.put("downloadedAtMillis", new o17(0, 1, "downloadedAtMillis", "INTEGER", null, true));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new q17("index_downloaded_tracks_trackKey", true, o90.D("trackKey"), o90.D("ASC")));
        r17 r17Var4 = new r17("downloaded_tracks", linkedHashMap4, linkedHashSet, linkedHashSet2);
        r17 r17VarH4 = dk6.h(uz5Var, "downloaded_tracks");
        if (!r17Var4.equals(r17VarH4)) {
            return new uy5(false, "downloaded_tracks(com.auditive.app.data.local.db.DownloadedTrackEntity).\n Expected:\n" + r17Var4 + "\n Found:\n" + r17VarH4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("trackKey", new o17(1, 1, "trackKey", "TEXT", null, true));
        linkedHashMap5.put("title", new o17(0, 1, "title", "TEXT", null, true));
        linkedHashMap5.put("artist", new o17(0, 1, "artist", "TEXT", null, true));
        linkedHashMap5.put(YoutubeParsingHelper.VIDEO_ID, new o17(0, 1, YoutubeParsingHelper.VIDEO_ID, "TEXT", null, false));
        linkedHashMap5.put("artworkUrl", new o17(0, 1, "artworkUrl", "TEXT", null, false));
        linkedHashMap5.put("totalPlayTimeMs", new o17(0, 1, "totalPlayTimeMs", "INTEGER", null, true));
        linkedHashMap5.put("playCount", new o17(0, 1, "playCount", "INTEGER", null, true));
        linkedHashMap5.put("skipCount", new o17(0, 1, "skipCount", "INTEGER", null, true));
        linkedHashMap5.put("lastPlayedAtMillis", new o17(0, 1, "lastPlayedAtMillis", "INTEGER", null, true));
        r17 r17Var5 = new r17("song_play_stats", linkedHashMap5, new LinkedHashSet(), new LinkedHashSet());
        r17 r17VarH5 = dk6.h(uz5Var, "song_play_stats");
        if (!r17Var5.equals(r17VarH5)) {
            return new uy5(false, "song_play_stats(com.auditive.app.data.local.db.SongPlayStatsEntity).\n Expected:\n" + r17Var5 + "\n Found:\n" + r17VarH5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("sourceVideoId", new o17(1, 1, "sourceVideoId", "TEXT", null, true));
        linkedHashMap6.put("relatedVideoId", new o17(2, 1, "relatedVideoId", "TEXT", null, true));
        linkedHashMap6.put("title", new o17(0, 1, "title", "TEXT", null, true));
        linkedHashMap6.put("artist", new o17(0, 1, "artist", "TEXT", null, true));
        linkedHashMap6.put("album", new o17(0, 1, "album", "TEXT", null, false));
        linkedHashMap6.put("artworkUrl", new o17(0, 1, "artworkUrl", "TEXT", null, false));
        linkedHashMap6.put("durationSeconds", new o17(0, 1, "durationSeconds", "INTEGER", null, false));
        linkedHashMap6.put("seenCount", new o17(0, 1, "seenCount", "INTEGER", null, true));
        linkedHashMap6.put("firstSeenAtMillis", new o17(0, 1, "firstSeenAtMillis", "INTEGER", null, true));
        linkedHashMap6.put("lastSeenAtMillis", new o17(0, 1, "lastSeenAtMillis", "INTEGER", null, true));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new q17("index_related_graph_edges_relatedVideoId", false, o90.D("relatedVideoId"), o90.D("ASC")));
        linkedHashSet4.add(new q17("index_related_graph_edges_lastSeenAtMillis", false, o90.D("lastSeenAtMillis"), o90.D("ASC")));
        r17 r17Var6 = new r17("related_graph_edges", linkedHashMap6, linkedHashSet3, linkedHashSet4);
        r17 r17VarH6 = dk6.h(uz5Var, "related_graph_edges");
        if (r17Var6.equals(r17VarH6)) {
            return new uy5(true, (String) null);
        }
        return new uy5(false, "related_graph_edges(com.auditive.app.data.local.db.RelatedGraphEdgeEntity).\n Expected:\n" + r17Var6 + "\n Found:\n" + r17VarH6);
    }

    public rz4(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
