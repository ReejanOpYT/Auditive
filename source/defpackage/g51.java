package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g51 extends u65 {
    public final List m;
    public final lz0 n;
    public Object o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g51(Object obj, List list, Object obj2, lz0 lz0Var) {
        super(obj);
        obj.getClass();
        list.getClass();
        obj2.getClass();
        this.m = list;
        this.n = lz0Var;
        this.o = obj2;
    }

    @Override // defpackage.u65
    public final Object a(Object obj, dy0 dy0Var) {
        this.p = 0;
        obj.getClass();
        this.o = obj;
        return c(dy0Var);
    }

    @Override // defpackage.u65
    public final Object b() {
        return this.o;
    }

    @Override // defpackage.u65
    public final Object c(cy0 cy0Var) {
        int i = this.p;
        if (i < 0) {
            return this.o;
        }
        if (i < this.m.size()) {
            return e(cy0Var);
        }
        this.p = -1;
        return this.o;
    }

    @Override // defpackage.u65
    public final Object d(cy0 cy0Var, Object obj) {
        obj.getClass();
        this.o = obj;
        return c(cy0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(cy0 cy0Var) {
        f51 f51Var;
        Object objInvoke;
        vz0 vz0Var;
        if (cy0Var instanceof f51) {
            f51Var = (f51) cy0Var;
            int i = f51Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                f51Var.n = i - Integer.MIN_VALUE;
            } else {
                f51Var = new f51(this, cy0Var);
            }
        } else {
            f51Var = new f51(this, cy0Var);
        }
        Object obj = f51Var.i;
        int i2 = f51Var.n;
        if (i2 != 0 && i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        do {
            int i3 = this.p;
            if (i3 != -1) {
                List list = this.m;
                if (i3 >= list.size()) {
                    this.p = -1;
                } else {
                    ig2 ig2Var = (ig2) list.get(i3);
                    this.p = i3 + 1;
                    Object obj2 = this.o;
                    f51Var.n = 1;
                    objInvoke = ig2Var.invoke(this, obj2, f51Var);
                    vz0Var = vz0.i;
                }
            }
            return this.o;
        } while (objInvoke != vz0Var);
        return vz0Var;
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.n;
    }
}
