package com.metrolist.innertubex.sabr;

import defpackage.g21;
import defpackage.o90;
import defpackage.ua3;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SabrBootstrap {
    private final SabrFormatId audioFormat;
    private final String audioTrackId;
    private final int clientName;
    private final String clientVersion;
    private final Long contentLengthBytes;
    private final SabrFormatId discardVideoFormat;
    private final int discardVideoHeight;
    private final long durationMs;
    private final boolean isDrc;
    private final String mimeType;
    private final byte[] poToken;
    private final String requestOrigin;
    private final String requestUserAgent;
    private final Integer selectedVideoBitrate;
    private final Long selectedVideoContentLengthBytes;
    private final SabrFormatId selectedVideoFormat;
    private final Integer selectedVideoHeight;
    private final String selectedVideoMimeType;
    private final Integer selectedVideoWidth;
    private final String serverAbrStreamingUrl;
    private final String videoId;
    private final byte[] videoPlaybackUstreamerConfig;

    public /* synthetic */ SabrBootstrap(String str, String str2, byte[] bArr, int i, String str3, SabrFormatId sabrFormatId, SabrFormatId sabrFormatId2, int i2, SabrFormatId sabrFormatId3, Integer num, Integer num2, Long l, String str4, Integer num3, long j, Long l2, String str5, String str6, boolean z, byte[] bArr2, String str7, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bArr, i, str3, sabrFormatId, sabrFormatId2, i2, (i3 & 256) != 0 ? null : sabrFormatId3, (i3 & 512) != 0 ? null : num, (i3 & 1024) != 0 ? null : num2, (i3 & 2048) != 0 ? null : l, (i3 & 4096) != 0 ? null : str4, (i3 & SharedConstants.DefaultBufferSize) != 0 ? null : num3, j, l2, str5, (131072 & i3) != 0 ? null : str6, (262144 & i3) != 0 ? false : z, (524288 & i3) != 0 ? null : bArr2, (1048576 & i3) != 0 ? null : str7, (i3 & 2097152) != 0 ? null : str8);
    }

    public static /* synthetic */ SabrBootstrap copy$default(SabrBootstrap sabrBootstrap, String str, String str2, byte[] bArr, int i, String str3, SabrFormatId sabrFormatId, SabrFormatId sabrFormatId2, int i2, SabrFormatId sabrFormatId3, Integer num, Integer num2, Long l, String str4, Integer num3, long j, Long l2, String str5, String str6, boolean z, byte[] bArr2, String str7, String str8, int i3, Object obj) {
        String str9;
        String str10;
        String str11 = (i3 & 1) != 0 ? sabrBootstrap.videoId : str;
        String str12 = (i3 & 2) != 0 ? sabrBootstrap.serverAbrStreamingUrl : str2;
        byte[] bArr3 = (i3 & 4) != 0 ? sabrBootstrap.videoPlaybackUstreamerConfig : bArr;
        int i4 = (i3 & 8) != 0 ? sabrBootstrap.clientName : i;
        String str13 = (i3 & 16) != 0 ? sabrBootstrap.clientVersion : str3;
        SabrFormatId sabrFormatId4 = (i3 & 32) != 0 ? sabrBootstrap.audioFormat : sabrFormatId;
        SabrFormatId sabrFormatId5 = (i3 & 64) != 0 ? sabrBootstrap.discardVideoFormat : sabrFormatId2;
        int i5 = (i3 & Token.CASE) != 0 ? sabrBootstrap.discardVideoHeight : i2;
        SabrFormatId sabrFormatId6 = (i3 & 256) != 0 ? sabrBootstrap.selectedVideoFormat : sabrFormatId3;
        Integer num4 = (i3 & 512) != 0 ? sabrBootstrap.selectedVideoWidth : num;
        Integer num5 = (i3 & 1024) != 0 ? sabrBootstrap.selectedVideoHeight : num2;
        Long l3 = (i3 & 2048) != 0 ? sabrBootstrap.selectedVideoContentLengthBytes : l;
        String str14 = (i3 & 4096) != 0 ? sabrBootstrap.selectedVideoMimeType : str4;
        Integer num6 = (i3 & SharedConstants.DefaultBufferSize) != 0 ? sabrBootstrap.selectedVideoBitrate : num3;
        String str15 = str11;
        long j2 = (i3 & 16384) != 0 ? sabrBootstrap.durationMs : j;
        Long l4 = (i3 & 32768) != 0 ? sabrBootstrap.contentLengthBytes : l2;
        String str16 = (i3 & 65536) != 0 ? sabrBootstrap.mimeType : str5;
        Long l5 = l4;
        String str17 = (i3 & 131072) != 0 ? sabrBootstrap.audioTrackId : str6;
        boolean z2 = (i3 & 262144) != 0 ? sabrBootstrap.isDrc : z;
        byte[] bArr4 = (i3 & 524288) != 0 ? sabrBootstrap.poToken : bArr2;
        String str18 = (i3 & 1048576) != 0 ? sabrBootstrap.requestUserAgent : str7;
        if ((i3 & 2097152) != 0) {
            str10 = str18;
            str9 = sabrBootstrap.requestOrigin;
        } else {
            str9 = str8;
            str10 = str18;
        }
        return sabrBootstrap.copy(str15, str12, bArr3, i4, str13, sabrFormatId4, sabrFormatId5, i5, sabrFormatId6, num4, num5, l3, str14, num6, j2, l5, str16, str17, z2, bArr4, str10, str9);
    }

    public final String component1() {
        return this.videoId;
    }

    public final Integer component10() {
        return this.selectedVideoWidth;
    }

    public final Integer component11() {
        return this.selectedVideoHeight;
    }

    public final Long component12() {
        return this.selectedVideoContentLengthBytes;
    }

    public final String component13() {
        return this.selectedVideoMimeType;
    }

    public final Integer component14() {
        return this.selectedVideoBitrate;
    }

    public final long component15() {
        return this.durationMs;
    }

    public final Long component16() {
        return this.contentLengthBytes;
    }

    public final String component17() {
        return this.mimeType;
    }

    public final String component18() {
        return this.audioTrackId;
    }

    public final boolean component19() {
        return this.isDrc;
    }

    public final String component2() {
        return this.serverAbrStreamingUrl;
    }

    public final byte[] component20() {
        return this.poToken;
    }

    public final String component21() {
        return this.requestUserAgent;
    }

    public final String component22() {
        return this.requestOrigin;
    }

    public final byte[] component3() {
        return this.videoPlaybackUstreamerConfig;
    }

    public final int component4() {
        return this.clientName;
    }

    public final String component5() {
        return this.clientVersion;
    }

    public final SabrFormatId component6() {
        return this.audioFormat;
    }

    public final SabrFormatId component7() {
        return this.discardVideoFormat;
    }

    public final int component8() {
        return this.discardVideoHeight;
    }

    public final SabrFormatId component9() {
        return this.selectedVideoFormat;
    }

    public final SabrBootstrap copy(String str, String str2, byte[] bArr, int i, String str3, SabrFormatId sabrFormatId, SabrFormatId sabrFormatId2, int i2, SabrFormatId sabrFormatId3, Integer num, Integer num2, Long l, String str4, Integer num3, long j, Long l2, String str5, String str6, boolean z, byte[] bArr2, String str7, String str8) {
        str.getClass();
        str2.getClass();
        bArr.getClass();
        str3.getClass();
        sabrFormatId.getClass();
        sabrFormatId2.getClass();
        str5.getClass();
        return new SabrBootstrap(str, str2, bArr, i, str3, sabrFormatId, sabrFormatId2, i2, sabrFormatId3, num, num2, l, str4, num3, j, l2, str5, str6, z, bArr2, str7, str8);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SabrBootstrap)) {
            return false;
        }
        SabrBootstrap sabrBootstrap = (SabrBootstrap) obj;
        if (!ua3.m(this.videoId, sabrBootstrap.videoId) || !ua3.m(this.serverAbrStreamingUrl, sabrBootstrap.serverAbrStreamingUrl) || !Arrays.equals(this.videoPlaybackUstreamerConfig, sabrBootstrap.videoPlaybackUstreamerConfig) || this.clientName != sabrBootstrap.clientName || !ua3.m(this.clientVersion, sabrBootstrap.clientVersion) || !ua3.m(this.audioFormat, sabrBootstrap.audioFormat) || !ua3.m(this.discardVideoFormat, sabrBootstrap.discardVideoFormat) || this.discardVideoHeight != sabrBootstrap.discardVideoHeight || !ua3.m(this.selectedVideoFormat, sabrBootstrap.selectedVideoFormat) || !ua3.m(this.selectedVideoWidth, sabrBootstrap.selectedVideoWidth) || !ua3.m(this.selectedVideoHeight, sabrBootstrap.selectedVideoHeight) || !ua3.m(this.selectedVideoContentLengthBytes, sabrBootstrap.selectedVideoContentLengthBytes) || !ua3.m(this.selectedVideoMimeType, sabrBootstrap.selectedVideoMimeType) || !ua3.m(this.selectedVideoBitrate, sabrBootstrap.selectedVideoBitrate) || this.durationMs != sabrBootstrap.durationMs || !ua3.m(this.contentLengthBytes, sabrBootstrap.contentLengthBytes) || !ua3.m(this.mimeType, sabrBootstrap.mimeType) || !ua3.m(this.audioTrackId, sabrBootstrap.audioTrackId) || this.isDrc != sabrBootstrap.isDrc || !ua3.m(this.requestUserAgent, sabrBootstrap.requestUserAgent) || !ua3.m(this.requestOrigin, sabrBootstrap.requestOrigin)) {
            return false;
        }
        byte[] bArr = this.poToken;
        byte[] bArr2 = sabrBootstrap.poToken;
        if (bArr == null) {
            return bArr2 == null;
        }
        return bArr2 != null && Arrays.equals(bArr, bArr2);
    }

    public final SabrFormatId getAudioFormat() {
        return this.audioFormat;
    }

    public final String getAudioTrackId() {
        return this.audioTrackId;
    }

    public final int getClientName() {
        return this.clientName;
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final Long getContentLengthBytes() {
        return this.contentLengthBytes;
    }

    public final SabrFormatId getDiscardVideoFormat() {
        return this.discardVideoFormat;
    }

    public final int getDiscardVideoHeight() {
        return this.discardVideoHeight;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final byte[] getPoToken() {
        return this.poToken;
    }

    public final String getRequestOrigin() {
        return this.requestOrigin;
    }

    public final String getRequestUserAgent() {
        return this.requestUserAgent;
    }

    public final Integer getSelectedVideoBitrate() {
        return this.selectedVideoBitrate;
    }

    public final Long getSelectedVideoContentLengthBytes() {
        return this.selectedVideoContentLengthBytes;
    }

    public final SabrFormatId getSelectedVideoFormat() {
        return this.selectedVideoFormat;
    }

    public final Integer getSelectedVideoHeight() {
        return this.selectedVideoHeight;
    }

    public final String getSelectedVideoMimeType() {
        return this.selectedVideoMimeType;
    }

    public final Integer getSelectedVideoWidth() {
        return this.selectedVideoWidth;
    }

    public final String getServerAbrStreamingUrl() {
        return this.serverAbrStreamingUrl;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final byte[] getVideoPlaybackUstreamerConfig() {
        return this.videoPlaybackUstreamerConfig;
    }

    public int hashCode() {
        String str = this.serverAbrStreamingUrl;
        Integer numValueOf = Integer.valueOf(Arrays.hashCode(this.videoPlaybackUstreamerConfig));
        Integer numValueOf2 = Integer.valueOf(this.clientName);
        String str2 = this.clientVersion;
        SabrFormatId sabrFormatId = this.audioFormat;
        SabrFormatId sabrFormatId2 = this.discardVideoFormat;
        Integer numValueOf3 = Integer.valueOf(this.discardVideoHeight);
        SabrFormatId sabrFormatId3 = this.selectedVideoFormat;
        Integer num = this.selectedVideoWidth;
        Integer num2 = this.selectedVideoHeight;
        Long l = this.selectedVideoContentLengthBytes;
        String str3 = this.selectedVideoMimeType;
        Integer num3 = this.selectedVideoBitrate;
        Long lValueOf = Long.valueOf(this.durationMs);
        Long l2 = this.contentLengthBytes;
        String str4 = this.mimeType;
        String str5 = this.audioTrackId;
        Boolean boolValueOf = Boolean.valueOf(this.isDrc);
        byte[] bArr = this.poToken;
        return o90.E(str, numValueOf, numValueOf2, str2, sabrFormatId, sabrFormatId2, numValueOf3, sabrFormatId3, num, num2, l, str3, num3, lValueOf, l2, str4, str5, boolValueOf, bArr != null ? Integer.valueOf(Arrays.hashCode(bArr)) : null, this.requestUserAgent, this.requestOrigin).hashCode();
    }

    public final boolean isDrc() {
        return this.isDrc;
    }

    public String toString() {
        String str = this.videoId;
        String str2 = this.serverAbrStreamingUrl;
        String string = Arrays.toString(this.videoPlaybackUstreamerConfig);
        int i = this.clientName;
        String str3 = this.clientVersion;
        SabrFormatId sabrFormatId = this.audioFormat;
        SabrFormatId sabrFormatId2 = this.discardVideoFormat;
        int i2 = this.discardVideoHeight;
        SabrFormatId sabrFormatId3 = this.selectedVideoFormat;
        Integer num = this.selectedVideoWidth;
        Integer num2 = this.selectedVideoHeight;
        Long l = this.selectedVideoContentLengthBytes;
        String str4 = this.selectedVideoMimeType;
        Integer num3 = this.selectedVideoBitrate;
        long j = this.durationMs;
        Long l2 = this.contentLengthBytes;
        String str5 = this.mimeType;
        String str6 = this.audioTrackId;
        boolean z = this.isDrc;
        String string2 = Arrays.toString(this.poToken);
        String str7 = this.requestUserAgent;
        String str8 = this.requestOrigin;
        StringBuilder sbU = g21.u("SabrBootstrap(videoId=", str, ", serverAbrStreamingUrl=", str2, ", videoPlaybackUstreamerConfig=");
        sbU.append(string);
        sbU.append(", clientName=");
        sbU.append(i);
        sbU.append(", clientVersion=");
        sbU.append(str3);
        sbU.append(", audioFormat=");
        sbU.append(sabrFormatId);
        sbU.append(", discardVideoFormat=");
        sbU.append(sabrFormatId2);
        sbU.append(", discardVideoHeight=");
        sbU.append(i2);
        sbU.append(", selectedVideoFormat=");
        sbU.append(sabrFormatId3);
        sbU.append(", selectedVideoWidth=");
        sbU.append(num);
        sbU.append(", selectedVideoHeight=");
        sbU.append(num2);
        sbU.append(", selectedVideoContentLengthBytes=");
        sbU.append(l);
        sbU.append(", selectedVideoMimeType=");
        sbU.append(str4);
        sbU.append(", selectedVideoBitrate=");
        sbU.append(num3);
        sbU.append(", durationMs=");
        sbU.append(j);
        sbU.append(", contentLengthBytes=");
        sbU.append(l2);
        g21.x(sbU, ", mimeType=", str5, ", audioTrackId=", str6);
        sbU.append(", isDrc=");
        sbU.append(z);
        sbU.append(", poToken=");
        sbU.append(string2);
        g21.x(sbU, ", requestUserAgent=", str7, ", requestOrigin=", str8);
        sbU.append(")");
        return sbU.toString();
    }

    public SabrBootstrap(String str, String str2, byte[] bArr, int i, String str3, SabrFormatId sabrFormatId, SabrFormatId sabrFormatId2, int i2, SabrFormatId sabrFormatId3, Integer num, Integer num2, Long l, String str4, Integer num3, long j, Long l2, String str5, String str6, boolean z, byte[] bArr2, String str7, String str8) {
        str.getClass();
        str2.getClass();
        bArr.getClass();
        str3.getClass();
        sabrFormatId.getClass();
        sabrFormatId2.getClass();
        str5.getClass();
        this.videoId = str;
        this.serverAbrStreamingUrl = str2;
        this.videoPlaybackUstreamerConfig = bArr;
        this.clientName = i;
        this.clientVersion = str3;
        this.audioFormat = sabrFormatId;
        this.discardVideoFormat = sabrFormatId2;
        this.discardVideoHeight = i2;
        this.selectedVideoFormat = sabrFormatId3;
        this.selectedVideoWidth = num;
        this.selectedVideoHeight = num2;
        this.selectedVideoContentLengthBytes = l;
        this.selectedVideoMimeType = str4;
        this.selectedVideoBitrate = num3;
        this.durationMs = j;
        this.contentLengthBytes = l2;
        this.mimeType = str5;
        this.audioTrackId = str6;
        this.isDrc = z;
        this.poToken = bArr2;
        this.requestUserAgent = str7;
        this.requestOrigin = str8;
    }
}
