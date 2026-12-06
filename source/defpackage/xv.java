package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xv implements m34 {
    public final MediaCodec i;
    public final bw m;
    public final aw n;
    public boolean o;
    public byte p = 0;

    public xv(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2) {
        this.i = mediaCodec;
        this.m = new bw(handlerThread);
        this.n = new aw(mediaCodec, handlerThread2);
    }

    public static String b(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.m34
    public final ByteBuffer A(int i) {
        return this.i.getOutputBuffer(i);
    }

    @Override // defpackage.m34
    public final void a() {
        try {
            if (this.p == 1) {
                aw awVar = this.n;
                if (awVar.f) {
                    awVar.a();
                    awVar.b.quit();
                }
                awVar.f = false;
                bw bwVar = this.m;
                synchronized (bwVar.a) {
                    bwVar.l = true;
                    bwVar.b.quit();
                    bwVar.a();
                }
            }
            this.p = (byte) 2;
            if (this.o) {
                return;
            }
            this.i.release();
            this.o = true;
        } catch (Throwable th) {
            if (!this.o) {
                this.i.release();
                this.o = true;
            }
            throw th;
        }
    }

    public final void c(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        bw bwVar = this.m;
        HandlerThread handlerThread = bwVar.b;
        byte b = 0;
        l5.j(bwVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.i;
        mediaCodec.setCallback(bwVar, handler);
        bwVar.c = handler;
        rl6.e("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        rl6.i();
        aw awVar = this.n;
        HandlerThread handlerThread2 = awVar.b;
        if (!awVar.f) {
            handlerThread2.start();
            awVar.c = new yv(awVar, handlerThread2.getLooper(), b);
            awVar.f = true;
        }
        rl6.e("startCodec");
        mediaCodec.start();
        rl6.i();
        this.p = (byte) 1;
    }

    @Override // defpackage.m34
    public final void flush() {
        this.n.a();
        this.i.flush();
        bw bwVar = this.m;
        synchronized (bwVar.a) {
            bwVar.k++;
            Handler handler = bwVar.c;
            int i = nl7.a;
            handler.post(new e0(bwVar, (byte) 4));
        }
        this.i.start();
    }

    @Override // defpackage.m34
    public final MediaFormat j() {
        MediaFormat mediaFormat;
        bw bwVar = this.m;
        synchronized (bwVar.a) {
            try {
                mediaFormat = bwVar.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.m34
    public final void k(Bundle bundle) {
        this.i.setParameters(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m34
    public final void l(long j, int i, int i2, int i3) {
        aw awVar = this.n;
        RuntimeException runtimeException = (RuntimeException) awVar.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        zv zvVarB = aw.b();
        zvVarB.a = i;
        zvVarB.b = i2;
        zvVarB.d = j;
        zvVarB.e = i3;
        yv yvVar = awVar.c;
        int i4 = nl7.a;
        yvVar.obtainMessage(0, zvVarB).sendToTarget();
    }

    @Override // defpackage.m34
    public final void m(int i, long j) {
        this.i.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.m34
    public final int n() {
        RuntimeException runtimeException = (RuntimeException) this.n.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        bw bwVar = this.m;
        synchronized (bwVar.a) {
            try {
                IllegalStateException illegalStateException = bwVar.m;
                if (illegalStateException != null) {
                    bwVar.m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = bwVar.j;
                if (codecException != null) {
                    bwVar.j = null;
                    throw codecException;
                }
                int i = -1;
                if (bwVar.k > 0 || bwVar.l) {
                    return -1;
                }
                al0 al0Var = bwVar.d;
                int i2 = al0Var.a;
                int i3 = al0Var.b;
                if (!(i2 == i3)) {
                    if (i2 == i3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i = al0Var.c[i2];
                    al0Var.a = (i2 + 1) & al0Var.d;
                }
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m34
    public final void o(e44 e44Var, Handler handler) {
        this.i.setOnFrameRenderedListener(new vv(this, e44Var, (byte) 0), handler);
    }

    @Override // defpackage.m34
    public final int q(MediaCodec.BufferInfo bufferInfo) {
        RuntimeException runtimeException = (RuntimeException) this.n.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        bw bwVar = this.m;
        synchronized (bwVar.a) {
            try {
                IllegalStateException illegalStateException = bwVar.m;
                if (illegalStateException != null) {
                    bwVar.m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = bwVar.j;
                if (codecException != null) {
                    bwVar.j = null;
                    throw codecException;
                }
                if (bwVar.k > 0 || bwVar.l) {
                    return -1;
                }
                al0 al0Var = bwVar.e;
                int i = al0Var.a;
                int i2 = al0Var.b;
                if (i == i2) {
                    return -1;
                }
                if (i == i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i3 = al0Var.c[i];
                al0Var.a = al0Var.d & (i + 1);
                if (i3 >= 0) {
                    l5.k(bwVar.h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) bwVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    bwVar.h = (MediaFormat) bwVar.g.remove();
                }
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m34
    public final void r(int i, boolean z) {
        this.i.releaseOutputBuffer(i, z);
    }

    @Override // defpackage.m34
    public final void s(int i, e11 e11Var, long j) {
        aw awVar = this.n;
        RuntimeException runtimeException = (RuntimeException) awVar.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        zv zvVarB = aw.b();
        zvVarB.a = i;
        zvVarB.b = 0;
        zvVarB.d = j;
        zvVarB.e = (byte) 0;
        MediaCodec.CryptoInfo cryptoInfo = zvVarB.c;
        cryptoInfo.numSubSamples = e11Var.f;
        int[] iArr = e11Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = e11Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = e11Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = e11Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = e11Var.c;
        if (nl7.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(e11Var.g, e11Var.h));
        }
        awVar.c.obtainMessage(1, zvVarB).sendToTarget();
    }

    @Override // defpackage.m34
    public final void t(int i) {
        this.i.setVideoScalingMode(i);
    }

    @Override // defpackage.m34
    public final ByteBuffer y(int i) {
        return this.i.getInputBuffer(i);
    }

    @Override // defpackage.m34
    public final void z(Surface surface) {
        this.i.setOutputSurface(surface);
    }
}
