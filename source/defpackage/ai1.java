package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ai1 {
    public static bi1 a(String str) {
        Object next;
        jv1 jv1Var = bi1.r;
        jv1Var.getClass();
        f1 f1Var = new f1(jv1Var, (byte) 0);
        do {
            if (!f1Var.hasNext()) {
                next = null;
                break;
            }
            next = f1Var.next();
        } while (!((bi1) next).i.equals(str));
        bi1 bi1Var = (bi1) next;
        return bi1Var == null ? bi1.FLAT : bi1Var;
    }
}
