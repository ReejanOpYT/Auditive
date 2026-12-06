package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ml0 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public ml0(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            om3 om3Var = (om3) entry.getValue();
            List arrayList = (List) this.a.get(om3Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(om3Var, arrayList);
            }
            arrayList.add((nl0) entry.getKey());
        }
    }

    public static void a(List list, ym3 ym3Var, om3 om3Var, xm3 xm3Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                nl0 nl0Var = (nl0) list.get(size);
                Method method = nl0Var.b;
                try {
                    int i = nl0Var.a;
                    if (i == 0) {
                        method.invoke(xm3Var, null);
                    } else if (i == 1) {
                        method.invoke(xm3Var, ym3Var);
                    } else if (i == 2) {
                        method.invoke(xm3Var, ym3Var, om3Var);
                    }
                } catch (IllegalAccessException e) {
                    gc2.m(e);
                    return;
                } catch (InvocationTargetException e2) {
                    cr4.l("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
