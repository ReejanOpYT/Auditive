package defpackage;

import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ml7 {
    public static final byte[] a;
    public static final up2 b = be1.k0(new String[0]);
    public static final lq5 c;
    public static final jz4 d;
    public static final TimeZone e;
    public static final gt5 f;
    public static final String g;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        t80 t80Var = new t80();
        t80Var.write(bArr, 0, 0);
        c = new lq5(null, 0L, t80Var, (byte) 1);
        c(0L, 0L, 0L);
        zb0 zb0Var = zb0.o;
        zb0[] zb0VarArr = {h98.o("efbbbf"), h98.o("feff"), h98.o("fffe"), h98.o("0000ffff"), h98.o("ffff0000")};
        ArrayList arrayList = new ArrayList(new er(zb0VarArr, false));
        sn0.U(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayList2.set(o90.h(arrayList, zb0VarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((zb0) arrayList.get(0)).d() <= 0) {
            ed0.j("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            zb0 zb0Var2 = (zb0) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                zb0 zb0Var3 = (zb0) arrayList.get(i6);
                zb0Var3.getClass();
                zb0Var2.getClass();
                if (!zb0Var3.m(0, zb0Var2, zb0Var2.d())) {
                    break;
                }
                if (zb0Var3.d() == zb0Var2.d()) {
                    hs6.g(zb0Var3, "duplicate option: ");
                    return;
                } else if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    arrayList2.remove(i6);
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        t80 t80Var2 = new t80();
        vc1.g(0L, t80Var2, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (t80Var2.m / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = t80Var2.readInt();
        }
        d = new jz4((zb0[]) Arrays.copyOf(zb0VarArr, 5), iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        e = timeZone;
        f = new gt5("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = wv6.o0(wv6.n0("okhttp3.", hw4.class.getName()), "Client");
    }

    public static final boolean a(zz2 zz2Var, zz2 zz2Var2) {
        zz2Var.getClass();
        return ua3.m(zz2Var.d, zz2Var2.d) && zz2Var.e == zz2Var2.e && ua3.m(zz2Var.a, zz2Var2.a);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            hs6.f("timeout < 0");
            return 0;
        }
        if (timeUnit == null) {
            ed0.l("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            ed0.d("timeout too large.");
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        ed0.d("timeout too small.");
        return 0;
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!ua3.m(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(char c2, int i, int i2, String str) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, int i, String str2, int i2) {
        str.getClass();
        while (i < i2) {
            if (wv6.Q(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String h(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (true) {
                    if (i < strArr2.length) {
                        int i2 = i + 1;
                        try {
                            if (comparator.compare(str, strArr2[i]) == 0) {
                                return true;
                            }
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            hs6.h(e2.getMessage());
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long j(rw5 rw5Var) {
        String strA = rw5Var.q.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(o90.E(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (ua3.x(cCharAt, 31) <= 0 || ua3.x(cCharAt, Token.SWITCH) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(int i, int i2, String str) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(int i, int i2, String str) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset r(g90 g90Var, Charset charset) {
        g90Var.getClass();
        charset.getClass();
        int iV = g90Var.v(d);
        if (iV == -1) {
            return charset;
        }
        if (iV == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iV == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iV == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iV == 3) {
            Charset charset5 = cj0.a;
            Charset charset6 = cj0.g;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            cj0.g = charsetForName;
            return charsetForName;
        }
        if (iV != 4) {
            hs6.e();
            return null;
        }
        Charset charset7 = cj0.a;
        Charset charset8 = cj0.f;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        cj0.f = charsetForName2;
        return charsetForName2;
    }

    public static final int s(g90 g90Var) {
        return (g90Var.readByte() & 255) | ((g90Var.readByte() & 255) << 16) | ((g90Var.readByte() & 255) << 8);
    }

    public static final boolean t(sr6 sr6Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = sr6Var.timeout().e() ? sr6Var.timeout().c() - jNanoTime : Long.MAX_VALUE;
        sr6Var.timeout().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            t80 t80Var = new t80();
            while (sr6Var.i(t80Var, 8192L) != -1) {
                t80Var.c();
            }
            if (jC == Long.MAX_VALUE) {
                sr6Var.timeout().a();
                return true;
            }
            sr6Var.timeout().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                sr6Var.timeout().a();
                return false;
            }
            sr6Var.timeout().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                sr6Var.timeout().a();
            } else {
                sr6Var.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final up2 u(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            op2 op2Var = (op2) it.next();
            zb0 zb0Var = op2Var.a;
            zb0 zb0Var2 = op2Var.b;
            String strQ = zb0Var.q();
            String strQ2 = zb0Var2.q();
            arrayList.add(strQ);
            arrayList.add(wv6.I0(strQ2).toString());
        }
        return new up2((String[]) arrayList.toArray(new String[0]));
    }

    public static final String v(zz2 zz2Var, boolean z) {
        int i;
        zz2Var.getClass();
        int i2 = zz2Var.e;
        String strJ = zz2Var.d;
        if (wv6.P(strJ, ":", false)) {
            strJ = gn4.j(']', "[", strJ);
        }
        if (!z) {
            String str = zz2Var.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strJ;
            }
        }
        return strJ + ':' + i2;
    }

    public static final List w(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int x(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
