package defpackage;

import android.media.MediaCodec;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h98 implements m72, br, dr, kz0, i34, b01, al5, vq3, l34 {
    public static final h98 m = new h98(0);
    public static final h98 n = new h98(1);
    public static final h98 o = new h98(2);
    public static final h98 p = new h98(3);
    public final /* synthetic */ byte i;

    public h98(byte[] bArr, hp2[] hp2VarArr, LinkedHashSet linkedHashSet) {
        this.i = (byte) 8;
        hp2VarArr.getClass();
    }

    public static MediaCodec i(k34 k34Var) throws IOException {
        String str = k34Var.a.a;
        rl6.e("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        rl6.i();
        return mediaCodecCreateByCodecName;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[RETURN] */
    public static zb0 k(String str) {
        int i;
        char cCharAt;
        str.getClass();
        byte[] bArr = a.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                }
                if (bArrCopyOf != null) {
                    return new zb0(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            i5 = (i5 << 6) | i;
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i5 >> 16);
                int i10 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                i6 += 3;
                bArrCopyOf[i10] = (byte) i5;
            }
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new zb0(bArrCopyOf);
        }
        return null;
    }

    public static zb0 o(String str) {
        if (str.length() % 2 != 0) {
            ed0.d("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (oe.r(str.charAt(i2 + 1)) + (oe.r(str.charAt(i2)) << 4));
        }
        return new zb0(bArr);
    }

    public static zb0 r(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(cj0.a);
        bytes.getClass();
        zb0 zb0Var = new zb0(bytes);
        zb0Var.n = str;
        return zb0Var;
    }

    public static bo3 s(List list, float f, float f2, int i) {
        return new bo3(list, null, (((long) Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    public static zb0 u(byte[] bArr) {
        zb0 zb0Var = zb0.o;
        int length = bArr.length;
        u14.g(bArr.length, 0L, length);
        return new zb0(qr.R(0, bArr, length));
    }

    public static qo5 v(List list, long j, float f) {
        return new qo5(list, null, j, f);
    }

    public static qo5 w(Pair[] pairArr, long j, float f, int i) {
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        float f2 = f;
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            vn0 vn0Var = (vn0) pair.m;
            long j3 = vn0Var.a;
            arrayList.add(vn0Var);
        }
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair pair2 : pairArr) {
            arrayList2.add(Float.valueOf(((Number) pair2.i).floatValue()));
        }
        return new qo5(arrayList, arrayList2, j2, f2);
    }

    public static bo3 x(List list, float f, float f2, int i) {
        return new bo3(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2)) & 4294967295L));
    }

    public static bo3 y(Pair[] pairArr, float f, int i) {
        float f2 = (i & 4) != 0 ? Float.POSITIVE_INFINITY : f;
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        ArrayList arrayList = new ArrayList(pairArr2.length);
        for (Pair pair : pairArr2) {
            vn0 vn0Var = (vn0) pair.m;
            long j = vn0Var.a;
            arrayList.add(vn0Var);
        }
        ArrayList arrayList2 = new ArrayList(pairArr2.length);
        for (Pair pair2 : pairArr2) {
            arrayList2.add(Float.valueOf(((Number) pair2.i).floatValue()));
        }
        return new bo3(arrayList, arrayList2, jFloatToRawIntBits, jFloatToRawIntBits2);
    }

    @Override // defpackage.dr
    public void E(jc1 jc1Var, int i, int[] iArr, int[] iArr2) {
        f18.B(i, iArr, iArr2, false);
    }

    @Override // defpackage.m72
    public float a() {
        return 0.0f;
    }

    @Override // defpackage.i34
    public long b() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.br, defpackage.dr
    public float c() {
        return 0.0f;
    }

    @Override // defpackage.b01
    public Object d(a01 a01Var) throws a01 {
        throw a01Var;
    }

    @Override // defpackage.i34
    public long e() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.l34
    public m34 f(k34 k34Var) {
        MediaCodec mediaCodecI = null;
        try {
            mediaCodecI = i(k34Var);
            rl6.e("configureCodec");
            mediaCodecI.configure(k34Var.b, k34Var.d, k34Var.e, 0);
            rl6.i();
            rl6.e("startCodec");
            mediaCodecI.start();
            rl6.i();
            return new dm0(mediaCodecI);
        } catch (IOException | RuntimeException e) {
            if (mediaCodecI != null) {
                mediaCodecI.release();
            }
            throw e;
        }
    }

    @Override // defpackage.vq3
    public void g() {
        synchronized (l5.J) {
            Object obj = l5.K;
            synchronized (obj) {
                if (l5.L) {
                    return;
                }
                long jH = l5.H();
                synchronized (obj) {
                    l5.M = jH;
                    l5.L = true;
                }
            }
        }
    }

    @Override // defpackage.vq3
    public void h() {
    }

    @Override // defpackage.br
    public void j(jc1 jc1Var, int i, int[] iArr, th3 th3Var, int[] iArr2) {
        if (th3Var == th3.i) {
            f18.B(i, iArr, iArr2, false);
        } else {
            f18.B(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.al5
    public void l() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.al5
    public void m(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = VideoStream.RESOLUTION_UNKNOWN;
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.m72
    public float n(float f, float f2, long j) {
        return 0.0f;
    }

    @Override // defpackage.i34
    public boolean next() {
        return false;
    }

    @Override // defpackage.m72
    public long p(float f) {
        return 0L;
    }

    @Override // defpackage.m72
    public float q(float f, float f2) {
        return 0.0f;
    }

    @Override // defpackage.m72
    public float t(long j, float f) {
        return 0.0f;
    }

    public String toString() {
        switch (this.i) {
            case 5:
                return "Arrangement#Center";
            case 28:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h98(byte b) {
        this.i = b;
    }
}
