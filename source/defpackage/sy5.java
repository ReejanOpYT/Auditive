package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.reflect.KClass;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sy5 {
    public static final qy5 Companion = new qy5();
    public jc0 a;
    public lz0 b;
    public Executor c;
    public qe7 d;
    public h61 e;
    public mb3 f;
    public boolean h;
    public final v63 g = new v63(new fg5(0, this, sy5.class, "onClosed", "onClosed()V", 0, 9));
    public final ThreadLocal i = new ThreadLocal();
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k = true;

    public final void a() {
        if (this.h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            ed0.l("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!l() || m() || this.i.get() == null) {
            return;
        }
        ed0.l("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        ke2 ke2VarJ = i().J();
        if (!ke2VarJ.w()) {
            cy0 cy0Var = null;
            tq6 tq6Var = new tq6((Object) h(), cy0Var, (byte) 22);
            Thread.interrupted();
            u14.F(mt1.i, new vp(tq6Var, cy0Var, (byte) 25));
        }
        if (ke2VarJ.i.isWriteAheadLoggingEnabled()) {
            ke2VarJ.e();
        } else {
            ke2VarJ.c();
        }
    }

    public List d(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(r04.J(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(nb1.u((KClass) entry.getKey()), entry.getValue());
        }
        return pt1.i;
    }

    public abstract mb3 e();

    public rz4 f() {
        throw new cu4(0);
    }

    public cy6 g(y41 y41Var) {
        throw new cu4(0);
    }

    public final mb3 h() {
        mb3 mb3Var = this.f;
        if (mb3Var != null) {
            return mb3Var;
        }
        ua3.s0("internalTracker");
        throw null;
    }

    public final cy6 i() {
        h61 h61Var = this.e;
        if (h61Var == null) {
            ua3.s0("connectionManager");
            throw null;
        }
        cy6 cy6VarD = h61Var.d();
        if (cy6VarD != null) {
            return cy6VarD;
        }
        ed0.l("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set j() {
        return on0.W0(new ArrayList(pn0.S(wt1.i, 10)));
    }

    public LinkedHashMap k() {
        int iJ = r04.J(pn0.S(wt1.i, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        return new LinkedHashMap(iJ);
    }

    public final boolean l() {
        h61 h61Var = this.e;
        if (h61Var != null) {
            return h61Var.d() != null;
        }
        ua3.s0("connectionManager");
        throw null;
    }

    public final boolean m() {
        return p() && i().J().w();
    }

    public final void n() {
        i().J().j();
        if (m()) {
            return;
        }
        mb3 mb3VarH = h();
        mb3VarH.b.c(mb3VarH.e, mb3VarH.f);
    }

    public final void o(uz5 uz5Var) {
        uz5Var.getClass();
        mb3 mb3VarH = h();
        lg7 lg7Var = mb3VarH.b;
        lg7Var.getClass();
        b06 b06VarB0 = uz5Var.b0("PRAGMA query_only");
        try {
            b06VarB0.Y();
            boolean z = b06VarB0.getLong(0) != 0;
            d18.t(b06VarB0, null);
            if (!z) {
                nc1.r(uz5Var, "PRAGMA temp_store = MEMORY");
                nc1.r(uz5Var, "PRAGMA recursive_triggers = 1");
                nc1.r(uz5Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (lg7Var.d) {
                    nc1.r(uz5Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    nc1.r(uz5Var, dw6.H("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", VideoStream.RESOLUTION_UNKNOWN));
                }
                eg1 eg1Var = lg7Var.h;
                ReentrantLock reentrantLock = (ReentrantLock) eg1Var.n;
                reentrantLock.lock();
                try {
                    eg1Var.i = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (mb3VarH.g) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                d18.t(b06VarB0, th2);
                throw th3;
            }
        }
    }

    public final boolean p() {
        h61 h61Var = this.e;
        if (h61Var == null) {
            ua3.s0("connectionManager");
            throw null;
        }
        ke2 ke2Var = (ke2) h61Var.g;
        if (ke2Var != null) {
            return ke2Var.i.isOpen();
        }
        return false;
    }

    public final void q() {
        i().J().B();
    }

    public final Object r(boolean z, gg2 gg2Var, dy0 dy0Var) {
        h61 h61Var = this.e;
        if (h61Var != null) {
            return ((zu0) h61Var.f).s(z, gg2Var, dy0Var);
        }
        ua3.s0("connectionManager");
        throw null;
    }
}
