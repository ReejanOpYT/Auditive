package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k71 {
    public static final hb1 a;

    static {
        String property;
        hb1 hb1Var;
        int i = c07.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            n91 n91Var = wg1.a;
            yo2 yo2Var = gz3.a;
            yo2 yo2Var2 = yo2Var.q;
            hb1Var = yo2Var;
            if (yo2Var == null) {
                hb1Var = j71.v;
            }
        } else {
            hb1Var = j71.v;
        }
        a = hb1Var;
    }
}
