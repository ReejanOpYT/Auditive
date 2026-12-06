package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class us3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(us3.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m;
    public static final /* synthetic */ AtomicReferenceFieldUpdater n;
    public static final /* synthetic */ long o;
    public static final /* synthetic */ long p;
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object removedRef = null;

    static {
        Unsafe unsafe = ur.a;
        o = unsafe.objectFieldOffset(us3.class.getDeclaredField("_next"));
        m = AtomicReferenceFieldUpdater.newUpdater(us3.class, Object.class, "_prev");
        p = unsafe.objectFieldOffset(us3.class.getDeclaredField("_prev"));
        n = AtomicReferenceFieldUpdater.newUpdater(us3.class, Object.class, "removedRef");
    }

    public void a() {
        Unsafe unsafe;
        long j;
        Object obj;
        Unsafe unsafe2;
        long j2;
        us3 us3VarT;
        Unsafe unsafe3;
        long j3;
        while (true) {
            Object obj2 = this._next;
            if ((obj2 instanceof wu5) || obj2 == this) {
                return;
            }
            obj2.getClass();
            us3 us3Var = (us3) obj2;
            wu5 wu5Var = (wu5) us3Var.removedRef;
            if (wu5Var == null) {
                wu5Var = new wu5(us3Var);
                n.lazySet(us3Var, wu5Var);
            }
            wu5 wu5Var2 = wu5Var;
            do {
                unsafe = ur.a;
                j = o;
                if (unsafe.compareAndSwapObject(this, j, obj2, wu5Var2)) {
                    us3 us3VarD = d();
                    Object obj3 = this._next;
                    obj3.getClass();
                    us3 us3Var2 = us3VarD;
                    us3 us3Var3 = ((wu5) obj3).a;
                    loop2: while (true) {
                        us3 us3Var4 = null;
                        while (true) {
                            Object obj4 = us3Var3._next;
                            if (obj4 instanceof wu5) {
                                us3Var3.d();
                                us3Var3 = ((wu5) obj4).a;
                            } else {
                                obj = us3Var2._next;
                                if (obj instanceof wu5) {
                                    if (us3Var4 != null) {
                                        break;
                                    } else {
                                        us3VarT = nb1.T(us3Var2._prev);
                                    }
                                } else if (obj != this) {
                                    obj.getClass();
                                    us3VarT = (us3) obj;
                                    if (us3VarT == us3Var3) {
                                        break loop2;
                                    } else {
                                        us3Var4 = us3Var2;
                                    }
                                } else {
                                    do {
                                        unsafe3 = ur.a;
                                        j3 = o;
                                        us3 us3Var5 = us3Var3;
                                        if (unsafe3.compareAndSwapObject(us3Var2, j3, this, us3Var3)) {
                                            break loop2;
                                        } else {
                                            us3Var3 = us3Var5;
                                        }
                                    } while (unsafe3.getObjectVolatile(us3Var2, j3) == this);
                                }
                                us3Var2 = us3VarT;
                            }
                        }
                        us3Var2.d();
                        us3 us3Var6 = ((wu5) obj).a;
                        do {
                            unsafe2 = ur.a;
                            j2 = o;
                            if (unsafe2.compareAndSwapObject(us3Var4, j2, us3Var2, us3Var6)) {
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(us3Var4, j2) == us3Var2);
                        us3Var2 = us3Var4;
                    }
                    us3Var.c(nb1.T(this._prev));
                    return;
                }
            } while (unsafe.getObjectVolatile(this, j) == obj2);
        }
    }

    public final void b(nw1 nw1Var) {
        us3 us3Var;
        nw1 nw1Var2;
        Unsafe unsafe;
        long j;
        while (true) {
            Object obj = this._prev;
            if (!(obj instanceof wu5)) {
                obj.getClass();
                us3 us3Var2 = (us3) obj;
                if (us3Var2._next != this) {
                    this.c(us3Var2);
                }
            }
            us3 us3Var3 = (us3) obj;
            m.lazySet(nw1Var, us3Var3);
            i.lazySet(nw1Var, this);
            while (true) {
                Unsafe unsafe2 = ur.a;
                long j2 = o;
                us3Var = this;
                nw1Var2 = nw1Var;
                if (unsafe2.compareAndSwapObject(us3Var3, j2, us3Var, nw1Var2)) {
                    break;
                }
                if (unsafe2.getObjectVolatile(us3Var3, j2) != us3Var) {
                    this = us3Var;
                    nw1Var = nw1Var2;
                    break;
                } else {
                    this = us3Var;
                    nw1Var = nw1Var2;
                }
            }
        }
        while (true) {
            Object obj2 = us3Var._prev;
            if ((obj2 instanceof wu5) || nw1Var2._next != us3Var) {
                return;
            }
            do {
                nw1 nw1Var3 = nw1Var2;
                us3 us3Var4 = us3Var;
                unsafe = ur.a;
                j = p;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(us3Var4, j, obj2, nw1Var3);
                us3Var = us3Var4;
                nw1Var2 = nw1Var3;
                if (zCompareAndSwapObject) {
                    if (nw1Var2._next instanceof wu5) {
                        obj2.getClass();
                        us3Var.c((us3) obj2);
                        return;
                    }
                    return;
                }
            } while (unsafe.getObjectVolatile(us3Var, j) == obj2);
        }
    }

    public final void c(us3 us3Var) {
        us3 us3Var2;
        us3 us3Var3;
        us3 us3VarT = us3Var;
        us3 us3Var4 = null;
        while (true) {
            Object obj = us3VarT._next;
            if (obj == null) {
                return;
            }
            if (!(obj instanceof wu5)) {
                us3 us3Var5 = us3Var4;
                us3 us3Var6 = us3VarT;
                Object obj2 = this._prev;
                if (obj2 instanceof wu5) {
                    return;
                }
                if (obj != this) {
                    obj.getClass();
                    us3VarT = (us3) obj;
                    us3Var4 = us3Var6;
                } else {
                    if (obj2 == us3Var6) {
                        return;
                    }
                    while (true) {
                        Unsafe unsafe = ur.a;
                        long j = p;
                        us3Var3 = this;
                        boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(us3Var3, j, obj2, us3Var6);
                        Object obj3 = obj2;
                        us3VarT = us3Var6;
                        if (zCompareAndSwapObject) {
                            if (us3VarT._prev instanceof wu5) {
                                break;
                            } else {
                                return;
                            }
                        } else {
                            if (unsafe.getObjectVolatile(us3Var3, j) != obj3) {
                                break;
                            }
                            this = us3Var3;
                            us3Var6 = us3VarT;
                            obj2 = obj3;
                        }
                    }
                    this = us3Var3;
                    us3Var4 = us3Var5;
                }
            } else if (us3Var4 != null) {
                us3VarT.d();
                us3 us3Var7 = ((wu5) obj).a;
                while (true) {
                    Unsafe unsafe2 = ur.a;
                    long j2 = o;
                    us3Var2 = us3Var4;
                    if (unsafe2.compareAndSwapObject(us3Var4, j2, us3VarT, us3Var7) || unsafe2.getObjectVolatile(us3Var2, j2) != us3VarT) {
                        break;
                    } else {
                        us3Var4 = us3Var2;
                    }
                }
                us3Var4 = null;
                us3VarT = us3Var2;
            } else {
                us3VarT = nb1.T(us3VarT._prev);
            }
        }
    }

    public final us3 d() {
        us3 us3VarT;
        us3 us3Var;
        while (true) {
            Object obj = this._prev;
            if (obj instanceof wu5) {
                return ((wu5) obj).a;
            }
            if (obj == this) {
                us3VarT = this;
                while (!(us3VarT instanceof ss3)) {
                    us3VarT = nb1.T(us3VarT._next);
                    if (us3VarT == this) {
                        ed0.l("Cannot loop to this while looking for list head");
                        return null;
                    }
                }
            } else {
                obj.getClass();
                us3VarT = (us3) obj;
            }
            wu5 wu5Var = (wu5) us3VarT.removedRef;
            if (wu5Var == null) {
                wu5Var = new wu5(us3VarT);
                n.lazySet(us3VarT, wu5Var);
            }
            wu5 wu5Var2 = wu5Var;
            while (true) {
                Unsafe unsafe = ur.a;
                long j = p;
                us3Var = this;
                if (unsafe.compareAndSwapObject(us3Var, j, obj, wu5Var2)) {
                    return (us3) obj;
                }
                if (unsafe.getObjectVolatile(us3Var, j) != obj) {
                    break;
                }
                this = us3Var;
            }
            this = us3Var;
        }
    }

    public final String toString() {
        return dt5.a(getClass()).c() + '@' + hashCode();
    }
}
