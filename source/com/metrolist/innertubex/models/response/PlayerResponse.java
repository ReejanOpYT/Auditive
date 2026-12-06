package com.metrolist.innertubex.models.response;

import com.metrolist.innertubex.models.Thumbnails;
import com.metrolist.innertubex.models.Thumbnails$$serializer;
import defpackage.ec1;
import defpackage.g21;
import defpackage.gn4;
import defpackage.h95;
import defpackage.jb1;
import defpackage.oj5;
import defpackage.pt1;
import defpackage.sd3;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.xl3;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public final class PlayerResponse {
    public static final Companion Companion = new Companion(null);
    private final PlayabilityStatus playabilityStatus;
    private final PlaybackTracking playbackTracking;
    private final PlayerConfig playerConfig;
    private final StreamingData streamingData;
    private final VideoDetails videoDetails;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @ta6
    public static final class PlayerConfig {
        public static final Companion Companion = new Companion(null);
        private AudioConfig audioConfig;
        private final MediaCommonConfig mediaCommonConfig;

        public /* synthetic */ PlayerConfig(int i, MediaCommonConfig mediaCommonConfig, AudioConfig audioConfig, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.mediaCommonConfig = null;
            } else {
                this.mediaCommonConfig = mediaCommonConfig;
            }
            if ((i & 2) == 0) {
                this.audioConfig = null;
            } else {
                this.audioConfig = audioConfig;
            }
        }

        public static /* synthetic */ PlayerConfig copy$default(PlayerConfig playerConfig, MediaCommonConfig mediaCommonConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaCommonConfig = playerConfig.mediaCommonConfig;
            }
            return playerConfig.copy(mediaCommonConfig);
        }

        public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(PlayerConfig playerConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            if (compositeEncoder.D(serialDescriptor) || playerConfig.mediaCommonConfig != null) {
                compositeEncoder.m(serialDescriptor, 0, PlayerResponse$PlayerConfig$MediaCommonConfig$$serializer.INSTANCE, playerConfig.mediaCommonConfig);
            }
            if (!compositeEncoder.D(serialDescriptor) && playerConfig.audioConfig == null) {
                return;
            }
            compositeEncoder.m(serialDescriptor, 1, PlayerResponse$PlayerConfig$AudioConfig$$serializer.INSTANCE, playerConfig.audioConfig);
        }

        public final MediaCommonConfig component1() {
            return this.mediaCommonConfig;
        }

        public final PlayerConfig copy(MediaCommonConfig mediaCommonConfig) {
            return new PlayerConfig(mediaCommonConfig);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlayerConfig) && ua3.m(this.mediaCommonConfig, ((PlayerConfig) obj).mediaCommonConfig);
        }

        public final AudioConfig getAudioConfig() {
            return this.audioConfig;
        }

        public final MediaCommonConfig getMediaCommonConfig() {
            return this.mediaCommonConfig;
        }

        public int hashCode() {
            MediaCommonConfig mediaCommonConfig = this.mediaCommonConfig;
            if (mediaCommonConfig == null) {
                return 0;
            }
            return mediaCommonConfig.hashCode();
        }

        public String toString() {
            return "PlayerConfig(mediaCommonConfig=" + this.mediaCommonConfig + ")";
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        @ta6
        public static final class MediaCommonConfig {
            public static final Companion Companion = new Companion(null);
            private final MediaUstreamerRequestConfig mediaUstreamerRequestConfig;

            public /* synthetic */ MediaCommonConfig(int i, MediaUstreamerRequestConfig mediaUstreamerRequestConfig, SerializationConstructorMarker serializationConstructorMarker) {
                if ((i & 1) == 0) {
                    this.mediaUstreamerRequestConfig = null;
                } else {
                    this.mediaUstreamerRequestConfig = mediaUstreamerRequestConfig;
                }
            }

            public static /* synthetic */ MediaCommonConfig copy$default(MediaCommonConfig mediaCommonConfig, MediaUstreamerRequestConfig mediaUstreamerRequestConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    mediaUstreamerRequestConfig = mediaCommonConfig.mediaUstreamerRequestConfig;
                }
                return mediaCommonConfig.copy(mediaUstreamerRequestConfig);
            }

            public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(MediaCommonConfig mediaCommonConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
                if (!compositeEncoder.D(serialDescriptor) && mediaCommonConfig.mediaUstreamerRequestConfig == null) {
                    return;
                }
                compositeEncoder.m(serialDescriptor, 0, PlayerResponse$PlayerConfig$MediaCommonConfig$MediaUstreamerRequestConfig$$serializer.INSTANCE, mediaCommonConfig.mediaUstreamerRequestConfig);
            }

            public final MediaUstreamerRequestConfig component1() {
                return this.mediaUstreamerRequestConfig;
            }

            public final MediaCommonConfig copy(MediaUstreamerRequestConfig mediaUstreamerRequestConfig) {
                return new MediaCommonConfig(mediaUstreamerRequestConfig);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MediaCommonConfig) && ua3.m(this.mediaUstreamerRequestConfig, ((MediaCommonConfig) obj).mediaUstreamerRequestConfig);
            }

            public final MediaUstreamerRequestConfig getMediaUstreamerRequestConfig() {
                return this.mediaUstreamerRequestConfig;
            }

            public int hashCode() {
                MediaUstreamerRequestConfig mediaUstreamerRequestConfig = this.mediaUstreamerRequestConfig;
                if (mediaUstreamerRequestConfig == null) {
                    return 0;
                }
                return mediaUstreamerRequestConfig.hashCode();
            }

            public String toString() {
                return "MediaCommonConfig(mediaUstreamerRequestConfig=" + this.mediaUstreamerRequestConfig + ")";
            }

            /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
            @ta6
            public static final class MediaUstreamerRequestConfig {
                public static final Companion Companion = new Companion(null);
                private final String videoPlaybackUstreamerConfig;

                public /* synthetic */ MediaUstreamerRequestConfig(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
                    if ((i & 1) == 0) {
                        this.videoPlaybackUstreamerConfig = null;
                    } else {
                        this.videoPlaybackUstreamerConfig = str;
                    }
                }

                public static /* synthetic */ MediaUstreamerRequestConfig copy$default(MediaUstreamerRequestConfig mediaUstreamerRequestConfig, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = mediaUstreamerRequestConfig.videoPlaybackUstreamerConfig;
                    }
                    return mediaUstreamerRequestConfig.copy(str);
                }

                public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(MediaUstreamerRequestConfig mediaUstreamerRequestConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
                    if (!compositeEncoder.D(serialDescriptor) && mediaUstreamerRequestConfig.videoPlaybackUstreamerConfig == null) {
                        return;
                    }
                    compositeEncoder.m(serialDescriptor, 0, StringSerializer.INSTANCE, mediaUstreamerRequestConfig.videoPlaybackUstreamerConfig);
                }

                public final String component1() {
                    return this.videoPlaybackUstreamerConfig;
                }

                public final MediaUstreamerRequestConfig copy(String str) {
                    return new MediaUstreamerRequestConfig(str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MediaUstreamerRequestConfig) && ua3.m(this.videoPlaybackUstreamerConfig, ((MediaUstreamerRequestConfig) obj).videoPlaybackUstreamerConfig);
                }

                public final String getVideoPlaybackUstreamerConfig() {
                    return this.videoPlaybackUstreamerConfig;
                }

                public int hashCode() {
                    String str = this.videoPlaybackUstreamerConfig;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return g21.o("MediaUstreamerRequestConfig(videoPlaybackUstreamerConfig=", this.videoPlaybackUstreamerConfig, ")");
                }

                /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer serializer() {
                        return PlayerResponse$PlayerConfig$MediaCommonConfig$MediaUstreamerRequestConfig$$serializer.INSTANCE;
                    }

                    private Companion() {
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public MediaUstreamerRequestConfig() {
                    this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
                }

                public MediaUstreamerRequestConfig(String str) {
                    this.videoPlaybackUstreamerConfig = str;
                }

                public /* synthetic */ MediaUstreamerRequestConfig(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return PlayerResponse$PlayerConfig$MediaCommonConfig$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public MediaCommonConfig() {
                this((MediaUstreamerRequestConfig) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
            }

            public MediaCommonConfig(MediaUstreamerRequestConfig mediaUstreamerRequestConfig) {
                this.mediaUstreamerRequestConfig = mediaUstreamerRequestConfig;
            }

            public /* synthetic */ MediaCommonConfig(MediaUstreamerRequestConfig mediaUstreamerRequestConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : mediaUstreamerRequestConfig);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        @ta6
        public static final class AudioConfig {
            public static final Companion Companion = new Companion(null);
            private final Double loudnessDb;
            private final Double perceptualLoudnessDb;

            public /* synthetic */ AudioConfig(int i, Double d, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
                if ((i & 1) == 0) {
                    this.loudnessDb = null;
                } else {
                    this.loudnessDb = d;
                }
                if ((i & 2) == 0) {
                    this.perceptualLoudnessDb = null;
                } else {
                    this.perceptualLoudnessDb = d2;
                }
            }

            public static /* synthetic */ AudioConfig copy$default(AudioConfig audioConfig, Double d, Double d2, int i, Object obj) {
                if ((i & 1) != 0) {
                    d = audioConfig.loudnessDb;
                }
                if ((i & 2) != 0) {
                    d2 = audioConfig.perceptualLoudnessDb;
                }
                return audioConfig.copy(d, d2);
            }

            public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(AudioConfig audioConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
                if (compositeEncoder.D(serialDescriptor) || audioConfig.loudnessDb != null) {
                    compositeEncoder.m(serialDescriptor, 0, DoubleSerializer.INSTANCE, audioConfig.loudnessDb);
                }
                if (!compositeEncoder.D(serialDescriptor) && audioConfig.perceptualLoudnessDb == null) {
                    return;
                }
                compositeEncoder.m(serialDescriptor, 1, DoubleSerializer.INSTANCE, audioConfig.perceptualLoudnessDb);
            }

            public final Double component1() {
                return this.loudnessDb;
            }

            public final Double component2() {
                return this.perceptualLoudnessDb;
            }

            public final AudioConfig copy(Double d, Double d2) {
                return new AudioConfig(d, d2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AudioConfig)) {
                    return false;
                }
                AudioConfig audioConfig = (AudioConfig) obj;
                return ua3.m(this.loudnessDb, audioConfig.loudnessDb) && ua3.m(this.perceptualLoudnessDb, audioConfig.perceptualLoudnessDb);
            }

            public final Double getLoudnessDb() {
                return this.loudnessDb;
            }

            public final Double getPerceptualLoudnessDb() {
                return this.perceptualLoudnessDb;
            }

            public int hashCode() {
                Double d = this.loudnessDb;
                int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
                Double d2 = this.perceptualLoudnessDb;
                return iHashCode + (d2 != null ? d2.hashCode() : 0);
            }

            public String toString() {
                return "AudioConfig(loudnessDb=" + this.loudnessDb + ", perceptualLoudnessDb=" + this.perceptualLoudnessDb + ")";
            }

            /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return PlayerResponse$PlayerConfig$AudioConfig$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public AudioConfig() {
                this((Double) null, (Double) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
            }

            public AudioConfig(Double d, Double d2) {
                this.loudnessDb = d;
                this.perceptualLoudnessDb = d2;
            }

            public /* synthetic */ AudioConfig(Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : d2);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer serializer() {
                return PlayerResponse$PlayerConfig$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PlayerConfig() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public PlayerConfig(MediaCommonConfig mediaCommonConfig) {
            this.mediaCommonConfig = mediaCommonConfig;
        }

        public /* synthetic */ PlayerConfig(MediaCommonConfig mediaCommonConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : mediaCommonConfig);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @ta6
    public static final class StreamingData {
        private static final Lazy[] $childSerializers;
        public static final Companion Companion = new Companion(null);
        private final List<Format> adaptiveFormats;
        private final String dashManifestUrl;
        private final Integer expiresInSeconds;
        private final List<Format> formats;
        private final String hlsManifestUrl;
        private final String serverAbrStreamingUrl;

        static {
            h95 h95Var = new h95((byte) 5);
            xl3 xl3Var = xl3.m;
            $childSerializers = new Lazy[]{ec1.g0(xl3Var, h95Var), ec1.g0(xl3Var, new h95((byte) 6)), null, null, null, null};
        }

        public /* synthetic */ StreamingData(int i, List list, List list2, Integer num, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.formats = null;
            } else {
                this.formats = list;
            }
            if ((i & 2) == 0) {
                this.adaptiveFormats = pt1.i;
            } else {
                this.adaptiveFormats = list2;
            }
            if ((i & 4) == 0) {
                this.expiresInSeconds = null;
            } else {
                this.expiresInSeconds = num;
            }
            if ((i & 8) == 0) {
                this.hlsManifestUrl = null;
            } else {
                this.hlsManifestUrl = str;
            }
            if ((i & 16) == 0) {
                this.dashManifestUrl = null;
            } else {
                this.dashManifestUrl = str2;
            }
            if ((i & 32) == 0) {
                this.serverAbrStreamingUrl = null;
            } else {
                this.serverAbrStreamingUrl = str3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(PlayerResponse$StreamingData$Format$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(PlayerResponse$StreamingData$Format$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StreamingData copy$default(StreamingData streamingData, List list, List list2, Integer num, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = streamingData.formats;
            }
            if ((i & 2) != 0) {
                list2 = streamingData.adaptiveFormats;
            }
            if ((i & 4) != 0) {
                num = streamingData.expiresInSeconds;
            }
            if ((i & 8) != 0) {
                str = streamingData.hlsManifestUrl;
            }
            if ((i & 16) != 0) {
                str2 = streamingData.dashManifestUrl;
            }
            if ((i & 32) != 0) {
                str3 = streamingData.serverAbrStreamingUrl;
            }
            String str4 = str2;
            String str5 = str3;
            return streamingData.copy(list, list2, num, str, str4, str5);
        }

        public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(StreamingData streamingData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            Lazy[] lazyArr = $childSerializers;
            if (compositeEncoder.D(serialDescriptor) || streamingData.formats != null) {
                compositeEncoder.m(serialDescriptor, 0, (SerializationStrategy) lazyArr[0].getValue(), streamingData.formats);
            }
            if (compositeEncoder.D(serialDescriptor) || !ua3.m(streamingData.adaptiveFormats, pt1.i)) {
                compositeEncoder.x(serialDescriptor, 1, (SerializationStrategy) lazyArr[1].getValue(), streamingData.adaptiveFormats);
            }
            if (compositeEncoder.D(serialDescriptor) || streamingData.expiresInSeconds != null) {
                compositeEncoder.m(serialDescriptor, 2, IntSerializer.INSTANCE, streamingData.expiresInSeconds);
            }
            if (compositeEncoder.D(serialDescriptor) || streamingData.hlsManifestUrl != null) {
                compositeEncoder.m(serialDescriptor, 3, StringSerializer.INSTANCE, streamingData.hlsManifestUrl);
            }
            if (compositeEncoder.D(serialDescriptor) || streamingData.dashManifestUrl != null) {
                compositeEncoder.m(serialDescriptor, 4, StringSerializer.INSTANCE, streamingData.dashManifestUrl);
            }
            if (!compositeEncoder.D(serialDescriptor) && streamingData.serverAbrStreamingUrl == null) {
                return;
            }
            compositeEncoder.m(serialDescriptor, 5, StringSerializer.INSTANCE, streamingData.serverAbrStreamingUrl);
        }

        public final List<Format> component1() {
            return this.formats;
        }

        public final List<Format> component2() {
            return this.adaptiveFormats;
        }

        public final Integer component3() {
            return this.expiresInSeconds;
        }

        public final String component4() {
            return this.hlsManifestUrl;
        }

        public final String component5() {
            return this.dashManifestUrl;
        }

        public final String component6() {
            return this.serverAbrStreamingUrl;
        }

        public final StreamingData copy(List<Format> list, List<Format> list2, Integer num, String str, String str2, String str3) {
            list2.getClass();
            return new StreamingData(list, list2, num, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamingData)) {
                return false;
            }
            StreamingData streamingData = (StreamingData) obj;
            return ua3.m(this.formats, streamingData.formats) && ua3.m(this.adaptiveFormats, streamingData.adaptiveFormats) && ua3.m(this.expiresInSeconds, streamingData.expiresInSeconds) && ua3.m(this.hlsManifestUrl, streamingData.hlsManifestUrl) && ua3.m(this.dashManifestUrl, streamingData.dashManifestUrl) && ua3.m(this.serverAbrStreamingUrl, streamingData.serverAbrStreamingUrl);
        }

        public final List<Format> getAdaptiveFormats() {
            return this.adaptiveFormats;
        }

        public final String getDashManifestUrl() {
            return this.dashManifestUrl;
        }

        public final Integer getExpiresInSeconds() {
            return this.expiresInSeconds;
        }

        public final List<Format> getFormats() {
            return this.formats;
        }

        public final String getHlsManifestUrl() {
            return this.hlsManifestUrl;
        }

        public final String getServerAbrStreamingUrl() {
            return this.serverAbrStreamingUrl;
        }

        public int hashCode() {
            List<Format> list = this.formats;
            int iF = gn4.f((list == null ? 0 : list.hashCode()) * 31, this.adaptiveFormats, 31);
            Integer num = this.expiresInSeconds;
            int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.hlsManifestUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dashManifestUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.serverAbrStreamingUrl;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            List<Format> list = this.formats;
            List<Format> list2 = this.adaptiveFormats;
            Integer num = this.expiresInSeconds;
            String str = this.hlsManifestUrl;
            String str2 = this.dashManifestUrl;
            String str3 = this.serverAbrStreamingUrl;
            StringBuilder sb = new StringBuilder("StreamingData(formats=");
            sb.append(list);
            sb.append(", adaptiveFormats=");
            sb.append(list2);
            sb.append(", expiresInSeconds=");
            sb.append(num);
            sb.append(", hlsManifestUrl=");
            sb.append(str);
            sb.append(", dashManifestUrl=");
            return g21.q(sb, str2, ", serverAbrStreamingUrl=", str3, ")");
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        @ta6
        public static final class Format {
            public static final Companion Companion = new Companion(null);
            private final String approxDurationMs;
            private final Integer audioChannels;
            private final String audioQuality;
            private final Integer audioSampleRate;
            private final AudioTrack audioTrack;
            private final int bitrate;
            private final String cipher;
            private final Long contentLength;
            private final Integer height;
            private final boolean isDrc;
            private final int itag;
            private final String lastModified;
            private final Double loudnessDb;
            private final String mimeType;
            private final String quality;
            private final String signatureCipher;
            private final String url;
            private final Integer width;
            private final String xtags;

            public /* synthetic */ Format(int i, String str, String str2, int i2, Integer num, Integer num2, Long l, String str3, String str4, String str5, Integer num3, Integer num4, Double d, String str6, String str7, AudioTrack audioTrack, boolean z, String str8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : num2, (i3 & 64) != 0 ? null : l, (i3 & Token.CASE) != 0 ? null : str3, (i3 & 256) != 0 ? null : str4, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? null : num3, (i3 & 2048) != 0 ? null : num4, (i3 & 4096) != 0 ? null : d, (i3 & SharedConstants.DefaultBufferSize) != 0 ? null : str6, (i3 & 16384) != 0 ? null : str7, (i3 & 32768) != 0 ? null : audioTrack, (i3 & 65536) != 0 ? false : z, (i3 & 131072) != 0 ? null : str8, (i3 & 262144) != 0 ? null : str9);
            }

            public static /* synthetic */ Format copy$default(Format format, int i, String str, String str2, int i2, Integer num, Integer num2, Long l, String str3, String str4, String str5, Integer num3, Integer num4, Double d, String str6, String str7, AudioTrack audioTrack, boolean z, String str8, String str9, int i3, Object obj) {
                String str10;
                String str11;
                int i4 = (i3 & 1) != 0 ? format.itag : i;
                String str12 = (i3 & 2) != 0 ? format.url : str;
                String str13 = (i3 & 4) != 0 ? format.mimeType : str2;
                int i5 = (i3 & 8) != 0 ? format.bitrate : i2;
                Integer num5 = (i3 & 16) != 0 ? format.width : num;
                Integer num6 = (i3 & 32) != 0 ? format.height : num2;
                Long l2 = (i3 & 64) != 0 ? format.contentLength : l;
                String str14 = (i3 & Token.CASE) != 0 ? format.quality : str3;
                String str15 = (i3 & 256) != 0 ? format.audioQuality : str4;
                String str16 = (i3 & 512) != 0 ? format.approxDurationMs : str5;
                Integer num7 = (i3 & 1024) != 0 ? format.audioSampleRate : num3;
                Integer num8 = (i3 & 2048) != 0 ? format.audioChannels : num4;
                Double d2 = (i3 & 4096) != 0 ? format.loudnessDb : d;
                String str17 = (i3 & SharedConstants.DefaultBufferSize) != 0 ? format.lastModified : str6;
                int i6 = i4;
                String str18 = (i3 & 16384) != 0 ? format.xtags : str7;
                AudioTrack audioTrack2 = (i3 & 32768) != 0 ? format.audioTrack : audioTrack;
                boolean z2 = (i3 & 65536) != 0 ? format.isDrc : z;
                String str19 = (i3 & 131072) != 0 ? format.signatureCipher : str8;
                if ((i3 & 262144) != 0) {
                    str11 = str19;
                    str10 = format.cipher;
                } else {
                    str10 = str9;
                    str11 = str19;
                }
                return format.copy(i6, str12, str13, i5, num5, num6, l2, str14, str15, str16, num7, num8, d2, str17, str18, audioTrack2, z2, str11, str10);
            }

            @sd3(names = {"signature_cipher"})
            public static /* synthetic */ void getSignatureCipher$annotations() {
            }

            public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(Format format, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
                if (compositeEncoder.D(serialDescriptor) || format.itag != -1) {
                    compositeEncoder.o(0, format.itag, serialDescriptor);
                }
                if (compositeEncoder.D(serialDescriptor) || format.url != null) {
                    compositeEncoder.m(serialDescriptor, 1, StringSerializer.INSTANCE, format.url);
                }
                if (compositeEncoder.D(serialDescriptor) || !ua3.m(format.mimeType, VideoStream.RESOLUTION_UNKNOWN)) {
                    compositeEncoder.s(serialDescriptor, 2, format.mimeType);
                }
                if (compositeEncoder.D(serialDescriptor) || format.bitrate != 0) {
                    compositeEncoder.o(3, format.bitrate, serialDescriptor);
                }
                if (compositeEncoder.D(serialDescriptor) || format.width != null) {
                    compositeEncoder.m(serialDescriptor, 4, IntSerializer.INSTANCE, format.width);
                }
                if (compositeEncoder.D(serialDescriptor) || format.height != null) {
                    compositeEncoder.m(serialDescriptor, 5, IntSerializer.INSTANCE, format.height);
                }
                if (compositeEncoder.D(serialDescriptor) || format.contentLength != null) {
                    compositeEncoder.m(serialDescriptor, 6, LongSerializer.INSTANCE, format.contentLength);
                }
                if (compositeEncoder.D(serialDescriptor) || format.quality != null) {
                    compositeEncoder.m(serialDescriptor, 7, StringSerializer.INSTANCE, format.quality);
                }
                if (compositeEncoder.D(serialDescriptor) || format.audioQuality != null) {
                    compositeEncoder.m(serialDescriptor, 8, StringSerializer.INSTANCE, format.audioQuality);
                }
                if (compositeEncoder.D(serialDescriptor) || format.approxDurationMs != null) {
                    compositeEncoder.m(serialDescriptor, 9, StringSerializer.INSTANCE, format.approxDurationMs);
                }
                if (compositeEncoder.D(serialDescriptor) || format.audioSampleRate != null) {
                    compositeEncoder.m(serialDescriptor, 10, IntSerializer.INSTANCE, format.audioSampleRate);
                }
                if (compositeEncoder.D(serialDescriptor) || format.audioChannels != null) {
                    compositeEncoder.m(serialDescriptor, 11, IntSerializer.INSTANCE, format.audioChannels);
                }
                if (compositeEncoder.D(serialDescriptor) || format.loudnessDb != null) {
                    compositeEncoder.m(serialDescriptor, 12, DoubleSerializer.INSTANCE, format.loudnessDb);
                }
                if (compositeEncoder.D(serialDescriptor) || format.lastModified != null) {
                    compositeEncoder.m(serialDescriptor, 13, StringSerializer.INSTANCE, format.lastModified);
                }
                if (compositeEncoder.D(serialDescriptor) || format.xtags != null) {
                    compositeEncoder.m(serialDescriptor, 14, StringSerializer.INSTANCE, format.xtags);
                }
                if (compositeEncoder.D(serialDescriptor) || format.audioTrack != null) {
                    compositeEncoder.m(serialDescriptor, 15, PlayerResponse$StreamingData$Format$AudioTrack$$serializer.INSTANCE, format.audioTrack);
                }
                if (compositeEncoder.D(serialDescriptor) || format.isDrc) {
                    compositeEncoder.r(serialDescriptor, 16, format.isDrc);
                }
                if (compositeEncoder.D(serialDescriptor) || format.signatureCipher != null) {
                    compositeEncoder.m(serialDescriptor, 17, StringSerializer.INSTANCE, format.signatureCipher);
                }
                if (!compositeEncoder.D(serialDescriptor) && format.cipher == null) {
                    return;
                }
                compositeEncoder.m(serialDescriptor, 18, StringSerializer.INSTANCE, format.cipher);
            }

            public final int component1() {
                return this.itag;
            }

            public final String component10() {
                return this.approxDurationMs;
            }

            public final Integer component11() {
                return this.audioSampleRate;
            }

            public final Integer component12() {
                return this.audioChannels;
            }

            public final Double component13() {
                return this.loudnessDb;
            }

            public final String component14() {
                return this.lastModified;
            }

            public final String component15() {
                return this.xtags;
            }

            public final AudioTrack component16() {
                return this.audioTrack;
            }

            public final boolean component17() {
                return this.isDrc;
            }

            public final String component18() {
                return this.signatureCipher;
            }

            public final String component19() {
                return this.cipher;
            }

            public final String component2() {
                return this.url;
            }

            public final String component3() {
                return this.mimeType;
            }

            public final int component4() {
                return this.bitrate;
            }

            public final Integer component5() {
                return this.width;
            }

            public final Integer component6() {
                return this.height;
            }

            public final Long component7() {
                return this.contentLength;
            }

            public final String component8() {
                return this.quality;
            }

            public final String component9() {
                return this.audioQuality;
            }

            public final Format copy(int i, String str, String str2, int i2, Integer num, Integer num2, Long l, String str3, String str4, String str5, Integer num3, Integer num4, Double d, String str6, String str7, AudioTrack audioTrack, boolean z, String str8, String str9) {
                str2.getClass();
                return new Format(i, str, str2, i2, num, num2, l, str3, str4, str5, num3, num4, d, str6, str7, audioTrack, z, str8, str9);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Format)) {
                    return false;
                }
                Format format = (Format) obj;
                return this.itag == format.itag && ua3.m(this.url, format.url) && ua3.m(this.mimeType, format.mimeType) && this.bitrate == format.bitrate && ua3.m(this.width, format.width) && ua3.m(this.height, format.height) && ua3.m(this.contentLength, format.contentLength) && ua3.m(this.quality, format.quality) && ua3.m(this.audioQuality, format.audioQuality) && ua3.m(this.approxDurationMs, format.approxDurationMs) && ua3.m(this.audioSampleRate, format.audioSampleRate) && ua3.m(this.audioChannels, format.audioChannels) && ua3.m(this.loudnessDb, format.loudnessDb) && ua3.m(this.lastModified, format.lastModified) && ua3.m(this.xtags, format.xtags) && ua3.m(this.audioTrack, format.audioTrack) && this.isDrc == format.isDrc && ua3.m(this.signatureCipher, format.signatureCipher) && ua3.m(this.cipher, format.cipher);
            }

            public final String getApproxDurationMs() {
                return this.approxDurationMs;
            }

            public final Integer getAudioChannels() {
                return this.audioChannels;
            }

            public final String getAudioQuality() {
                return this.audioQuality;
            }

            public final Integer getAudioSampleRate() {
                return this.audioSampleRate;
            }

            public final AudioTrack getAudioTrack() {
                return this.audioTrack;
            }

            public final int getBitrate() {
                return this.bitrate;
            }

            public final String getCipher() {
                return this.cipher;
            }

            public final Long getContentLength() {
                return this.contentLength;
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final int getItag() {
                return this.itag;
            }

            public final String getLastModified() {
                return this.lastModified;
            }

            public final Double getLoudnessDb() {
                return this.loudnessDb;
            }

            public final String getMimeType() {
                return this.mimeType;
            }

            public final String getQuality() {
                return this.quality;
            }

            public final String getSignatureCipher() {
                return this.signatureCipher;
            }

            public final String getUrl() {
                return this.url;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public final String getXtags() {
                return this.xtags;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.itag) * 31;
                String str = this.url;
                int iC = g21.c(this.bitrate, gn4.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.mimeType), 31);
                Integer num = this.width;
                int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Long l = this.contentLength;
                int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
                String str2 = this.quality;
                int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.audioQuality;
                int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.approxDurationMs;
                int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Integer num3 = this.audioSampleRate;
                int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
                Integer num4 = this.audioChannels;
                int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
                Double d = this.loudnessDb;
                int iHashCode10 = (iHashCode9 + (d == null ? 0 : d.hashCode())) * 31;
                String str5 = this.lastModified;
                int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.xtags;
                int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
                AudioTrack audioTrack = this.audioTrack;
                int iE = gn4.e((iHashCode12 + (audioTrack == null ? 0 : audioTrack.hashCode())) * 31, 31, this.isDrc);
                String str7 = this.signatureCipher;
                int iHashCode13 = (iE + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.cipher;
                return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
            }

            public final boolean isAudio() {
                return this.width == null;
            }

            public final boolean isDrc() {
                return this.isDrc;
            }

            public String toString() {
                int i = this.itag;
                String str = this.url;
                String str2 = this.mimeType;
                int i2 = this.bitrate;
                Integer num = this.width;
                Integer num2 = this.height;
                Long l = this.contentLength;
                String str3 = this.quality;
                String str4 = this.audioQuality;
                String str5 = this.approxDurationMs;
                Integer num3 = this.audioSampleRate;
                Integer num4 = this.audioChannels;
                Double d = this.loudnessDb;
                String str6 = this.lastModified;
                String str7 = this.xtags;
                AudioTrack audioTrack = this.audioTrack;
                boolean z = this.isDrc;
                String str8 = this.signatureCipher;
                String str9 = this.cipher;
                StringBuilder sb = new StringBuilder("Format(itag=");
                sb.append(i);
                sb.append(", url=");
                sb.append(str);
                sb.append(", mimeType=");
                sb.append(str2);
                sb.append(", bitrate=");
                sb.append(i2);
                sb.append(", width=");
                sb.append(num);
                sb.append(", height=");
                sb.append(num2);
                sb.append(", contentLength=");
                sb.append(l);
                sb.append(", quality=");
                sb.append(str3);
                sb.append(", audioQuality=");
                g21.x(sb, str4, ", approxDurationMs=", str5, ", audioSampleRate=");
                sb.append(num3);
                sb.append(", audioChannels=");
                sb.append(num4);
                sb.append(", loudnessDb=");
                sb.append(d);
                sb.append(", lastModified=");
                sb.append(str6);
                sb.append(", xtags=");
                sb.append(str7);
                sb.append(", audioTrack=");
                sb.append(audioTrack);
                sb.append(", isDrc=");
                sb.append(z);
                sb.append(", signatureCipher=");
                sb.append(str8);
                sb.append(", cipher=");
                return oj5.o(sb, str9, ")");
            }

            /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
            @ta6
            public static final class AudioTrack {
                public static final Companion Companion = new Companion(null);
                private final Boolean audioIsDefault;
                private final String displayName;
                private final String id;

                public /* synthetic */ AudioTrack(int i, String str, String str2, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
                    if ((i & 1) == 0) {
                        this.id = null;
                    } else {
                        this.id = str;
                    }
                    if ((i & 2) == 0) {
                        this.displayName = null;
                    } else {
                        this.displayName = str2;
                    }
                    if ((i & 4) == 0) {
                        this.audioIsDefault = null;
                    } else {
                        this.audioIsDefault = bool;
                    }
                }

                public static /* synthetic */ AudioTrack copy$default(AudioTrack audioTrack, String str, String str2, Boolean bool, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = audioTrack.id;
                    }
                    if ((i & 2) != 0) {
                        str2 = audioTrack.displayName;
                    }
                    if ((i & 4) != 0) {
                        bool = audioTrack.audioIsDefault;
                    }
                    return audioTrack.copy(str, str2, bool);
                }

                public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(AudioTrack audioTrack, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
                    if (compositeEncoder.D(serialDescriptor) || audioTrack.id != null) {
                        compositeEncoder.m(serialDescriptor, 0, StringSerializer.INSTANCE, audioTrack.id);
                    }
                    if (compositeEncoder.D(serialDescriptor) || audioTrack.displayName != null) {
                        compositeEncoder.m(serialDescriptor, 1, StringSerializer.INSTANCE, audioTrack.displayName);
                    }
                    if (!compositeEncoder.D(serialDescriptor) && audioTrack.audioIsDefault == null) {
                        return;
                    }
                    compositeEncoder.m(serialDescriptor, 2, BooleanSerializer.INSTANCE, audioTrack.audioIsDefault);
                }

                public final String component1() {
                    return this.id;
                }

                public final String component2() {
                    return this.displayName;
                }

                public final Boolean component3() {
                    return this.audioIsDefault;
                }

                public final AudioTrack copy(String str, String str2, Boolean bool) {
                    return new AudioTrack(str, str2, bool);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AudioTrack)) {
                        return false;
                    }
                    AudioTrack audioTrack = (AudioTrack) obj;
                    return ua3.m(this.id, audioTrack.id) && ua3.m(this.displayName, audioTrack.displayName) && ua3.m(this.audioIsDefault, audioTrack.audioIsDefault);
                }

                public final Boolean getAudioIsDefault() {
                    return this.audioIsDefault;
                }

                public final String getDisplayName() {
                    return this.displayName;
                }

                public final String getId() {
                    return this.id;
                }

                public int hashCode() {
                    String str = this.id;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.displayName;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    Boolean bool = this.audioIsDefault;
                    return iHashCode2 + (bool != null ? bool.hashCode() : 0);
                }

                public String toString() {
                    String str = this.id;
                    String str2 = this.displayName;
                    Boolean bool = this.audioIsDefault;
                    StringBuilder sbU = g21.u("AudioTrack(id=", str, ", displayName=", str2, ", audioIsDefault=");
                    sbU.append(bool);
                    sbU.append(")");
                    return sbU.toString();
                }

                /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer serializer() {
                        return PlayerResponse$StreamingData$Format$AudioTrack$$serializer.INSTANCE;
                    }

                    private Companion() {
                    }
                }

                public AudioTrack() {
                    this((String) null, (String) null, (Boolean) null, 7, (DefaultConstructorMarker) null);
                }

                public AudioTrack(String str, String str2, Boolean bool) {
                    this.id = str;
                    this.displayName = str2;
                    this.audioIsDefault = bool;
                }

                public /* synthetic */ AudioTrack(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return PlayerResponse$StreamingData$Format$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public /* synthetic */ Format(int i, int i2, String str, String str2, int i3, Integer num, Integer num2, Long l, String str3, String str4, String str5, Integer num3, Integer num4, Double d, String str6, String str7, AudioTrack audioTrack, boolean z, String str8, String str9, SerializationConstructorMarker serializationConstructorMarker) {
                this.itag = (i & 1) == 0 ? -1 : i2;
                if ((i & 2) == 0) {
                    this.url = null;
                } else {
                    this.url = str;
                }
                if ((i & 4) == 0) {
                    this.mimeType = VideoStream.RESOLUTION_UNKNOWN;
                } else {
                    this.mimeType = str2;
                }
                if ((i & 8) == 0) {
                    this.bitrate = 0;
                } else {
                    this.bitrate = i3;
                }
                if ((i & 16) == 0) {
                    this.width = null;
                } else {
                    this.width = num;
                }
                if ((i & 32) == 0) {
                    this.height = null;
                } else {
                    this.height = num2;
                }
                if ((i & 64) == 0) {
                    this.contentLength = null;
                } else {
                    this.contentLength = l;
                }
                if ((i & Token.CASE) == 0) {
                    this.quality = null;
                } else {
                    this.quality = str3;
                }
                if ((i & 256) == 0) {
                    this.audioQuality = null;
                } else {
                    this.audioQuality = str4;
                }
                if ((i & 512) == 0) {
                    this.approxDurationMs = null;
                } else {
                    this.approxDurationMs = str5;
                }
                if ((i & 1024) == 0) {
                    this.audioSampleRate = null;
                } else {
                    this.audioSampleRate = num3;
                }
                if ((i & 2048) == 0) {
                    this.audioChannels = null;
                } else {
                    this.audioChannels = num4;
                }
                if ((i & 4096) == 0) {
                    this.loudnessDb = null;
                } else {
                    this.loudnessDb = d;
                }
                if ((i & SharedConstants.DefaultBufferSize) == 0) {
                    this.lastModified = null;
                } else {
                    this.lastModified = str6;
                }
                if ((i & 16384) == 0) {
                    this.xtags = null;
                } else {
                    this.xtags = str7;
                }
                if ((32768 & i) == 0) {
                    this.audioTrack = null;
                } else {
                    this.audioTrack = audioTrack;
                }
                if ((65536 & i) == 0) {
                    this.isDrc = false;
                } else {
                    this.isDrc = z;
                }
                if ((131072 & i) == 0) {
                    this.signatureCipher = null;
                } else {
                    this.signatureCipher = str8;
                }
                if ((i & 262144) == 0) {
                    this.cipher = null;
                } else {
                    this.cipher = str9;
                }
            }

            public Format(int i, String str, String str2, int i2, Integer num, Integer num2, Long l, String str3, String str4, String str5, Integer num3, Integer num4, Double d, String str6, String str7, AudioTrack audioTrack, boolean z, String str8, String str9) {
                str2.getClass();
                this.itag = i;
                this.url = str;
                this.mimeType = str2;
                this.bitrate = i2;
                this.width = num;
                this.height = num2;
                this.contentLength = l;
                this.quality = str3;
                this.audioQuality = str4;
                this.approxDurationMs = str5;
                this.audioSampleRate = num3;
                this.audioChannels = num4;
                this.loudnessDb = d;
                this.lastModified = str6;
                this.xtags = str7;
                this.audioTrack = audioTrack;
                this.isDrc = z;
                this.signatureCipher = str8;
                this.cipher = str9;
            }

            public Format() {
                this(0, (String) null, (String) null, 0, (Integer) null, (Integer) null, (Long) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Double) null, (String) null, (String) null, (AudioTrack) null, false, (String) null, (String) null, 524287, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer serializer() {
                return PlayerResponse$StreamingData$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public StreamingData() {
            this((List) null, (List) null, (Integer) null, (String) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
        }

        public StreamingData(List<Format> list, List<Format> list2, Integer num, String str, String str2, String str3) {
            list2.getClass();
            this.formats = list;
            this.adaptiveFormats = list2;
            this.expiresInSeconds = num;
            this.hlsManifestUrl = str;
            this.dashManifestUrl = str2;
            this.serverAbrStreamingUrl = str3;
        }

        public /* synthetic */ StreamingData(List list, List list2, Integer num, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? pt1.i : list2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
        }
    }

    public /* synthetic */ PlayerResponse(int i, PlayabilityStatus playabilityStatus, StreamingData streamingData, VideoDetails videoDetails, PlaybackTracking playbackTracking, PlayerConfig playerConfig, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            jb1.O(i, 1, PlayerResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.playabilityStatus = playabilityStatus;
        if ((i & 2) == 0) {
            this.streamingData = null;
        } else {
            this.streamingData = streamingData;
        }
        if ((i & 4) == 0) {
            this.videoDetails = null;
        } else {
            this.videoDetails = videoDetails;
        }
        if ((i & 8) == 0) {
            this.playbackTracking = null;
        } else {
            this.playbackTracking = playbackTracking;
        }
        if ((i & 16) == 0) {
            this.playerConfig = null;
        } else {
            this.playerConfig = playerConfig;
        }
    }

    public static /* synthetic */ PlayerResponse copy$default(PlayerResponse playerResponse, PlayabilityStatus playabilityStatus, StreamingData streamingData, VideoDetails videoDetails, PlaybackTracking playbackTracking, PlayerConfig playerConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            playabilityStatus = playerResponse.playabilityStatus;
        }
        if ((i & 2) != 0) {
            streamingData = playerResponse.streamingData;
        }
        if ((i & 4) != 0) {
            videoDetails = playerResponse.videoDetails;
        }
        if ((i & 8) != 0) {
            playbackTracking = playerResponse.playbackTracking;
        }
        if ((i & 16) != 0) {
            playerConfig = playerResponse.playerConfig;
        }
        PlayerConfig playerConfig2 = playerConfig;
        VideoDetails videoDetails2 = videoDetails;
        return playerResponse.copy(playabilityStatus, streamingData, videoDetails2, playbackTracking, playerConfig2);
    }

    public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(PlayerResponse playerResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.x(serialDescriptor, 0, PlayerResponse$PlayabilityStatus$$serializer.INSTANCE, playerResponse.playabilityStatus);
        if (compositeEncoder.D(serialDescriptor) || playerResponse.streamingData != null) {
            compositeEncoder.m(serialDescriptor, 1, PlayerResponse$StreamingData$$serializer.INSTANCE, playerResponse.streamingData);
        }
        if (compositeEncoder.D(serialDescriptor) || playerResponse.videoDetails != null) {
            compositeEncoder.m(serialDescriptor, 2, PlayerResponse$VideoDetails$$serializer.INSTANCE, playerResponse.videoDetails);
        }
        if (compositeEncoder.D(serialDescriptor) || playerResponse.playbackTracking != null) {
            compositeEncoder.m(serialDescriptor, 3, PlayerResponse$PlaybackTracking$$serializer.INSTANCE, playerResponse.playbackTracking);
        }
        if (!compositeEncoder.D(serialDescriptor) && playerResponse.playerConfig == null) {
            return;
        }
        compositeEncoder.m(serialDescriptor, 4, PlayerResponse$PlayerConfig$$serializer.INSTANCE, playerResponse.playerConfig);
    }

    public final PlayabilityStatus component1() {
        return this.playabilityStatus;
    }

    public final StreamingData component2() {
        return this.streamingData;
    }

    public final VideoDetails component3() {
        return this.videoDetails;
    }

    public final PlaybackTracking component4() {
        return this.playbackTracking;
    }

    public final PlayerConfig component5() {
        return this.playerConfig;
    }

    public final PlayerResponse copy(PlayabilityStatus playabilityStatus, StreamingData streamingData, VideoDetails videoDetails, PlaybackTracking playbackTracking, PlayerConfig playerConfig) {
        playabilityStatus.getClass();
        return new PlayerResponse(playabilityStatus, streamingData, videoDetails, playbackTracking, playerConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerResponse)) {
            return false;
        }
        PlayerResponse playerResponse = (PlayerResponse) obj;
        return ua3.m(this.playabilityStatus, playerResponse.playabilityStatus) && ua3.m(this.streamingData, playerResponse.streamingData) && ua3.m(this.videoDetails, playerResponse.videoDetails) && ua3.m(this.playbackTracking, playerResponse.playbackTracking) && ua3.m(this.playerConfig, playerResponse.playerConfig);
    }

    public final PlayabilityStatus getPlayabilityStatus() {
        return this.playabilityStatus;
    }

    public final PlaybackTracking getPlaybackTracking() {
        return this.playbackTracking;
    }

    public final PlayerConfig getPlayerConfig() {
        return this.playerConfig;
    }

    public final StreamingData getStreamingData() {
        return this.streamingData;
    }

    public final VideoDetails getVideoDetails() {
        return this.videoDetails;
    }

    public int hashCode() {
        int iHashCode = this.playabilityStatus.hashCode() * 31;
        StreamingData streamingData = this.streamingData;
        int iHashCode2 = (iHashCode + (streamingData == null ? 0 : streamingData.hashCode())) * 31;
        VideoDetails videoDetails = this.videoDetails;
        int iHashCode3 = (iHashCode2 + (videoDetails == null ? 0 : videoDetails.hashCode())) * 31;
        PlaybackTracking playbackTracking = this.playbackTracking;
        int iHashCode4 = (iHashCode3 + (playbackTracking == null ? 0 : playbackTracking.hashCode())) * 31;
        PlayerConfig playerConfig = this.playerConfig;
        return iHashCode4 + (playerConfig != null ? playerConfig.hashCode() : 0);
    }

    public String toString() {
        return "PlayerResponse(playabilityStatus=" + this.playabilityStatus + ", streamingData=" + this.streamingData + ", videoDetails=" + this.videoDetails + ", playbackTracking=" + this.playbackTracking + ", playerConfig=" + this.playerConfig + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @ta6
    public static final class PlaybackTracking {
        private final VideostatsUrl atrUrl;
        private final Integer videostatsDefaultFlushIntervalSeconds;
        private final VideostatsUrl videostatsPlaybackUrl;
        private final List<Integer> videostatsScheduledFlushWalltimeSeconds;
        private final VideostatsUrl videostatsWatchtimeUrl;
        public static final Companion Companion = new Companion(null);
        private static final Lazy[] $childSerializers = {null, null, null, ec1.g0(xl3.m, new h95(4)), null};

        public /* synthetic */ PlaybackTracking(int i, VideostatsUrl videostatsUrl, VideostatsUrl videostatsUrl2, VideostatsUrl videostatsUrl3, List list, Integer num, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.videostatsPlaybackUrl = null;
            } else {
                this.videostatsPlaybackUrl = videostatsUrl;
            }
            if ((i & 2) == 0) {
                this.videostatsWatchtimeUrl = null;
            } else {
                this.videostatsWatchtimeUrl = videostatsUrl2;
            }
            if ((i & 4) == 0) {
                this.atrUrl = null;
            } else {
                this.atrUrl = videostatsUrl3;
            }
            if ((i & 8) == 0) {
                this.videostatsScheduledFlushWalltimeSeconds = null;
            } else {
                this.videostatsScheduledFlushWalltimeSeconds = list;
            }
            if ((i & 16) == 0) {
                this.videostatsDefaultFlushIntervalSeconds = null;
            } else {
                this.videostatsDefaultFlushIntervalSeconds = num;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(IntSerializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlaybackTracking copy$default(PlaybackTracking playbackTracking, VideostatsUrl videostatsUrl, VideostatsUrl videostatsUrl2, VideostatsUrl videostatsUrl3, List list, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                videostatsUrl = playbackTracking.videostatsPlaybackUrl;
            }
            if ((i & 2) != 0) {
                videostatsUrl2 = playbackTracking.videostatsWatchtimeUrl;
            }
            if ((i & 4) != 0) {
                videostatsUrl3 = playbackTracking.atrUrl;
            }
            if ((i & 8) != 0) {
                list = playbackTracking.videostatsScheduledFlushWalltimeSeconds;
            }
            if ((i & 16) != 0) {
                num = playbackTracking.videostatsDefaultFlushIntervalSeconds;
            }
            Integer num2 = num;
            VideostatsUrl videostatsUrl4 = videostatsUrl3;
            return playbackTracking.copy(videostatsUrl, videostatsUrl2, videostatsUrl4, list, num2);
        }

        public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(PlaybackTracking playbackTracking, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            Lazy[] lazyArr = $childSerializers;
            if (compositeEncoder.D(serialDescriptor) || playbackTracking.videostatsPlaybackUrl != null) {
                compositeEncoder.m(serialDescriptor, 0, PlayerResponse$PlaybackTracking$VideostatsUrl$$serializer.INSTANCE, playbackTracking.videostatsPlaybackUrl);
            }
            if (compositeEncoder.D(serialDescriptor) || playbackTracking.videostatsWatchtimeUrl != null) {
                compositeEncoder.m(serialDescriptor, 1, PlayerResponse$PlaybackTracking$VideostatsUrl$$serializer.INSTANCE, playbackTracking.videostatsWatchtimeUrl);
            }
            if (compositeEncoder.D(serialDescriptor) || playbackTracking.atrUrl != null) {
                compositeEncoder.m(serialDescriptor, 2, PlayerResponse$PlaybackTracking$VideostatsUrl$$serializer.INSTANCE, playbackTracking.atrUrl);
            }
            if (compositeEncoder.D(serialDescriptor) || playbackTracking.videostatsScheduledFlushWalltimeSeconds != null) {
                compositeEncoder.m(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), playbackTracking.videostatsScheduledFlushWalltimeSeconds);
            }
            if (!compositeEncoder.D(serialDescriptor) && playbackTracking.videostatsDefaultFlushIntervalSeconds == null) {
                return;
            }
            compositeEncoder.m(serialDescriptor, 4, IntSerializer.INSTANCE, playbackTracking.videostatsDefaultFlushIntervalSeconds);
        }

        public final VideostatsUrl component1() {
            return this.videostatsPlaybackUrl;
        }

        public final VideostatsUrl component2() {
            return this.videostatsWatchtimeUrl;
        }

        public final VideostatsUrl component3() {
            return this.atrUrl;
        }

        public final List<Integer> component4() {
            return this.videostatsScheduledFlushWalltimeSeconds;
        }

        public final Integer component5() {
            return this.videostatsDefaultFlushIntervalSeconds;
        }

        public final PlaybackTracking copy(VideostatsUrl videostatsUrl, VideostatsUrl videostatsUrl2, VideostatsUrl videostatsUrl3, List<Integer> list, Integer num) {
            return new PlaybackTracking(videostatsUrl, videostatsUrl2, videostatsUrl3, list, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaybackTracking)) {
                return false;
            }
            PlaybackTracking playbackTracking = (PlaybackTracking) obj;
            return ua3.m(this.videostatsPlaybackUrl, playbackTracking.videostatsPlaybackUrl) && ua3.m(this.videostatsWatchtimeUrl, playbackTracking.videostatsWatchtimeUrl) && ua3.m(this.atrUrl, playbackTracking.atrUrl) && ua3.m(this.videostatsScheduledFlushWalltimeSeconds, playbackTracking.videostatsScheduledFlushWalltimeSeconds) && ua3.m(this.videostatsDefaultFlushIntervalSeconds, playbackTracking.videostatsDefaultFlushIntervalSeconds);
        }

        public final VideostatsUrl getAtrUrl() {
            return this.atrUrl;
        }

        public final Integer getVideostatsDefaultFlushIntervalSeconds() {
            return this.videostatsDefaultFlushIntervalSeconds;
        }

        public final VideostatsUrl getVideostatsPlaybackUrl() {
            return this.videostatsPlaybackUrl;
        }

        public final List<Integer> getVideostatsScheduledFlushWalltimeSeconds() {
            return this.videostatsScheduledFlushWalltimeSeconds;
        }

        public final VideostatsUrl getVideostatsWatchtimeUrl() {
            return this.videostatsWatchtimeUrl;
        }

        public int hashCode() {
            VideostatsUrl videostatsUrl = this.videostatsPlaybackUrl;
            int iHashCode = (videostatsUrl == null ? 0 : videostatsUrl.hashCode()) * 31;
            VideostatsUrl videostatsUrl2 = this.videostatsWatchtimeUrl;
            int iHashCode2 = (iHashCode + (videostatsUrl2 == null ? 0 : videostatsUrl2.hashCode())) * 31;
            VideostatsUrl videostatsUrl3 = this.atrUrl;
            int iHashCode3 = (iHashCode2 + (videostatsUrl3 == null ? 0 : videostatsUrl3.hashCode())) * 31;
            List<Integer> list = this.videostatsScheduledFlushWalltimeSeconds;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            Integer num = this.videostatsDefaultFlushIntervalSeconds;
            return iHashCode4 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "PlaybackTracking(videostatsPlaybackUrl=" + this.videostatsPlaybackUrl + ", videostatsWatchtimeUrl=" + this.videostatsWatchtimeUrl + ", atrUrl=" + this.atrUrl + ", videostatsScheduledFlushWalltimeSeconds=" + this.videostatsScheduledFlushWalltimeSeconds + ", videostatsDefaultFlushIntervalSeconds=" + this.videostatsDefaultFlushIntervalSeconds + ")";
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        @ta6
        public static final class VideostatsUrl {
            public static final Companion Companion = new Companion(null);
            private final String baseUrl;

            public /* synthetic */ VideostatsUrl(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 == (i & 1)) {
                    this.baseUrl = str;
                } else {
                    jb1.O(i, 1, PlayerResponse$PlaybackTracking$VideostatsUrl$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
            }

            public static /* synthetic */ VideostatsUrl copy$default(VideostatsUrl videostatsUrl, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = videostatsUrl.baseUrl;
                }
                return videostatsUrl.copy(str);
            }

            public final String component1() {
                return this.baseUrl;
            }

            public final VideostatsUrl copy(String str) {
                str.getClass();
                return new VideostatsUrl(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof VideostatsUrl) && ua3.m(this.baseUrl, ((VideostatsUrl) obj).baseUrl);
            }

            public final String getBaseUrl() {
                return this.baseUrl;
            }

            public int hashCode() {
                return this.baseUrl.hashCode();
            }

            public String toString() {
                return g21.o("VideostatsUrl(baseUrl=", this.baseUrl, ")");
            }

            /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return PlayerResponse$PlaybackTracking$VideostatsUrl$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public VideostatsUrl(String str) {
                str.getClass();
                this.baseUrl = str;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer serializer() {
                return PlayerResponse$PlaybackTracking$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public PlaybackTracking() {
            this((VideostatsUrl) null, (VideostatsUrl) null, (VideostatsUrl) null, (List) null, (Integer) null, 31, (DefaultConstructorMarker) null);
        }

        public PlaybackTracking(VideostatsUrl videostatsUrl, VideostatsUrl videostatsUrl2, VideostatsUrl videostatsUrl3, List<Integer> list, Integer num) {
            this.videostatsPlaybackUrl = videostatsUrl;
            this.videostatsWatchtimeUrl = videostatsUrl2;
            this.atrUrl = videostatsUrl3;
            this.videostatsScheduledFlushWalltimeSeconds = list;
            this.videostatsDefaultFlushIntervalSeconds = num;
        }

        public /* synthetic */ PlaybackTracking(VideostatsUrl videostatsUrl, VideostatsUrl videostatsUrl2, VideostatsUrl videostatsUrl3, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : videostatsUrl, (i & 2) != 0 ? null : videostatsUrl2, (i & 4) != 0 ? null : videostatsUrl3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @ta6
    public static final class PlayabilityStatus {
        public static final Companion Companion = new Companion(null);
        private final String reason;
        private final String status;

        public /* synthetic */ PlayabilityStatus(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                jb1.O(i, 1, PlayerResponse$PlayabilityStatus$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.status = str;
            if ((i & 2) == 0) {
                this.reason = null;
            } else {
                this.reason = str2;
            }
        }

        public static /* synthetic */ PlayabilityStatus copy$default(PlayabilityStatus playabilityStatus, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = playabilityStatus.status;
            }
            if ((i & 2) != 0) {
                str2 = playabilityStatus.reason;
            }
            return playabilityStatus.copy(str, str2);
        }

        public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(PlayabilityStatus playabilityStatus, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            compositeEncoder.s(serialDescriptor, 0, playabilityStatus.status);
            if (!compositeEncoder.D(serialDescriptor) && playabilityStatus.reason == null) {
                return;
            }
            compositeEncoder.m(serialDescriptor, 1, StringSerializer.INSTANCE, playabilityStatus.reason);
        }

        public final String component1() {
            return this.status;
        }

        public final String component2() {
            return this.reason;
        }

        public final PlayabilityStatus copy(String str, String str2) {
            str.getClass();
            return new PlayabilityStatus(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlayabilityStatus)) {
                return false;
            }
            PlayabilityStatus playabilityStatus = (PlayabilityStatus) obj;
            return ua3.m(this.status, playabilityStatus.status) && ua3.m(this.reason, playabilityStatus.reason);
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.reason;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return gn4.q("PlayabilityStatus(status=", this.status, ", reason=", this.reason, ")");
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer serializer() {
                return PlayerResponse$PlayabilityStatus$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public PlayabilityStatus(String str, String str2) {
            str.getClass();
            this.status = str;
            this.reason = str2;
        }

        public /* synthetic */ PlayabilityStatus(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @ta6
    public static final class VideoDetails {
        public static final Companion Companion = new Companion(null);
        private final String author;
        private final String channelId;
        private final Boolean isLiveContent;
        private final String lengthSeconds;
        private final String musicVideoType;
        private final Thumbnails thumbnail;
        private final String title;
        private final String videoId;
        private final String viewCount;

        public /* synthetic */ VideoDetails(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Thumbnails thumbnails, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                jb1.O(i, 1, PlayerResponse$VideoDetails$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.videoId = str;
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str2;
            }
            if ((i & 4) == 0) {
                this.author = null;
            } else {
                this.author = str3;
            }
            if ((i & 8) == 0) {
                this.channelId = null;
            } else {
                this.channelId = str4;
            }
            if ((i & 16) == 0) {
                this.lengthSeconds = null;
            } else {
                this.lengthSeconds = str5;
            }
            if ((i & 32) == 0) {
                this.musicVideoType = null;
            } else {
                this.musicVideoType = str6;
            }
            if ((i & 64) == 0) {
                this.viewCount = null;
            } else {
                this.viewCount = str7;
            }
            if ((i & Token.CASE) == 0) {
                this.thumbnail = null;
            } else {
                this.thumbnail = thumbnails;
            }
            if ((i & 256) == 0) {
                this.isLiveContent = null;
            } else {
                this.isLiveContent = bool;
            }
        }

        public static /* synthetic */ VideoDetails copy$default(VideoDetails videoDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, Thumbnails thumbnails, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = videoDetails.videoId;
            }
            if ((i & 2) != 0) {
                str2 = videoDetails.title;
            }
            if ((i & 4) != 0) {
                str3 = videoDetails.author;
            }
            if ((i & 8) != 0) {
                str4 = videoDetails.channelId;
            }
            if ((i & 16) != 0) {
                str5 = videoDetails.lengthSeconds;
            }
            if ((i & 32) != 0) {
                str6 = videoDetails.musicVideoType;
            }
            if ((i & 64) != 0) {
                str7 = videoDetails.viewCount;
            }
            if ((i & Token.CASE) != 0) {
                thumbnails = videoDetails.thumbnail;
            }
            if ((i & 256) != 0) {
                bool = videoDetails.isLiveContent;
            }
            Thumbnails thumbnails2 = thumbnails;
            Boolean bool2 = bool;
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return videoDetails.copy(str, str2, str11, str4, str10, str8, str9, thumbnails2, bool2);
        }

        public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(VideoDetails videoDetails, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            compositeEncoder.s(serialDescriptor, 0, videoDetails.videoId);
            if (compositeEncoder.D(serialDescriptor) || videoDetails.title != null) {
                compositeEncoder.m(serialDescriptor, 1, StringSerializer.INSTANCE, videoDetails.title);
            }
            if (compositeEncoder.D(serialDescriptor) || videoDetails.author != null) {
                compositeEncoder.m(serialDescriptor, 2, StringSerializer.INSTANCE, videoDetails.author);
            }
            if (compositeEncoder.D(serialDescriptor) || videoDetails.channelId != null) {
                compositeEncoder.m(serialDescriptor, 3, StringSerializer.INSTANCE, videoDetails.channelId);
            }
            if (compositeEncoder.D(serialDescriptor) || videoDetails.lengthSeconds != null) {
                compositeEncoder.m(serialDescriptor, 4, StringSerializer.INSTANCE, videoDetails.lengthSeconds);
            }
            if (compositeEncoder.D(serialDescriptor) || videoDetails.musicVideoType != null) {
                compositeEncoder.m(serialDescriptor, 5, StringSerializer.INSTANCE, videoDetails.musicVideoType);
            }
            if (compositeEncoder.D(serialDescriptor) || videoDetails.viewCount != null) {
                compositeEncoder.m(serialDescriptor, 6, StringSerializer.INSTANCE, videoDetails.viewCount);
            }
            if (compositeEncoder.D(serialDescriptor) || videoDetails.thumbnail != null) {
                compositeEncoder.m(serialDescriptor, 7, Thumbnails$$serializer.INSTANCE, videoDetails.thumbnail);
            }
            if (!compositeEncoder.D(serialDescriptor) && videoDetails.isLiveContent == null) {
                return;
            }
            compositeEncoder.m(serialDescriptor, 8, BooleanSerializer.INSTANCE, videoDetails.isLiveContent);
        }

        public final String component1() {
            return this.videoId;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.author;
        }

        public final String component4() {
            return this.channelId;
        }

        public final String component5() {
            return this.lengthSeconds;
        }

        public final String component6() {
            return this.musicVideoType;
        }

        public final String component7() {
            return this.viewCount;
        }

        public final Thumbnails component8() {
            return this.thumbnail;
        }

        public final Boolean component9() {
            return this.isLiveContent;
        }

        public final VideoDetails copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Thumbnails thumbnails, Boolean bool) {
            str.getClass();
            return new VideoDetails(str, str2, str3, str4, str5, str6, str7, thumbnails, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoDetails)) {
                return false;
            }
            VideoDetails videoDetails = (VideoDetails) obj;
            return ua3.m(this.videoId, videoDetails.videoId) && ua3.m(this.title, videoDetails.title) && ua3.m(this.author, videoDetails.author) && ua3.m(this.channelId, videoDetails.channelId) && ua3.m(this.lengthSeconds, videoDetails.lengthSeconds) && ua3.m(this.musicVideoType, videoDetails.musicVideoType) && ua3.m(this.viewCount, videoDetails.viewCount) && ua3.m(this.thumbnail, videoDetails.thumbnail) && ua3.m(this.isLiveContent, videoDetails.isLiveContent);
        }

        public final String getAuthor() {
            return this.author;
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final String getLengthSeconds() {
            return this.lengthSeconds;
        }

        public final String getMusicVideoType() {
            return this.musicVideoType;
        }

        public final Thumbnails getThumbnail() {
            return this.thumbnail;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getVideoId() {
            return this.videoId;
        }

        public final String getViewCount() {
            return this.viewCount;
        }

        public int hashCode() {
            int iHashCode = this.videoId.hashCode() * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.author;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.channelId;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.lengthSeconds;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.musicVideoType;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.viewCount;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Thumbnails thumbnails = this.thumbnail;
            int iHashCode8 = (iHashCode7 + (thumbnails == null ? 0 : thumbnails.hashCode())) * 31;
            Boolean bool = this.isLiveContent;
            return iHashCode8 + (bool != null ? bool.hashCode() : 0);
        }

        public final Boolean isLiveContent() {
            return this.isLiveContent;
        }

        public String toString() {
            String str = this.videoId;
            String str2 = this.title;
            String str3 = this.author;
            String str4 = this.channelId;
            String str5 = this.lengthSeconds;
            String str6 = this.musicVideoType;
            String str7 = this.viewCount;
            Thumbnails thumbnails = this.thumbnail;
            Boolean bool = this.isLiveContent;
            StringBuilder sbU = g21.u("VideoDetails(videoId=", str, ", title=", str2, ", author=");
            g21.x(sbU, str3, ", channelId=", str4, ", lengthSeconds=");
            g21.x(sbU, str5, ", musicVideoType=", str6, ", viewCount=");
            sbU.append(str7);
            sbU.append(", thumbnail=");
            sbU.append(thumbnails);
            sbU.append(", isLiveContent=");
            sbU.append(bool);
            sbU.append(")");
            return sbU.toString();
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer serializer() {
                return PlayerResponse$VideoDetails$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public VideoDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, Thumbnails thumbnails, Boolean bool) {
            str.getClass();
            this.videoId = str;
            this.title = str2;
            this.author = str3;
            this.channelId = str4;
            this.lengthSeconds = str5;
            this.musicVideoType = str6;
            this.viewCount = str7;
            this.thumbnail = thumbnails;
            this.isLiveContent = bool;
        }

        public /* synthetic */ VideoDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, Thumbnails thumbnails, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & Token.CASE) != 0 ? null : thumbnails, (i & 256) != 0 ? null : bool);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer serializer() {
            return PlayerResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public PlayerResponse(PlayabilityStatus playabilityStatus, StreamingData streamingData, VideoDetails videoDetails, PlaybackTracking playbackTracking, PlayerConfig playerConfig) {
        playabilityStatus.getClass();
        this.playabilityStatus = playabilityStatus;
        this.streamingData = streamingData;
        this.videoDetails = videoDetails;
        this.playbackTracking = playbackTracking;
        this.playerConfig = playerConfig;
    }

    public /* synthetic */ PlayerResponse(PlayabilityStatus playabilityStatus, StreamingData streamingData, VideoDetails videoDetails, PlaybackTracking playbackTracking, PlayerConfig playerConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(playabilityStatus, (i & 2) != 0 ? null : streamingData, (i & 4) != 0 ? null : videoDetails, (i & 8) != 0 ? null : playbackTracking, (i & 16) != 0 ? null : playerConfig);
    }
}
