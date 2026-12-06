package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mh1 extends c1 {
    public final Iterator n;
    public final sf2 o;
    public final HashSet p;

    public mh1(Iterator it, sf2 sf2Var) {
        it.getClass();
        this.n = it;
        this.o = sf2Var;
        this.p = new HashSet();
    }

    @Override // defpackage.c1
    public final void a() {
        Object next;
        do {
            Iterator it = this.n;
            if (!it.hasNext()) {
                this.i = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.p.add(this.o.invoke(next)));
        this.m = next;
        this.i = (byte) 1;
    }
}
