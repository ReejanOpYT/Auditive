package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xp1 {
    public final int a;
    public final u84 b;
    public final CopyOnWriteArrayList c;

    public xp1() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public final void a() {
        for (wp1 wp1Var : this.c) {
            nl7.N(wp1Var.a, new vp1(this, wp1Var.b, (byte) 3));
        }
    }

    public final void b() {
        for (wp1 wp1Var : this.c) {
            nl7.N(wp1Var.a, new vp1(this, wp1Var.b, (byte) 1));
        }
    }

    public final void c() {
        for (wp1 wp1Var : this.c) {
            nl7.N(wp1Var.a, new vp1(this, wp1Var.b, (byte) 2));
        }
    }

    public final void d(int i) {
        for (wp1 wp1Var : this.c) {
            nl7.N(wp1Var.a, new yc1(this, wp1Var.b, i, (byte) 1));
        }
    }

    public final void e(Exception exc) {
        for (wp1 wp1Var : this.c) {
            nl7.N(wp1Var.a, new ki((Object) this, (Object) wp1Var.b, (Object) exc, (byte) 5));
        }
    }

    public final void f() {
        for (wp1 wp1Var : this.c) {
            nl7.N(wp1Var.a, new vp1(this, wp1Var.b, (byte) 0));
        }
    }

    public xp1(CopyOnWriteArrayList copyOnWriteArrayList, int i, u84 u84Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = u84Var;
    }
}
