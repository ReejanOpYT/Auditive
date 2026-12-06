package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface m34 {
    ByteBuffer A(int i);

    void a();

    void flush();

    MediaFormat j();

    void k(Bundle bundle);

    void l(long j, int i, int i2, int i3);

    void m(int i, long j);

    int n();

    void o(e44 e44Var, Handler handler);

    int q(MediaCodec.BufferInfo bufferInfo);

    void r(int i, boolean z);

    void s(int i, e11 e11Var, long j);

    void t(int i);

    ByteBuffer y(int i);

    void z(Surface surface);
}
