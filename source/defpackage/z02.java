package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z02 extends r2 {
    public static final Parcelable.Creator<z02> CREATOR = new ev6(25);
    public final String i;
    public final int m;
    public final long n;
    public final boolean o;

    public z02(String str, int i, long j, boolean z) {
        this.i = str;
        this.m = i;
        this.n = j;
        this.o = z;
    }

    public final long b() {
        long j = this.n;
        return j == -1 ? this.m : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z02) {
            z02 z02Var = (z02) obj;
            if (vf1.s(this.i, z02Var.i) && b() == z02Var.b() && this.o == z02Var.o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.i, Long.valueOf(b()), Boolean.valueOf(this.o)});
    }

    public final String toString() {
        pb4 pb4Var = new pb4(this);
        pb4Var.s(this.i, "name");
        pb4Var.s(Long.valueOf(b()), "version");
        pb4Var.s(Boolean.valueOf(this.o), "is_fully_rolled_out");
        return pb4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.B0(parcel, 1, this.i);
        be1.H0(parcel, 2, 4);
        parcel.writeInt(this.m);
        long jB = b();
        be1.H0(parcel, 3, 8);
        parcel.writeLong(jB);
        be1.H0(parcel, 4, 4);
        parcel.writeInt(this.o ? 1 : 0);
        be1.J0(parcel, iI0);
    }
}
