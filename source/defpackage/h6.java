package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h6 implements Closeable, uz0, c96 {
    private volatile boolean closed;
    public final SelectorProvider i;
    private volatile boolean inSelect;
    public int m;
    public int n;
    public final AtomicLong o;
    public final d6 p;
    private volatile fh1 parentCancellationHandler;
    public final vs3 q;
    public final lz0 r;
    private volatile Selector selectorRef;

    public h6(nz0 nz0Var) {
        SelectorProvider selectorProviderProvider = SelectorProvider.provider();
        selectorProviderProvider.getClass();
        this.i = selectorProviderProvider;
        this.o = new AtomicLong();
        byte b = 0;
        this.p = new d6((byte) 0);
        this.q = new vs3();
        this.r = kh7.G(nz0Var, new qz0("selector"));
        fc3 fc3Var = (fc3) nz0Var.T(yr1.v);
        cy0 cy0Var = null;
        this.parentCancellationHandler = fc3Var != null ? fc3Var.n(new b0(this, (byte) 3), true, true) : null;
        ua3.Y(this, null, null, new c6(this, cy0Var, b), 3);
    }

    public static void j(h86 h86Var, Throwable th) {
        h86Var.getClass();
        y83 y83Var = h86Var.m;
        b86.m.getClass();
        for (b86 b86Var : b86.n) {
            b86Var.getClass();
            le0 le0Var = (le0) y83.a[b86Var.ordinal()].getAndSet(y83Var, null);
            if (le0Var != null) {
                le0Var.resumeWith(new dx5(th));
            }
        }
    }

    public static void n(AbstractSelector abstractSelector, Throwable th) {
        abstractSelector.getClass();
        if (th == null) {
            th = new vm4("Closed selector", (byte) 1);
        }
        Set<SelectionKey> setKeys = abstractSelector.keys();
        setKeys.getClass();
        for (SelectionKey selectionKey : setKeys) {
            try {
                if (selectionKey.isValid()) {
                    selectionKey.interestOps(0);
                }
            } catch (CancelledKeyException unused) {
            }
            Object objAttachment = selectionKey.attachment();
            h86 h86Var = objAttachment instanceof h86 ? (h86) objAttachment : null;
            if (h86Var != null) {
                j(h86Var, th);
            }
            selectionKey.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object B(vs3 vs3Var, dy0 dy0Var) {
        f6 f6Var;
        Object obj;
        vz0 vz0Var = vz0.i;
        if (dy0Var instanceof f6) {
            f6Var = (f6) dy0Var;
            int i = f6Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                f6Var.o = i - Integer.MIN_VALUE;
            } else {
                f6Var = new f6(this, dy0Var);
            }
        } else {
            f6Var = new f6(this, dy0Var);
        }
        Object obj2 = f6Var.m;
        int i2 = f6Var.o;
        if (i2 != 0) {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vs3Var = f6Var.i;
        }
        mt.R(obj2);
        do {
            h86 h86Var = (h86) vs3Var.d();
            if (h86Var != null) {
                return h86Var;
            }
            if (this.closed) {
                return null;
            }
            f6Var.i = vs3Var;
            f6Var.o = 1;
            d6 d6Var = this.p;
            if (!vs3Var.c() || this.closed) {
                obj = null;
            } else {
                AtomicReference atomicReference = d6Var.a;
                while (!atomicReference.compareAndSet(null, f6Var)) {
                    if (atomicReference.get() != null) {
                        ed0.l("Continuation is already set");
                        return null;
                    }
                }
                if (!vs3Var.c() || this.closed) {
                    AtomicReference atomicReference2 = d6Var.a;
                    while (true) {
                        if (atomicReference2.compareAndSet(f6Var, null)) {
                            obj = null;
                        } else if (atomicReference2.get() != f6Var) {
                        }
                    }
                }
                obj = vz0Var;
            }
            if (obj == null) {
                obj = Unit.a;
            }
        } while (obj != vz0Var);
        return vz0Var;
    }

    public final Object C(h86 h86Var, b86 b86Var, dy0 dy0Var) throws IOException {
        int iN = h86Var.n();
        byte b = b86Var.i;
        if (h86Var.i.get()) {
            gc2.k("Selectable is already closed");
            return null;
        }
        if ((iN & b) == 0) {
            throw new IllegalStateException(("Selectable is invalid state: " + iN + ", " + ((int) b)).toString());
        }
        me0 me0Var = new me0(1, zc1.I(dy0Var));
        me0Var.t();
        me0Var.v(d96.m);
        y83 y83Var = h86Var.m;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y83.a[b86Var.ordinal()];
        while (!atomicReferenceFieldUpdater.compareAndSet(y83Var, null, me0Var)) {
            if (atomicReferenceFieldUpdater.get(y83Var) != null) {
                throw new IllegalStateException(("Handler for " + b86Var.name() + " is already registered").toString());
            }
        }
        boolean z = me0Var.s() instanceof oe0;
        Unit unit = Unit.a;
        if (!z) {
            try {
                if (!this.q.a(h86Var)) {
                    if (h86Var.j().isOpen()) {
                        throw new ClosedSelectorException();
                    }
                    throw new ClosedChannelException();
                }
                cy0 cy0Var = (cy0) this.p.a.getAndSet(null);
                if (cy0Var != null) {
                    cy0Var.resumeWith(unit);
                }
                F();
            } catch (Throwable th) {
                j(h86Var, th);
            }
        }
        Object objR = me0Var.r();
        return objR == vz0.i ? objR : unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(Selector selector, dy0 dy0Var) throws IOException {
        g6 g6Var;
        int iSelectNow;
        if (dy0Var instanceof g6) {
            g6Var = (g6) dy0Var;
            int i = g6Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                g6Var.o = i - Integer.MIN_VALUE;
            } else {
                g6Var = new g6(this, dy0Var);
            }
        } else {
            g6Var = new g6(this, dy0Var);
        }
        Object obj = g6Var.m;
        vz0 vz0Var = vz0.i;
        int i2 = g6Var.o;
        if (i2 == 0) {
            mt.R(obj);
            this.inSelect = true;
            g6Var.i = selector;
            g6Var.o = 1;
            if (dj6.w(g6Var) == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            selector = g6Var.i;
            mt.R(obj);
        }
        if (this.o.get() == 0) {
            iSelectNow = selector.select(500L);
            this.inSelect = false;
        } else {
            this.inSelect = false;
            this.o.set(0L);
            iSelectNow = selector.selectNow();
        }
        return new Integer(iSelectNow);
    }

    public final void F() {
        Selector selector;
        if (this.o.incrementAndGet() == 1 && this.inSelect && (selector = this.selectorRef) != null) {
            selector.wakeup();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        fh1 fh1Var = this.parentCancellationHandler;
        if (fh1Var != null) {
            fh1Var.a();
        }
        this.parentCancellationHandler = null;
        this.closed = true;
        this.q.b();
        d6 d6Var = this.p;
        Unit unit = Unit.a;
        cy0 cy0Var = (cy0) d6Var.a.getAndSet(null);
        if (cy0Var == null) {
            F();
        } else {
            cy0Var.resumeWith(unit);
        }
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.r;
    }

    public final void h(Selector selector, h86 h86Var) {
        selector.getClass();
        try {
            SocketChannel socketChannelJ = h86Var.j();
            SelectionKey selectionKeyKeyFor = socketChannelJ.keyFor(selector);
            int iN = h86Var.n();
            if (selectionKeyKeyFor == null) {
                if (iN != 0) {
                    socketChannelJ.register(selector, iN, h86Var);
                }
            } else if (selectionKeyKeyFor.interestOps() != iN) {
                selectionKeyKeyFor.interestOps(iN);
            }
            if (iN != 0) {
                this.m++;
            }
        } catch (Throwable th) {
            SelectionKey selectionKeyKeyFor2 = h86Var.j().keyFor(selector);
            if (selectionKeyKeyFor2 != null) {
                selectionKeyKeyFor2.cancel();
            }
            j(h86Var, th);
        }
    }

    public final void r(Set set, Set set2) {
        le0 le0Var;
        int size = set.size();
        this.m = set2.size() - size;
        this.n = 0;
        if (size <= 0) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            SelectionKey selectionKey = (SelectionKey) it.next();
            selectionKey.getClass();
            try {
                int i = selectionKey.readyOps();
                int iInterestOps = selectionKey.interestOps();
                Object objAttachment = selectionKey.attachment();
                h86 h86Var = objAttachment instanceof h86 ? (h86) objAttachment : null;
                if (h86Var == null) {
                    selectionKey.cancel();
                    this.n++;
                } else {
                    y83 y83Var = h86Var.m;
                    b86.m.getClass();
                    int[] iArr = b86.o;
                    int length = iArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if ((iArr[i2] & i) != 0 && (le0Var = (le0) y83.a[i2].getAndSet(y83Var, null)) != null) {
                            le0Var.resumeWith(Unit.a);
                        }
                    }
                    int i3 = (~i) & iInterestOps;
                    if (i3 != iInterestOps) {
                        selectionKey.interestOps(i3);
                    }
                    if (i3 != 0) {
                        this.m++;
                    }
                }
            } catch (Throwable th) {
                selectionKey.cancel();
                this.n++;
                Object objAttachment2 = selectionKey.attachment();
                h86 h86Var2 = objAttachment2 instanceof h86 ? (h86) objAttachment2 : null;
                if (h86Var2 != null) {
                    j(h86Var2, th);
                    selectionKey.attach(null);
                }
            }
            it.remove();
        }
    }

    public final void w(wq6 wq6Var) {
        SelectionKey selectionKeyKeyFor;
        j(wq6Var, new ClosedChannelException());
        Selector selector = this.selectorRef;
        if (selector == null || (selectionKeyKeyFor = wq6Var.w.keyFor(selector)) == null) {
            return;
        }
        selectionKeyKeyFor.cancel();
        F();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e5 A[LOOP:1: B:21:0x0059->B:52:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x0061 A[EDGE_INSN: B:65:0x0061->B:23:0x0061 BREAK  A[LOOP:1: B:21:0x0059->B:52:0x00e5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007a -> B:19:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0094 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a2 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:65:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object x(defpackage.vs3 r8, java.nio.channels.spi.AbstractSelector r9, defpackage.dy0 r10) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6.x(vs3, java.nio.channels.spi.AbstractSelector, dy0):java.lang.Object");
    }
}
