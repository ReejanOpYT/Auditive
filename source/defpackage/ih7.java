package defpackage;

import com.dokar.quickjs.QuickJsException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ih7 {
    public final ArrayList a = new ArrayList();
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a(Object obj, df3 df3Var, nh7 nh7Var) throws QuickJsException {
        if (df3Var.equals(nh7Var)) {
            return;
        }
        ArrayList arrayList = this.a;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw g21.i(it);
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            throw g21.i(it2);
        }
        throw new QuickJsException("No such type converter to convert '" + df3Var + "' to '" + nh7Var + "'", null, 2, null);
    }
}
