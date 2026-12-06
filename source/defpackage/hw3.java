package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hw3 {
    public static iw3 a(String str) {
        Object next;
        jv1 jv1Var = iw3.G;
        jv1Var.getClass();
        f1 f1Var = new f1(jv1Var, (byte) 0);
        do {
            if (!f1Var.hasNext()) {
                next = null;
                break;
            }
            next = f1Var.next();
        } while (!((iw3) next).i.equals(str));
        iw3 iw3Var = (iw3) next;
        return iw3Var == null ? iw3.o : iw3Var;
    }
}
