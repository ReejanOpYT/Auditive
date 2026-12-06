package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ig1 implements Closeable {
    public final String i;
    public final long m;
    public final ArrayList n;
    public final /* synthetic */ mg1 o;

    public ig1(mg1 mg1Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.o = mg1Var;
        this.i = str;
        this.m = j;
        this.n = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ml7.d((sr6) it.next());
        }
    }
}
