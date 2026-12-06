package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ek3 implements f24 {
    public final ak3 i;
    public final sw6 m;
    public final bk3 n;
    public final pl4 o;

    public ek3(ak3 ak3Var, sw6 sw6Var) {
        this.i = ak3Var;
        this.m = sw6Var;
        this.n = (bk3) ak3Var.b.b();
        b83.a();
        this.o = new pl4();
    }

    @Override // defpackage.ma3
    public final boolean M() {
        return this.m.M();
    }

    @Override // defpackage.f24
    public final e24 V(int i, int i2, Map map, sf2 sf2Var, sf2 sf2Var2) {
        return this.m.V(i, i2, map, sf2Var, sf2Var2);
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
    public final List a(int i) {
        pl4 pl4Var = this.o;
        List list = (List) pl4Var.b(i);
        if (list != null) {
            return list;
        }
        bk3 bk3Var = this.n;
        Object objC = bk3Var.c(i);
        List listI = this.m.i(objC, this.i.a(objC, i, bk3Var.d(i)));
        pl4Var.i(i, listI);
        return listI;
    }

    @Override // defpackage.jc1
    public final float getDensity() {
        return this.m.getDensity();
    }

    @Override // defpackage.jc1
    public final float getFontScale() {
        return this.m.getFontScale();
    }

    @Override // defpackage.ma3
    public final th3 getLayoutDirection() {
        return this.m.getLayoutDirection();
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public final int mo10roundToPx0680j_4(float f) {
        return this.m.mo10roundToPx0680j_4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public final float mo11toDpGaN1DYA(long j) {
        return this.m.mo11toDpGaN1DYA(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo13toDpu2uoSUM(int i) {
        return this.m.mo13toDpu2uoSUM(i);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public final long mo14toDpSizekrfVVM(long j) {
        return this.m.mo14toDpSizekrfVVM(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public final float mo15toPxR2X_6o(long j) {
        return this.m.mo15toPxR2X_6o(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public final float mo16toPx0680j_4(float f) {
        return this.m.mo16toPx0680j_4(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public final long mo17toSizeXkaWNTQ(long j) {
        return this.m.mo17toSizeXkaWNTQ(j);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public final long mo18toSp0xMU5do(float f) {
        return this.m.mo18toSp0xMU5do(f);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public final long mo19toSpkPz2Gy4(float f) {
        return this.m.mo19toSpkPz2Gy4(f);
    }

    @Override // defpackage.f24
    public final e24 y(int i, int i2, Map map, sf2 sf2Var) {
        return this.m.y(i, i2, map, sf2Var);
    }

    @Override // defpackage.jc1
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo12toDpu2uoSUM(float f) {
        return this.m.mo12toDpu2uoSUM(f);
    }
}
