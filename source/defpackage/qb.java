package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qb implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ bc m;

    public /* synthetic */ qb(bc bcVar, byte b) {
        this.i = b;
        this.m = bcVar;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        bc bcVar = this.m;
        switch (b) {
            case 0:
                Object value = bcVar.k.getValue();
                if (value != null) {
                    return value;
                }
                float fK = bcVar.i.k();
                boolean zIsNaN = Float.isNaN(fK);
                r35 r35Var = bcVar.g;
                return !zIsNaN ? bcVar.c(fK, 0.0f, r35Var.getValue()) : r35Var.getValue();
            case 1:
                Object value2 = bcVar.k.getValue();
                if (value2 != null) {
                    return value2;
                }
                float fK2 = bcVar.i.k();
                boolean zIsNaN2 = Float.isNaN(fK2);
                r35 r35Var2 = bcVar.g;
                if (zIsNaN2) {
                    return r35Var2.getValue();
                }
                Object value3 = r35Var2.getValue();
                c04 c04VarD = bcVar.d();
                float fD = c04VarD.d(value3);
                if (fD != fK2 && !Float.isNaN(fD)) {
                    if (fD < fK2) {
                        Object objB = c04VarD.b(fK2, true);
                        if (objB != null) {
                            return objB;
                        }
                    } else {
                        Object objB2 = c04VarD.b(fK2, false);
                        if (objB2 != null) {
                            return objB2;
                        }
                    }
                }
                return value3;
            case 2:
                return bcVar.d();
            default:
                return new Pair(bcVar.d(), bcVar.h.getValue());
        }
    }
}
