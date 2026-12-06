package defpackage;

import java.nio.charset.Charset;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ag3 {
    public static final byte[] a;
    public static final byte[] b;
    public static final byte[] c;
    public static final byte[] d;

    static {
        Charset charset = cj0.a;
        byte[] bytes = "master secret".getBytes(charset);
        bytes.getClass();
        a = bytes;
        byte[] bytes2 = "key expansion".getBytes(charset);
        bytes2.getClass();
        b = bytes2;
        byte[] bytes3 = "client finished".getBytes(charset);
        bytes3.getClass();
        c = bytes3;
        byte[] bytes4 = "server finished".getBytes(charset);
        bytes4.getClass();
        d = bytes4;
    }

    public static final SecretKeySpec a(wk0 wk0Var, byte[] bArr) {
        int i = wk0Var.p * 2;
        int i2 = wk0Var.o;
        return new SecretKeySpec(bArr, i + i2, i2, wv6.D0(wk0Var.e, "/"));
    }
}
