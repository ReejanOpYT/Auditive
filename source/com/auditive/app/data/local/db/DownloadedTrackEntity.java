package com.auditive.app.data.local.db;

import defpackage.g21;
import defpackage.gn4;
import defpackage.oj5;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class DownloadedTrackEntity {
    public static final int $stable = 0;
    private final String album;
    private final String artist;
    private final String artworkUrl;
    private final Integer bitrateKbps;
    private final long downloadedAtMillis;
    private final long durationMs;
    private final String filePath;
    private final long fileSizeBytes;
    private final String formatBadge;
    private final boolean hasLyrics;
    private final long id;
    private final boolean isLossless;
    private final String lrcFilePath;
    private final String mediaStoreUri;
    private final String plainLyrics;
    private final String syncedLyrics;
    private final String title;
    private final String trackKey;

    public /* synthetic */ DownloadedTrackEntity(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j2, String str8, long j3, Integer num, boolean z, boolean z2, String str9, String str10, String str11, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str, str2, str3, (i & 16) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str4, (i & 32) != 0 ? null : str5, str6, (i & Token.CASE) != 0 ? null : str7, (i & 256) != 0 ? 0L : j2, (i & 512) != 0 ? "AUDIO" : str8, (i & 1024) != 0 ? 0L : j3, (i & 2048) != 0 ? null : num, (i & 4096) != 0 ? false : z, (i & SharedConstants.DefaultBufferSize) != 0 ? false : z2, (i & 16384) != 0 ? null : str9, (32768 & i) != 0 ? null : str10, (65536 & i) != 0 ? null : str11, (i & 131072) != 0 ? System.currentTimeMillis() : j4);
    }

    public static /* synthetic */ DownloadedTrackEntity copy$default(DownloadedTrackEntity downloadedTrackEntity, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j2, String str8, long j3, Integer num, boolean z, boolean z2, String str9, String str10, String str11, long j4, int i, Object obj) {
        long j5;
        String str12;
        String str13;
        long j6 = (i & 1) != 0 ? downloadedTrackEntity.id : j;
        String str14 = (i & 2) != 0 ? downloadedTrackEntity.trackKey : str;
        String str15 = (i & 4) != 0 ? downloadedTrackEntity.title : str2;
        String str16 = (i & 8) != 0 ? downloadedTrackEntity.artist : str3;
        String str17 = (i & 16) != 0 ? downloadedTrackEntity.album : str4;
        String str18 = (i & 32) != 0 ? downloadedTrackEntity.artworkUrl : str5;
        String str19 = (i & 64) != 0 ? downloadedTrackEntity.filePath : str6;
        String str20 = (i & Token.CASE) != 0 ? downloadedTrackEntity.mediaStoreUri : str7;
        long j7 = (i & 256) != 0 ? downloadedTrackEntity.fileSizeBytes : j2;
        String str21 = (i & 512) != 0 ? downloadedTrackEntity.formatBadge : str8;
        long j8 = (i & 1024) != 0 ? downloadedTrackEntity.durationMs : j3;
        long j9 = j6;
        Integer num2 = (i & 2048) != 0 ? downloadedTrackEntity.bitrateKbps : num;
        boolean z3 = (i & 4096) != 0 ? downloadedTrackEntity.isLossless : z;
        Integer num3 = num2;
        boolean z4 = (i & SharedConstants.DefaultBufferSize) != 0 ? downloadedTrackEntity.hasLyrics : z2;
        String str22 = (i & 16384) != 0 ? downloadedTrackEntity.syncedLyrics : str9;
        String str23 = (i & 32768) != 0 ? downloadedTrackEntity.plainLyrics : str10;
        String str24 = (i & 65536) != 0 ? downloadedTrackEntity.lrcFilePath : str11;
        if ((i & 131072) != 0) {
            str13 = str22;
            str12 = str24;
            j5 = downloadedTrackEntity.downloadedAtMillis;
        } else {
            j5 = j4;
            str12 = str24;
            str13 = str22;
        }
        return downloadedTrackEntity.copy(j9, str14, str15, str16, str17, str18, str19, str20, j7, str21, j8, num3, z3, z4, str13, str23, str12, j5);
    }

    public final long component1() {
        return this.id;
    }

    public final String component10() {
        return this.formatBadge;
    }

    public final long component11() {
        return this.durationMs;
    }

    public final Integer component12() {
        return this.bitrateKbps;
    }

    public final boolean component13() {
        return this.isLossless;
    }

    public final boolean component14() {
        return this.hasLyrics;
    }

    public final String component15() {
        return this.syncedLyrics;
    }

    public final String component16() {
        return this.plainLyrics;
    }

    public final String component17() {
        return this.lrcFilePath;
    }

    public final long component18() {
        return this.downloadedAtMillis;
    }

    public final String component2() {
        return this.trackKey;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.artist;
    }

    public final String component5() {
        return this.album;
    }

    public final String component6() {
        return this.artworkUrl;
    }

    public final String component7() {
        return this.filePath;
    }

    public final String component8() {
        return this.mediaStoreUri;
    }

    public final long component9() {
        return this.fileSizeBytes;
    }

    public final DownloadedTrackEntity copy(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j2, String str8, long j3, Integer num, boolean z, boolean z2, String str9, String str10, String str11, long j4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        str8.getClass();
        return new DownloadedTrackEntity(j, str, str2, str3, str4, str5, str6, str7, j2, str8, j3, num, z, z2, str9, str10, str11, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadedTrackEntity)) {
            return false;
        }
        DownloadedTrackEntity downloadedTrackEntity = (DownloadedTrackEntity) obj;
        return this.id == downloadedTrackEntity.id && ua3.m(this.trackKey, downloadedTrackEntity.trackKey) && ua3.m(this.title, downloadedTrackEntity.title) && ua3.m(this.artist, downloadedTrackEntity.artist) && ua3.m(this.album, downloadedTrackEntity.album) && ua3.m(this.artworkUrl, downloadedTrackEntity.artworkUrl) && ua3.m(this.filePath, downloadedTrackEntity.filePath) && ua3.m(this.mediaStoreUri, downloadedTrackEntity.mediaStoreUri) && this.fileSizeBytes == downloadedTrackEntity.fileSizeBytes && ua3.m(this.formatBadge, downloadedTrackEntity.formatBadge) && this.durationMs == downloadedTrackEntity.durationMs && ua3.m(this.bitrateKbps, downloadedTrackEntity.bitrateKbps) && this.isLossless == downloadedTrackEntity.isLossless && this.hasLyrics == downloadedTrackEntity.hasLyrics && ua3.m(this.syncedLyrics, downloadedTrackEntity.syncedLyrics) && ua3.m(this.plainLyrics, downloadedTrackEntity.plainLyrics) && ua3.m(this.lrcFilePath, downloadedTrackEntity.lrcFilePath) && this.downloadedAtMillis == downloadedTrackEntity.downloadedAtMillis;
    }

    public final String getAlbum() {
        return this.album;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final Integer getBitrateKbps() {
        return this.bitrateKbps;
    }

    public final long getDownloadedAtMillis() {
        return this.downloadedAtMillis;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getFileSizeBytes() {
        return this.fileSizeBytes;
    }

    public final String getFormatBadge() {
        return this.formatBadge;
    }

    public final boolean getHasLyrics() {
        return this.hasLyrics;
    }

    public final long getId() {
        return this.id;
    }

    public final String getLrcFilePath() {
        return this.lrcFilePath;
    }

    public final String getMediaStoreUri() {
        return this.mediaStoreUri;
    }

    public final String getPlainLyrics() {
        return this.plainLyrics;
    }

    public final String getSyncedLyrics() {
        return this.syncedLyrics;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackKey() {
        return this.trackKey;
    }

    public int hashCode() {
        int iD = gn4.d(gn4.d(gn4.d(gn4.d(Long.hashCode(this.id) * 31, 31, this.trackKey), 31, this.title), 31, this.artist), 31, this.album);
        String str = this.artworkUrl;
        int iD2 = gn4.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.filePath);
        String str2 = this.mediaStoreUri;
        int iC = gn4.c(gn4.d(gn4.c((iD2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.fileSizeBytes), 31, this.formatBadge), 31, this.durationMs);
        Integer num = this.bitrateKbps;
        int iE = gn4.e(gn4.e((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.isLossless), 31, this.hasLyrics);
        String str3 = this.syncedLyrics;
        int iHashCode = (iE + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.plainLyrics;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lrcFilePath;
        return Long.hashCode(this.downloadedAtMillis) + ((iHashCode2 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final boolean isLossless() {
        return this.isLossless;
    }

    public String toString() {
        long j = this.id;
        String str = this.trackKey;
        String str2 = this.title;
        String str3 = this.artist;
        String str4 = this.album;
        String str5 = this.artworkUrl;
        String str6 = this.filePath;
        String str7 = this.mediaStoreUri;
        long j2 = this.fileSizeBytes;
        String str8 = this.formatBadge;
        long j3 = this.durationMs;
        Integer num = this.bitrateKbps;
        boolean z = this.isLossless;
        boolean z2 = this.hasLyrics;
        String str9 = this.syncedLyrics;
        String str10 = this.plainLyrics;
        String str11 = this.lrcFilePath;
        long j4 = this.downloadedAtMillis;
        StringBuilder sb = new StringBuilder("DownloadedTrackEntity(id=");
        sb.append(j);
        sb.append(", trackKey=");
        sb.append(str);
        g21.x(sb, ", title=", str2, ", artist=", str3);
        g21.x(sb, ", album=", str4, ", artworkUrl=", str5);
        g21.x(sb, ", filePath=", str6, ", mediaStoreUri=", str7);
        oj5.A(sb, ", fileSizeBytes=", j2, ", formatBadge=");
        sb.append(str8);
        sb.append(", durationMs=");
        sb.append(j3);
        sb.append(", bitrateKbps=");
        sb.append(num);
        sb.append(", isLossless=");
        sb.append(z);
        sb.append(", hasLyrics=");
        sb.append(z2);
        sb.append(", syncedLyrics=");
        sb.append(str9);
        g21.x(sb, ", plainLyrics=", str10, ", lrcFilePath=", str11);
        sb.append(", downloadedAtMillis=");
        sb.append(j4);
        sb.append(")");
        return sb.toString();
    }

    public DownloadedTrackEntity(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j2, String str8, long j3, Integer num, boolean z, boolean z2, String str9, String str10, String str11, long j4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        str8.getClass();
        this.id = j;
        this.trackKey = str;
        this.title = str2;
        this.artist = str3;
        this.album = str4;
        this.artworkUrl = str5;
        this.filePath = str6;
        this.mediaStoreUri = str7;
        this.fileSizeBytes = j2;
        this.formatBadge = str8;
        this.durationMs = j3;
        this.bitrateKbps = num;
        this.isLossless = z;
        this.hasLyrics = z2;
        this.syncedLyrics = str9;
        this.plainLyrics = str10;
        this.lrcFilePath = str11;
        this.downloadedAtMillis = j4;
    }
}
