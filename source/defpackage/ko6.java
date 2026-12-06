package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ko6 implements qt0, Iterable, se3 {
    public int m;
    public int o;
    public int p;
    public boolean r;
    public int s;
    public HashMap u;
    public pl4 v;
    public int[] i = new int[0];
    public Object[] n = new Object[0];
    public final Object q = new Object();
    public ArrayList t = new ArrayList();

    public final int a(yg2 yg2Var) {
        if (this.r) {
            gt0.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!yg2Var.a()) {
            ui5.a("Anchor refers to a group that was removed");
        }
        return yg2Var.a;
    }

    public final void b() {
        this.u = new HashMap();
    }

    public final jo6 d() {
        if (this.r) {
            ed0.l("Cannot read while a writer is pending");
            return null;
        }
        this.p++;
        return new jo6(this);
    }

    public final no6 f() {
        if (this.r) {
            gt0.a("Cannot start a writer when another writer is pending");
        }
        if (this.p > 0) {
            gt0.a("Cannot start a writer when a reader is pending");
        }
        this.r = true;
        this.s++;
        return new no6(this);
    }

    public final boolean g(yg2 yg2Var) {
        int iC;
        return yg2Var.a() && (iC = mo6.c(this.t, yg2Var.a, this.m)) >= 0 && ua3.m(this.t.get(iC), yg2Var);
    }

    public final fh2 i(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.u;
        if (map != null) {
            if (this.r) {
                gt0.a("use active SlotWriter to crate an anchor for location instead");
            }
            yg2 yg2Var = (i < 0 || i >= (i2 = this.m) || (iC = mo6.c((arrayList = this.t), i, i2)) < 0) ? null : (yg2) arrayList.get(iC);
            if (yg2Var != null) {
                return (fh2) map.get(yg2Var);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new do2(this, 0, this.m);
    }
}
