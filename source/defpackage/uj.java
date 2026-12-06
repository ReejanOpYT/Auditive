package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uj {
    public final fh7 a;
    public final Object b;
    public final jl c;
    public final r35 d;
    public final r35 e;
    public final zm4 f;
    public final bt6 g;
    public final ol h;
    public final ol i;
    public final ol j;
    public final ol k;

    public uj(Object obj, fh7 fh7Var, Object obj2) {
        this.a = fh7Var;
        this.b = obj2;
        jl jlVar = new jl(fh7Var, obj, null, 60);
        this.c = jlVar;
        this.d = jm6.k(Boolean.FALSE);
        this.e = jm6.k(obj);
        this.f = new zm4();
        this.g = new bt6(obj2);
        ol olVar = jlVar.n;
        boolean z = olVar instanceof kl;
        ol olVar2 = z ? kh7.e : olVar instanceof ll ? kh7.f : olVar instanceof ml ? kh7.g : kh7.h;
        this.h = olVar2;
        ol olVar3 = z ? kh7.a : olVar instanceof ll ? kh7.b : olVar instanceof ml ? kh7.c : kh7.d;
        this.i = olVar3;
        this.j = olVar2;
        this.k = olVar3;
    }

    public static Object a(uj ujVar, Object obj, il ilVar, sf2 sf2Var, cy0 cy0Var, int i) {
        if ((i & 2) != 0) {
            ilVar = ujVar.g;
        }
        il ilVar2 = ilVar;
        Object objInvoke = ujVar.a.b.invoke(ujVar.c.n);
        if ((i & 8) != 0) {
            sf2Var = null;
        }
        sf2 sf2Var2 = sf2Var;
        Object objD = ujVar.d();
        fh7 fh7Var = ujVar.a;
        return zm4.a(ujVar.f, new rj(ujVar, objInvoke, new j27(ilVar2, fh7Var, objD, obj, (ol) fh7Var.a.invoke(objInvoke)), ujVar.c.o, sf2Var2, null), cy0Var);
    }

    public final Object b(Object obj) {
        ol olVar = this.h;
        ol olVar2 = this.j;
        boolean zM = ua3.m(olVar2, olVar);
        ol olVar3 = this.k;
        if (!zM || !ua3.m(olVar3, this.i)) {
            fh7 fh7Var = this.a;
            ol olVar4 = (ol) fh7Var.a.invoke(obj);
            int iB = olVar4.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (olVar4.a(i) < olVar2.a(i) || olVar4.a(i) > olVar3.a(i)) {
                    olVar4.e(i, zc1.l(olVar4.a(i), olVar2.a(i), olVar3.a(i)));
                    z = true;
                }
            }
            if (z) {
                return fh7Var.b.invoke(olVar4);
            }
        }
        return obj;
    }

    public final void c() {
        jl jlVar = this.c;
        jlVar.n.d();
        jlVar.o = Long.MIN_VALUE;
        this.d.setValue(Boolean.FALSE);
    }

    public final Object d() {
        return this.c.m.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final Object f(cy0 cy0Var, Object obj) {
        Object objA = zm4.a(this.f, new sj(this, obj, null, (byte) 0), cy0Var);
        return objA == vz0.i ? objA : Unit.a;
    }

    public final Object g(uy6 uy6Var) {
        Object objA = zm4.a(this.f, new kc0(this, null, (byte) 2), uy6Var);
        return objA == vz0.i ? objA : Unit.a;
    }

    public /* synthetic */ uj(Object obj, fh7 fh7Var, Object obj2, int i) {
        this(obj, fh7Var, (i & 4) != 0 ? null : obj2);
    }
}
