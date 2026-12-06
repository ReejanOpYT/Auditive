package com.auditive.app.playback;

import android.util.Log;
import defpackage.bl0;
import defpackage.cy0;
import defpackage.ed0;
import defpackage.eo4;
import defpackage.jo4;
import defpackage.n91;
import defpackage.oo4;
import defpackage.s41;
import defpackage.sf2;
import defpackage.tv1;
import defpackage.ua3;
import defpackage.uz0;
import defpackage.ve6;
import defpackage.wg1;
import defpackage.zc1;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class NativeAudioEngine implements Closeable {
    public static final int $stable = 8;
    public static final float CLARITY_TRIM_MAX_DB = 12.0f;
    public static final jo4 Companion = new jo4();
    public static final int EQUALIZER_BAND_COUNT = 15;
    public static final String TAG = "NativeAudioEngine";
    private static final boolean libraryLoaded;
    private final Object handleLock;
    private volatile long nativeHandle;
    private volatile boolean systemFlattened;

    static {
        boolean z = false;
        try {
            System.loadLibrary("auditive_audio");
            z = true;
        } catch (LinkageError e) {
            Log.e(TAG, "Could not load native audio library", e);
        } catch (SecurityException e2) {
            Log.e(TAG, "Native audio loading was blocked", e2);
        }
        libraryLoaded = z;
    }

    public NativeAudioEngine(ve6 ve6Var, tv1 tv1Var, uz0 uz0Var) {
        ve6Var.getClass();
        tv1Var.getClass();
        uz0Var.getClass();
        this.handleLock = new Object();
        long jNativeCreate = 0;
        if (libraryLoaded) {
            try {
                jNativeCreate = nativeCreate();
            } catch (LinkageError e) {
                Log.e(TAG, "Native audio engine is unavailable; using Android audio", e);
            }
        }
        this.nativeHandle = jNativeCreate;
        if (isAvailable()) {
            n91 n91Var = wg1.a;
            cy0 cy0Var = null;
            ua3.Y(uz0Var, n91Var, null, new eo4(ve6Var, this, cy0Var, (byte) 0), 2);
            ua3.Y(uz0Var, n91Var, null, new eo4(ve6Var, this, cy0Var, (byte) 1), 2);
            ua3.Y(uz0Var, n91Var, null, new eo4(ve6Var, this, cy0Var, (byte) 2), 2);
            ua3.Y(uz0Var, n91Var, null, new s41((Object) tv1Var, (Object) this, cy0Var, (byte) 28), 2);
        }
    }

    private final native long nativeBufferedFrames(long j);

    private final native boolean nativeConfigureMediaProcessor(long j, int i, int i2, int i3);

    private final native long nativeCreate();

    private final native void nativeDestroy(long j);

    private final native int nativeFlushMediaProcessor(long j, ByteBuffer byteBuffer, int i, int i2);

    private final native void nativeFlushOutput(long j);

    private final native void nativeFlushResampler(long j);

    private final native boolean nativeIsBitPerfect(long j);

    private final native boolean nativeIsRunning(long j);

    private final native int nativeOutputSampleRate(long j);

    private final native int nativeProcessMediaPcm(long j, ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3, int i4, int i5);

    private final native long nativeRateAdaptationCount(long j);

    private final native long nativeRenderedFrames(long j);

    private final native int nativeRequestedSampleRate(long j);

    private final native void nativeResetMediaProcessor(long j);

    private final native void nativeSetBitPerfect(long j, boolean z);

    private final native void nativeSetClarityAtmosBypass(long j, boolean z);

    private final native void nativeSetClarityPreset(long j, int i);

    private final native void nativeSetClarityTrims(long j, float[] fArr);

    private final native void nativeSetClarityWet(long j, float f);

    private final native void nativeSetEqualizer(long j, boolean z, float[] fArr);

    private final native void nativeSetOutputVolume(long j, float f);

    private final native void nativeSetPlaying(long j, boolean z);

    private final native void nativeSetStudioMasterClarity(long j, boolean z);

    private final native boolean nativeStart(long j, int i);

    private final native void nativeStop(long j);

    private final native long nativeStreamOpenCount(long j);

    private final native long nativeStreamRestartCount(long j);

    private final native long nativeUnderrunCount(long j);

    private final native int nativeWritePcm(long j, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, int i5);

    private final native int nativeWriteProcessedPcm(long j, ByteBuffer byteBuffer, int i, int i2, int i3, int i4);

    public static /* synthetic */ boolean start$default(NativeAudioEngine nativeAudioEngine, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return nativeAudioEngine.start(i);
    }

    private final <T> T withHandle(T t, sf2 sf2Var) {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    t = (T) sf2Var.invoke(Long.valueOf(j));
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return t;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            this.nativeHandle = 0L;
            if (j != 0) {
                try {
                    nativeDestroy(j);
                } catch (LinkageError e) {
                    Log.e(TAG, "Could not release native audio engine", e);
                }
            }
        }
    }

    public final boolean configureMediaProcessor$LastWave_app_release(int i, int i2, int i3) {
        boolean zNativeConfigureMediaProcessor = false;
        if (i <= 0 || i2 <= 0) {
            ed0.j("Failed requirement.");
            return false;
        }
        if (1 > i3 || i3 >= 3) {
            ed0.j("Failed requirement.");
            return false;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    zNativeConfigureMediaProcessor = nativeConfigureMediaProcessor(j, i, i2, i3);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeConfigureMediaProcessor;
    }

    public final int flushMediaProcessor$LastWave_app_release(ByteBuffer byteBuffer, int i) {
        int iNativeFlushMediaProcessor;
        NativeAudioEngine nativeAudioEngine;
        byteBuffer.getClass();
        if (!byteBuffer.isDirect()) {
            ed0.j("Failed requirement.");
            return 0;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeFlushMediaProcessor = -1;
            if (j != 0) {
                try {
                    nativeAudioEngine = this;
                    try {
                        iNativeFlushMediaProcessor = nativeAudioEngine.nativeFlushMediaProcessor(j, byteBuffer, byteBuffer.position(), i);
                    } catch (LinkageError e) {
                        e = e;
                        LinkageError linkageError = e;
                        nativeAudioEngine.nativeHandle = 0L;
                        Log.e(TAG, "Native audio call failed; falling back to Android audio", linkageError);
                    }
                } catch (LinkageError e2) {
                    e = e2;
                    nativeAudioEngine = this;
                }
            }
        }
        return iNativeFlushMediaProcessor;
    }

    public final void flushOutput() {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeFlushOutput(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void flushResampler() {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeFlushResampler(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final long getBufferedFrames() {
        long jNativeBufferedFrames;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeBufferedFrames = 0;
            if (j != 0) {
                try {
                    jNativeBufferedFrames = nativeBufferedFrames(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeBufferedFrames;
    }

    public final int getOutputSampleRate() {
        int iNativeOutputSampleRate;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeOutputSampleRate = 0;
            if (j != 0) {
                try {
                    iNativeOutputSampleRate = nativeOutputSampleRate(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return iNativeOutputSampleRate;
    }

    public final long getRateAdaptationCount() {
        long jNativeRateAdaptationCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeRateAdaptationCount = 0;
            if (j != 0) {
                try {
                    jNativeRateAdaptationCount = nativeRateAdaptationCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeRateAdaptationCount;
    }

    public final long getRenderedFrames() {
        long jNativeRenderedFrames;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeRenderedFrames = 0;
            if (j != 0) {
                try {
                    jNativeRenderedFrames = nativeRenderedFrames(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeRenderedFrames;
    }

    public final int getRequestedSampleRate() {
        int iNativeRequestedSampleRate;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeRequestedSampleRate = 0;
            if (j != 0) {
                try {
                    iNativeRequestedSampleRate = nativeRequestedSampleRate(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return iNativeRequestedSampleRate;
    }

    public final long getStreamOpenCount() {
        long jNativeStreamOpenCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeStreamOpenCount = 0;
            if (j != 0) {
                try {
                    jNativeStreamOpenCount = nativeStreamOpenCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeStreamOpenCount;
    }

    public final long getStreamRestartCount() {
        long jNativeStreamRestartCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeStreamRestartCount = 0;
            if (j != 0) {
                try {
                    jNativeStreamRestartCount = nativeStreamRestartCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeStreamRestartCount;
    }

    public final boolean getSystemFlattened() {
        return this.systemFlattened;
    }

    public final long getUnderrunCount() {
        long jNativeUnderrunCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeUnderrunCount = 0;
            if (j != 0) {
                try {
                    jNativeUnderrunCount = nativeUnderrunCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeUnderrunCount;
    }

    public final boolean isAvailable() {
        return this.nativeHandle != 0;
    }

    public final boolean isBitPerfectActive() {
        boolean zNativeIsBitPerfect;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            zNativeIsBitPerfect = false;
            if (j != 0) {
                try {
                    zNativeIsBitPerfect = nativeIsBitPerfect(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeIsBitPerfect;
    }

    public final boolean isRunning() {
        boolean zNativeIsRunning;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            zNativeIsRunning = false;
            if (j != 0) {
                try {
                    zNativeIsRunning = nativeIsRunning(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeIsRunning;
    }

    public final int processMediaPcm$LastWave_app_release(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3, oo4 oo4Var, int i4) {
        int iNativeProcessMediaPcm;
        byteBuffer.getClass();
        byteBuffer2.getClass();
        oo4Var.getClass();
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect()) {
            ed0.j("Native PCM buffers must be direct");
            return 0;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeProcessMediaPcm = -1;
            if (j != 0) {
                try {
                    iNativeProcessMediaPcm = nativeProcessMediaPcm(j, byteBuffer, i, byteBuffer2, i2, i3, oo4Var.i, i4);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return iNativeProcessMediaPcm;
    }

    public final void resetMediaProcessor$LastWave_app_release() {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeResetMediaProcessor(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setBitPerfect(boolean z) {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetBitPerfect(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityAtmosBypass(boolean z) {
        if (this.systemFlattened) {
            return;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityAtmosBypass(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityPreset(bl0 bl0Var) {
        bl0Var.getClass();
        if (this.systemFlattened) {
            return;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityPreset(j, bl0Var.a);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityTrims(float[] fArr) {
        fArr.getClass();
        if (this.systemFlattened) {
            return;
        }
        if (fArr.length != 8) {
            ed0.j("Expected 8 clarity trims");
            return;
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            float f = fArr[i];
            fArr2[i] = Math.abs(f) <= Float.MAX_VALUE ? zc1.l(f, -12.0f, 12.0f) : 0.0f;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityTrims(j, fArr2);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityWet(float f) {
        if (this.systemFlattened) {
            return;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityWet(j, zc1.l(f, 0.0f, 1.0f));
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setEqualizer(boolean z, float[] fArr) {
        fArr.getClass();
        if (this.systemFlattened) {
            return;
        }
        if (fArr.length != 15) {
            ed0.j("Expected 15 equalizer bands");
            return;
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            float f = fArr[i];
            fArr2[i] = Math.abs(f) <= Float.MAX_VALUE ? zc1.l(f, -8.0f, 8.0f) : 0.0f;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetEqualizer(j, z, fArr2);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setOutputVolume$LastWave_app_release(float f) {
        synchronized (this.handleLock) {
            try {
                long j = this.nativeHandle;
                if (j != 0) {
                    try {
                        nativeSetOutputVolume(j, zc1.l(f, 0.0f, 1.0f));
                    } catch (LinkageError e) {
                        this.nativeHandle = 0L;
                        Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setPlaying$LastWave_app_release(boolean z) {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetPlaying(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setStudioMasterClarity(boolean z) {
        if (this.systemFlattened) {
            return;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetStudioMasterClarity(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setSystemFlattened(boolean z) {
        this.systemFlattened = z;
    }

    public final boolean start(int i) {
        boolean zNativeStart;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            zNativeStart = false;
            if (j != 0) {
                if (i < 0) {
                    i = 0;
                }
                try {
                    zNativeStart = nativeStart(j, i);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeStart;
    }

    public final void stop() {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeStop(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final int writePcm(ByteBuffer byteBuffer, int i, oo4 oo4Var, int i2, int i3) {
        byteBuffer.getClass();
        oo4Var.getClass();
        int iNativeWritePcm = 0;
        if (!byteBuffer.isDirect()) {
            ed0.j("NativeAudioEngine requires a direct ByteBuffer");
            return 0;
        }
        if (i3 != 1 && i3 != 2) {
            ed0.j("Only mono or stereo PCM is supported");
            return 0;
        }
        if (i2 <= 0) {
            ed0.j("inputSampleRate must be positive");
            return 0;
        }
        if (i < 0) {
            ed0.j("frameCount must not be negative");
            return 0;
        }
        if (((long) i) * ((long) i3) * ((long) oo4Var.m) > byteBuffer.remaining()) {
            ed0.j("PCM buffer is too small");
            return 0;
        }
        if (i == 0) {
            return 0;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    iNativeWritePcm = nativeWritePcm(j, byteBuffer, byteBuffer.position(), i, oo4Var.i, i2, i3);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        if (iNativeWritePcm > 0) {
            byteBuffer.position((iNativeWritePcm * i3 * oo4Var.m) + byteBuffer.position());
        }
        return iNativeWritePcm;
    }

    public final int writeProcessedPcm$LastWave_app_release(ByteBuffer byteBuffer, int i, int i2, int i3) {
        byteBuffer.getClass();
        int iNativeWriteProcessedPcm = 0;
        if (!byteBuffer.isDirect()) {
            ed0.j("Processed PCM must use a direct ByteBuffer");
            return 0;
        }
        if (1 > i3 || i3 >= 3) {
            ed0.j("Failed requirement.");
            return 0;
        }
        if (i2 <= 0) {
            ed0.j("Failed requirement.");
            return 0;
        }
        if (i < 0) {
            ed0.j("Failed requirement.");
            return 0;
        }
        if (((long) i) * ((long) i3) * 4 > byteBuffer.remaining()) {
            ed0.j("Processed PCM buffer is too small");
            return 0;
        }
        if (i == 0) {
            return 0;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    iNativeWriteProcessedPcm = nativeWriteProcessedPcm(j, byteBuffer, byteBuffer.position(), i, i2, i3);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        if (iNativeWriteProcessedPcm > 0) {
            byteBuffer.position((iNativeWriteProcessedPcm * i3 * 4) + byteBuffer.position());
        }
        return iNativeWriteProcessedPcm;
    }
}
