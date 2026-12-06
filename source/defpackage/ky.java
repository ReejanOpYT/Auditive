package defpackage;

import android.media.AudioTrack;
import com.metrolist.innertubex.sabr.SabrMediaStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ky {
    public final jy a;
    public byte b;
    public long c;
    public int d;
    public long e;
    public long f;

    public ky(AudioTrack audioTrack) {
        if (nl7.a >= 19) {
            this.a = new jy(audioTrack);
            a();
        } else {
            this.a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.a != null) {
            b(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        this.b = i;
        if (i == 0) {
            this.e = 0L;
            this.f = -1L;
            this.c = System.nanoTime() / 1000;
            this.d = SabrMediaStream.MAX_REQUEST_COUNT;
            return;
        }
        if (i == 1) {
            this.d = SabrMediaStream.MAX_REQUEST_COUNT;
            return;
        }
        if (i == 2 || i == 3) {
            this.d = 10000000;
        } else if (i == 4) {
            this.d = 500000;
        } else {
            lo0.i();
        }
    }
}
