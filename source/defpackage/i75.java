package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i75 {
    public static final jg a;
    public static final i98 b;
    public static final i98 c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new i98((byte) 25);
            c = new i98((byte) 6);
        } else if (property.equals("Dalvik")) {
            a = new jg();
            b = new ct5((byte) 0);
            c = new l90((byte) 6);
        } else {
            a = null;
            b = new ct5((byte) 1);
            c = new l90((byte) 6);
        }
    }
}
