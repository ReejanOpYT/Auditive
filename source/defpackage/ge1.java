package defpackage;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ge1 {
    public static final fe1 Companion = new fe1();
    public AudioTrack a;
    public int c;
    public int d;
    public ByteBuffer e;
    public ByteBuffer f;
    public long g;
    public long h;
    public long i;
    public volatile boolean j;
    public volatile Integer k;
    public int b = -1;
    public final ee1 l = new AudioRouting.OnRoutingChangedListener() { // from class: ee1
        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public final void onRoutingChanged(AudioRouting audioRouting) {
            Object dx5Var;
            ge1 ge1Var = this.a;
            try {
                AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
                dx5Var = routedDevice != null ? Integer.valueOf(routedDevice.getId()) : null;
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            Integer num = (Integer) (dx5Var instanceof dx5 ? null : dx5Var);
            Integer num2 = ge1Var.k;
            ge1Var.k = num;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                if (num != null && num.intValue() == iIntValue) {
                    return;
                }
                Log.i("DirectTrack", "rerouted " + num2 + " -> " + num + ": direct status must be re-verified");
                ge1Var.j = true;
            }
        }
    };

    /* JADX WARN: Type inference failed for: r1v2, types: [ee1] */
    public ge1(AudioAttributes audioAttributes) {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    public final boolean a() {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            ByteBuffer byteBuffer = this.e;
            if (byteBuffer == null) {
                return true;
            }
            if (byteBuffer.hasRemaining()) {
                int iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
                if (iWrite < 0) {
                    Log.w("DirectTrack", "AudioTrack write error " + iWrite);
                    if (iWrite == -6) {
                        this.j = true;
                        return false;
                    }
                } else {
                    this.g += (long) iWrite;
                    if (!byteBuffer.hasRemaining()) {
                        this.e = null;
                        return true;
                    }
                }
            } else if (!byteBuffer.hasRemaining()) {
                this.e = null;
                return true;
            }
        }
        return false;
    }

    public final void b() {
        Object dx5Var;
        AudioTrack audioTrack = this.a;
        if (audioTrack == null) {
            return;
        }
        try {
            dx5Var = Boolean.valueOf(audioTrack.getPlayState() == 3);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Object obj = Boolean.FALSE;
        if (dx5Var instanceof dx5) {
            dx5Var = obj;
        }
        boolean zBooleanValue = ((Boolean) dx5Var).booleanValue();
        try {
            audioTrack.pause();
        } catch (Throwable unused) {
        }
        try {
            audioTrack.flush();
        } catch (Throwable unused2) {
        }
        this.e = null;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        if (zBooleanValue) {
            try {
                audioTrack.play();
            } catch (Throwable unused3) {
            }
        }
    }

    public final long c() {
        Object dx5Var;
        AudioTrack audioTrack = this.a;
        if (audioTrack == null) {
            return 0L;
        }
        try {
            dx5Var = Long.valueOf(((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Object objValueOf = Long.valueOf(this.h);
        if (dx5Var instanceof dx5) {
            dx5Var = objValueOf;
        }
        long jLongValue = ((Number) dx5Var).longValue();
        if (jLongValue < this.h) {
            this.i += 4294967296L;
        }
        this.h = jLongValue;
        return this.i + jLongValue;
    }

    public final void d() {
        AudioTrack audioTrack = this.a;
        this.a = null;
        this.e = null;
        if (audioTrack != null) {
            try {
                audioTrack.removeOnRoutingChangedListener(this.l);
            } catch (Throwable unused) {
            }
            try {
                audioTrack.pause();
            } catch (Throwable unused2) {
            }
            try {
                audioTrack.flush();
            } catch (Throwable unused3) {
            }
            try {
                audioTrack.release();
            } catch (Throwable unused4) {
            }
        }
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
    }
}
