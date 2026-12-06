package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o96 implements gg2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ o96(byte b) {
        this.i = b;
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 1:
                return (ox0) obj;
            case 2:
                return (ve) obj;
            case 3:
                return (sf) obj;
            case 4:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                return bool;
            case 5:
                if (obj != null || obj2 != null) {
                    cr4.a();
                }
                return null;
            case 6:
                return obj == null ? obj2 : obj;
            case 7:
                k96 k96Var = (k96) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                f96 f96Var = ((k96) obj).d;
                r96 r96Var = p96.u;
                Object objG = f96Var.i.g(r96Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = k96Var.d.i.g(r96Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            case 8:
                return (gl6) ((fl6) obj2).d.g.getValue();
            case 9:
                return (ez6) ((dz6) obj2).a.g.getValue();
            case 10:
                l57 l57Var = (l57) obj2;
                return o90.E(Float.valueOf(l57Var.a.k()), Boolean.valueOf(((pz4) l57Var.f.getValue()) == pz4.i));
            case 11:
                yq0 yq0Var = j90.z;
                ct0 ct0Var = (ct0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                dh2 dh2Var = (dh2) ct0Var;
                if (dh2Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    yq0Var.invoke(dh2Var, 0);
                } else {
                    dh2Var.V();
                }
                return unit;
            case 12:
                jz0 jz0Var = (jz0) obj2;
                if (!(jz0Var instanceof s87)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue2 = num != null ? num.intValue() : 1;
                return iIntValue2 == 0 ? jz0Var : Integer.valueOf(iIntValue2 + 1);
            case 13:
                s87 s87Var = (s87) obj;
                jz0 jz0Var2 = (jz0) obj2;
                if (s87Var != null) {
                    return s87Var;
                }
                if (jz0Var2 instanceof s87) {
                    return (s87) jz0Var2;
                }
                return null;
            case 14:
                x87 x87Var = (x87) obj;
                jz0 jz0Var3 = (jz0) obj2;
                if (jz0Var3 instanceof s87) {
                    s87 s87Var2 = (s87) jz0Var3;
                    lz0 lz0Var = x87Var.a;
                    Object objB = s87Var2.b();
                    Object[] objArr = x87Var.b;
                    int i = x87Var.d;
                    objArr[i] = objB;
                    s87[] s87VarArr = x87Var.c;
                    x87Var.d = i + 1;
                    s87VarArr[i] = s87Var2;
                }
                return x87Var;
            case 15:
                ((Integer) obj2).getClass();
                dh2 dh2Var2 = (dh2) ((ct0) obj);
                dh2Var2.b0(280684743);
                p62 p62Var = new p62(0);
                dh2Var2.p(false);
                return p62Var;
            case 16:
                ((Integer) obj2).getClass();
                dh2 dh2Var3 = (dh2) ((ct0) obj);
                dh2Var3.b0(-657737914);
                p62 p62Var2 = new p62(0);
                dh2Var3.p(false);
                return p62Var2;
            case 17:
                ((Integer) obj2).getClass();
                dh2 dh2Var4 = (dh2) ((ct0) obj);
                dh2Var4.b0(-1071213538);
                p62 p62Var3 = new p62(0);
                dh2Var4.p(false);
                return p62Var3;
            case 18:
                y06.v.invoke(obj);
                return unit;
            case 19:
                ((Integer) obj).intValue();
                ex7 ex7Var = (ex7) obj2;
                ex7Var.getClass();
                return gn4.p("lib_", ex7Var.a);
            default:
                ((Integer) obj).intValue();
                ex7 ex7Var2 = (ex7) obj2;
                ex7Var2.getClass();
                return ex7Var2.a;
        }
    }
}
