package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jf7 {
    public final pm4 a;
    public final jf7 b;
    public final String c;
    public final r35 d = jm6.k(c());
    public final r35 e = jm6.k(null);
    public final r35 f = jm6.k(new ff7(c(), c()));
    public final p35 g = new p35(0);
    public final p35 h = new p35(Long.MIN_VALUE);
    public final r35 i;
    public final SnapshotStateList j;
    public final SnapshotStateList k;
    public final r35 l;

    public jf7(pm4 pm4Var, jf7 jf7Var, String str) {
        this.a = pm4Var;
        this.b = jf7Var;
        this.c = str;
        Boolean bool = Boolean.FALSE;
        this.i = jm6.k(bool);
        this.j = new SnapshotStateList();
        this.k = new SnapshotStateList();
        this.l = jm6.k(bool);
        jq6.b(new af7(this, (byte) 1));
    }

    public final void a(Object obj, ct0 ct0Var, int i) {
        int i2;
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? dh2Var.f(obj) : dh2Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= dh2Var.f(this) ? 32 : 16;
        }
        byte b = 0;
        if (!dh2Var.S(i2 & 1, (i2 & 19) != 18)) {
            dh2Var.V();
        } else if (g()) {
            dh2Var.b0(467722849);
            dh2Var.p(false);
        } else {
            dh2Var.b0(466062241);
            k(obj);
            int i3 = i2 & Token.ASSIGN_MOD;
            boolean z = i3 == 32;
            Object objP = dh2Var.P();
            b98 b98Var = bt0.a;
            if (z || objP == b98Var) {
                objP = jq6.b(new af7(this, b));
                dh2Var.l0(objP);
            }
            if (((Boolean) ((fu6) objP).getValue()).booleanValue()) {
                dh2Var.b0(466470356);
                Object objP2 = dh2Var.P();
                if (objP2 == b98Var) {
                    objP2 = ta3.w(dh2Var);
                    dh2Var.l0(objP2);
                }
                uz0 uz0Var = (uz0) objP2;
                boolean zH = dh2Var.h(uz0Var) | (i3 == 32);
                Object objP3 = dh2Var.P();
                if (zH || objP3 == b98Var) {
                    objP3 = new z95(uz0Var, this, (byte) 27);
                    dh2Var.l0(objP3);
                }
                ta3.e(uz0Var, this, (sf2) objP3, dh2Var);
                dh2Var.p(false);
            } else {
                dh2Var.b0(467712929);
                dh2Var.p(false);
            }
            dh2Var.p(false);
        }
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new wl((Object) this, obj, i, (byte) 14);
        }
    }

    public final long b() {
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((gf7) snapshotStateList.get(i)).u.k());
        }
        SnapshotStateList snapshotStateList2 = this.k;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((jf7) snapshotStateList2.get(i2)).b());
        }
        return jMax;
    }

    public final Object c() {
        return this.a.b.getValue();
    }

    public final boolean d() {
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((gf7) snapshotStateList.get(i)).getClass();
        }
        SnapshotStateList snapshotStateList2 = this.k;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((jf7) snapshotStateList2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        jf7 jf7Var = this.b;
        return jf7Var != null ? jf7Var.e() : this.g.k();
    }

    public final ef7 f() {
        return (ef7) this.f.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        pm4 pm4Var = this.a;
        r35 r35Var = pm4Var.a;
        p35 p35Var = this.h;
        if (p35Var.k() == Long.MIN_VALUE) {
            p35Var.l(j);
            pm4Var.a.setValue(Boolean.TRUE);
        } else if (!((Boolean) r35Var.getValue()).booleanValue()) {
            r35Var.setValue(Boolean.TRUE);
        }
        this.i.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            gf7 gf7Var = (gf7) snapshotStateList.get(i);
            r35 r35Var2 = gf7Var.p;
            r35 r35Var3 = gf7Var.p;
            if (!((Boolean) r35Var2.getValue()).booleanValue()) {
                long jB = z ? gf7Var.a().b() : j;
                gf7Var.f(gf7Var.a().f(jB));
                gf7Var.t = gf7Var.a().d(jB);
                if (gf7Var.a().e(jB)) {
                    r35Var3.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) r35Var3.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.k;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jf7 jf7Var = (jf7) snapshotStateList2.get(i2);
            if (!ua3.m(jf7Var.d.getValue(), jf7Var.c())) {
                jf7Var.h(j, z);
            }
            if (!ua3.m(jf7Var.d.getValue(), jf7Var.c())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.h.l(Long.MIN_VALUE);
        Object value = this.d.getValue();
        pm4 pm4Var = this.a;
        pm4Var.b.setValue(value);
        if (this.b == null) {
            this.g.l(0L);
        }
        pm4Var.a.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.k;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((jf7) snapshotStateList.get(i)).i();
        }
    }

    public final void j(Object obj, Object obj2) {
        this.h.l(Long.MIN_VALUE);
        pm4 pm4Var = this.a;
        pm4Var.a.setValue(Boolean.FALSE);
        boolean zG = g();
        r35 r35Var = this.d;
        if (!zG || !ua3.m(c(), obj) || !ua3.m(r35Var.getValue(), obj2)) {
            if (!ua3.m(c(), obj)) {
                pm4Var.b.setValue(obj);
            }
            r35Var.setValue(obj2);
            this.l.setValue(Boolean.TRUE);
            this.f.setValue(new ff7(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.k;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            jf7 jf7Var = (jf7) snapshotStateList.get(i);
            jf7Var.getClass();
            if (jf7Var.g()) {
                jf7Var.j(jf7Var.c(), jf7Var.d.getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((gf7) snapshotStateList2.get(i2)).d();
        }
    }

    public final void k(Object obj) {
        r35 r35Var = this.d;
        if (ua3.m(r35Var.getValue(), obj)) {
            return;
        }
        this.f.setValue(new ff7(r35Var.getValue(), obj));
        if (!ua3.m(c(), r35Var.getValue())) {
            this.a.b.setValue(r35Var.getValue());
        }
        r35Var.setValue(obj);
        if (this.h.k() == Long.MIN_VALUE) {
            this.i.setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((gf7) snapshotStateList.get(i)).q.l(-2.0f);
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((gf7) snapshotStateList.get(i)) + ", ";
        }
        return str;
    }
}
