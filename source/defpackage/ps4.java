package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ps4 {
    public static final ns4 a;
    public static final ns4 b;

    static {
        ns4 ns4Var = null;
        try {
            ns4Var = (ns4) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ns4Var;
        b = new ns4();
    }
}
