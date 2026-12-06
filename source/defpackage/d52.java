package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d52 extends t20 {
    public RandomAccessFile p;
    public Uri q;
    public long r;
    public boolean s;

    @Override // defpackage.u31
    public final void close() {
        this.q = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.p;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.p = null;
                if (this.s) {
                    this.s = false;
                    c();
                }
            } catch (IOException e) {
                throw new c52(e, 2000);
            }
        } catch (Throwable th) {
            this.p = null;
            if (this.s) {
                this.s = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) throws c52 {
        Uri uri = y31Var.a;
        long j = y31Var.f;
        this.q = uri;
        e();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.p = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = y31Var.g;
                if (length == -1) {
                    length = this.p.length() - j;
                }
                this.r = length;
                if (length < 0) {
                    throw new c52(null, null, 2008);
                }
                this.s = true;
                h(y31Var);
                return this.r;
            } catch (IOException e) {
                throw new c52(e, 2000);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new c52(e2, (nl7.a < 21 || !b52.b(e2.getCause())) ? 2005 : 2006);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbU = g21.u("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbU.append(fragment);
            throw new c52(sbU.toString(), e2, 1004);
        } catch (SecurityException e3) {
            throw new c52(e3, 2006);
        } catch (RuntimeException e4) {
            throw new c52(e4, 2000);
        }
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws c52 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.r;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.p;
            int i3 = nl7.a;
            int i4 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i4 > 0) {
                this.r -= (long) i4;
                b(i4);
            }
            return i4;
        } catch (IOException e) {
            throw new c52(e, 2000);
        }
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.q;
    }
}
