package com.auditive.app.data.local.db;

import defpackage.g21;
import defpackage.gn4;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SongPlayStatsEntity {
    public static final int $stable = 0;
    private final String artist;
    private final String artworkUrl;
    private final long lastPlayedAtMillis;
    private final int playCount;
    private final int skipCount;
    private final String title;
    private final long totalPlayTimeMs;
    private final String trackKey;
    private final String videoId;

    public /* synthetic */ SongPlayStatsEntity(String str, String str2, String str3, String str4, String str5, long j, int i, int i2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str2, (i3 & 4) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) == 0 ? str5 : null, (i3 & 32) != 0 ? 0L : j, (i3 & 64) != 0 ? 0 : i, (i3 & Token.CASE) == 0 ? i2 : 0, (i3 & 256) != 0 ? 0L : j2);
    }

    public static /* synthetic */ SongPlayStatsEntity copy$default(SongPlayStatsEntity songPlayStatsEntity, String str, String str2, String str3, String str4, String str5, long j, int i, int i2, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = songPlayStatsEntity.trackKey;
        }
        if ((i3 & 2) != 0) {
            str2 = songPlayStatsEntity.title;
        }
        if ((i3 & 4) != 0) {
            str3 = songPlayStatsEntity.artist;
        }
        if ((i3 & 8) != 0) {
            str4 = songPlayStatsEntity.videoId;
        }
        if ((i3 & 16) != 0) {
            str5 = songPlayStatsEntity.artworkUrl;
        }
        if ((i3 & 32) != 0) {
            j = songPlayStatsEntity.totalPlayTimeMs;
        }
        if ((i3 & 64) != 0) {
            i = songPlayStatsEntity.playCount;
        }
        if ((i3 & Token.CASE) != 0) {
            i2 = songPlayStatsEntity.skipCount;
        }
        if ((i3 & 256) != 0) {
            j2 = songPlayStatsEntity.lastPlayedAtMillis;
        }
        long j3 = j;
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        return songPlayStatsEntity.copy(str, str2, str8, str6, str7, j3, i, i2, j2);
    }

    public final String component1() {
        return this.trackKey;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.artist;
    }

    public final String component4() {
        return this.videoId;
    }

    public final String component5() {
        return this.artworkUrl;
    }

    public final long component6() {
        return this.totalPlayTimeMs;
    }

    public final int component7() {
        return this.playCount;
    }

    public final int component8() {
        return this.skipCount;
    }

    public final long component9() {
        return this.lastPlayedAtMillis;
    }

    public final SongPlayStatsEntity copy(String str, String str2, String str3, String str4, String str5, long j, int i, int i2, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new SongPlayStatsEntity(str, str2, str3, str4, str5, j, i, i2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongPlayStatsEntity)) {
            return false;
        }
        SongPlayStatsEntity songPlayStatsEntity = (SongPlayStatsEntity) obj;
        return ua3.m(this.trackKey, songPlayStatsEntity.trackKey) && ua3.m(this.title, songPlayStatsEntity.title) && ua3.m(this.artist, songPlayStatsEntity.artist) && ua3.m(this.videoId, songPlayStatsEntity.videoId) && ua3.m(this.artworkUrl, songPlayStatsEntity.artworkUrl) && this.totalPlayTimeMs == songPlayStatsEntity.totalPlayTimeMs && this.playCount == songPlayStatsEntity.playCount && this.skipCount == songPlayStatsEntity.skipCount && this.lastPlayedAtMillis == songPlayStatsEntity.lastPlayedAtMillis;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final long getLastPlayedAtMillis() {
        return this.lastPlayedAtMillis;
    }

    public final int getPlayCount() {
        return this.playCount;
    }

    public final int getSkipCount() {
        return this.skipCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getTotalPlayTimeMs() {
        return this.totalPlayTimeMs;
    }

    public final String getTrackKey() {
        return this.trackKey;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int iD = gn4.d(gn4.d(this.trackKey.hashCode() * 31, 31, this.title), 31, this.artist);
        String str = this.videoId;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.artworkUrl;
        return Long.hashCode(this.lastPlayedAtMillis) + g21.c(this.skipCount, g21.c(this.playCount, gn4.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.totalPlayTimeMs), 31), 31);
    }

    public String toString() {
        String str = this.trackKey;
        String str2 = this.title;
        String str3 = this.artist;
        String str4 = this.videoId;
        String str5 = this.artworkUrl;
        long j = this.totalPlayTimeMs;
        int i = this.playCount;
        int i2 = this.skipCount;
        long j2 = this.lastPlayedAtMillis;
        StringBuilder sbU = g21.u("SongPlayStatsEntity(trackKey=", str, ", title=", str2, ", artist=");
        g21.x(sbU, str3, ", videoId=", str4, ", artworkUrl=");
        sbU.append(str5);
        sbU.append(", totalPlayTimeMs=");
        sbU.append(j);
        sbU.append(", playCount=");
        sbU.append(i);
        sbU.append(", skipCount=");
        sbU.append(i2);
        sbU.append(", lastPlayedAtMillis=");
        sbU.append(j2);
        sbU.append(")");
        return sbU.toString();
    }

    public SongPlayStatsEntity(String str, String str2, String str3, String str4, String str5, long j, int i, int i2, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.trackKey = str;
        this.title = str2;
        this.artist = str3;
        this.videoId = str4;
        this.artworkUrl = str5;
        this.totalPlayTimeMs = j;
        this.playCount = i;
        this.skipCount = i2;
        this.lastPlayedAtMillis = j2;
    }
}
