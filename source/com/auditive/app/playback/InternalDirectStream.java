package com.auditive.app.playback;

import defpackage.ba3;
import defpackage.ca3;
import defpackage.dx5;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class InternalDirectStream implements AutoCloseable {
    public static final ba3 Companion = new ba3();
    public static final boolean m;
    public long i;

    static {
        Object dx5Var;
        try {
            System.loadLibrary("auditive_audio");
            dx5Var = Boolean.TRUE;
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Object obj = Boolean.FALSE;
        if (dx5Var instanceof dx5) {
            dx5Var = obj;
        }
        m = ((Boolean) dx5Var).booleanValue();
    }

    public InternalDirectStream() {
        Object dx5Var;
        long jLongValue = 0;
        if (m) {
            try {
                Companion.getClass();
                dx5Var = Long.valueOf(nativeCreate());
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            jLongValue = ((Number) (dx5Var instanceof dx5 ? 0L : dx5Var)).longValue();
        }
        this.i = jLongValue;
    }

    private static final native void nativeClose(long j);

    private static final native long[] nativeCounters(long j);

    private static final native long nativeCreate();

    private static final native void nativeDestroy(long j);

    private static final native void nativeFlush(long j);

    private static final native int[] nativeInfo(long j);

    private static final native int nativeOpen(long j, int i, int i2, int i3);

    private static final native boolean nativePause(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int[] nativeProbe(int i);

    private static final native boolean nativeStart(long j);

    private static final native int nativeWrite(long j, ByteBuffer byteBuffer, int i, int i2, int i3, int i4);

    @Override // java.lang.AutoCloseable
    public final void close() {
        long j = this.i;
        this.i = 0L;
        if (j != 0) {
            try {
                Companion.getClass();
                nativeDestroy(j);
            } catch (Throwable unused) {
            }
        }
    }

    public final void e() {
        long j = this.i;
        if (j != 0) {
            try {
                Companion.getClass();
                nativeClose(j);
            } catch (Throwable unused) {
            }
        }
    }

    public final void flush() {
        long j = this.i;
        if (j != 0) {
            try {
                Companion.getClass();
                nativeFlush(j);
            } catch (Throwable unused) {
            }
        }
    }

    public final long[] h() {
        Object dx5Var;
        long j = this.i;
        if (j == 0) {
            return new long[5];
        }
        try {
            Companion.getClass();
            dx5Var = nativeCounters(j);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        long[] jArr = new long[5];
        if (dx5Var instanceof dx5) {
            dx5Var = jArr;
        }
        return (long[]) dx5Var;
    }

    public final ca3 j() {
        Object dx5Var;
        int i;
        long j = this.i;
        if (j != 0) {
            try {
                Companion.getClass();
                dx5Var = nativeInfo(j);
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            if (dx5Var instanceof dx5) {
                dx5Var = null;
            }
            int[] iArr = (int[]) dx5Var;
            if (iArr != null && iArr.length >= 6 && (i = iArr[0]) > 0) {
                return new ca3(i, iArr[1], iArr[2], iArr[5] == 1, iArr[3], iArr[4]);
            }
        }
        return null;
    }

    public final int n(int i, int i2) {
        Object dx5Var;
        long j = this.i;
        if (j == 0) {
            return -7;
        }
        try {
            Companion.getClass();
            dx5Var = Integer.valueOf(nativeOpen(j, i, 2, i2));
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = -1;
        }
        return ((Number) dx5Var).intValue();
    }

    public final void r() {
        Object dx5Var;
        long j = this.i;
        if (j != 0) {
            try {
                Companion.getClass();
                dx5Var = Boolean.valueOf(nativePause(j));
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            Object obj = Boolean.FALSE;
            if (dx5Var instanceof dx5) {
                dx5Var = obj;
            }
        }
    }

    public final void w() {
        Object dx5Var;
        long j = this.i;
        if (j != 0) {
            try {
                Companion.getClass();
                dx5Var = Boolean.valueOf(nativeStart(j));
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            Object obj = Boolean.FALSE;
            if (dx5Var instanceof dx5) {
                dx5Var = obj;
            }
        }
    }

    public final int x(ByteBuffer byteBuffer, int i, int i2) {
        int iRemaining;
        ByteBuffer byteBuffer2;
        Object dx5Var;
        if (this.i != 0 && byteBuffer.isDirect()) {
            Companion.getClass();
            int iA = ba3.a(i) * i2;
            if (iA > 0 && (iRemaining = byteBuffer.remaining() / iA) > 0) {
                try {
                    byteBuffer2 = byteBuffer;
                    try {
                        dx5Var = Integer.valueOf(nativeWrite(this.i, byteBuffer2, byteBuffer.position(), iRemaining, i, i2));
                    } catch (Throwable th) {
                        th = th;
                        dx5Var = new dx5(th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteBuffer2 = byteBuffer;
                }
                if (dx5Var instanceof dx5) {
                    dx5Var = 0;
                }
                int iIntValue = ((Number) dx5Var).intValue();
                if (iIntValue > 0) {
                    byteBuffer2.position((iA * iIntValue) + byteBuffer2.position());
                }
                return iIntValue;
            }
        }
        return 0;
    }
}
