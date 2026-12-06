package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h96 {
    public static final AtomicInteger a = new AtomicInteger(0);

    public static final void a(o73 o73Var, f96 f96Var) {
        sr srVar = o73Var.c;
        int iJ = r04.J(pn0.S(f96Var, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        Iterator it = f96Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((r96) entry.getKey()).a, entry.getValue());
        }
        srVar.c(linkedHashMap, "properties");
    }

    public static final me4 b(me4 me4Var, boolean z, sf2 sf2Var) {
        return me4Var.then(new dq(sf2Var, z));
    }
}
