package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rw0 extends t20 {
    public final ContentResolver p;
    public Uri q;
    public AssetFileDescriptor r;
    public FileInputStream s;
    public long t;
    public boolean u;

    public rw0(Context context) {
        super(false);
        this.p = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // defpackage.u31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r5 = this;
            r0 = 0
            r5.q = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.s     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.s = r0
            android.content.res.AssetFileDescriptor r3 = r5.r     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.r = r0
            boolean r0 = r5.u
            if (r0 == 0) goto L2b
            r5.u = r2
            r5.c()
        L2b:
            return
        L2c:
            qw0 r4 = new qw0     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.r = r0
            boolean r0 = r5.u
            if (r0 == 0) goto L3d
            r5.u = r2
            r5.c()
        L3d:
            throw r1
        L3e:
            qw0 r4 = new qw0     // Catch: java.lang.Throwable -> Le
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.s = r0
            android.content.res.AssetFileDescriptor r4 = r5.r     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.r = r0
            boolean r0 = r5.u
            if (r0 == 0) goto L5d
            r5.u = r2
            r5.c()
        L5d:
            throw r3
        L5e:
            qw0 r4 = new qw0     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.r = r0
            boolean r0 = r5.u
            if (r0 == 0) goto L6f
            r5.u = r2
            r5.c()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw0.close():void");
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) throws qw0 {
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        try {
            try {
                Uri uri = y31Var.a;
                long j = y31Var.g;
                long j2 = y31Var.f;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.q = uriNormalizeScheme;
                e();
                boolean zEquals = "content".equals(uriNormalizeScheme.getScheme());
                ContentResolver contentResolver = this.p;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.r = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i = 2000;
                    try {
                        throw new qw0(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e) {
                        e = e;
                        throw new qw0(e, e instanceof FileNotFoundException ? 2005 : i);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.s = fileInputStream;
                if (length != -1 && j2 > length) {
                    throw new qw0(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new qw0(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.t = -1L;
                        jPosition = -1;
                    } else {
                        jPosition = size - channel.position();
                        this.t = jPosition;
                        if (jPosition < 0) {
                            throw new qw0(null, 2008);
                        }
                    }
                } else {
                    jPosition = length - jSkip;
                    this.t = jPosition;
                    if (jPosition < 0) {
                        throw new qw0(null, 2008);
                    }
                }
                if (j != -1) {
                    this.t = jPosition == -1 ? j : Math.min(jPosition, j);
                }
                this.u = true;
                h(y31Var);
                return j != -1 ? j : this.t;
            } catch (IOException e2) {
                e = e2;
                i = 2000;
            }
        } catch (qw0 e3) {
            throw e3;
        }
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws qw0 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.t;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new qw0(e, 2000);
                }
            }
            FileInputStream fileInputStream = this.s;
            int i3 = nl7.a;
            int i4 = fileInputStream.read(bArr, i, i2);
            if (i4 != -1) {
                long j2 = this.t;
                if (j2 != -1) {
                    this.t = j2 - ((long) i4);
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
