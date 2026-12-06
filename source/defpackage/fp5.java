package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fp5 extends t20 {
    public final Resources p;
    public final String q;
    public Uri r;
    public AssetFileDescriptor s;
    public FileInputStream t;
    public long u;
    public boolean v;

    public fp5(Context context) {
        super(false);
        this.p = context.getResources();
        this.q = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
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
            r5.r = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.t     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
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
            r5.t = r0
            android.content.res.AssetFileDescriptor r3 = r5.s     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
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
            r5.s = r0
            boolean r0 = r5.v
            if (r0 == 0) goto L2b
            r5.v = r2
            r5.c()
        L2b:
            return
        L2c:
            ep5 r4 = new ep5     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.s = r0
            boolean r0 = r5.v
            if (r0 == 0) goto L3d
            r5.v = r2
            r5.c()
        L3d:
            throw r1
        L3e:
            ep5 r4 = new ep5     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.t = r0
            android.content.res.AssetFileDescriptor r4 = r5.s     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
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
            r5.s = r0
            boolean r0 = r5.v
            if (r0 == 0) goto L5d
            r5.v = r2
            r5.c()
        L5d:
            throw r3
        L5e:
            ep5 r4 = new ep5     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.s = r0
            boolean r0 = r5.v
            if (r0 == 0) goto L6f
            r5.v = r2
            r5.c()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp5.close():void");
    }

    /* JADX WARN: Code duplicated, block: B:83:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.u31
    public final long f(y31 y31Var) throws ep5 {
        int identifier;
        long size;
        Uri uri = y31Var.a;
        long j = y31Var.g;
        long j2 = y31Var.f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        this.r = uriNormalizeScheme;
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Resources resources = this.p;
        if (zEquals) {
            try {
                String lastPathSegment = uriNormalizeScheme.getLastPathSegment();
                lastPathSegment.getClass();
                identifier = Integer.parseInt(lastPathSegment);
            } catch (NumberFormatException unused) {
                throw new ep5("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (TextUtils.equals("android.resource", uriNormalizeScheme.getScheme()) && uriNormalizeScheme.getPathSegments().size() == 1) {
                String lastPathSegment2 = uriNormalizeScheme.getLastPathSegment();
                lastPathSegment2.getClass();
                if (lastPathSegment2.matches("\\d+")) {
                    String lastPathSegment3 = uriNormalizeScheme.getLastPathSegment();
                    lastPathSegment3.getClass();
                    identifier = Integer.parseInt(lastPathSegment3);
                }
            }
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new ep5("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only rawresource and android.resource are supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String host = uriNormalizeScheme.getHost();
            identifier = resources.getIdentifier((TextUtils.isEmpty(host) ? VideoStream.RESOLUTION_UNKNOWN : oj5.l(host, ":")).concat(path), "raw", this.q);
            if (identifier == 0) {
                throw new ep5("Resource not found.", null, 2005);
            }
        }
        e();
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(identifier);
            this.s = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new ep5("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.t = fileInputStream;
            try {
                if (length != -1 && j2 > length) {
                    throw new ep5(null, null, 2008);
                }
                long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new ep5(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.u = -1L;
                        size = -1;
                    } else {
                        size = channel.size() - channel.position();
                        this.u = size;
                        if (size < 0) {
                            throw new ep5(null, null, 2008);
                        }
                    }
                } else {
                    size = length - jSkip;
                    this.u = size;
                    if (size < 0) {
                        throw new v31(2008);
                    }
                }
                if (j != -1) {
                    this.u = size == -1 ? j : Math.min(size, j);
                }
                this.v = true;
                h(y31Var);
                return j != -1 ? j : this.u;
            } catch (ep5 e) {
                throw e;
            } catch (IOException e2) {
                throw new ep5(null, e2, 2000);
            }
        } catch (Resources.NotFoundException e3) {
            throw new ep5(null, e3, 2005);
        }
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws ep5 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.u;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new ep5(null, e, 2000);
                }
            }
            FileInputStream fileInputStream = this.t;
            int i3 = nl7.a;
            int i4 = fileInputStream.read(bArr, i, i2);
            long j2 = this.u;
            if (i4 != -1) {
                if (j2 != -1) {
                    this.u = j2 - ((long) i4);
                }
                b(i4);
                return i4;
            }
            if (j2 != -1) {
                throw new ep5("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.r;
    }
}
