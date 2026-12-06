package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz1 {
    public static final tz1 a = new tz1();
    public static final tz1 b;

    static {
        Class cls = gc.a;
        tz1 tz1Var = null;
        try {
            tz1Var = (tz1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = tz1Var;
    }
}
