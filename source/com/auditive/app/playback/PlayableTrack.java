package com.auditive.app.playback;

import defpackage.g21;
import defpackage.gn4;
import defpackage.jb1;
import defpackage.ta6;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public final class PlayableTrack {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion();
    private final String album;
    private final String artist;
    private final String artworkUrl;
    private final Long durationMs;
    private final String internalTrackId;
    private final String playbackMimeType;
    private final String playbackUrl;
    private final String title;
    private final String videoId;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return PlayableTrack$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PlayableTrack(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            jb1.O(i, 3, PlayableTrack$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.title = str;
        this.artist = str2;
        if ((i & 4) == 0) {
            this.album = null;
        } else {
            this.album = str3;
        }
        if ((i & 8) == 0) {
            this.artworkUrl = null;
        } else {
            this.artworkUrl = str4;
        }
        if ((i & 16) == 0) {
            this.videoId = null;
        } else {
            this.videoId = str5;
        }
        if ((i & 32) == 0) {
            this.internalTrackId = null;
        } else {
            this.internalTrackId = str6;
        }
        if ((i & 64) == 0) {
            this.playbackUrl = null;
        } else {
            this.playbackUrl = str7;
        }
        if ((i & Token.CASE) == 0) {
            this.playbackMimeType = null;
        } else {
            this.playbackMimeType = str8;
        }
        if ((i & 256) == 0) {
            this.durationMs = null;
        } else {
            this.durationMs = l;
        }
    }

    public static /* synthetic */ PlayableTrack copy$default(PlayableTrack playableTrack, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playableTrack.title;
        }
        if ((i & 2) != 0) {
            str2 = playableTrack.artist;
        }
        if ((i & 4) != 0) {
            str3 = playableTrack.album;
        }
        if ((i & 8) != 0) {
            str4 = playableTrack.artworkUrl;
        }
        if ((i & 16) != 0) {
            str5 = playableTrack.videoId;
        }
        if ((i & 32) != 0) {
            str6 = playableTrack.internalTrackId;
        }
        if ((i & 64) != 0) {
            str7 = playableTrack.playbackUrl;
        }
        if ((i & Token.CASE) != 0) {
            str8 = playableTrack.playbackMimeType;
        }
        if ((i & 256) != 0) {
            l = playableTrack.durationMs;
        }
        String str9 = str8;
        Long l2 = l;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return playableTrack.copy(str, str2, str13, str4, str12, str10, str11, str9, l2);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(PlayableTrack playableTrack, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.s(serialDescriptor, 0, playableTrack.title);
        compositeEncoder.s(serialDescriptor, 1, playableTrack.artist);
        if (compositeEncoder.D(serialDescriptor) || playableTrack.album != null) {
            compositeEncoder.m(serialDescriptor, 2, StringSerializer.INSTANCE, playableTrack.album);
        }
        if (compositeEncoder.D(serialDescriptor) || playableTrack.artworkUrl != null) {
            compositeEncoder.m(serialDescriptor, 3, StringSerializer.INSTANCE, playableTrack.artworkUrl);
        }
        if (compositeEncoder.D(serialDescriptor) || playableTrack.videoId != null) {
            compositeEncoder.m(serialDescriptor, 4, StringSerializer.INSTANCE, playableTrack.videoId);
        }
        if (compositeEncoder.D(serialDescriptor) || playableTrack.internalTrackId != null) {
            compositeEncoder.m(serialDescriptor, 5, StringSerializer.INSTANCE, playableTrack.internalTrackId);
        }
        if (compositeEncoder.D(serialDescriptor) || playableTrack.playbackUrl != null) {
            compositeEncoder.m(serialDescriptor, 6, StringSerializer.INSTANCE, playableTrack.playbackUrl);
        }
        if (compositeEncoder.D(serialDescriptor) || playableTrack.playbackMimeType != null) {
            compositeEncoder.m(serialDescriptor, 7, StringSerializer.INSTANCE, playableTrack.playbackMimeType);
        }
        if (!compositeEncoder.D(serialDescriptor) && playableTrack.durationMs == null) {
            return;
        }
        compositeEncoder.m(serialDescriptor, 8, LongSerializer.INSTANCE, playableTrack.durationMs);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.artist;
    }

    public final String component3() {
        return this.album;
    }

    public final String component4() {
        return this.artworkUrl;
    }

    public final String component5() {
        return this.videoId;
    }

    public final String component6() {
        return this.internalTrackId;
    }

    public final String component7() {
        return this.playbackUrl;
    }

    public final String component8() {
        return this.playbackMimeType;
    }

    public final Long component9() {
        return this.durationMs;
    }

    public final PlayableTrack copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l) {
        str.getClass();
        str2.getClass();
        return new PlayableTrack(str, str2, str3, str4, str5, str6, str7, str8, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayableTrack)) {
            return false;
        }
        PlayableTrack playableTrack = (PlayableTrack) obj;
        return ua3.m(this.title, playableTrack.title) && ua3.m(this.artist, playableTrack.artist) && ua3.m(this.album, playableTrack.album) && ua3.m(this.artworkUrl, playableTrack.artworkUrl) && ua3.m(this.videoId, playableTrack.videoId) && ua3.m(this.internalTrackId, playableTrack.internalTrackId) && ua3.m(this.playbackUrl, playableTrack.playbackUrl) && ua3.m(this.playbackMimeType, playableTrack.playbackMimeType) && ua3.m(this.durationMs, playableTrack.durationMs);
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

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final String getInternalTrackId() {
        return this.internalTrackId;
    }

    public final String getPlaybackMimeType() {
        return this.playbackMimeType;
    }

    public final String getPlaybackUrl() {
        return this.playbackUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int iD = gn4.d(this.title.hashCode() * 31, 31, this.artist);
        String str = this.album;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.artworkUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.internalTrackId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.playbackUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.playbackMimeType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.durationMs;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.artist;
        String str3 = this.album;
        String str4 = this.artworkUrl;
        String str5 = this.videoId;
        String str6 = this.internalTrackId;
        String str7 = this.playbackUrl;
        String str8 = this.playbackMimeType;
        Long l = this.durationMs;
        StringBuilder sbU = g21.u("PlayableTrack(title=", str, ", artist=", str2, ", album=");
        g21.x(sbU, str3, ", artworkUrl=", str4, ", videoId=");
        g21.x(sbU, str5, ", internalTrackId=", str6, ", playbackUrl=");
        g21.x(sbU, str7, ", playbackMimeType=", str8, ", durationMs=");
        sbU.append(l);
        sbU.append(")");
        return sbU.toString();
    }

    public PlayableTrack(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l) {
        str.getClass();
        str2.getClass();
        this.title = str;
        this.artist = str2;
        this.album = str3;
        this.artworkUrl = str4;
        this.videoId = str5;
        this.internalTrackId = str6;
        this.playbackUrl = str7;
        this.playbackMimeType = str8;
        this.durationMs = l;
    }

    public /* synthetic */ PlayableTrack(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & Token.CASE) != 0 ? null : str8, (i & 256) != 0 ? null : l);
    }
}
