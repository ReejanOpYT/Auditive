package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y31 {
    public static final /* synthetic */ int j = 0;
    public final Uri a;
    public final long b;
    public final byte c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final String h;
    public final int i;

    static {
        f54.a("media3.datasource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y31(Uri uri, long j2, int i, byte[] bArr, Map map, long j3, long j4, String str, int i2) {
        l5.f(j2 + j3 >= 0);
        l5.f(j3 >= 0);
        l5.f(j4 > 0 || j4 == -1);
        this.a = uri;
        this.b = j2;
        this.c = i;
        this.d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.f = j3;
        this.g = j4;
        this.h = str;
        this.i = i2;
    }

    public final x31 a() {
        x31 x31Var = new x31();
        x31Var.a = this.a;
        x31Var.b = this.b;
        x31Var.c = this.c;
        x31Var.d = this.d;
        x31Var.e = this.e;
        x31Var.f = this.f;
        x31Var.g = this.g;
        x31Var.h = this.h;
        x31Var.i = this.i;
        return x31Var;
    }

    public final y31 b(long j2) {
        long j3 = this.g;
        return c(j2, j3 != -1 ? j3 - j2 : -1L);
    }

    public final y31 c(long j2, long j3) {
        if (j2 == 0 && this.g == j3) {
            return this;
        }
        return new y31(this.a, this.b, this.c, this.d, this.e, this.f + j2, j3, this.h, this.i);
    }

    public final y31 d(Map map) {
        return new y31(this.a, this.b, this.c, this.d, map, this.f, this.g, this.h, this.i);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        byte b = this.c;
        if (b == 1) {
            str = "GET";
        } else if (b == 2) {
            str = "POST";
        } else {
            if (b != 3) {
                lo0.i();
                return null;
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(Stream.ID_UNKNOWN);
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        return gn4.n(this.i, "]", sb);
    }
}
