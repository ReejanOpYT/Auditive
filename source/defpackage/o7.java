package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o7 implements u31 {
    public final u31 i;
    public final byte[] m;
    public final byte[] n;
    public CipherInputStream o;

    public o7(u31 u31Var, byte[] bArr, byte[] bArr2) {
        this.i = u31Var;
        this.m = bArr;
        this.n = bArr2;
    }

    @Override // defpackage.u31
    public final void close() {
        if (this.o != null) {
            this.o = null;
            this.i.close();
        }
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.m, "AES"), new IvParameterSpec(this.n));
                w31 w31Var = new w31(this.i, y31Var);
                this.o = new CipherInputStream(w31Var, cipher);
                if (w31Var.o) {
                    return -1L;
                }
                w31Var.i.f(w31Var.m);
                w31Var.o = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                gc2.m(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            gc2.m(e2);
            return 0L;
        }
    }

    @Override // defpackage.u31
    public final Map n() {
        return this.i.n();
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.o.getClass();
        int i3 = this.o.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.i.u();
    }

    @Override // defpackage.u31
    public final void w(n61 n61Var) {
        n61Var.getClass();
        this.i.w(n61Var);
    }
}
