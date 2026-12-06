package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nh5 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final float k;
    public final long l;
    public final ArrayList m;
    public final long n;
    public boolean o;
    public boolean p;
    public nh5 q;

    public nh5(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.k = f2;
        this.l = j7;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public final void a() {
        nh5 nh5Var = this.q;
        if (nh5Var == null) {
            this.o = true;
            this.p = true;
        } else if (nh5Var != null) {
            nh5Var.a();
        }
    }

    public final List b() {
        ArrayList arrayList = this.m;
        return arrayList == null ? pt1.i : arrayList;
    }

    public final boolean c() {
        nh5 nh5Var = this.q;
        if (nh5Var != null) {
            return nh5Var.c();
        }
        return this.o || this.p;
    }

    public final String toString() {
        String strL = bc1.L(this.a);
        String strG = pv4.g(this.c);
        String strG2 = pv4.g(this.g);
        boolean zC = c();
        String strA = vh5.a(this.i);
        List listB = b();
        String strG3 = pv4.g(this.j);
        String strG4 = pv4.g(this.l);
        StringBuilder sbT = g21.t("PointerInputChange(id=", strL, ", uptimeMillis=", this.b);
        sbT.append(", position=");
        sbT.append(strG);
        sbT.append(", pressed=");
        sbT.append(this.d);
        sbT.append(", pressure=");
        sbT.append(this.e);
        sbT.append(", previousUptimeMillis=");
        sbT.append(this.f);
        sbT.append(", previousPosition=");
        sbT.append(strG2);
        sbT.append(", previousPressed=");
        sbT.append(this.h);
        sbT.append(", isConsumed=");
        sbT.append(zC);
        sbT.append(", type=");
        sbT.append(strA);
        sbT.append(", historical=");
        sbT.append(listB);
        sbT.append(", scrollDelta=");
        sbT.append(strG3);
        sbT.append(", scaleFactor=");
        sbT.append(this.k);
        return oj5.p(sbT, ", panOffset=", strG4, ")");
    }

    public nh5(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, ArrayList arrayList, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6, f2, j7);
        this.m = arrayList;
        this.n = j8;
    }
}
