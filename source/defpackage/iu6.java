package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlinx.coroutines.flow.MutableStateFlow;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iu6 extends w2 implements MutableStateFlow, r72, vg2 {
    public static final /* synthetic */ long q = ur.a.objectFieldOffset(iu6.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int p;

    public iu6(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.vg2
    public final r72 a(lz0 lz0Var, int i, v80 v80Var) {
        return (((i < 0 || i >= 2) && i != -2) || v80Var != v80.m) ? m35.o(this, lz0Var, i, v80Var) : this;
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow
    public final boolean c(Object obj, Object obj2) {
        oh1 oh1Var = fu4.l0;
        if (obj == null) {
            obj = oh1Var;
        }
        if (obj2 == null) {
            obj2 = oh1Var;
        }
        return j(obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d8 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006c, B:30:0x0076, B:33:0x007d, B:34:0x0081, B:36:0x0084, B:46:0x00a5, B:49:0x00b5, B:50:0x00d1, B:56:0x00e1, B:53:0x00d8, B:55:0x00de, B:38:0x008a, B:42:0x0091, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00d1->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b4 -> B:28:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.r72
    public final java.lang.Object collect(defpackage.s72 r14, defpackage.cy0 r15) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu6.collect(s72, cy0):java.lang.Object");
    }

    @Override // defpackage.w2
    public final x2 d() {
        return new ju6();
    }

    @Override // defpackage.nm4
    public final void e() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        setValue(obj);
        return Unit.a;
    }

    @Override // defpackage.nm4
    public final boolean f(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // defpackage.w2
    public final x2[] g() {
        return new ju6[2];
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow, defpackage.gu6
    public final Object getValue() {
        oh1 oh1Var = fu4.l0;
        Object objectVolatile = ur.a.getObjectVolatile(this, q);
        if (objectVolatile == oh1Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean j(Object obj, Object obj2) {
        int i;
        x2[] x2VarArr;
        oh1 oh1Var;
        synchronized (this) {
            Unsafe unsafe = ur.a;
            long j = q;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ua3.m(objectVolatile, obj)) {
                return false;
            }
            if (ua3.m(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.p;
            if ((i2 & 1) != 0) {
                this.p = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.p = i3;
            x2[] x2VarArr2 = this.i;
            while (true) {
                ju6[] ju6VarArr = (ju6[]) x2VarArr2;
                if (ju6VarArr != null) {
                    for (ju6 ju6Var : ju6VarArr) {
                        if (ju6Var != null) {
                            AtomicReference atomicReference = ju6Var.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 == null || obj3 == (oh1Var = ua3.L)) {
                                    break;
                                }
                                oh1 oh1Var2 = ua3.K;
                                if (obj3 != oh1Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, oh1Var2)) {
                                            ((me0) obj3).resumeWith(Unit.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, oh1Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.p;
                    if (i == i3) {
                        this.p = i3 + 1;
                        return true;
                    }
                    x2VarArr = this.i;
                }
                x2VarArr2 = x2VarArr;
                i3 = i;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow
    public final void setValue(Object obj) {
        if (obj == null) {
            obj = fu4.l0;
        }
        j(null, obj);
    }
}
