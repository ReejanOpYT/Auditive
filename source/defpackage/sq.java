package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sq extends r2 {
    public static final Parcelable.Creator<sq> CREATOR = new v58(11);
    public final String i;
    public final String m;
    public final List n;
    public final String o;
    public final Uri p;
    public final String q;
    public final String r;
    public final Boolean s;
    public final Boolean t;
    public final int u;

    public sq(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2, int i) {
        this.i = str;
        this.m = str2;
        this.n = arrayList;
        this.o = str3;
        this.p = uri;
        this.q = str4;
        this.r = str5;
        this.s = bool;
        this.t = bool2;
        this.u = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sq)) {
            return false;
        }
        sq sqVar = (sq) obj;
        return zg0.c(this.i, sqVar.i) && zg0.c(this.m, sqVar.m) && zg0.c(this.n, sqVar.n) && zg0.c(this.o, sqVar.o) && zg0.c(this.p, sqVar.p) && zg0.c(this.q, sqVar.q) && zg0.c(this.r, sqVar.r) && this.u == sqVar.u;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.i, this.m, this.n, this.o, this.p, this.q, Integer.valueOf(this.u)});
    }

    public final String toString() {
        List list = this.n;
        int size = list == null ? 0 : list.size();
        String strValueOf = String.valueOf(this.p);
        String str = this.i;
        int length = String.valueOf(str).length();
        String str2 = this.m;
        int length2 = String.valueOf(str2).length() + length + 23;
        int length3 = String.valueOf(size).length();
        String str3 = this.o;
        int length4 = String.valueOf(str3).length() + length2 + 20 + length3 + 23 + 22;
        int length5 = strValueOf.length();
        String str4 = this.q;
        int i = length4 + length5 + 11;
        int length6 = String.valueOf(str4).length();
        String str5 = this.r;
        StringBuilder sb = new StringBuilder(i + length6 + 8 + String.valueOf(str5).length());
        g21.x(sb, "applicationId: ", str, ", name: ", str2);
        sb.append(", namespaces.count: ");
        sb.append(size);
        sb.append(", senderAppIdentifier: ");
        sb.append(str3);
        g21.x(sb, ", senderAppLaunchUrl: ", strValueOf, ", iconUrl: ", str4);
        return oj5.o(sb, ", type: ", str5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.B0(parcel, 2, this.i);
        be1.B0(parcel, 3, this.m);
        be1.C0(parcel, 5, Collections.unmodifiableList(this.n));
        be1.B0(parcel, 6, this.o);
        be1.A0(parcel, 7, this.p, i);
        be1.B0(parcel, 8, this.q);
        be1.B0(parcel, 9, this.r);
        be1.u0(parcel, 10, this.s);
        be1.u0(parcel, 11, this.t);
        be1.H0(parcel, 12, 4);
        parcel.writeInt(this.u);
        be1.J0(parcel, iI0);
    }
}
