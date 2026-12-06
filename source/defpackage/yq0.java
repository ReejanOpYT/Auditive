package defpackage;

import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yq0 implements gg2, ig2, jg2, kg2, lg2, mg2, ng2, og2, rf2, tf2, vf2, wf2, xf2, yf2, zf2, ag2, bg2, dg2, eg2 {
    public final int i;
    public final boolean m;
    public Object n;
    public jr5 o;
    public ArrayList p;

    public yq0(int i, boolean z, Object obj) {
        this.i = i;
        this.m = z;
        this.n = obj;
    }

    public final Object a(int i, ct0 ct0Var) {
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(this.i);
        h(dh2Var);
        int iF = i | (dh2Var.f(this) ? u14.f(2, 0) : u14.f(1, 0));
        Object obj = this.n;
        obj.getClass();
        kh7.f(2, obj);
        Object objInvoke = ((gg2) obj).invoke(dh2Var, Integer.valueOf(iF));
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new xq0(2, this, yq0.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, (byte) 0);
        }
        return objInvoke;
    }

    public final Object c(Object obj, ct0 ct0Var, int i) {
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(this.i);
        h(dh2Var);
        byte b = 1;
        int iF = dh2Var.f(this) ? u14.f(2, 1) : u14.f(1, 1);
        Object obj2 = this.n;
        obj2.getClass();
        kh7.f(3, obj2);
        Object objInvoke = ((ig2) obj2).invoke(obj, dh2Var, Integer.valueOf(iF | i));
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new wl(this, obj, i, b);
        }
        return objInvoke;
    }

    public final Object d(final Object obj, final Boolean bool, final Object obj2, final Object obj3, final Object obj4, ct0 ct0Var, final int i) {
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(this.i);
        h(dh2Var);
        int iF = dh2Var.f(this) ? u14.f(2, 6) : u14.f(1, 6);
        Object obj5 = this.n;
        obj5.getClass();
        kh7.f(8, obj5);
        Object objI = ((ng2) obj5).i(obj, bool, obj2, obj3, obj4, dh2Var, Integer.valueOf(i | iF));
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new gg2() { // from class: wq0
                @Override // defpackage.gg2
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    this.i.d(obj, bool, obj2, obj3, obj4, (ct0) obj6, be1.t0(i) | 1);
                    return Unit.a;
                }
            };
        }
        return objI;
    }

    public final Object e(Object obj, Object obj2, ct0 ct0Var, int i) {
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(this.i);
        h(dh2Var);
        int iF = dh2Var.f(this) ? u14.f(2, 2) : u14.f(1, 2);
        Object obj3 = this.n;
        obj3.getClass();
        kh7.f(4, obj3);
        Object objG = ((jg2) obj3).g(obj, obj2, dh2Var, Integer.valueOf(iF | i));
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new th(this, obj, obj2, i);
        }
        return objG;
    }

    public final Object f(Object obj, Object obj2, Object obj3, ct0 ct0Var, int i) {
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(this.i);
        h(dh2Var);
        int iF = dh2Var.f(this) ? u14.f(2, 3) : u14.f(1, 3);
        Object obj4 = this.n;
        obj4.getClass();
        kh7.f(5, obj4);
        Object objJ = ((kg2) obj4).j(obj, obj2, obj3, dh2Var, Integer.valueOf(iF | i));
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new y9(this, obj, obj2, obj3, i);
        }
        return objJ;
    }

    @Override // defpackage.jg2
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4) {
        return e(obj, obj2, (ct0) obj3, ((Number) obj4).intValue());
    }

    public final void h(ct0 ct0Var) {
        jr5 jr5VarA;
        if (!this.m || (jr5VarA = ((dh2) ct0Var).A()) == null) {
            return;
        }
        jr5VarA.b |= 1;
        jr5 jr5Var = this.o;
        if (jr5Var == null || !jr5Var.a() || jr5Var == jr5VarA || ua3.m(jr5Var.c, jr5VarA.c)) {
            this.o = jr5VarA;
            return;
        }
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.p = arrayList2;
            arrayList2.add(jr5VarA);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jr5 jr5Var2 = (jr5) arrayList.get(i);
            if (jr5Var2 == null || !jr5Var2.a() || jr5Var2 == jr5VarA || ua3.m(jr5Var2.c, jr5VarA.c)) {
                arrayList.set(i, jr5VarA);
                return;
            }
        }
        arrayList.add(jr5VarA);
    }

    @Override // defpackage.ng2
    public final /* bridge */ /* synthetic */ Object i(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, dh2 dh2Var, Integer num) {
        return d(obj, bool, obj2, obj3, obj4, dh2Var, num.intValue());
    }

    @Override // defpackage.gg2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Number) obj2).intValue(), (ct0) obj);
    }

    @Override // defpackage.kg2
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return f(obj, obj2, obj3, (ct0) obj4, ((Number) obj5).intValue());
    }

    public final void k(hg2 hg2Var) {
        if (ua3.m(this.n, hg2Var)) {
            return;
        }
        boolean z = this.n == null;
        this.n = hg2Var;
        if (z || !this.m) {
            return;
        }
        jr5 jr5Var = this.o;
        if (jr5Var != null) {
            tt0 tt0Var = jr5Var.a;
            if (tt0Var != null) {
                tt0Var.s(jr5Var, null);
            }
            this.o = null;
        }
        ArrayList arrayList = this.p;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                jr5 jr5Var2 = (jr5) arrayList.get(i);
                tt0 tt0Var2 = jr5Var2.a;
                if (tt0Var2 != null) {
                    tt0Var2.s(jr5Var2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // defpackage.ig2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return c(obj, (ct0) obj2, ((Number) obj3).intValue());
    }
}
