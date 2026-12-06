package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v46 implements jr4 {
    public final f56 i;
    public boolean m;

    public v46(f56 f56Var, boolean z) {
        this.i = f56Var;
        this.m = z;
    }

    @Override // defpackage.jr4
    public final long b0(long j, long j2, int i) {
        if (!this.m) {
            return 0L;
        }
        f56 f56Var = this.i;
        if (f56Var.a.a()) {
            return 0L;
        }
        return f56Var.i(f56Var.e(f56Var.a.e(f56Var.e(f56Var.h(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jr4
    public final Object d0(long j, long j2, cy0 cy0Var) throws Throwable {
        u46 u46Var;
        long jD;
        if (cy0Var instanceof u46) {
            u46Var = (u46) cy0Var;
            int i = u46Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                u46Var.o = i - Integer.MIN_VALUE;
            } else {
                u46Var = new u46(this, (dy0) cy0Var);
            }
        } else {
            u46Var = new u46(this, (dy0) cy0Var);
        }
        Object objA = u46Var.m;
        int i2 = u46Var.o;
        if (i2 == 0) {
            mt.R(objA);
            jD = 0;
            if (this.m) {
                f56 f56Var = this.i;
                if (!f56Var.i) {
                    u46Var.i = j2;
                    u46Var.o = 1;
                    objA = f56Var.a(j2, u46Var);
                    vz0 vz0Var = vz0.i;
                    if (objA == vz0Var) {
                        return vz0Var;
                    }
                }
                jD = in7.d(j2, jD);
            }
            return new in7(jD);
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = u46Var.i;
        mt.R(objA);
        jD = ((in7) objA).a;
        jD = in7.d(j2, jD);
        return new in7(jD);
    }
}
