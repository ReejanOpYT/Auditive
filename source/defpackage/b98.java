package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Map;
import kotlin.time.Instant;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class b98 implements sa4, sb0, hx0, g45, l34, rq7, pm0, kz0 {
    public static final b98 m = new b98(0);
    public static final b98 n = new b98(1);
    public static final b98 o = new b98(2);
    public static final b98 p = new b98(3);
    public final /* synthetic */ byte i;

    public /* synthetic */ b98(byte b) {
        this.i = b;
    }

    public static l45 i(String str, boolean z) {
        str.getClass();
        zb0 zb0Var = e.a;
        t80 t80Var = new t80();
        t80Var.h0(str);
        return e.d(t80Var, z);
    }

    public static l45 j(File file) {
        String str = l45.m;
        String string = file.toString();
        string.getClass();
        return i(string, false);
    }

    @Override // defpackage.sa4
    public boolean D(t94 t94Var) {
        return false;
    }

    @Override // defpackage.sa4
    public void a(t94 t94Var, boolean z) {
    }

    @Override // defpackage.sb0
    public byte[] b(int i, byte[] bArr, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.rq7
    public p94 c(o94 o94Var) {
        return null;
    }

    @Override // defpackage.hx0
    public long d(long j, long j2) {
        float fO = kh7.o(j, j2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fO)) << 32) | (((long) Float.floatToRawIntBits(fO)) & 4294967295L);
        int i = o26.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.rq7
    public void e(int i) {
    }

    @Override // defpackage.l34
    public m34 f(k34 k34Var) {
        int i = nl7.a;
        if (i < 23 || i < 31) {
            return new h98((byte) 29).f(k34Var);
        }
        int iG = zb4.g(k34Var.c.w);
        dr7.t("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(nl7.D(iG)));
        return new v63(iG).f(k34Var);
    }

    @Override // defpackage.rq7
    public void g(o94 o94Var, Bitmap bitmap, Map map, int i) {
    }

    @Override // defpackage.pm0
    public Instant h() {
        Instant instant = Instant.n;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis / 1000;
        if ((jCurrentTimeMillis ^ 1000) < 0 && j * 1000 != jCurrentTimeMillis) {
            j--;
        }
        long j2 = jCurrentTimeMillis % 1000;
        int i = (int) ((j2 + (1000 & (((j2 ^ 1000) & ((-j2) | j2)) >> 63))) * 1000000);
        if (j < -31557014167219200L) {
            return Instant.n;
        }
        return j > 31556889864403199L ? Instant.o : i98.P(j, i);
    }

    public void k(View view, Rect rect) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @Override // defpackage.g45
    public Object o(Uri uri, w31 w31Var) {
        return Long.valueOf(nl7.M(new BufferedReader(new InputStreamReader(w31Var)).readLine()));
    }

    public String toString() {
        switch (this.i) {
            case 9:
                return "Empty";
            default:
                return super.toString();
        }
    }
}
