package androidx.compose.runtime.snapshots;

import defpackage.b65;
import defpackage.bq6;
import defpackage.cq6;
import defpackage.mq6;
import defpackage.mu6;
import defpackage.o90;
import defpackage.ou6;
import defpackage.ua3;
import defpackage.we3;
import defpackage.wp6;
import defpackage.z55;
import defpackage.zm2;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateMap implements mu6, Map, we3 {
    public mq6 i;
    public final cq6 m;
    public final cq6 n;
    public final cq6 o;

    public SnapshotStateMap() {
        z55 z55Var = z55.n;
        wp6 wp6VarH = bq6.h();
        mq6 mq6Var = new mq6(wp6VarH.g(), z55Var);
        if (!(wp6VarH instanceof zm2)) {
            mq6Var.b = new mq6(1L, z55Var);
        }
        this.i = mq6Var;
        this.m = new cq6(this, (byte) 0);
        this.n = new cq6(this, (byte) 1);
        this.o = new cq6(this, (byte) 2);
    }

    public static boolean c(mq6 mq6Var, int i, z55 z55Var) {
        boolean z;
        synchronized (o90.w) {
            int i2 = mq6Var.d;
            if (i2 == i) {
                mq6Var.c = z55Var;
                z = true;
                mq6Var.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.mu6
    public final ou6 a() {
        return this.i;
    }

    @Override // java.util.Map
    public final void clear() {
        wp6 wp6VarH;
        z55 z55Var = ((mq6) bq6.f(this.i)).c;
        z55 z55Var2 = z55.n;
        if (z55Var2 != z55Var) {
            mq6 mq6Var = this.i;
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                mq6 mq6Var2 = (mq6) bq6.w(mq6Var, this, wp6VarH);
                synchronized (o90.w) {
                    mq6Var2.c = z55Var2;
                    mq6Var2.d++;
                }
            }
            bq6.l(wp6VarH, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return d().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return d().c.containsValue(obj);
    }

    public final mq6 d() {
        return (mq6) bq6.s(this.i, this);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.m;
    }

    @Override // defpackage.mu6
    public final void f(ou6 ou6Var) {
        this.i = (mq6) ou6Var;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return d().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return d().c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.n;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        z55 z55Var;
        int i;
        Object objPut;
        wp6 wp6VarH;
        boolean zC;
        do {
            synchronized (o90.w) {
                mq6 mq6Var = (mq6) bq6.f(this.i);
                z55Var = mq6Var.c;
                i = mq6Var.d;
            }
            z55Var.getClass();
            b65 b65VarB = z55Var.b();
            objPut = b65VarB.put(obj, obj2);
            z55 z55VarB = b65VarB.b();
            if (ua3.m(z55VarB, z55Var)) {
                break;
            }
            mq6 mq6Var2 = this.i;
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zC = c((mq6) bq6.w(mq6Var2, this, wp6VarH), i, z55VarB);
            }
            bq6.l(wp6VarH, this);
        } while (!zC);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        z55 z55Var;
        int i;
        wp6 wp6VarH;
        boolean zC;
        do {
            synchronized (o90.w) {
                mq6 mq6Var = (mq6) bq6.f(this.i);
                z55Var = mq6Var.c;
                i = mq6Var.d;
            }
            z55Var.getClass();
            b65 b65VarB = z55Var.b();
            b65VarB.putAll(map);
            z55 z55VarB = b65VarB.b();
            if (ua3.m(z55VarB, z55Var)) {
                return;
            }
            mq6 mq6Var2 = this.i;
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zC = c((mq6) bq6.w(mq6Var2, this, wp6VarH), i, z55VarB);
            }
            bq6.l(wp6VarH, this);
        } while (!zC);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        z55 z55Var;
        int i;
        V vRemove;
        wp6 wp6VarH;
        boolean zC;
        do {
            synchronized (o90.w) {
                mq6 mq6Var = (mq6) bq6.f(this.i);
                z55Var = mq6Var.c;
                i = mq6Var.d;
            }
            z55Var.getClass();
            b65 b65VarB = z55Var.b();
            vRemove = b65VarB.remove(obj);
            z55 z55VarB = b65VarB.b();
            if (ua3.m(z55VarB, z55Var)) {
                break;
            }
            mq6 mq6Var2 = this.i;
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zC = c((mq6) bq6.w(mq6Var2, this, wp6VarH), i, z55VarB);
            }
            bq6.l(wp6VarH, this);
        } while (!zC);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        z55 z55Var = d().c;
        z55Var.getClass();
        return z55Var.m;
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((mq6) bq6.f(this.i)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.o;
    }
}
