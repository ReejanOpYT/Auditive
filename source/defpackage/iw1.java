package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iw1 implements nb4 {
    public static final Parcelable.Creator<iw1> CREATOR;
    public static final pc2 r;
    public static final pc2 s;
    public final String i;
    public final String m;
    public final long n;
    public final long o;
    public final byte[] p;
    public int q;

    static {
        oc2 oc2Var = new oc2();
        oc2Var.k = "application/id3";
        r = new pc2(oc2Var);
        oc2 oc2Var2 = new oc2();
        oc2Var2.k = "application/x-scte35";
        s = new pc2(oc2Var2);
        CREATOR = new q28((byte) 14);
    }

    public iw1(Parcel parcel) {
        String string = parcel.readString();
        int i = nl7.a;
        this.i = string;
        this.m = parcel.readString();
        this.n = parcel.readLong();
        this.o = parcel.readLong();
        this.p = parcel.createByteArray();
    }

    @Override // defpackage.nb4
    public final pc2 d() {
        String str = this.i;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return s;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return r;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iw1.class == obj.getClass()) {
            iw1 iw1Var = (iw1) obj;
            if (this.n == iw1Var.n && this.o == iw1Var.o && nl7.a(this.i, iw1Var.i) && nl7.a(this.m, iw1Var.m) && Arrays.equals(this.p, iw1Var.p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.q;
        if (i != 0) {
            return i;
        }
        String str = this.i;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.m;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.n;
        int i2 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.o;
        int iHashCode3 = Arrays.hashCode(this.p) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.q = iHashCode3;
        return iHashCode3;
    }

    @Override // defpackage.nb4
    public final byte[] i() {
        if (d() != null) {
            return this.p;
        }
        return null;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.i + ", id=" + this.o + ", durationMs=" + this.n + ", value=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.m);
        parcel.writeLong(this.n);
        parcel.writeLong(this.o);
        parcel.writeByteArray(this.p);
    }

    public iw1(String str, String str2, long j, long j2, byte[] bArr) {
        this.i = str;
        this.m = str2;
        this.n = j;
        this.o = j2;
        this.p = bArr;
    }
}
