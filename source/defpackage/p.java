package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements uq {
    public final Object i;
    public Object m;
    public final Serializable n;

    public p(WorkDatabase_Impl workDatabase_Impl) {
        this.i = workDatabase_Impl;
        this.m = new AtomicBoolean(false);
        this.n = new lz6(new pi3(this, (byte) 29));
    }

    public re2 a() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.i;
        workDatabase_Impl.a();
        if (((AtomicBoolean) this.m).compareAndSet(false, true)) {
            return (re2) ((lz6) this.n).getValue();
        }
        String strC = c();
        workDatabase_Impl.a();
        workDatabase_Impl.b();
        return workDatabase_Impl.i().J().h(strC);
    }

    public void b() {
        ((ArrayList) this.n).clear();
        this.m = this.i;
        i();
    }

    public abstract String c();

    @Override // defpackage.uq
    public void e(Object obj) {
        ((ArrayList) this.n).add(this.m);
        this.m = obj;
    }

    public void i() {
        Object obj = this.i;
        obj.getClass();
        ((uu5) obj).b.clear();
    }

    public void j(re2 re2Var) {
        re2Var.getClass();
        if (re2Var == ((re2) ((lz6) this.n).getValue())) {
            ((AtomicBoolean) this.m).set(false);
        }
    }

    @Override // defpackage.uq
    public void p() {
        ArrayList arrayList = (ArrayList) this.n;
        this.m = arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.uq
    public Object x() {
        return this.m;
    }

    public p(Object obj) {
        this.i = obj;
        this.n = new ArrayList();
        this.m = obj;
    }
}
