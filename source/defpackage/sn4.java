package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sn4 extends HashMap {
    public final /* synthetic */ un4 i;

    public sn4(un4 un4Var) {
        this.i = un4Var;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        this.i.q.put(str == null ? str : str.toLowerCase(), str2);
        return (String) super.put(str, str2);
    }
}
