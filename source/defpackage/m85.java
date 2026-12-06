package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m85 {
    public static final AtomicLong a;
    public static final Object b;
    public static final ArrayDeque c;
    public static final long d;
    public static volatile Boolean e;

    static {
        new AtomicLong();
        new AtomicLong();
        new AtomicLong();
        a = new AtomicLong();
        new AtomicLong();
        new AtomicLong();
        b = new Object();
        c = new ArrayDeque(96);
        d = SystemClock.elapsedRealtime();
    }

    public static void a(String str, String str2) {
        if (str2.length() > 220) {
            str2 = str2.substring(0, 220).concat("…");
        }
        synchronized (b) {
            try {
                ArrayDeque arrayDeque = c;
                if (arrayDeque.size() >= 96) {
                    arrayDeque.pollFirst();
                }
                arrayDeque.addLast(new xv3(SystemClock.elapsedRealtime(), str, str2));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ua3.m(e, Boolean.TRUE)) {
            Log.d("LastWaveAudio", "[" + str + "] " + str2);
        }
    }
}
