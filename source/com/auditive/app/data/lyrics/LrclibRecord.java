package com.auditive.app.data.lyrics;

import defpackage.g21;
import defpackage.oj5;
import defpackage.ta6;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public final class LrclibRecord {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion();
    private final String albumName;
    private final String artistName;
    private final Double duration;
    private final Long id;
    private final Boolean instrumental;
    private final String name;
    private final String plainLyrics;
    private final String syncedLyrics;
    private final String trackName;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return LrclibRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LrclibRecord(int i, Long l, String str, String str2, String str3, String str4, Double d, Boolean bool, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = l;
        }
        if ((i & 2) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i & 4) == 0) {
            this.trackName = null;
        } else {
            this.trackName = str2;
        }
        if ((i & 8) == 0) {
            this.artistName = null;
        } else {
            this.artistName = str3;
        }
        if ((i & 16) == 0) {
            this.albumName = null;
        } else {
            this.albumName = str4;
        }
        if ((i & 32) == 0) {
            this.duration = null;
        } else {
            this.duration = d;
        }
        if ((i & 64) == 0) {
            this.instrumental = Boolean.FALSE;
        } else {
            this.instrumental = bool;
        }
        if ((i & Token.CASE) == 0) {
            this.plainLyrics = null;
        } else {
            this.plainLyrics = str5;
        }
        if ((i & 256) == 0) {
            this.syncedLyrics = null;
        } else {
            this.syncedLyrics = str6;
        }
    }

    public static /* synthetic */ LrclibRecord copy$default(LrclibRecord lrclibRecord, Long l, String str, String str2, String str3, String str4, Double d, Boolean bool, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            l = lrclibRecord.id;
        }
        if ((i & 2) != 0) {
            str = lrclibRecord.name;
        }
        if ((i & 4) != 0) {
            str2 = lrclibRecord.trackName;
        }
        if ((i & 8) != 0) {
            str3 = lrclibRecord.artistName;
        }
        if ((i & 16) != 0) {
            str4 = lrclibRecord.albumName;
        }
        if ((i & 32) != 0) {
            d = lrclibRecord.duration;
        }
        if ((i & 64) != 0) {
            bool = lrclibRecord.instrumental;
        }
        if ((i & Token.CASE) != 0) {
            str5 = lrclibRecord.plainLyrics;
        }
        if ((i & 256) != 0) {
            str6 = lrclibRecord.syncedLyrics;
        }
        String str7 = str5;
        String str8 = str6;
        Double d2 = d;
        Boolean bool2 = bool;
        String str9 = str4;
        String str10 = str2;
        return lrclibRecord.copy(l, str, str10, str3, str9, d2, bool2, str7, str8);
    }

    public static /* synthetic */ void getAlbumName$annotations() {
    }

    public static /* synthetic */ void getArtistName$annotations() {
    }

    public static /* synthetic */ void getTrackName$annotations() {
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(LrclibRecord lrclibRecord, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.id != null) {
            compositeEncoder.m(serialDescriptor, 0, LongSerializer.INSTANCE, lrclibRecord.id);
        }
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.name != null) {
            compositeEncoder.m(serialDescriptor, 1, StringSerializer.INSTANCE, lrclibRecord.name);
        }
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.trackName != null) {
            compositeEncoder.m(serialDescriptor, 2, StringSerializer.INSTANCE, lrclibRecord.trackName);
        }
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.artistName != null) {
            compositeEncoder.m(serialDescriptor, 3, StringSerializer.INSTANCE, lrclibRecord.artistName);
        }
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.albumName != null) {
            compositeEncoder.m(serialDescriptor, 4, StringSerializer.INSTANCE, lrclibRecord.albumName);
        }
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.duration != null) {
            compositeEncoder.m(serialDescriptor, 5, DoubleSerializer.INSTANCE, lrclibRecord.duration);
        }
        if (compositeEncoder.D(serialDescriptor) || !ua3.m(lrclibRecord.instrumental, Boolean.FALSE)) {
            compositeEncoder.m(serialDescriptor, 6, BooleanSerializer.INSTANCE, lrclibRecord.instrumental);
        }
        if (compositeEncoder.D(serialDescriptor) || lrclibRecord.plainLyrics != null) {
            compositeEncoder.m(serialDescriptor, 7, StringSerializer.INSTANCE, lrclibRecord.plainLyrics);
        }
        if (!compositeEncoder.D(serialDescriptor) && lrclibRecord.syncedLyrics == null) {
            return;
        }
        compositeEncoder.m(serialDescriptor, 8, StringSerializer.INSTANCE, lrclibRecord.syncedLyrics);
    }

    public final Long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.trackName;
    }

    public final String component4() {
        return this.artistName;
    }

    public final String component5() {
        return this.albumName;
    }

    public final Double component6() {
        return this.duration;
    }

    public final Boolean component7() {
        return this.instrumental;
    }

    public final String component8() {
        return this.plainLyrics;
    }

    public final String component9() {
        return this.syncedLyrics;
    }

    public final LrclibRecord copy(Long l, String str, String str2, String str3, String str4, Double d, Boolean bool, String str5, String str6) {
        return new LrclibRecord(l, str, str2, str3, str4, d, bool, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LrclibRecord)) {
            return false;
        }
        LrclibRecord lrclibRecord = (LrclibRecord) obj;
        return ua3.m(this.id, lrclibRecord.id) && ua3.m(this.name, lrclibRecord.name) && ua3.m(this.trackName, lrclibRecord.trackName) && ua3.m(this.artistName, lrclibRecord.artistName) && ua3.m(this.albumName, lrclibRecord.albumName) && ua3.m(this.duration, lrclibRecord.duration) && ua3.m(this.instrumental, lrclibRecord.instrumental) && ua3.m(this.plainLyrics, lrclibRecord.plainLyrics) && ua3.m(this.syncedLyrics, lrclibRecord.syncedLyrics);
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final Double getDuration() {
        return this.duration;
    }

    public final Long getId() {
        return this.id;
    }

    public final Boolean getInstrumental() {
        return this.instrumental;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlainLyrics() {
        return this.plainLyrics;
    }

    public final String getSyncedLyrics() {
        return this.syncedLyrics;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.trackName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.artistName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.albumName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.duration;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool = this.instrumental;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.plainLyrics;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.syncedLyrics;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        Long l = this.id;
        String str = this.name;
        String str2 = this.trackName;
        String str3 = this.artistName;
        String str4 = this.albumName;
        Double d = this.duration;
        Boolean bool = this.instrumental;
        String str5 = this.plainLyrics;
        String str6 = this.syncedLyrics;
        StringBuilder sb = new StringBuilder("LrclibRecord(id=");
        sb.append(l);
        sb.append(", name=");
        sb.append(str);
        sb.append(", trackName=");
        g21.x(sb, str2, ", artistName=", str3, ", albumName=");
        sb.append(str4);
        sb.append(", duration=");
        sb.append(d);
        sb.append(", instrumental=");
        sb.append(bool);
        sb.append(", plainLyrics=");
        sb.append(str5);
        sb.append(", syncedLyrics=");
        return oj5.o(sb, str6, ")");
    }

    public LrclibRecord() {
        this((Long) null, (String) null, (String) null, (String) null, (String) null, (Double) null, (Boolean) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public LrclibRecord(Long l, String str, String str2, String str3, String str4, Double d, Boolean bool, String str5, String str6) {
        this.id = l;
        this.name = str;
        this.trackName = str2;
        this.artistName = str3;
        this.albumName = str4;
        this.duration = d;
        this.instrumental = bool;
        this.plainLyrics = str5;
        this.syncedLyrics = str6;
    }

    public /* synthetic */ LrclibRecord(Long l, String str, String str2, String str3, String str4, Double d, Boolean bool, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : d, (i & 64) != 0 ? Boolean.FALSE : bool, (i & Token.CASE) != 0 ? null : str5, (i & 256) != 0 ? null : str6);
    }
}
