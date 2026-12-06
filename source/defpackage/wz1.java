package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wz1 {
    public static final uz1 a = new uz1();
    public static final uz1 b;

    static {
        uz1 uz1Var = null;
        try {
            uz1Var = (uz1) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = uz1Var;
    }
}
