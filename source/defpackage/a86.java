package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a86 implements ge0, gq7 {
    public static final /* synthetic */ long q = ur.a.objectFieldOffset(a86.class.getDeclaredField("state$volatile"));
    public final lz0 i;
    public Object n;
    private volatile /* synthetic */ Object state$volatile = ta3.Q;
    public ArrayList m = new ArrayList(2);
    public int o = -1;
    public Object p = ta3.T;

    public a86(lz0 lz0Var) {
        this.i = lz0Var;
    }

    public static Object d(a86 a86Var, uy6 uy6Var) {
        return ur.a.getObjectVolatile(a86Var, q) instanceof y76 ? a86Var.c(uy6Var) : a86Var.e(uy6Var);
    }

    @Override // defpackage.ge0
    public final void a(Throwable th) {
        a86 a86Var;
        while (true) {
            Unsafe unsafe = ur.a;
            long j = q;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == ta3.R) {
                return;
            }
            oh1 oh1Var = ta3.S;
            while (true) {
                Unsafe unsafe2 = ur.a;
                a86Var = this;
                if (unsafe2.compareAndSwapObject(a86Var, q, objectVolatile, oh1Var)) {
                    ArrayList arrayList = a86Var.m;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((y76) it.next()).a();
                    }
                    a86Var.p = ta3.T;
                    a86Var.m = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(a86Var, j) != objectVolatile) {
                    break;
                } else {
                    this = a86Var;
                }
            }
            this = a86Var;
        }
    }

    @Override // defpackage.gq7
    public final void b(k76 k76Var, int i) {
        this.n = k76Var;
        this.o = i;
    }

    public final Object c(dy0 dy0Var) {
        Unsafe unsafe = ur.a;
        long j = q;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        y76 y76Var = (y76) objectVolatile;
        Object obj = y76Var.d;
        Object obj2 = this.p;
        ArrayList<y76> arrayList = this.m;
        if (arrayList != null) {
            for (y76 y76Var2 : arrayList) {
                if (y76Var2 != y76Var) {
                    y76Var2.a();
                }
            }
            ur.a.putObjectVolatile(this, j, ta3.R);
            this.p = ta3.T;
            this.m = null;
        }
        Object objInvoke = y76Var.c.invoke(y76Var.a, obj, obj2);
        hg2 hg2Var = y76Var.e;
        return obj == ta3.U ? ((sf2) hg2Var).invoke(dy0Var) : ((gg2) hg2Var).invoke(objInvoke, dy0Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object e(dy0 dy0Var) {
        z76 z76Var;
        Object obj;
        me0 me0Var;
        Unsafe unsafe;
        if (dy0Var instanceof z76) {
            z76Var = (z76) dy0Var;
            int i = z76Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z76Var.n = i - Integer.MIN_VALUE;
            } else {
                z76Var = new z76(this, dy0Var);
            }
        } else {
            z76Var = new z76(this, dy0Var);
        }
        z76 z76Var2 = z76Var;
        Object obj2 = z76Var2.i;
        int i2 = z76Var2.n;
        Object obj3 = vz0.i;
        if (i2 == 0) {
            mt.R(obj2);
            z76Var2.n = 1;
            me0 me0Var2 = new me0(1, zc1.I(z76Var2));
            me0Var2.t();
            loop0: while (true) {
                Unsafe unsafe2 = ur.a;
                long j = q;
                Object objectVolatile = unsafe2.getObjectVolatile(this, j);
                me0 me0Var3 = me0Var2;
                oh1 oh1Var = ta3.Q;
                obj = Unit.a;
                if (objectVolatile == oh1Var) {
                    me0 me0Var4 = me0Var3;
                    while (true) {
                        Unsafe unsafe3 = ur.a;
                        me0Var = me0Var4;
                        if (unsafe3.compareAndSwapObject(this, q, objectVolatile, me0Var4)) {
                            me0Var.w(this);
                            break loop0;
                        }
                        if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                            break;
                        }
                        me0Var4 = me0Var;
                    }
                    me0Var2 = me0Var;
                } else {
                    me0Var = me0Var3;
                    if (!(objectVolatile instanceof List)) {
                        if (!(objectVolatile instanceof y76)) {
                            lo0.m(objectVolatile, "unexpected state: ");
                            return null;
                        }
                        y76 y76Var = (y76) objectVolatile;
                        Object obj4 = this.p;
                        ig2 ig2Var = y76Var.f;
                        me0Var.m(obj, ig2Var != null ? (ig2) ig2Var.invoke(this, y76Var.d, obj4) : null);
                        break;
                    }
                    do {
                        unsafe = ur.a;
                        if (unsafe.compareAndSwapObject(this, q, objectVolatile, oh1Var)) {
                            Iterator it = ((Iterable) objectVolatile).iterator();
                            while (it.hasNext()) {
                                y76 y76VarF = f(it.next());
                                y76VarF.getClass();
                                y76VarF.g = null;
                                y76VarF.h = -1;
                                h(y76VarF, true);
                            }
                            break;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    me0Var2 = me0Var;
                }
            }
            Object objR = me0Var.r();
            if (objR == obj3) {
                obj = objR;
            }
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mt.R(obj2);
                return obj2;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj2);
        z76Var2.n = 2;
        Object objC = c(z76Var2);
        return objC == obj3 ? obj3 : objC;
    }

    public final y76 f(Object obj) {
        ArrayList arrayList = this.m;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((y76) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        y76 y76Var = (y76) obj2;
        if (y76Var != null) {
            return y76Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(je7 je7Var, gg2 gg2Var) {
        h(new y76(this, je7Var.i, (ig2) je7Var.m, (ig2) je7Var.n, null, (uy6) gg2Var, (ig2) je7Var.o), false);
    }

    public final void h(y76 y76Var, boolean z) {
        Object obj = y76Var.a;
        Unsafe unsafe = ur.a;
        long j = q;
        if (unsafe.getObjectVolatile(this, j) instanceof y76) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.m;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((y76) it.next()).a == obj) {
                        hs6.f(oj5.j(obj, "Cannot use select clauses on the same object: "));
                        return;
                    }
                }
            }
        }
        y76Var.b.invoke(obj, this, y76Var.d);
        if (this.p != ta3.T) {
            ur.a.putObjectVolatile(this, j, y76Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.m;
            arrayList2.getClass();
            arrayList2.add(y76Var);
        }
        y76Var.g = this.n;
        y76Var.h = this.o;
        this.n = null;
        this.o = -1;
    }

    public final int i(Object obj, Object obj2) {
        a86 a86Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = ur.a;
            long j = q;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof le0) {
                y76 y76VarF = this.f(obj);
                if (y76VarF != null) {
                    ig2 ig2Var = y76VarF.f;
                    ig2 ig2Var2 = ig2Var != null ? (ig2) ig2Var.invoke(this, y76VarF.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = ur.a;
                        a86Var = this;
                        if (unsafe4.compareAndSwapObject(a86Var, q, objectVolatile, y76VarF)) {
                            le0 le0Var = (le0) objectVolatile;
                            a86Var.p = obj2;
                            oh1 oh1VarD = le0Var.d(Unit.a, ig2Var2);
                            if (oh1VarD == null) {
                                a86Var.p = ta3.T;
                                return 2;
                            }
                            le0Var.q(oh1VarD);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(a86Var, j) != objectVolatile) {
                            break;
                        }
                        this = a86Var;
                    }
                } else {
                    continue;
                }
            } else {
                a86Var = this;
                if (ua3.m(objectVolatile, ta3.R) || (objectVolatile instanceof y76)) {
                    return 3;
                }
                if (ua3.m(objectVolatile, ta3.S)) {
                    return 2;
                }
                if (ua3.m(objectVolatile, ta3.Q)) {
                    List listD = o90.D(obj);
                    do {
                        unsafe2 = ur.a;
                        if (unsafe2.compareAndSwapObject(a86Var, q, objectVolatile, listD)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(a86Var, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        lo0.m(objectVolatile, "Unexpected state: ");
                        return 0;
                    }
                    ArrayList arrayListC0 = on0.C0((Collection) objectVolatile, obj);
                    do {
                        unsafe = ur.a;
                        if (unsafe.compareAndSwapObject(a86Var, q, objectVolatile, arrayListC0)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(a86Var, j) == objectVolatile);
                }
            }
            this = a86Var;
        }
    }
}
