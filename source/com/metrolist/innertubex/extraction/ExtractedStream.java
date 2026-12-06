package com.metrolist.innertubex.extraction;

import com.metrolist.innertubex.sabr.SabrBootstrap;
import com.metrolist.innertubex.sabr.SabrUmpProcessor;
import com.metrolist.innertubex.sabr.UmpReader;
import defpackage.g21;
import defpackage.gn4;
import defpackage.oj5;
import defpackage.pt1;
import defpackage.ua3;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Instant;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtractedStream {
    private final String audioUrl;
    private final List<Integer> availableVideoHeights;
    private final Integer bitrate;
    private final String clientName;
    private final String codecs;
    private final Long contentLengthBytes;
    private final Instant expiresAt;
    private final Map<String, String> headers;
    private final int itag;
    private final Double loudnessDb;
    private ExtractedMediaMetadata mediaMetadata;
    private final String mimeType;
    private Double perceptualLoudnessDb;
    private final PlaybackTrackingData playbackTracking;
    private final String profileId;
    private final long rangeChunkSizeBytes;
    private final boolean requireBoundedRange;
    private final SabrBootstrap sabrBootstrap;
    private final SabrBootstrap sabrVideoBootstrap;
    private final Integer sampleRate;
    private final StreamDiagnostics streamDiagnostics;
    private final boolean useRangeChunks;
    private final Integer videoBitrate;
    private final String videoCodecs;
    private final Long videoContentLengthBytes;
    private final Integer videoHeight;
    private final String videoId;
    private final Integer videoItag;
    private final String videoMimeType;
    private final String videoUrl;
    private final Integer videoWidth;

    public /* synthetic */ ExtractedStream(String str, String str2, Map map, Double d, Instant instant, Long l, int i, String str3, String str4, Integer num, Integer num2, String str5, String str6, boolean z, long j, boolean z2, PlaybackTrackingData playbackTrackingData, StreamDiagnostics streamDiagnostics, String str7, Integer num3, Integer num4, String str8, String str9, Integer num5, Integer num6, Long l2, SabrBootstrap sabrBootstrap, SabrBootstrap sabrBootstrap2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map, d, instant, l, i, str3, str4, num, num2, str5, str6, z, j, (i2 & 32768) != 0 ? false : z2, (i2 & 65536) != 0 ? null : playbackTrackingData, (i2 & 131072) != 0 ? null : streamDiagnostics, (i2 & 262144) != 0 ? null : str7, (i2 & 524288) != 0 ? null : num3, (i2 & 1048576) != 0 ? null : num4, (i2 & 2097152) != 0 ? null : str8, (i2 & 4194304) != 0 ? null : str9, (i2 & UmpReader.DEFAULT_MAX_PART_SIZE) != 0 ? null : num5, (i2 & SabrUmpProcessor.DEFAULT_MAX_COLLECTED_SEGMENT_SIZE) != 0 ? null : num6, (i2 & SabrUmpProcessor.DEFAULT_MAX_PENDING_MEDIA_BYTES) != 0 ? null : l2, (i2 & 67108864) != 0 ? null : sabrBootstrap, (i2 & 134217728) != 0 ? null : sabrBootstrap2, (i2 & 268435456) != 0 ? pt1.i : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtractedStream copy$default(ExtractedStream extractedStream, String str, String str2, Map map, Double d, Instant instant, Long l, int i, String str3, String str4, Integer num, Integer num2, String str5, String str6, boolean z, long j, boolean z2, PlaybackTrackingData playbackTrackingData, StreamDiagnostics streamDiagnostics, String str7, Integer num3, Integer num4, String str8, String str9, Integer num5, Integer num6, Long l2, SabrBootstrap sabrBootstrap, SabrBootstrap sabrBootstrap2, List list, int i2, Object obj) {
        List list2;
        SabrBootstrap sabrBootstrap3;
        String str10 = (i2 & 1) != 0 ? extractedStream.videoId : str;
        String str11 = (i2 & 2) != 0 ? extractedStream.audioUrl : str2;
        Map map2 = (i2 & 4) != 0 ? extractedStream.headers : map;
        Double d2 = (i2 & 8) != 0 ? extractedStream.loudnessDb : d;
        Instant instant2 = (i2 & 16) != 0 ? extractedStream.expiresAt : instant;
        Long l3 = (i2 & 32) != 0 ? extractedStream.contentLengthBytes : l;
        int i3 = (i2 & 64) != 0 ? extractedStream.itag : i;
        String str12 = (i2 & Token.CASE) != 0 ? extractedStream.mimeType : str3;
        String str13 = (i2 & 256) != 0 ? extractedStream.codecs : str4;
        Integer num7 = (i2 & 512) != 0 ? extractedStream.bitrate : num;
        Integer num8 = (i2 & 1024) != 0 ? extractedStream.sampleRate : num2;
        String str14 = (i2 & 2048) != 0 ? extractedStream.clientName : str5;
        String str15 = (i2 & 4096) != 0 ? extractedStream.profileId : str6;
        boolean z3 = (i2 & SharedConstants.DefaultBufferSize) != 0 ? extractedStream.requireBoundedRange : z;
        String str16 = str10;
        long j2 = (i2 & 16384) != 0 ? extractedStream.rangeChunkSizeBytes : j;
        boolean z4 = (i2 & 32768) != 0 ? extractedStream.useRangeChunks : z2;
        PlaybackTrackingData playbackTrackingData2 = (i2 & 65536) != 0 ? extractedStream.playbackTracking : playbackTrackingData;
        boolean z5 = z4;
        StreamDiagnostics streamDiagnostics2 = (i2 & 131072) != 0 ? extractedStream.streamDiagnostics : streamDiagnostics;
        String str17 = (i2 & 262144) != 0 ? extractedStream.videoUrl : str7;
        Integer num9 = (i2 & 524288) != 0 ? extractedStream.videoWidth : num3;
        Integer num10 = (i2 & 1048576) != 0 ? extractedStream.videoHeight : num4;
        String str18 = (i2 & 2097152) != 0 ? extractedStream.videoMimeType : str8;
        String str19 = (i2 & 4194304) != 0 ? extractedStream.videoCodecs : str9;
        Integer num11 = (i2 & UmpReader.DEFAULT_MAX_PART_SIZE) != 0 ? extractedStream.videoBitrate : num5;
        Integer num12 = (i2 & SabrUmpProcessor.DEFAULT_MAX_COLLECTED_SEGMENT_SIZE) != 0 ? extractedStream.videoItag : num6;
        Long l4 = (i2 & SabrUmpProcessor.DEFAULT_MAX_PENDING_MEDIA_BYTES) != 0 ? extractedStream.videoContentLengthBytes : l2;
        SabrBootstrap sabrBootstrap4 = (i2 & 67108864) != 0 ? extractedStream.sabrBootstrap : sabrBootstrap;
        SabrBootstrap sabrBootstrap5 = (i2 & 134217728) != 0 ? extractedStream.sabrVideoBootstrap : sabrBootstrap2;
        if ((i2 & 268435456) != 0) {
            sabrBootstrap3 = sabrBootstrap5;
            list2 = extractedStream.availableVideoHeights;
        } else {
            list2 = list;
            sabrBootstrap3 = sabrBootstrap5;
        }
        return extractedStream.copy(str16, str11, map2, d2, instant2, l3, i3, str12, str13, num7, num8, str14, str15, z3, j2, z5, playbackTrackingData2, streamDiagnostics2, str17, num9, num10, str18, str19, num11, num12, l4, sabrBootstrap4, sabrBootstrap3, list2);
    }

    public final String component1() {
        return this.videoId;
    }

    public final Integer component10() {
        return this.bitrate;
    }

    public final Integer component11() {
        return this.sampleRate;
    }

    public final String component12() {
        return this.clientName;
    }

    public final String component13() {
        return this.profileId;
    }

    public final boolean component14() {
        return this.requireBoundedRange;
    }

    public final long component15() {
        return this.rangeChunkSizeBytes;
    }

    public final boolean component16() {
        return this.useRangeChunks;
    }

    public final PlaybackTrackingData component17() {
        return this.playbackTracking;
    }

    public final StreamDiagnostics component18() {
        return this.streamDiagnostics;
    }

    public final String component19() {
        return this.videoUrl;
    }

    public final String component2() {
        return this.audioUrl;
    }

    public final Integer component20() {
        return this.videoWidth;
    }

    public final Integer component21() {
        return this.videoHeight;
    }

    public final String component22() {
        return this.videoMimeType;
    }

    public final String component23() {
        return this.videoCodecs;
    }

    public final Integer component24() {
        return this.videoBitrate;
    }

    public final Integer component25() {
        return this.videoItag;
    }

    public final Long component26() {
        return this.videoContentLengthBytes;
    }

    public final SabrBootstrap component27() {
        return this.sabrBootstrap;
    }

    public final SabrBootstrap component28() {
        return this.sabrVideoBootstrap;
    }

    public final List<Integer> component29() {
        return this.availableVideoHeights;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final Double component4() {
        return this.loudnessDb;
    }

    public final Instant component5() {
        return this.expiresAt;
    }

    public final Long component6() {
        return this.contentLengthBytes;
    }

    public final int component7() {
        return this.itag;
    }

    public final String component8() {
        return this.mimeType;
    }

    public final String component9() {
        return this.codecs;
    }

    public final ExtractedStream copy(String str, String str2, Map<String, String> map, Double d, Instant instant, Long l, int i, String str3, String str4, Integer num, Integer num2, String str5, String str6, boolean z, long j, boolean z2, PlaybackTrackingData playbackTrackingData, StreamDiagnostics streamDiagnostics, String str7, Integer num3, Integer num4, String str8, String str9, Integer num5, Integer num6, Long l2, SabrBootstrap sabrBootstrap, SabrBootstrap sabrBootstrap2, List<Integer> list) {
        str.getClass();
        str2.getClass();
        map.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        return new ExtractedStream(str, str2, map, d, instant, l, i, str3, str4, num, num2, str5, str6, z, j, z2, playbackTrackingData, streamDiagnostics, str7, num3, num4, str8, str9, num5, num6, l2, sabrBootstrap, sabrBootstrap2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtractedStream)) {
            return false;
        }
        ExtractedStream extractedStream = (ExtractedStream) obj;
        return ua3.m(this.videoId, extractedStream.videoId) && ua3.m(this.audioUrl, extractedStream.audioUrl) && ua3.m(this.headers, extractedStream.headers) && ua3.m(this.loudnessDb, extractedStream.loudnessDb) && ua3.m(this.expiresAt, extractedStream.expiresAt) && ua3.m(this.contentLengthBytes, extractedStream.contentLengthBytes) && this.itag == extractedStream.itag && ua3.m(this.mimeType, extractedStream.mimeType) && ua3.m(this.codecs, extractedStream.codecs) && ua3.m(this.bitrate, extractedStream.bitrate) && ua3.m(this.sampleRate, extractedStream.sampleRate) && ua3.m(this.clientName, extractedStream.clientName) && ua3.m(this.profileId, extractedStream.profileId) && this.requireBoundedRange == extractedStream.requireBoundedRange && this.rangeChunkSizeBytes == extractedStream.rangeChunkSizeBytes && this.useRangeChunks == extractedStream.useRangeChunks && ua3.m(this.playbackTracking, extractedStream.playbackTracking) && ua3.m(this.streamDiagnostics, extractedStream.streamDiagnostics) && ua3.m(this.videoUrl, extractedStream.videoUrl) && ua3.m(this.videoWidth, extractedStream.videoWidth) && ua3.m(this.videoHeight, extractedStream.videoHeight) && ua3.m(this.videoMimeType, extractedStream.videoMimeType) && ua3.m(this.videoCodecs, extractedStream.videoCodecs) && ua3.m(this.videoBitrate, extractedStream.videoBitrate) && ua3.m(this.videoItag, extractedStream.videoItag) && ua3.m(this.videoContentLengthBytes, extractedStream.videoContentLengthBytes) && ua3.m(this.sabrBootstrap, extractedStream.sabrBootstrap) && ua3.m(this.sabrVideoBootstrap, extractedStream.sabrVideoBootstrap) && ua3.m(this.availableVideoHeights, extractedStream.availableVideoHeights);
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final List<Integer> getAvailableVideoHeights() {
        return this.availableVideoHeights;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final String getCodecs() {
        return this.codecs;
    }

    public final Long getContentLengthBytes() {
        return this.contentLengthBytes;
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int getItag() {
        return this.itag;
    }

    public final Double getLoudnessDb() {
        return this.loudnessDb;
    }

    public final ExtractedMediaMetadata getMediaMetadata() {
        return this.mediaMetadata;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Double getPerceptualLoudnessDb() {
        return this.perceptualLoudnessDb;
    }

    public final PlaybackTrackingData getPlaybackTracking() {
        return this.playbackTracking;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final long getRangeChunkSizeBytes() {
        return this.rangeChunkSizeBytes;
    }

    public final boolean getRequireBoundedRange() {
        return this.requireBoundedRange;
    }

    public final SabrBootstrap getSabrBootstrap() {
        return this.sabrBootstrap;
    }

    public final SabrBootstrap getSabrVideoBootstrap() {
        return this.sabrVideoBootstrap;
    }

    public final Integer getSampleRate() {
        return this.sampleRate;
    }

    public final StreamDiagnostics getStreamDiagnostics() {
        return this.streamDiagnostics;
    }

    public final boolean getUseRangeChunks() {
        return this.useRangeChunks;
    }

    public final Integer getVideoBitrate() {
        return this.videoBitrate;
    }

    public final String getVideoCodecs() {
        return this.videoCodecs;
    }

    public final Long getVideoContentLengthBytes() {
        return this.videoContentLengthBytes;
    }

    public final Integer getVideoHeight() {
        return this.videoHeight;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Integer getVideoItag() {
        return this.videoItag;
    }

    public final String getVideoMimeType() {
        return this.videoMimeType;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Integer getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        int iHashCode = (this.headers.hashCode() + gn4.d(this.videoId.hashCode() * 31, 31, this.audioUrl)) * 31;
        Double d = this.loudnessDb;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Instant instant = this.expiresAt;
        int iHashCode3 = (iHashCode2 + (instant == null ? 0 : instant.hashCode())) * 31;
        Long l = this.contentLengthBytes;
        int iC = g21.c(this.itag, (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31, 31);
        String str = this.mimeType;
        int iHashCode4 = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.codecs;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.bitrate;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sampleRate;
        int iE = gn4.e(gn4.c(gn4.e(gn4.d(gn4.d((iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.clientName), 31, this.profileId), 31, this.requireBoundedRange), 31, this.rangeChunkSizeBytes), 31, this.useRangeChunks);
        PlaybackTrackingData playbackTrackingData = this.playbackTracking;
        int iHashCode7 = (iE + (playbackTrackingData == null ? 0 : playbackTrackingData.hashCode())) * 31;
        StreamDiagnostics streamDiagnostics = this.streamDiagnostics;
        int iHashCode8 = (iHashCode7 + (streamDiagnostics == null ? 0 : streamDiagnostics.hashCode())) * 31;
        String str3 = this.videoUrl;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.videoWidth;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.videoHeight;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.videoMimeType;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoCodecs;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num5 = this.videoBitrate;
        int iHashCode14 = (iHashCode13 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.videoItag;
        int iHashCode15 = (iHashCode14 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l2 = this.videoContentLengthBytes;
        int iHashCode16 = (iHashCode15 + (l2 == null ? 0 : l2.hashCode())) * 31;
        SabrBootstrap sabrBootstrap = this.sabrBootstrap;
        int iHashCode17 = (iHashCode16 + (sabrBootstrap == null ? 0 : sabrBootstrap.hashCode())) * 31;
        SabrBootstrap sabrBootstrap2 = this.sabrVideoBootstrap;
        return this.availableVideoHeights.hashCode() + ((iHashCode17 + (sabrBootstrap2 != null ? sabrBootstrap2.hashCode() : 0)) * 31);
    }

    public final void setMediaMetadata$com_github_MetrolistGroup_innertubex(ExtractedMediaMetadata extractedMediaMetadata) {
        this.mediaMetadata = extractedMediaMetadata;
    }

    public final void setPerceptualLoudnessDb$com_github_MetrolistGroup_innertubex(Double d) {
        this.perceptualLoudnessDb = d;
    }

    public String toString() {
        String strPresence = ExtractionModelsKt.presence(this.videoId);
        String strPresence2 = ExtractionModelsKt.presence(this.audioUrl);
        int size = this.headers.size();
        Long l = this.contentLengthBytes;
        int i = this.itag;
        String str = this.mimeType;
        String str2 = this.clientName;
        String str3 = this.profileId;
        boolean z = this.mediaMetadata != null;
        String strPresence3 = ExtractionModelsKt.presence(this.videoUrl);
        Integer num = this.videoItag;
        boolean z2 = this.sabrBootstrap != null;
        boolean z3 = this.sabrVideoBootstrap != null;
        StringBuilder sbU = g21.u("ExtractedStream(videoId=", strPresence, ", audioUrl=", strPresence2, ", headerCount=");
        sbU.append(size);
        sbU.append(", contentLengthBytes=");
        sbU.append(l);
        sbU.append(", itag=");
        sbU.append(i);
        sbU.append(", mimeType=");
        sbU.append(str);
        sbU.append(", clientName=");
        g21.x(sbU, str2, ", profileId=", str3, ", mediaMetadata=");
        sbU.append(z);
        sbU.append(", videoUrl=");
        sbU.append(strPresence3);
        sbU.append(", videoItag=");
        sbU.append(num);
        sbU.append(", sabr=");
        sbU.append(z2);
        sbU.append(", sabrVideo=");
        return oj5.m(")", z3, sbU);
    }

    public ExtractedStream(String str, String str2, Map<String, String> map, Double d, Instant instant, Long l, int i, String str3, String str4, Integer num, Integer num2, String str5, String str6, boolean z, long j, boolean z2, PlaybackTrackingData playbackTrackingData, StreamDiagnostics streamDiagnostics, String str7, Integer num3, Integer num4, String str8, String str9, Integer num5, Integer num6, Long l2, SabrBootstrap sabrBootstrap, SabrBootstrap sabrBootstrap2, List<Integer> list) {
        str.getClass();
        str2.getClass();
        map.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        this.videoId = str;
        this.audioUrl = str2;
        this.headers = map;
        this.loudnessDb = d;
        this.expiresAt = instant;
        this.contentLengthBytes = l;
        this.itag = i;
        this.mimeType = str3;
        this.codecs = str4;
        this.bitrate = num;
        this.sampleRate = num2;
        this.clientName = str5;
        this.profileId = str6;
        this.requireBoundedRange = z;
        this.rangeChunkSizeBytes = j;
        this.useRangeChunks = z2;
        this.playbackTracking = playbackTrackingData;
        this.streamDiagnostics = streamDiagnostics;
        this.videoUrl = str7;
        this.videoWidth = num3;
        this.videoHeight = num4;
        this.videoMimeType = str8;
        this.videoCodecs = str9;
        this.videoBitrate = num5;
        this.videoItag = num6;
        this.videoContentLengthBytes = l2;
        this.sabrBootstrap = sabrBootstrap;
        this.sabrVideoBootstrap = sabrBootstrap2;
        this.availableVideoHeights = list;
    }
}
