package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaDrmException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.time.Instant;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class i98 implements wa2, br, dr, sb0, kz0, tr2, yx1, l02, dx2, z34, jt4, v75, g46, zk6 {
    public static final i98 m = new i98(0);
    public static final i98 n = new i98(1);
    public static final i98 o = new i98(2);
    public static final i98 p = new i98(3);
    public final /* synthetic */ byte i;

    public /* synthetic */ i98(byte b) {
        this.i = b;
    }

    public static Instant P(long j, long j2) {
        long j3 = j2 / 1000000000;
        if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
            j3--;
        }
        long j4 = j + j3;
        if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
            return j > 0 ? Instant.o : Instant.n;
        }
        if (j4 < -31557014167219200L) {
            return Instant.n;
        }
        if (j4 > 31556889864403199L) {
            return Instant.o;
        }
        long j5 = j2 % 1000000000;
        return new Instant(j4, (int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)));
    }

    public static vk0 Q(String str) {
        vk0 vk0Var = new vk0(str);
        vk0.d.put(str, vk0Var);
        return vk0Var;
    }

    @Override // defpackage.z34
    public int A() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.yx1
    public void B(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.yx1
    public wx1 C(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    @Override // defpackage.yx1
    public int D() {
        return 1;
    }

    @Override // defpackage.dr
    public void E(jc1 jc1Var, int i, int[] iArr, int[] iArr2) {
        f18.C(i, iArr, iArr2, false);
    }

    @Override // defpackage.l02
    public ae7 F(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.l02
    public void H(b76 b76Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.tr2
    public g45 I() {
        return new sr2(pr2.n, null);
    }

    @Override // defpackage.z34
    public boolean J() {
        return false;
    }

    @Override // defpackage.yx1
    public boolean K(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    public List L(Executor executor) {
        return Collections.singletonList(new q61(executor));
    }

    public List M() {
        return Collections.EMPTY_LIST;
    }

    public String N(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    public synchronized vk0 O(String str) {
        vk0 vk0Var;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = vk0.d;
            vk0Var = (vk0) linkedHashMap.get(str);
            if (vk0Var == null) {
                if (dw6.K(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = dw6.K(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                vk0Var = (vk0) linkedHashMap.get(strConcat);
                if (vk0Var == null) {
                    vk0Var = new vk0(str);
                }
                linkedHashMap.put(str, vk0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return vk0Var;
    }

    public Object R(Method method, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean S(Method method) {
        return false;
    }

    @Override // defpackage.yx1
    public void a() {
    }

    @Override // defpackage.sb0
    public byte[] b(int i, byte[] bArr, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.br, defpackage.dr
    public float c() {
        return 0.0f;
    }

    @Override // defpackage.z34
    public MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // defpackage.jt4
    public boolean e(le4 le4Var) {
        return false;
    }

    @Override // defpackage.yx1
    public Map f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.jt4
    public int g() {
        return 8;
    }

    @Override // defpackage.dx2
    public pw getKey() {
        return gz2.c;
    }

    @Override // defpackage.jt4
    public boolean h(le4 le4Var) {
        return u14.v(ec1.M(nb1.J(le4Var), false));
    }

    @Override // defpackage.dx2
    public void i(Object obj, nw2 nw2Var) {
        gz2 gz2Var = (gz2) obj;
        gz2Var.getClass();
        nw2Var.o.f(dy2.m, new fz2(gz2Var, nw2Var, null));
    }

    @Override // defpackage.br
    public void j(jc1 jc1Var, int i, int[] iArr, th3 th3Var, int[] iArr2) {
        if (th3Var == th3.i) {
            f18.C(i, iArr, iArr2, false);
        } else {
            f18.C(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.yx1
    public xx1 k() {
        throw new IllegalStateException();
    }

    @Override // defpackage.jt4
    public void l(ki3 ki3Var, long j, xq2 xq2Var, int i, boolean z) {
        gt4 gt4Var = ki3Var.Q;
        kt4 kt4Var = gt4Var.d;
        bq4 bq4Var = kt4.g0;
        gt4Var.d.V0(kt4.m0, kt4Var.M0(j), xq2Var, 1, z);
    }

    @Override // defpackage.jt4
    public boolean m(xq2 xq2Var, ki3 ki3Var) {
        return false;
    }

    @Override // defpackage.tr2
    public g45 n(pr2 pr2Var, lr2 lr2Var) {
        return new sr2(pr2Var, lr2Var);
    }

    @Override // defpackage.zk6
    public r72 o(gu6 gu6Var) {
        return new w72();
    }

    @Override // defpackage.g46
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.g46
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // defpackage.z34
    public boolean p(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.yx1
    public fe2 q(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.yx1
    public byte[] r() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // defpackage.yx1
    public void s(d71 d71Var) {
    }

    @Override // defpackage.jt4
    public boolean t(ki3 ki3Var) {
        f96 f96VarY = ki3Var.y();
        boolean z = false;
        if (f96VarY != null && f96VarY.o) {
            z = true;
        }
        return !z;
    }

    public String toString() {
        switch (this.i) {
            case 5:
                return "Arrangement#SpaceBetween";
            case 27:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.dx2
    public Object u(sf2 sf2Var) {
        sf2Var.invoke(new h98((byte) 17));
        return new gz2();
    }

    @Override // defpackage.l02
    public void v() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.yx1
    public void w(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.yx1
    public void x(byte[] bArr) {
    }

    @Override // defpackage.yx1
    public byte[] y(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.z34
    public boolean z(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }
}
