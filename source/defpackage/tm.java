package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tm extends j13 {
    public static final Parcelable.Creator<tm> CREATOR = new q28((byte) 2);
    public final String m;
    public final String n;
    public final int o;
    public final byte[] p;

    public tm(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.readString();
        this.o = parcel.readInt();
        this.p = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tm.class == obj.getClass()) {
            tm tmVar = (tm) obj;
            if (this.o == tmVar.o && nl7.a(this.m, tmVar.m) && nl7.a(this.n, tmVar.n) && Arrays.equals(this.p, tmVar.p)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nb4
    public final void g(j54 j54Var) {
        j54Var.a(this.o, this.p);
    }

    public final int hashCode() {
        int i = (527 + this.o) * 31;
        String str = this.m;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.n;
        return Arrays.hashCode(this.p) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // defpackage.j13
    public final String toString() {
        return this.i + ": mimeType=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeInt(this.o);
        parcel.writeByteArray(this.p);
    }

    public tm(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.m = str;
        this.n = str2;
        this.o = i;
        this.p = bArr;
    }
}
