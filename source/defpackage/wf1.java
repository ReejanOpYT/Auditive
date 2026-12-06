package defpackage;

import java.util.List;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wf1 {
    public final boolean a;
    public final boolean b;
    public final List c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public wf1(boolean z, boolean z2, List list, String str, String str2, boolean z3, boolean z4) {
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = list;
        this.d = str;
        this.e = str2;
        this.f = z3;
        this.g = z4;
    }

    public static wf1 a(wf1 wf1Var, boolean z, boolean z2, List list, String str, String str2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            z = wf1Var.a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            z2 = wf1Var.b;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            list = wf1Var.c;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            str = wf1Var.d;
        }
        String str3 = str;
        wf1Var.getClass();
        if ((i & 32) != 0) {
            str2 = wf1Var.e;
        }
        String str4 = str2;
        if ((i & 64) != 0) {
            z3 = wf1Var.f;
        }
        boolean z7 = z3;
        if ((i & Token.CASE) != 0) {
            z4 = wf1Var.g;
        }
        wf1Var.getClass();
        list2.getClass();
        return new wf1(z5, z6, list2, str3, str4, z7, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf1)) {
            return false;
        }
        wf1 wf1Var = (wf1) obj;
        return this.a == wf1Var.a && this.b == wf1Var.b && ua3.m(this.c, wf1Var.c) && ua3.m(this.d, wf1Var.d) && ua3.m(this.e, wf1Var.e) && this.f == wf1Var.f && this.g == wf1Var.g;
    }

    public final int hashCode() {
        int iF = gn4.f(gn4.e(Boolean.hashCode(this.a) * 31, 31, this.b), this.c, 31);
        String str = this.d;
        int iE = gn4.e((iF + (str == null ? 0 : str.hashCode())) * 31, 31, false);
        String str2 = this.e;
        return Boolean.hashCode(this.g) + gn4.e((iE + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoverUiState(isLoading=");
        sb.append(this.a);
        sb.append(", isLoadingMore=");
        sb.append(this.b);
        sb.append(", tracks=");
        sb.append(this.c);
        sb.append(", error=");
        sb.append(this.d);
        sb.append(", isRefreshing=false, saveResultMessage=");
        sb.append(this.e);
        sb.append(", isYtConnected=");
        sb.append(this.f);
        sb.append(", endReached=");
        return oj5.m(")", this.g, sb);
    }
}
