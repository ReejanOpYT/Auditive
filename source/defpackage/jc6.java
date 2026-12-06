package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jc6 extends a1 {
    @Override // defpackage.a1, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i instanceof k0;
    }

    public final boolean j(Object obj) {
        if (obj == null) {
            obj = a1.r;
        }
        if (!a1.q.i(this, null, obj)) {
            return false;
        }
        a1.d(this);
        return true;
    }

    public final boolean k(Throwable th) {
        if (!a1.q.i(this, null, new n0(th))) {
            return false;
        }
        a1.d(this);
        return true;
    }
}
