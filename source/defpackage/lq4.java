package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lq4 extends pq4 {
    public final Class l;

    public lq4(Class cls) {
        super(0, cls);
        if (cls.isEnum()) {
            this.l = cls;
        } else {
            gc2.n(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // defpackage.pq4, defpackage.qq4
    public final String b() {
        return this.l.getName();
    }

    @Override // defpackage.pq4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Enum c(String str) {
        Object obj;
        Class cls = this.l;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (dw6.C(((Enum) obj).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r3 = (Enum) obj;
        if (r3 != null) {
            return r3;
        }
        StringBuilder sbS = oj5.s("Enum value ", str, " not found for type ");
        sbS.append(cls.getName());
        sbS.append('.');
        throw new IllegalArgumentException(sbS.toString());
    }
}
