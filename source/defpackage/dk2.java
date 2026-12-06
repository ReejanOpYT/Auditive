package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dk2 implements db4 {
    public static final dk2 b = new dk2(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ dk2(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.db4
    public final dp5 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!mk2.class.isAssignableFrom(cls)) {
                    ed0.j("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (dp5) mk2.d(cls.asSubclass(mk2.class)).c(3);
                } catch (Exception e) {
                    cr4.l("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.db4
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return mk2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
