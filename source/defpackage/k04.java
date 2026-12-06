package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k04 {
    public static final i04 a;
    public static final i04 b;

    static {
        Class cls = gc.a;
        i04 i04Var = null;
        try {
            i04Var = (i04) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = i04Var;
        b = new i04();
    }
}
