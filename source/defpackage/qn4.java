package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qn4 implements Iterable {
    public final HashMap i = new HashMap();
    public final ArrayList m = new ArrayList();

    public qn4(HashMap map) {
        String str = (String) map.get("cookie");
        if (str != null) {
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.trim().split("=");
                if (strArrSplit.length == 2) {
                    this.i.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
    }

    public final void a() {
        Iterator it = this.m.iterator();
        if (it.hasNext()) {
            throw g21.i(it);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.i.keySet().iterator();
    }
}
