package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kd8 {
    public final /* synthetic */ ug0 a;

    public kd8(ug0 ug0Var) {
        this.a = ug0Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kd8) it.next()).a();
        }
    }

    public final void b(int i) {
        ug0 ug0Var = this.a;
        ug0Var.f(i);
        ug0Var.b(i);
        Iterator it = new HashSet(ug0Var.d).iterator();
        while (it.hasNext()) {
            ((kd8) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kd8) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kd8) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kd8) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((kd8) it.next()).f();
        }
    }
}
