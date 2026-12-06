package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s87 implements jz0 {
    public final Object i;
    public final ThreadLocal m;
    public final u87 n;

    public s87(Object obj, ThreadLocal threadLocal) {
        this.i = obj;
        this.m = threadLocal;
        this.n = new u87(threadLocal);
    }

    @Override // defpackage.lz0
    public final Object C(Object obj, gg2 gg2Var) {
        return gg2Var.invoke(obj, this);
    }

    @Override // defpackage.lz0
    public final lz0 E(kz0 kz0Var) {
        return this.n.equals(kz0Var) ? mt1.i : this;
    }

    @Override // defpackage.lz0
    public final lz0 R(lz0 lz0Var) {
        return kh7.G(this, lz0Var);
    }

    @Override // defpackage.lz0
    public final jz0 T(kz0 kz0Var) {
        if (this.n.equals(kz0Var)) {
            return this;
        }
        return null;
    }

    public final void a(Object obj) {
        this.m.set(obj);
    }

    public final Object b() {
        ThreadLocal threadLocal = this.m;
        Object obj = threadLocal.get();
        threadLocal.set(this.i);
        return obj;
    }

    @Override // defpackage.jz0
    public final kz0 getKey() {
        return this.n;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.i + ", threadLocal = " + this.m + ')';
    }
}
