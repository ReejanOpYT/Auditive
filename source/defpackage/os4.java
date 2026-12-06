package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class os4 {
    public static final ms4 a;
    public static final ms4 b;

    static {
        Class cls = gc.a;
        ms4 ms4Var = null;
        try {
            ms4Var = (ms4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ms4Var;
        b = new ms4();
    }
}
