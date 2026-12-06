package com.auditive.app.data.ytmusic;

import com.auditive.app.data.generate.StoredTrack;
import com.auditive.app.data.generate.StoredTrack$$serializer;
import defpackage.ec1;
import defpackage.g21;
import defpackage.gn4;
import defpackage.jb1;
import defpackage.pt1;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
final class YtCachedDetail {
    private final long cachedAtMillis;
    private final long id;
    private final int playlistContentVersion;
    private final String remoteArtworkUrl;
    private final String remotePlaylistId;
    private final Integer remoteTrackCount;
    private final String subtitle;
    private final String title;
    private final List<StoredTrack> tracks;
    public static final Companion Companion = new Companion();
    private static final Lazy[] $childSerializers = {null, null, null, null, null, null, ec1.g0(xl3.m, new a()), null, null};

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return YtCachedDetail$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ YtCachedDetail(int i, long j, String str, String str2, String str3, String str4, Integer num, List list, long j2, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            jb1.O(i, 15, YtCachedDetail$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = j;
        this.title = str;
        this.subtitle = str2;
        this.remotePlaylistId = str3;
        if ((i & 16) == 0) {
            this.remoteArtworkUrl = null;
        } else {
            this.remoteArtworkUrl = str4;
        }
        if ((i & 32) == 0) {
            this.remoteTrackCount = null;
        } else {
            this.remoteTrackCount = num;
        }
        if ((i & 64) == 0) {
            this.tracks = pt1.i;
        } else {
            this.tracks = list;
        }
        if ((i & Token.CASE) == 0) {
            this.cachedAtMillis = 0L;
        } else {
            this.cachedAtMillis = j2;
        }
        if ((i & 256) == 0) {
            this.playlistContentVersion = 0;
        } else {
            this.playlistContentVersion = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StoredTrack$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YtCachedDetail copy$default(YtCachedDetail ytCachedDetail, long j, String str, String str2, String str3, String str4, Integer num, List list, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = ytCachedDetail.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            str = ytCachedDetail.title;
        }
        return ytCachedDetail.copy(j3, str, (i2 & 4) != 0 ? ytCachedDetail.subtitle : str2, (i2 & 8) != 0 ? ytCachedDetail.remotePlaylistId : str3, (i2 & 16) != 0 ? ytCachedDetail.remoteArtworkUrl : str4, (i2 & 32) != 0 ? ytCachedDetail.remoteTrackCount : num, (i2 & 64) != 0 ? ytCachedDetail.tracks : list, (i2 & Token.CASE) != 0 ? ytCachedDetail.cachedAtMillis : j2, (i2 & 256) != 0 ? ytCachedDetail.playlistContentVersion : i);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(YtCachedDetail ytCachedDetail, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy[] lazyArr = $childSerializers;
        compositeEncoder.C(serialDescriptor, 0, ytCachedDetail.id);
        compositeEncoder.s(serialDescriptor, 1, ytCachedDetail.title);
        compositeEncoder.s(serialDescriptor, 2, ytCachedDetail.subtitle);
        compositeEncoder.s(serialDescriptor, 3, ytCachedDetail.remotePlaylistId);
        if (compositeEncoder.D(serialDescriptor) || ytCachedDetail.remoteArtworkUrl != null) {
            compositeEncoder.m(serialDescriptor, 4, StringSerializer.INSTANCE, ytCachedDetail.remoteArtworkUrl);
        }
        if (compositeEncoder.D(serialDescriptor) || ytCachedDetail.remoteTrackCount != null) {
            compositeEncoder.m(serialDescriptor, 5, IntSerializer.INSTANCE, ytCachedDetail.remoteTrackCount);
        }
        if (compositeEncoder.D(serialDescriptor) || !ua3.m(ytCachedDetail.tracks, pt1.i)) {
            compositeEncoder.x(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), ytCachedDetail.tracks);
        }
        if (compositeEncoder.D(serialDescriptor) || ytCachedDetail.cachedAtMillis != 0) {
            compositeEncoder.C(serialDescriptor, 7, ytCachedDetail.cachedAtMillis);
        }
        if (!compositeEncoder.D(serialDescriptor) && ytCachedDetail.playlistContentVersion == 0) {
            return;
        }
        compositeEncoder.o(8, ytCachedDetail.playlistContentVersion, serialDescriptor);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.subtitle;
    }

    public final String component4() {
        return this.remotePlaylistId;
    }

    public final String component5() {
        return this.remoteArtworkUrl;
    }

    public final Integer component6() {
        return this.remoteTrackCount;
    }

    public final List<StoredTrack> component7() {
        return this.tracks;
    }

    public final long component8() {
        return this.cachedAtMillis;
    }

    public final int component9() {
        return this.playlistContentVersion;
    }

    public final YtCachedDetail copy(long j, String str, String str2, String str3, String str4, Integer num, List<StoredTrack> list, long j2, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new YtCachedDetail(j, str, str2, str3, str4, num, list, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YtCachedDetail)) {
            return false;
        }
        YtCachedDetail ytCachedDetail = (YtCachedDetail) obj;
        return this.id == ytCachedDetail.id && ua3.m(this.title, ytCachedDetail.title) && ua3.m(this.subtitle, ytCachedDetail.subtitle) && ua3.m(this.remotePlaylistId, ytCachedDetail.remotePlaylistId) && ua3.m(this.remoteArtworkUrl, ytCachedDetail.remoteArtworkUrl) && ua3.m(this.remoteTrackCount, ytCachedDetail.remoteTrackCount) && ua3.m(this.tracks, ytCachedDetail.tracks) && this.cachedAtMillis == ytCachedDetail.cachedAtMillis && this.playlistContentVersion == ytCachedDetail.playlistContentVersion;
    }

    public final long getCachedAtMillis() {
        return this.cachedAtMillis;
    }

    public final long getId() {
        return this.id;
    }

    public final int getPlaylistContentVersion() {
        return this.playlistContentVersion;
    }

    public final String getRemoteArtworkUrl() {
        return this.remoteArtworkUrl;
    }

    public final String getRemotePlaylistId() {
        return this.remotePlaylistId;
    }

    public final Integer getRemoteTrackCount() {
        return this.remoteTrackCount;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<StoredTrack> getTracks() {
        return this.tracks;
    }

    public int hashCode() {
        int iD = gn4.d(gn4.d(gn4.d(Long.hashCode(this.id) * 31, 31, this.title), 31, this.subtitle), 31, this.remotePlaylistId);
        String str = this.remoteArtworkUrl;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.remoteTrackCount;
        return Integer.hashCode(this.playlistContentVersion) + gn4.c(gn4.f((iHashCode + (num != null ? num.hashCode() : 0)) * 31, this.tracks, 31), 31, this.cachedAtMillis);
    }

    public String toString() {
        long j = this.id;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.remotePlaylistId;
        String str4 = this.remoteArtworkUrl;
        Integer num = this.remoteTrackCount;
        List<StoredTrack> list = this.tracks;
        long j2 = this.cachedAtMillis;
        int i = this.playlistContentVersion;
        StringBuilder sb = new StringBuilder("YtCachedDetail(id=");
        sb.append(j);
        sb.append(", title=");
        sb.append(str);
        g21.x(sb, ", subtitle=", str2, ", remotePlaylistId=", str3);
        sb.append(", remoteArtworkUrl=");
        sb.append(str4);
        sb.append(", remoteTrackCount=");
        sb.append(num);
        sb.append(", tracks=");
        sb.append(list);
        sb.append(", cachedAtMillis=");
        sb.append(j2);
        sb.append(", playlistContentVersion=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public YtCachedDetail(long j, String str, String str2, String str3, String str4, Integer num, List<StoredTrack> list, long j2, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.id = j;
        this.title = str;
        this.subtitle = str2;
        this.remotePlaylistId = str3;
        this.remoteArtworkUrl = str4;
        this.remoteTrackCount = num;
        this.tracks = list;
        this.cachedAtMillis = j2;
        this.playlistContentVersion = i;
    }

    public /* synthetic */ YtCachedDetail(long j, String str, String str2, String str3, String str4, Integer num, List list, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? pt1.i : list, (i2 & Token.CASE) != 0 ? 0L : j2, (i2 & 256) != 0 ? 0 : i);
    }
}
