package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pm5 {
    public final yl3 a;

    public pm5(qf2 qf2Var) {
        this.a = new yl3(qf2Var);
    }

    public sm5 a(Object obj) {
        return new sm5(this, obj, obj == null, null, null, true);
    }

    public zl7 b() {
        return this.a;
    }

    public final sm5 c(sf2 sf2Var) {
        return new sm5(this, null, false, null, sf2Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 zl7) = (r4v6 zl7), (r4v7 zl7) binds: [B:21:0x0040, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final zl7 d(sm5 sm5Var, zl7 zl7Var) {
        zl7 zl7Var2;
        zl7 zl7Var3 = null;
        zl7Var3 = null;
        zl7Var3 = null;
        zl7Var3 = null;
        zl7Var3 = null;
        zl7Var3 = null;
        if (zl7Var instanceof hr1) {
            if (sm5Var.e) {
                hr1 hr1Var = (hr1) zl7Var;
                hr1Var.a.setValue(sm5Var.a());
                zl7Var3 = hr1Var;
            }
        } else if (zl7Var instanceof qu6) {
            if ((sm5Var.b || sm5Var.f != null) && !sm5Var.e) {
                qu6 qu6Var = (qu6) zl7Var;
                boolean zM = ua3.m(sm5Var.a(), qu6Var.a);
                zl7Var2 = qu6Var;
                if (zM) {
                    zl7Var3 = zl7Var2;
                }
            }
        } else if (zl7Var instanceof eu0) {
            sf2 sf2Var = sm5Var.d;
            eu0 eu0Var = (eu0) zl7Var;
            sf2 sf2Var2 = eu0Var.a;
            zl7Var2 = eu0Var;
            if (sf2Var == sf2Var2) {
                zl7Var3 = zl7Var2;
            }
        }
        if (zl7Var3 != null) {
            return zl7Var3;
        }
        if (!sm5Var.e) {
            sf2 sf2Var3 = sm5Var.d;
            return sf2Var3 != null ? new eu0(sf2Var3) : new qu6(sm5Var.a());
        }
        Object obj = sm5Var.f;
        iq6 iq6Var = sm5Var.c;
        if (iq6Var == null) {
            iq6Var = y06.G;
        }
        return new hr1(new r35(obj, iq6Var));
    }
}
