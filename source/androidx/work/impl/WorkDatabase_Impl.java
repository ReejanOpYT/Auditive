package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import defpackage.bp7;
import defpackage.cy6;
import defpackage.dx6;
import defpackage.eg1;
import defpackage.jk7;
import defpackage.m71;
import defpackage.mb3;
import defpackage.pb4;
import defpackage.q84;
import defpackage.vy5;
import defpackage.y41;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile jk7 l;
    public volatile m71 m;
    public volatile bp7 n;
    public volatile q84 o;
    public volatile bp7 p;
    public volatile q84 q;
    public volatile pb4 r;

    @Override // defpackage.sy5
    public final mb3 e() {
        return new mb3(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // defpackage.sy5
    public final cy6 g(y41 y41Var) {
        vy5 vy5Var = new vy5(y41Var, new dx6((Object) this, (byte) 20));
        Context context = y41Var.a;
        context.getClass();
        return y41Var.c.c(new eg1(context, y41Var.b, vy5Var, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final DependencyDao s() {
        m71 m71Var;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new m71(this);
                }
                m71Var = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m71Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final PreferenceDao t() {
        pb4 pb4Var;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new pb4(this);
                }
                pb4Var = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pb4Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final SystemIdInfoDao u() {
        q84 q84Var;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new q84(this, (byte) 22);
                }
                q84Var = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q84Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final WorkNameDao v() {
        bp7 bp7Var;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new bp7(this, (byte) 5);
                }
                bp7Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bp7Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final WorkProgressDao w() {
        q84 q84Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new q84(this, (byte) 27);
                }
                q84Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q84Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final WorkSpecDao x() {
        jk7 jk7Var;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new jk7(this);
                }
                jk7Var = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jk7Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final WorkTagDao y() {
        bp7 bp7Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new bp7(this, (byte) 6);
                }
                bp7Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bp7Var;
    }
}
