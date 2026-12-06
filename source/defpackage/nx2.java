package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nx2 extends h91 {
    @Override // defpackage.h91
    public final Object c(Object obj) {
        zp2 zp2Var = (zp2) obj;
        ArrayList arrayList = zp2Var.a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            px2.a.U((int[]) it.next());
        }
        arrayList.clear();
        return zp2Var;
    }

    @Override // defpackage.h91
    public final Object e() {
        zp2 zp2Var = new zp2();
        zp2Var.a = new ArrayList();
        return zp2Var;
    }
}
