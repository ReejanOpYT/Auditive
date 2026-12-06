package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sp1 implements Comparator, Parcelable {
    public static final Parcelable.Creator<sp1> CREATOR = new q28((byte) 12);
    public final rp1[] i;
    public int m;
    public final String n;
    public final int o;

    public sp1(Parcel parcel) {
        this.n = parcel.readString();
        rp1[] rp1VarArr = (rp1[]) parcel.createTypedArray(rp1.CREATOR);
        int i = nl7.a;
        this.i = rp1VarArr;
        this.o = rp1VarArr.length;
    }

    public final sp1 a(String str) {
        return nl7.a(this.n, str) ? this : new sp1(str, false, this.i);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        rp1 rp1Var = (rp1) obj;
        rp1 rp1Var2 = (rp1) obj2;
        UUID uuid = cc0.a;
        if (uuid.equals(rp1Var.m)) {
            return uuid.equals(rp1Var2.m) ? 0 : 1;
        }
        return rp1Var.m.compareTo(rp1Var2.m);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sp1.class == obj.getClass()) {
            sp1 sp1Var = (sp1) obj;
            if (nl7.a(this.n, sp1Var.n) && Arrays.equals(this.i, sp1Var.i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.m;
        if (i != 0) {
            return i;
        }
        String str = this.n;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.i);
        this.m = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.n);
        parcel.writeTypedArray(this.i, 0);
    }

    public sp1(rp1... rp1VarArr) {
        this(null, true, rp1VarArr);
    }

    public sp1(String str, boolean z, rp1... rp1VarArr) {
        this.n = str;
        rp1VarArr = z ? (rp1[]) rp1VarArr.clone() : rp1VarArr;
        this.i = rp1VarArr;
        this.o = rp1VarArr.length;
        Arrays.sort(rp1VarArr, this);
    }

    public sp1(String str, ArrayList arrayList) {
        this(str, false, (rp1[]) arrayList.toArray(new rp1[0]));
    }
}
