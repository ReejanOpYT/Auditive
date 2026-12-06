package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uu extends t20 {
    public final AssetManager p;
    public Uri q;
    public InputStream r;
    public long s;
    public boolean t;

    public uu(Context context) {
        super(false);
        this.p = context.getAssets();
    }

    @Override // defpackage.u31
    public final void close() {
        this.q = null;
        try {
            try {
                InputStream inputStream = this.r;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.r = null;
                if (this.t) {
                    this.t = false;
                    c();
                }
            } catch (IOException e) {
                throw new tu(e, 2000);
            }
        } catch (Throwable th) {
            this.r = null;
            if (this.t) {
                this.t = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) throws tu {
        try {
            Uri uri = y31Var.a;
            long j = y31Var.f;
            this.q = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e();
            InputStream inputStreamOpen = this.p.open(path, 1);
            this.r = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new tu(null, 2008);
            }
            long j2 = y31Var.g;
            if (j2 != -1) {
                this.s = j2;
            } else {
                long jAvailable = this.r.available();
                this.s = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.s = -1L;
                }
            }
            this.t = true;
            h(y31Var);
            return this.s;
        } catch (tu e) {
            throw e;
        } catch (IOException e2) {
            throw new tu(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws tu {
        if (i2 == 0) {
            return 0;
        }
        long j = this.s;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new tu(e, 2000);
                }
            }
            InputStream inputStream = this.r;
            int i3 = nl7.a;
            int i4 = inputStream.read(bArr, i, i2);
            if (i4 != -1) {
                long j2 = this.s;
                if (j2 != -1) {
                    this.s = j2 - ((long) i4);
                }
                b(i4);
                return i4;
            }
        }
        return -1;
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.q;
    }
}
