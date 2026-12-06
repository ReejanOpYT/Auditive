package defpackage;

import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fl6 {
    public final boolean a;
    public final sf2 b;
    public l62 c;
    public final bc d;
    public l62 e;
    public l62 f;

    public fl6(boolean z, qf2 qf2Var, qf2 qf2Var2, gl6 gl6Var, sf2 sf2Var) {
        this.a = z;
        this.b = sf2Var;
        if (z && gl6Var == gl6.n) {
            ed0.j("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
            throw null;
        }
        this.c = cl6.a;
        this.d = new bc(gl6Var, new xm(qf2Var, (byte) 8), qf2Var2, new dl6(this, (byte) 0), sf2Var);
        this.e = b70.w();
        this.f = b70.w();
    }

    public static Object a(fl6 fl6Var, gl6 gl6Var, l62 l62Var, uy6 uy6Var) {
        Object objB = fl6Var.d.b(gl6Var, tm4.i, new el6(fl6Var, fl6Var.d.j.k(), l62Var, null), uy6Var);
        return objB == vz0.i ? objB : Unit.a;
    }

    public final Object b(uy6 uy6Var) {
        Object objA;
        sf2 sf2Var = this.b;
        gl6 gl6Var = gl6.m;
        return (((Boolean) sf2Var.invoke(gl6Var)).booleanValue() && (objA = a(this, gl6Var, this.e, uy6Var)) == vz0.i) ? objA : Unit.a;
    }

    public final Object c(uy6 uy6Var) {
        Object objA;
        sf2 sf2Var = this.b;
        gl6 gl6Var = gl6.i;
        return (((Boolean) sf2Var.invoke(gl6Var)).booleanValue() && (objA = a(this, gl6Var, this.f, uy6Var)) == vz0.i) ? objA : Unit.a;
    }

    public final boolean d() {
        return this.d.g.getValue() != gl6.i;
    }

    public final Object e(uy6 uy6Var) {
        Object objA;
        if (this.a) {
            ed0.l("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
            return null;
        }
        sf2 sf2Var = this.b;
        gl6 gl6Var = gl6.n;
        return (((Boolean) sf2Var.invoke(gl6Var)).booleanValue() && (objA = a(this, gl6Var, this.f, uy6Var)) == vz0.i) ? objA : Unit.a;
    }

    public final Object f(uy6 uy6Var) {
        Object objA;
        Map map = this.d.d().a;
        gl6 gl6Var = gl6.n;
        if (!map.containsKey(gl6Var)) {
            gl6Var = gl6.m;
        }
        return (((Boolean) this.b.invoke(gl6Var)).booleanValue() && (objA = a(this, gl6Var, this.e, uy6Var)) == vz0.i) ? objA : Unit.a;
    }
}
