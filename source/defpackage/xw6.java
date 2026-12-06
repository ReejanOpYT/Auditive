package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class xw6 implements qt3 {
    public final String i;
    public volatile qt3 m;
    public Boolean n;
    public Method o;
    public jw1 p;
    public final LinkedBlockingQueue q;
    public final boolean r;

    public xw6(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.i = str;
        this.q = linkedBlockingQueue;
        this.r = z;
    }

    @Override // defpackage.qt3
    public final boolean a() {
        return j().a();
    }

    @Override // defpackage.qt3
    public final boolean b() {
        return j().b();
    }

    @Override // defpackage.qt3
    public final boolean c() {
        return j().c();
    }

    @Override // defpackage.qt3
    public final boolean d() {
        return j().d();
    }

    @Override // defpackage.qt3
    public final boolean e() {
        return j().e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xw6.class == obj.getClass() && this.i.equals(((xw6) obj).i);
    }

    @Override // defpackage.qt3
    public final void f(String str, Throwable th) {
        j().f(str, th);
    }

    @Override // defpackage.qt3
    public final void g(String str) {
        j().g(str);
    }

    @Override // defpackage.qt3
    public final void h(String str) {
        j().h(str);
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override // defpackage.qt3
    public final boolean i(int i) {
        return j().i(i);
    }

    public final qt3 j() {
        if (this.m != null) {
            return this.m;
        }
        if (this.r) {
            return dn4.i;
        }
        jw1 jw1Var = this.p;
        if (jw1Var != null) {
            return jw1Var;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.q;
        jw1 jw1Var2 = new jw1();
        jw1Var2.i = this;
        jw1Var2.m = linkedBlockingQueue;
        this.p = jw1Var2;
        return jw1Var2;
    }

    public final boolean k() {
        Boolean bool;
        Boolean bool2 = this.n;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            this.o = this.m.getClass().getMethod("log", zw6.class);
            bool = Boolean.TRUE;
            this.n = bool;
        } catch (NoSuchMethodException unused) {
            bool = Boolean.FALSE;
            this.n = bool;
        }
        return bool.booleanValue();
    }
}
