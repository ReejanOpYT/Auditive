package androidx.media3.decoder.ffmpeg;

import defpackage.gm6;
import defpackage.hm6;
import defpackage.l5;
import defpackage.nl7;
import defpackage.o51;
import defpackage.pc2;
import defpackage.q51;
import defpackage.r42;
import defpackage.r51;
import defpackage.y35;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class FfmpegAudioDecoder extends gm6 {
    public final String o;
    public final byte[] p;
    public final int q;
    public final int r;
    public long s;
    public boolean t;
    public volatile int u;
    public volatile int v;

    public FfmpegAudioDecoder(int i, pc2 pc2Var, boolean z) throws r42 {
        byte[] bArr;
        byte[] bArrArray;
        super(new q51[16], new hm6[16]);
        if (!FfmpegLibrary.d()) {
            throw new r42("Failed to load decoder native libraries.");
        }
        String str = pc2Var.w;
        str.getClass();
        String strA = FfmpegLibrary.a(str);
        strA.getClass();
        this.o = strA;
        List list = pc2Var.y;
        switch (str) {
            case "audio/vorbis":
                byte[] bArr2 = (byte[]) list.get(0);
                byte[] bArr3 = (byte[]) list.get(1);
                byte[] bArr4 = new byte[bArr2.length + bArr3.length + 6];
                bArr4[0] = (byte) (bArr2.length >> 8);
                bArr4[1] = (byte) (bArr2.length & 255);
                System.arraycopy(bArr2, 0, bArr4, 2, bArr2.length);
                bArr4[bArr2.length + 2] = 0;
                bArr4[bArr2.length + 3] = 0;
                bArr4[bArr2.length + 4] = (byte) (bArr3.length >> 8);
                bArr4[bArr2.length + 5] = (byte) (bArr3.length & 255);
                System.arraycopy(bArr3, 0, bArr4, bArr2.length + 6, bArr3.length);
                bArr = bArr4;
                break;
            case "audio/mp4a-latm":
            case "audio/opus":
                bArrArray = (byte[]) list.get(0);
                bArr = bArrArray;
                break;
            case "audio/alac":
                byte[] bArr5 = (byte[]) list.get(0);
                int length = bArr5.length + 12;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
                byteBufferAllocate.putInt(length);
                byteBufferAllocate.putInt(1634492771);
                byteBufferAllocate.putInt(0);
                byteBufferAllocate.put(bArr5, 0, bArr5.length);
                bArrArray = byteBufferAllocate.array();
                bArr = bArrArray;
                break;
            default:
                bArrArray = null;
                bArr = bArrArray;
                break;
        }
        this.p = bArr;
        this.q = z ? 4 : 2;
        this.r = z ? 131072 : 65536;
        long jFfmpegInitialize = ffmpegInitialize(strA, bArr, z, pc2Var.K, pc2Var.J);
        this.s = jFfmpegInitialize;
        if (jFfmpegInitialize == 0) {
            throw new r42("Initialization failed.");
        }
        int i2 = this.g;
        q51[] q51VarArr = this.e;
        l5.j(i2 == q51VarArr.length);
        for (q51 q51Var : q51VarArr) {
            q51Var.q(i);
        }
    }

    private native int ffmpegDecode(long j, ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2);

    private native int ffmpegGetChannelCount(long j);

    private native int ffmpegGetSampleRate(long j);

    private native long ffmpegInitialize(String str, byte[] bArr, boolean z, int i, int i2);

    private native void ffmpegRelease(long j);

    private native long ffmpegReset(long j, byte[] bArr);

    @Override // defpackage.gm6, defpackage.k51
    public final void a() {
        super.a();
        ffmpegRelease(this.s);
        this.s = 0L;
    }

    @Override // defpackage.gm6
    public final q51 f() {
        return new q51(2, FfmpegLibrary.b());
    }

    @Override // defpackage.gm6
    public final r51 g() {
        return new hm6(new a(this));
    }

    @Override // defpackage.gm6
    public final o51 h(Throwable th) {
        return new r42("Unexpected decode error", th);
    }

    @Override // defpackage.gm6
    public final o51 i(q51 q51Var, r51 r51Var, boolean z) {
        hm6 hm6Var = (hm6) r51Var;
        if (z) {
            long jFfmpegReset = ffmpegReset(this.s, this.p);
            this.s = jFfmpegReset;
            if (jFfmpegReset == 0) {
                return new r42("Error resetting (see logcat).");
            }
        }
        ByteBuffer byteBuffer = q51Var.p;
        int i = nl7.a;
        int iLimit = byteBuffer.limit();
        long j = q51Var.r;
        int i2 = this.r;
        hm6Var.n = j;
        ByteBuffer byteBuffer2 = hm6Var.r;
        if (byteBuffer2 == null || byteBuffer2.capacity() < i2) {
            hm6Var.r = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        }
        hm6Var.r.position(0);
        hm6Var.r.limit(i2);
        int iFfmpegDecode = ffmpegDecode(this.s, byteBuffer, iLimit, hm6Var.r, this.r);
        if (iFfmpegDecode == -2) {
            return new r42("Error decoding (see logcat).");
        }
        if (iFfmpegDecode == -1) {
            hm6Var.p = true;
            return null;
        }
        if (iFfmpegDecode == 0) {
            hm6Var.p = true;
            return null;
        }
        if (!this.t) {
            this.u = ffmpegGetChannelCount(this.s);
            this.v = ffmpegGetSampleRate(this.s);
            if (this.v == 0 && "alac".equals(this.o)) {
                this.p.getClass();
                y35 y35Var = new y35(this.p);
                y35Var.F(this.p.length - 4);
                this.v = y35Var.x();
            }
            this.t = true;
        }
        ByteBuffer byteBuffer3 = hm6Var.r;
        byteBuffer3.getClass();
        byteBuffer3.position(0);
        byteBuffer3.limit(iFfmpegDecode);
        return null;
    }

    public final String n() {
        return "ffmpeg" + FfmpegLibrary.c() + "-" + this.o;
    }
}
