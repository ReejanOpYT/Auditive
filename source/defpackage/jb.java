package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jb implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ at5 m;
    public final /* synthetic */ uz0 n;
    public final /* synthetic */ gg2 o;

    public /* synthetic */ jb(at5 at5Var, uz0 uz0Var, gg2 gg2Var, byte b) {
        this.i = b;
        this.m = at5Var;
        this.n = uz0Var;
        this.o = gg2Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        hb hbVar;
        ib ibVar;
        Object obj2 = obj;
        byte b = this.i;
        Unit unit = Unit.a;
        xz0 xz0Var = xz0.o;
        vz0 vz0Var = vz0.i;
        at5 at5Var = this.m;
        switch (b) {
            case 0:
                if (cy0Var instanceof hb) {
                    hbVar = (hb) cy0Var;
                    int i = hbVar.o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        hbVar.o = i - Integer.MIN_VALUE;
                    } else {
                        hbVar = new hb(this, cy0Var);
                    }
                } else {
                    hbVar = new hb(this, cy0Var);
                }
                Object obj3 = hbVar.m;
                int i2 = hbVar.o;
                if (i2 == 0) {
                    mt.R(obj3);
                    fc3 fc3Var = (fc3) at5Var.i;
                    if (fc3Var != null) {
                        fc3Var.e(new ua());
                        hbVar.i = obj2;
                        hbVar.o = 1;
                        if (fc3Var.d0(hbVar) == vz0Var) {
                            return vz0Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = hbVar.i;
                    mt.R(obj3);
                }
                gg2 gg2Var = this.o;
                uz0 uz0Var = this.n;
                at5Var.i = ua3.Y(uz0Var, null, xz0Var, new gb(gg2Var, obj2, uz0Var, null, (byte) 0), 1);
                return unit;
            default:
                if (cy0Var instanceof ib) {
                    ibVar = (ib) cy0Var;
                    int i3 = ibVar.o;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ibVar.o = i3 - Integer.MIN_VALUE;
                    } else {
                        ibVar = new ib(this, cy0Var);
                    }
                } else {
                    ibVar = new ib(this, cy0Var);
                }
                Object obj4 = ibVar.m;
                int i4 = ibVar.o;
                if (i4 == 0) {
                    mt.R(obj4);
                    fc3 fc3Var2 = (fc3) at5Var.i;
                    if (fc3Var2 != null) {
                        fc3Var2.e(new va());
                        ibVar.i = obj2;
                        ibVar.o = 1;
                        if (fc3Var2.d0(ibVar) == vz0Var) {
                            return vz0Var;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = ibVar.i;
                    mt.R(obj4);
                }
                gg2 gg2Var2 = this.o;
                uz0 uz0Var2 = this.n;
                at5Var.i = ua3.Y(uz0Var2, null, xz0Var, new gb(gg2Var2, obj2, uz0Var2, null, (byte) 1), 1);
                return unit;
        }
    }
}
