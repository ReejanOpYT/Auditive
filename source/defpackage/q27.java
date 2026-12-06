package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q27 {
    public final s27 a;
    public final String b;
    public boolean c;
    public k27 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public q27(s27 s27Var, String str) {
        this.a = s27Var;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = ml7.a;
        synchronized (this.a) {
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final boolean b() {
        k27 k27Var = this.d;
        if (k27Var != null && k27Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((k27) arrayList.get(size)).b) {
                k27 k27Var2 = (k27) arrayList.get(size);
                s27 s27Var = s27.h;
                if (s27.i.isLoggable(Level.FINE)) {
                    pk6.i(k27Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(k27 k27Var, long j) {
        k27Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (e(k27Var, j, false)) {
                    this.a.c(this);
                }
            } else if (k27Var.b) {
                s27 s27Var = s27.h;
                if (s27.i.isLoggable(Level.FINE)) {
                    pk6.i(k27Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                s27 s27Var2 = s27.h;
                if (s27.i.isLoggable(Level.FINE)) {
                    pk6.i(k27Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a A[LOOP:0: B:23:0x0066->B:28:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007e A[EDGE_INSN: B:40:0x007e->B:30:0x007e BREAK  A[LOOP:0: B:23:0x0066->B:28:0x007a], SYNTHETIC] */
    public final boolean e(k27 k27Var, long j, boolean z) {
        Iterator it;
        int size;
        String strConcat;
        k27Var.getClass();
        q27 q27Var = k27Var.c;
        if (q27Var != this) {
            if (q27Var != null) {
                ed0.l("task is in multiple queues");
                return false;
            }
            k27Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(k27Var);
        if (iIndexOf == -1) {
            k27Var.d = j2;
            s27 s27Var = s27.h;
            if (s27.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(pk6.e(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(pk6.e(j2 - jNanoTime));
                }
                pk6.i(k27Var, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((k27) it.next()).d - jNanoTime > j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, k27Var);
            if (size == 0) {
                return true;
            }
        } else if (k27Var.d <= j2) {
            s27 s27Var2 = s27.h;
            if (s27.i.isLoggable(Level.FINE)) {
                pk6.i(k27Var, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            k27Var.d = j2;
            s27 s27Var3 = s27.h;
            if (s27.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(pk6.e(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(pk6.e(j2 - jNanoTime));
                }
                pk6.i(k27Var, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((k27) it.next()).d - jNanoTime > j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, k27Var);
            if (size == 0) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        byte[] bArr = ml7.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
