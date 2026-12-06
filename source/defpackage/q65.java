package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q65 implements nb4 {
    public static final Parcelable.Creator<q65> CREATOR = new m54((byte) 16);
    public final int i;
    public final String m;
    public final String n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final byte[] s;

    public q65(Parcel parcel) {
        this.i = parcel.readInt();
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.readString();
        this.o = parcel.readInt();
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.r = parcel.readInt();
        this.s = parcel.createByteArray();
    }

    public static q65 a(y35 y35Var) {
        int iG = y35Var.g();
        String strS = y35Var.s(y35Var.g(), dj0.a);
        String strS2 = y35Var.s(y35Var.g(), dj0.c);
        int iG2 = y35Var.g();
        int iG3 = y35Var.g();
        int iG4 = y35Var.g();
        int iG5 = y35Var.g();
        int iG6 = y35Var.g();
        byte[] bArr = new byte[iG6];
        y35Var.e(0, bArr, iG6);
        return new q65(iG, strS, strS2, iG2, iG3, iG4, iG5, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q65.class == obj.getClass()) {
            q65 q65Var = (q65) obj;
            if (this.i == q65Var.i && this.m.equals(q65Var.m) && this.n.equals(q65Var.n) && this.o == q65Var.o && this.p == q65Var.p && this.q == q65Var.q && this.r == q65Var.r && Arrays.equals(this.s, q65Var.s)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nb4
    public final void g(j54 j54Var) {
        j54Var.a(this.i, this.s);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.s) + ((((((((gn4.d(gn4.d((527 + this.i) * 31, 31, this.m), 31, this.n) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.i);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        parcel.writeByteArray(this.s);
    }

    public q65(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.i = i;
        this.m = str;
        this.n = str2;
        this.o = i2;
        this.p = i3;
        this.q = i4;
        this.r = i5;
        this.s = bArr;
    }
}
