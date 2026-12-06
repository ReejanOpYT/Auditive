package defpackage;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface yx {
    void A(boolean z);

    default void B(qz6 qz6Var) {
    }

    default void a() {
    }

    void b(p85 p85Var);

    p85 c();

    boolean d();

    void e();

    boolean f();

    void flush();

    void g(int i);

    default void h(int i, int i2) {
    }

    boolean i(pc2 pc2Var);

    int j(pc2 pc2Var);

    default lx k(pc2 pc2Var) {
        return lx.d;
    }

    default void l(int i) {
    }

    void m();

    long n(boolean z);

    void o();

    void p(pc2 pc2Var, int[] iArr);

    void q(tw twVar);

    void r(vx vxVar);

    void reset();

    void s();

    default void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
    }

    void t(float f);

    default void u(dc5 dc5Var) {
    }

    void v();

    void w(r00 r00Var);

    void x();

    boolean y(ByteBuffer byteBuffer, long j, int i);

    default void z() {
    }
}
