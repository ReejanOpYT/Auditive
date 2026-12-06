package com.auditive.app.data.lyrics;

import defpackage.g21;
import defpackage.gn4;
import defpackage.jb1;
import defpackage.ta6;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
final class KugouCandidate {
    public static final Companion Companion = new Companion();
    private final String accesskey;
    private final long duration;
    private final String id;
    private final int score;
    private final String singer;
    private final String song;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return KugouCandidate$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ KugouCandidate(int i, String str, String str2, String str3, String str4, long j, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            jb1.O(i, 3, KugouCandidate$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.accesskey = str2;
        if ((i & 4) == 0) {
            this.song = VideoStream.RESOLUTION_UNKNOWN;
        } else {
            this.song = str3;
        }
        if ((i & 8) == 0) {
            this.singer = VideoStream.RESOLUTION_UNKNOWN;
        } else {
            this.singer = str4;
        }
        if ((i & 16) == 0) {
            this.duration = 0L;
        } else {
            this.duration = j;
        }
        if ((i & 32) == 0) {
            this.score = 0;
        } else {
            this.score = i2;
        }
    }

    public static /* synthetic */ KugouCandidate copy$default(KugouCandidate kugouCandidate, String str, String str2, String str3, String str4, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = kugouCandidate.id;
        }
        if ((i2 & 2) != 0) {
            str2 = kugouCandidate.accesskey;
        }
        if ((i2 & 4) != 0) {
            str3 = kugouCandidate.song;
        }
        if ((i2 & 8) != 0) {
            str4 = kugouCandidate.singer;
        }
        if ((i2 & 16) != 0) {
            j = kugouCandidate.duration;
        }
        if ((i2 & 32) != 0) {
            i = kugouCandidate.score;
        }
        int i3 = i;
        long j2 = j;
        return kugouCandidate.copy(str, str2, str3, str4, j2, i3);
    }

    public static /* synthetic */ void getScore$annotations() {
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(KugouCandidate kugouCandidate, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.s(serialDescriptor, 0, kugouCandidate.id);
        compositeEncoder.s(serialDescriptor, 1, kugouCandidate.accesskey);
        if (compositeEncoder.D(serialDescriptor) || !ua3.m(kugouCandidate.song, VideoStream.RESOLUTION_UNKNOWN)) {
            compositeEncoder.s(serialDescriptor, 2, kugouCandidate.song);
        }
        if (compositeEncoder.D(serialDescriptor) || !ua3.m(kugouCandidate.singer, VideoStream.RESOLUTION_UNKNOWN)) {
            compositeEncoder.s(serialDescriptor, 3, kugouCandidate.singer);
        }
        if (compositeEncoder.D(serialDescriptor) || kugouCandidate.duration != 0) {
            compositeEncoder.C(serialDescriptor, 4, kugouCandidate.duration);
        }
        if (!compositeEncoder.D(serialDescriptor) && kugouCandidate.score == 0) {
            return;
        }
        compositeEncoder.o(5, kugouCandidate.score, serialDescriptor);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.accesskey;
    }

    public final String component3() {
        return this.song;
    }

    public final String component4() {
        return this.singer;
    }

    public final long component5() {
        return this.duration;
    }

    public final int component6() {
        return this.score;
    }

    public final KugouCandidate copy(String str, String str2, String str3, String str4, long j, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new KugouCandidate(str, str2, str3, str4, j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KugouCandidate)) {
            return false;
        }
        KugouCandidate kugouCandidate = (KugouCandidate) obj;
        return ua3.m(this.id, kugouCandidate.id) && ua3.m(this.accesskey, kugouCandidate.accesskey) && ua3.m(this.song, kugouCandidate.song) && ua3.m(this.singer, kugouCandidate.singer) && this.duration == kugouCandidate.duration && this.score == kugouCandidate.score;
    }

    public final String getAccesskey() {
        return this.accesskey;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getId() {
        return this.id;
    }

    public final int getScore() {
        return this.score;
    }

    public final String getSinger() {
        return this.singer;
    }

    public final String getSong() {
        return this.song;
    }

    public int hashCode() {
        return Integer.hashCode(this.score) + gn4.c(gn4.d(gn4.d(gn4.d(this.id.hashCode() * 31, 31, this.accesskey), 31, this.song), 31, this.singer), 31, this.duration);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.accesskey;
        String str3 = this.song;
        String str4 = this.singer;
        long j = this.duration;
        int i = this.score;
        StringBuilder sbU = g21.u("KugouCandidate(id=", str, ", accesskey=", str2, ", song=");
        g21.x(sbU, str3, ", singer=", str4, ", duration=");
        sbU.append(j);
        sbU.append(", score=");
        sbU.append(i);
        sbU.append(")");
        return sbU.toString();
    }

    public KugouCandidate(String str, String str2, String str3, String str4, long j, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.id = str;
        this.accesskey = str2;
        this.song = str3;
        this.singer = str4;
        this.duration = j;
        this.score = i;
    }

    public /* synthetic */ KugouCandidate(String str, String str2, String str3, String str4, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str3, (i2 & 8) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str4, (i2 & 16) != 0 ? 0L : j, (i2 & 32) != 0 ? 0 : i);
    }
}
