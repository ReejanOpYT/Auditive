package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ee0 implements da2 {
    public static final ee0 a = new ee0();
    public static Boolean b;

    @Override // defpackage.da2
    public final boolean a() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw oj5.c("canFocus is read before it is written");
    }

    @Override // defpackage.da2
    public final void c(boolean z) {
        b = Boolean.valueOf(z);
    }
}
