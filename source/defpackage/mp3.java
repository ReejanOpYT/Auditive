package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mp3 {
    public static final lp3 a;
    public static final lp3 b;

    static {
        Class cls = gc.a;
        lp3 lp3Var = null;
        try {
            lp3Var = (lp3) Class.forName("com.google.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lp3Var;
        b = new lp3();
    }
}
