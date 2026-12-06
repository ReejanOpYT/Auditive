package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wl4 extends d04 implements ve3 {
    public final e65 o;
    public Object p;

    public wl4(e65 e65Var, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.o = e65Var;
        this.p = obj2;
    }

    @Override // defpackage.d04, java.util.Map.Entry
    public final Object getValue() {
        return this.p;
    }

    @Override // defpackage.d04, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.p;
        this.p = obj;
        c65 c65Var = (c65) this.o.m;
        b65 b65Var = c65Var.o;
        Object obj3 = this.m;
        if (!b65Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = c65Var.n;
        if (!z) {
            b65Var.put(obj3, obj);
        } else {
            if (!z) {
                hs6.l();
                return null;
            }
            bg7 bg7Var = c65Var.i[c65Var.m];
            Object obj4 = bg7Var.i[bg7Var.n];
            b65Var.put(obj3, obj);
            c65Var.c(obj4 != null ? obj4.hashCode() : 0, b65Var.n, obj4, 0);
        }
        c65Var.r = b65Var.p;
        return obj2;
    }
}
