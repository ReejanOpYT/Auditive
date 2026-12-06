package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u02 extends q06 {
    public final HashMap p = new HashMap();

    @Override // defpackage.q06
    public final n06 a(Object obj) {
        return (n06) this.p.get(obj);
    }

    @Override // defpackage.q06
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.p.remove(obj);
        return objB;
    }
}
