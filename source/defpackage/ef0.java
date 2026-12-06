package defpackage;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ef0 implements ep1 {
    public final df0 i;
    public final dm0 m;
    public pg n;
    public pg o;

    public ef0() {
        mc1 mc1Var = f18.p;
        df0 df0Var = new df0();
        df0Var.a = mc1Var;
        df0Var.b = th3.i;
        df0Var.c = kt1.a;
        df0Var.d = 0L;
        this.i = df0Var;
        this.m = new dm0(this);
    }

    public static h25 a(ef0 ef0Var, long j, fp1 fp1Var, float f, int i) {
        h25 h25VarC = ef0Var.c(fp1Var);
        if (f != 1.0f) {
            j = vn0.c(j, vn0.d(j) * f);
        }
        pg pgVar = (pg) h25VarC;
        Paint paint = pgVar.a;
        long jA = iv7.a.a(paint);
        int i2 = vn0.h;
        if (!hi7.a(jA, j)) {
            pgVar.e(j);
        }
        if (pgVar.c != null) {
            pgVar.i(null);
        }
        if (!ua3.m(pgVar.d, null)) {
            pgVar.f(null);
        }
        if (pgVar.b != i) {
            pgVar.d(i);
        }
        if (paint.isFilterBitmap()) {
            return h25VarC;
        }
        pgVar.g(1);
        return h25VarC;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ep1
    public final void A(p80 p80Var, long j, long j2, float f, int i, float f2) {
        re0 re0Var = this.i.c;
        pg pgVarF = this.o;
        if (pgVarF == null) {
            pgVarF = m35.f();
            pgVarF.m(1);
            this.o = pgVarF;
        }
        Paint paint = pgVarF.a;
        p80Var.a(f2, mo153getSizeNHjbRc(), pgVarF);
        if (!ua3.m(pgVarF.d, null)) {
            pgVarF.f(null);
        }
        if (pgVarF.b != 3) {
            pgVarF.d(3);
        }
        if (paint.getStrokeWidth() != f) {
            pgVarF.l(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (pgVarF.a() != i) {
            pgVarF.j(i);
        }
        if (pgVarF.b() != 0) {
            pgVarF.k(0);
        }
        if (!ua3.m(pgVarF.e, null)) {
            pgVarF.h(null);
        }
        if (!paint.isFilterBitmap()) {
            pgVarF.g(1);
        }
        re0Var.a(j, j2, pgVarF);
    }

    @Override // defpackage.ep1
    public final void E(n45 n45Var, p80 p80Var, float f, fp1 fp1Var, int i) {
        this.i.c.c(n45Var, b(p80Var, fp1Var, f, null, i, 1));
    }

    @Override // defpackage.ep1
    public final void G(ag agVar, long j, long j2, long j3, long j4, float f, zn0 zn0Var, int i) {
        this.i.c.f(agVar, j, j2, j3, j4, b(null, d62.a, f, zn0Var, 3, i));
    }

    @Override // defpackage.ep1
    public final void H(p80 p80Var, long j, long j2, float f, fp1 fp1Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.i.c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), b(p80Var, fp1Var, f, null, i, 1));
    }

    @Override // defpackage.ep1
    public final void N(long j, long j2, long j3, long j4, fp1 fp1Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.i.c.b(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), a(this, j, fp1Var, 1.0f, 3));
    }

    @Override // defpackage.ep1
    public final dm0 Q() {
        return this.m;
    }

    public final h25 b(p80 p80Var, fp1 fp1Var, float f, zn0 zn0Var, int i, int i2) {
        h25 h25VarC = c(fp1Var);
        if (p80Var != null) {
            p80Var.a(f, mo153getSizeNHjbRc(), h25VarC);
        } else {
            pg pgVar = (pg) h25VarC;
            Paint paint = pgVar.a;
            if (pgVar.c != null) {
                pgVar.i(null);
            }
            long jA = iv7.a.a(paint);
            long j = vn0.b;
            if (!hi7.a(jA, j)) {
                pgVar.e(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                pgVar.c(f);
            }
        }
        pg pgVar2 = (pg) h25VarC;
        if (!ua3.m(pgVar2.d, zn0Var)) {
            pgVar2.f(zn0Var);
        }
        if (pgVar2.b != i) {
            pgVar2.d(i);
        }
        if (pgVar2.a.isFilterBitmap() == i2) {
            return h25VarC;
        }
        pgVar2.g(i2);
        return h25VarC;
    }

    public final h25 c(fp1 fp1Var) {
        if (ua3.m(fp1Var, d62.a)) {
            pg pgVar = this.n;
            if (pgVar != null) {
                return pgVar;
            }
            pg pgVarF = m35.f();
            pgVarF.m(0);
            this.n = pgVarF;
            return pgVarF;
        }
        if (!(fp1Var instanceof ew6)) {
            ed0.b();
            return null;
        }
        pg pgVarF2 = this.o;
        if (pgVarF2 == null) {
            pgVarF2 = m35.f();
            pgVarF2.m(1);
            this.o = pgVarF2;
        }
        Paint paint = pgVarF2.a;
        float strokeWidth = paint.getStrokeWidth();
        ew6 ew6Var = (ew6) fp1Var;
        float f = ew6Var.a;
        if (strokeWidth != f) {
            pgVarF2.l(f);
        }
        int iA = pgVarF2.a();
        int i = ew6Var.c;
        if (iA != i) {
            pgVarF2.j(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = ew6Var.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iB = pgVarF2.b();
        int i2 = ew6Var.d;
        if (iB != i2) {
            pgVarF2.k(i2);
        }
        if (!ua3.m(pgVarF2.e, null)) {
            pgVarF2.h(null);
        }
        return pgVarF2;
    }

    @Override // defpackage.ep1
    public final void f(n45 n45Var, long j, float f, fp1 fp1Var) {
        this.i.c.c(n45Var, a(this, j, fp1Var, f, 3));
    }

    @Override // defpackage.ep1
    public final void f0(long j, long j2, long j3, float f, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.i.c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), a(this, j, d62.a, f, i));
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.i.a.getDensity();
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.i.a.getFontScale();
    }

    @Override // defpackage.ep1
    public final th3 getLayoutDirection() {
        return this.i.b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ep1
    public final void l(long j, long j2, long j3, float f, int i, xg xgVar) {
        re0 re0Var = this.i.c;
        pg pgVarF = this.o;
        if (pgVarF == null) {
            pgVarF = m35.f();
            pgVarF.m(1);
            this.o = pgVarF;
        }
        Paint paint = pgVarF.a;
        long jA = iv7.a.a(paint);
        int i2 = vn0.h;
        if (!hi7.a(jA, j)) {
            pgVarF.e(j);
        }
        if (pgVarF.c != null) {
            pgVarF.i(null);
        }
        if (!ua3.m(pgVarF.d, null)) {
            pgVarF.f(null);
        }
        if (pgVarF.b != 3) {
            pgVarF.d(3);
        }
        if (paint.getStrokeWidth() != f) {
            pgVarF.l(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (pgVarF.a() != i) {
            pgVarF.j(i);
        }
        if (pgVarF.b() != 0) {
            pgVarF.k(0);
        }
        if (!ua3.m(pgVarF.e, xgVar)) {
            pgVarF.h(xgVar);
        }
        if (!paint.isFilterBitmap()) {
            pgVarF.g(1);
        }
        re0Var.a(j2, j3, pgVarF);
    }

    @Override // defpackage.ep1
    public final void o(long j, float f, float f2, long j2, long j3, float f3, fp1 fp1Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.i.c.i(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, a(this, j, fp1Var, f3, 3));
    }

    @Override // defpackage.ep1
    public final void z(long j, float f, long j2, fp1 fp1Var) {
        this.i.c.q(f, j2, a(this, j, fp1Var, 1.0f, 3));
    }
}
