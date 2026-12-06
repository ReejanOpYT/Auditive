package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yp5 implements Cloneable {
    public final hw4 i;
    public final vn m;
    public final ap1 n;
    public final xp5 o;
    public final AtomicBoolean p;
    public Object q;
    public sw1 r;
    public bq5 s;
    public sc0 t;
    public boolean u;
    public boolean v;
    public boolean w;
    public volatile boolean x;
    public volatile sc0 y;
    public volatile bq5 z;

    public yp5(hw4 hw4Var, vn vnVar) {
        hw4Var.getClass();
        vnVar.getClass();
        this.i = hw4Var;
        this.m = vnVar;
        this.n = (ap1) hw4Var.m.i;
        hw4Var.p.getClass();
        xp5 xp5Var = new xp5(this);
        xp5Var.g(hw4Var.H);
        this.o = xp5Var;
        this.p = new AtomicBoolean();
        this.w = true;
    }

    public final void a(bq5 bq5Var) {
        byte[] bArr = ml7.a;
        if (this.s != null) {
            ed0.l("Check failed.");
        } else {
            this.s = bq5Var;
            bq5Var.p.add(new wp5(this, this.q));
        }
    }

    public final IOException b(IOException iOException) {
        IOException interruptedIOException;
        Socket socketI;
        byte[] bArr = ml7.a;
        bq5 bq5Var = this.s;
        if (bq5Var != null) {
            synchronized (bq5Var) {
                socketI = i();
            }
            if (this.s == null) {
                if (socketI != null) {
                    ml7.e(socketI);
                }
            } else if (socketI != null) {
                ed0.l("Check failed.");
                return null;
            }
        }
        if (this.o.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    public final void c(yd0 yd0Var) {
        vp5 vp5Var;
        if (!this.p.compareAndSet(false, true)) {
            ed0.l("Already Executed");
            return;
        }
        h75 h75Var = h75.a;
        this.q = h75.a.g();
        sg1 sg1Var = this.i.i;
        vp5 vp5Var2 = new vp5(this, yd0Var);
        sg1Var.getClass();
        synchronized (sg1Var) {
            sg1Var.d.add(vp5Var2);
            String str = ((zz2) this.m.b).d;
            Iterator it = sg1Var.e.iterator();
            do {
                if (!it.hasNext()) {
                    Iterator it2 = sg1Var.d.iterator();
                    do {
                        if (!it2.hasNext()) {
                            vp5Var = null;
                            break;
                        }
                        vp5Var = (vp5) it2.next();
                    } while (!ua3.m(((zz2) vp5Var.n.m.b).d, str));
                } else {
                    vp5Var = (vp5) it.next();
                }
            } while (!ua3.m(((zz2) vp5Var.n.m.b).d, str));
            if (vp5Var != null) {
                vp5Var2.m = vp5Var.m;
            }
        }
        sg1Var.c();
    }

    public final void cancel() {
        Socket socket;
        if (this.x) {
            return;
        }
        this.x = true;
        sc0 sc0Var = this.y;
        if (sc0Var != null) {
            ((rw1) sc0Var.o).cancel();
        }
        bq5 bq5Var = this.z;
        if (bq5Var == null || (socket = bq5Var.c) == null) {
            return;
        }
        ml7.e(socket);
    }

    public final Object clone() {
        return new yp5(this.i, this.m);
    }

    public final rw5 d() {
        if (!this.p.compareAndSet(false, true)) {
            ed0.l("Already Executed");
            return null;
        }
        this.o.h();
        h75 h75Var = h75.a;
        this.q = h75.a.g();
        try {
            sg1 sg1Var = this.i.i;
            synchronized (sg1Var) {
                sg1Var.f.add(this);
            }
            rw5 rw5VarF = f();
            sg1 sg1Var2 = this.i.i;
            sg1Var2.getClass();
            sg1Var2.a(sg1Var2.f, this);
            return rw5VarF;
        } catch (Throwable th) {
            sg1 sg1Var3 = this.i.i;
            sg1Var3.getClass();
            sg1Var3.a(sg1Var3.f, this);
            throw th;
        }
    }

    public final void e(boolean z) {
        sc0 sc0Var;
        synchronized (this) {
            if (!this.w) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (sc0Var = this.y) != null) {
            ((rw1) sc0Var.o).cancel();
            ((yp5) sc0Var.m).g(sc0Var, true, true, null);
        }
        this.t = null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007f  */
    public final rw5 f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        tn0.W(this.i.n, arrayList);
        arrayList.add(new w70(this.i));
        arrayList.add(new w70(this.i.u));
        byte b = 1;
        arrayList.add(new w70(this.i.v, b));
        arrayList.add(qu0.b);
        tn0.W(this.i.o, arrayList);
        arrayList.add(new qu0(b));
        vn vnVar = this.m;
        hw4 hw4Var = this.i;
        try {
            rw5 rw5VarB = new iq5(this, arrayList, 0, null, vnVar, hw4Var.I, hw4Var.J, hw4Var.K).b(this.m);
            if (this.x) {
                ml7.d(rw5VarB);
                throw new IOException("Canceled");
            }
            h(null);
            return rw5VarB;
        } catch (IOException e) {
            try {
                IOException iOExceptionH = h(e);
                iOExceptionH.getClass();
                throw iOExceptionH;
            } catch (Throwable th) {
                th = th;
                if (b == 0) {
                    h(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            b = 0;
            if (b == 0) {
                h(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:14:0x001a), top: B:53:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0024 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:14:0x001a), top: B:53:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0030  */
    public final IOException g(sc0 sc0Var, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        sc0Var.getClass();
        if (sc0Var.equals(this.y)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.u) {
                            if (z) {
                                this.u = false;
                            }
                            if (z2) {
                                this.v = false;
                            }
                            z5 = this.u;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.v) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.u = false;
                            }
                            if (z2) {
                                this.v = false;
                            }
                            z5 = this.u;
                            if (z5 || this.v) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.v && !this.w) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.y = null;
                bq5 bq5Var = this.s;
                if (bq5Var != null) {
                    synchronized (bq5Var) {
                        bq5Var.m++;
                    }
                }
            }
            if (z4) {
                return b(iOException);
            }
        }
        return iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.w) {
                this.w = false;
                if (!this.u && !this.v) {
                    z = true;
                }
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket i() {
        bq5 bq5Var = this.s;
        bq5Var.getClass();
        byte[] bArr = ml7.a;
        ArrayList arrayList = bq5Var.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (ua3.m(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            ed0.l("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.s = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        bq5Var.q = System.nanoTime();
        ap1 ap1Var = this.n;
        q27 q27Var = (q27) ap1Var.c;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) ap1Var.e;
        byte[] bArr2 = ml7.a;
        if (!bq5Var.j && ap1Var.a != 0) {
            q27Var.c((kg1) ap1Var.d, 0L);
            return null;
        }
        bq5Var.j = true;
        concurrentLinkedQueue.remove(bq5Var);
        if (concurrentLinkedQueue.isEmpty()) {
            q27Var.a();
        }
        Socket socket = bq5Var.d;
        socket.getClass();
        return socket;
    }
}
