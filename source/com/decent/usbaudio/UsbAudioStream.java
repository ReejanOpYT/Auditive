package com.decent.usbaudio;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UsbAudioStream {
    public static final /* synthetic */ int b = 0;
    public long a;

    static {
        System.loadLibrary("decent_usb_audio");
    }

    public UsbAudioStream(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        long jNativeUsbAudioCreate = nativeUsbAudioCreate(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11);
        this.a = jNativeUsbAudioCreate;
        if (jNativeUsbAudioCreate == 0) {
            Log.e("UsbAudioStream", "nativeUsbAudioCreate returned 0 — check logcat for native errors");
        }
    }

    private final native int nativeDrainUrbs(long j);

    private final native void nativeFlush(long j);

    private final native long nativeGetFramesWritten(long j);

    private final native boolean nativeIsRunning(long j);

    private final native void nativePump(long j);

    private final native long nativeUsbAudioCreate(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11);

    private final native void nativeUsbAudioDestroy(long j);

    private final native boolean nativeUsbAudioStart(long j);

    private final native void nativeUsbAudioStop(long j);

    private final native void nativeUsbAudioWrite(long j, float[] fArr);

    private final native void nativeUsbAudioWriteRaw(long j, byte[] bArr, int i);

    public static final native int nativeUsbSpeed(int i);

    public final void a() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        nativeDrainUrbs(j);
    }

    public final void b() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        nativeFlush(j);
    }

    public final long c() {
        long j = this.a;
        if (j != 0) {
            return nativeGetFramesWritten(j);
        }
        return 0L;
    }

    public final boolean d() {
        long j = this.a;
        return j != 0 && nativeIsRunning(j);
    }

    public final void e() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        nativePump(j);
    }

    public final void f() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        nativeUsbAudioDestroy(j);
        this.a = 0L;
        Log.i("UsbAudioStream", "UsbAudioStream released");
    }

    public final boolean g() {
        long j = this.a;
        if (j == 0) {
            return false;
        }
        return nativeUsbAudioStart(j);
    }

    public final void h() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        nativeUsbAudioStop(j);
    }

    public final void i(float[] fArr) {
        fArr.getClass();
        long j = this.a;
        if (j == 0) {
            return;
        }
        nativeUsbAudioWrite(j, fArr);
    }

    public final void j(int i, byte[] bArr) {
        int i2;
        bArr.getClass();
        long j = this.a;
        if (j == 0) {
            return;
        }
        if (i == 2) {
            i2 = 16;
        } else if (i == 21) {
            i2 = 24;
        } else if (i != 22) {
            return;
        } else {
            i2 = 32;
        }
        nativeUsbAudioWriteRaw(j, bArr, i2);
    }
}
