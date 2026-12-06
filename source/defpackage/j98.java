package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import com.auditive.app.CompatTime;
import com.auditive.app.playback.resolve.StreamCache;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.time.Instant;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j98 implements bf8, eb1, tb0, hx0, l02, gs4, s31, by6, pm0, kz0, sv4, zk6 {
    public static final j98 m = new j98(0);
    public static final j98 n = new j98(1);
    public static final j98 o = new j98(2);
    public static final j98 p = new j98(3);
    public final /* synthetic */ byte i;

    public /* synthetic */ j98(byte b) {
        this.i = b;
    }

    public static String f(int i, int i2, int i3, String str, String str2) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = Token.CASE;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || wv6.Q(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !t(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                t80 t80Var = new t80();
                t80Var.g0(i4, iCharCount, str);
                t80 t80Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            t80Var.h0(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z4) || wv6.Q(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !t(iCharCount, length, str)))))) {
                            if (t80Var2 == null) {
                                t80Var2 = new t80();
                            }
                            t80Var2.i0(iCodePointAt2);
                            while (!t80Var2.u()) {
                                byte b = t80Var2.readByte();
                                t80Var.V(37);
                                char[] cArr = zz2.k;
                                t80Var.V(cArr[((b & 255) >> 4) & 15]);
                                t80Var.V(cArr[b & 15]);
                            }
                        } else {
                            t80Var.i0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = Token.CASE;
                    i6 = 32;
                }
                return t80Var.M();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static Typeface l(String str, ac2 ac2Var, int i) {
        if (i == 0 && ua3.m(ac2Var, ac2.p) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && ua3.m(ac2Var, ac2.s) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), ac2Var.i, i == 1);
    }

    public static rq3 p(qq3 qq3Var, v9 v9Var) {
        IOException iOException = (IOException) v9Var.n;
        if (!(iOException instanceof ix2)) {
            return null;
        }
        int i = ((ix2) iOException).n;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (qq3Var.a(1)) {
            return new rq3(1, StreamCache.UNKNOWN_URL_TTL_MS);
        }
        if (qq3Var.a(2)) {
            return new rq3(2, 60000L);
        }
        return null;
    }

    public static long r(v9 v9Var) {
        Throwable cause = (IOException) v9Var.n;
        if ((cause instanceof c45) || (cause instanceof FileNotFoundException) || (cause instanceof fx2) || (cause instanceof xq3)) {
            return -9223372036854775807L;
        }
        while (cause != null) {
            if ((cause instanceof v31) && ((v31) cause).i == 2008) {
                return -9223372036854775807L;
            }
            cause = cause.getCause();
        }
        return Math.min((v9Var.m - 1) * 1000, 5000);
    }

    public static float s(float f, float f2, float f3, int i) {
        float f4 = ((f / 30.0f) + i) % 12.0f;
        return f3 - (Math.max(-1.0f, Math.min(f4 - 3.0f, Math.min(9.0f - f4, 1.0f))) * (Math.min(f3, 1.0f - f3) * f2));
    }

    public static boolean t(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && ml7.q(str.charAt(i + 1)) != -1 && ml7.q(str.charAt(i3)) != -1;
    }

    public static String u(String str, int i, int i2, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                t80 t80Var = new t80();
                t80Var.g0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iQ = ml7.q(str.charAt(iCharCount + 1));
                        int iQ2 = ml7.q(str.charAt(i4));
                        if (iQ == -1 || iQ2 == -1) {
                            t80Var.i0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            t80Var.V((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        t80Var.V(32);
                        iCharCount++;
                    } else {
                        t80Var.i0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return t80Var.M();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList w(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iC0 = wv6.c0(str, '&', i, 4);
            if (iC0 == -1) {
                iC0 = str.length();
            }
            int iC1 = wv6.c0(str, '=', i, 4);
            if (iC1 == -1 || iC1 > iC0) {
                arrayList.add(str.substring(i, iC0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iC1));
                arrayList.add(str.substring(iC1 + 1, iC0));
            }
            i = iC0 + 1;
        }
        return arrayList;
    }

    public static void x(List list, StringBuilder sb) {
        list.getClass();
        d83 d83VarR = zc1.R(2, zc1.S(0, list.size()));
        int i = d83VarR.i;
        int i2 = d83VarR.m;
        int i3 = d83VarR.n;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    @Override // defpackage.l02
    public ae7 F(int i, int i2) {
        return new sq1();
    }

    @Override // defpackage.l02
    public void H(b76 b76Var) {
    }

    @Override // defpackage.eb1
    public boolean a(SSLSocket sSLSocket) {
        return dw6.K(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.tb0
    public byte[] b(int i, byte[] bArr, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.by6
    public cy6 c(eg1 eg1Var) {
        return new pe2((Context) eg1Var.n, (String) eg1Var.m, (gw) eg1Var.o, eg1Var.i);
    }

    @Override // defpackage.hx0
    public long d(long j, long j2) {
        float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        int i = o26.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.eb1
    public qq6 e(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new di(superclass);
    }

    @Override // defpackage.gs4
    public boolean g() {
        return true;
    }

    @Override // defpackage.pm0
    public Instant h() {
        return i98.P(CompatTime.sec(), CompatTime.nano());
    }

    @Override // defpackage.s31
    public u31 i() {
        return new d52(false);
    }

    @Override // defpackage.sv4
    public int j(int i) {
        return i;
    }

    @Override // defpackage.bf8
    public boolean k(Class cls) {
        return pe8.class.isAssignableFrom(cls);
    }

    @Override // defpackage.sv4
    public int m(int i) {
        return i;
    }

    @Override // defpackage.bf8
    public if8 n(Class cls) {
        if (!pe8.class.isAssignableFrom(cls)) {
            ed0.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (if8) pe8.f(cls.asSubclass(pe8.class)).i(3, null);
        } catch (Exception e) {
            cr4.l("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // defpackage.zk6
    public r72 o(gu6 gu6Var) {
        return new u72(gu6Var, (byte) 2);
    }

    public int q(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // defpackage.gs4
    public void shutdown() {
    }

    public String toString() {
        switch (this.i) {
            case 27:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.l02
    public void v() {
    }
}
