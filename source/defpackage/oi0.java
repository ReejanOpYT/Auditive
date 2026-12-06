package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oi0 extends j13 {
    public static final Parcelable.Creator<oi0> CREATOR = new q28((byte) 9);
    public final String m;
    public final boolean n;
    public final boolean o;
    public final String[] p;
    public final j13[] q;

    public oi0(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.readByte() != 0;
        this.o = parcel.readByte() != 0;
        this.p = parcel.createStringArray();
        int i2 = parcel.readInt();
        this.q = new j13[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.q[i3] = (j13) parcel.readParcelable(j13.class.getClassLoader());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oi0.class == obj.getClass()) {
            oi0 oi0Var = (oi0) obj;
            if (this.n == oi0Var.n && this.o == oi0Var.o && nl7.a(this.m, oi0Var.m) && Arrays.equals(this.p, oi0Var.p) && Arrays.equals(this.q, oi0Var.q)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((527 + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31;
        String str = this.m;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.p);
        j13[] j13VarArr = this.q;
        parcel.writeInt(j13VarArr.length);
        for (j13 j13Var : j13VarArr) {
            parcel.writeParcelable(j13Var, 0);
        }
    }

    public oi0(String str, boolean z, boolean z2, String[] strArr, j13[] j13VarArr) {
        super("CTOC");
        this.m = str;
        this.n = z;
        this.o = z2;
        this.p = strArr;
        this.q = j13VarArr;
    }
}
