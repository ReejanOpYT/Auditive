package defpackage;

import android.os.Parcelable;
import io.ktor.http.Url;
import java.io.EOFException;
import kotlin.Unit;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dj6 {
    public static y13 a;
    public static y13 b;
    public static y13 c;

    public static final long a(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = ve7.c;
        return jFloatToRawIntBits;
    }

    public static final ji7 b(String str) {
        str.getClass();
        ji7 ji7Var = new ji7();
        ki7.b(ji7Var, str);
        return ji7Var;
    }

    public static final Url c(String str) {
        str.getClass();
        return b(str).b();
    }

    public static final String d(Url url) {
        StringBuilder sb = new StringBuilder();
        String encodedPath = url.getEncodedPath();
        String encodedQuery = url.getEncodedQuery();
        boolean trailingQuery = url.getTrailingQuery();
        encodedPath.getClass();
        encodedQuery.getClass();
        if (!wv6.f0(encodedPath) && !dw6.K(encodedPath, "/", false)) {
            sb.append('/');
        }
        sb.append((CharSequence) encodedPath);
        if (encodedQuery.length() > 0 || trailingQuery) {
            sb.append((CharSequence) "?");
        }
        sb.append((CharSequence) encodedQuery);
        return sb.toString();
    }

    public static final String e(Url url) {
        return url.getHost() + ':' + url.getPort();
    }

    public static final y13 f() {
        y13 y13Var = a;
        if (y13Var != null) {
            return y13Var;
        }
        x13 x13Var = new x13("Filled.SmartDisplay", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = tm7.a;
        br6 br6Var = new br6(vn0.b);
        o11 o11Var = new o11((byte) 6);
        o11Var.u(20.0f, 4.0f);
        o11Var.q(4.0f);
        o11Var.m(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        o11Var.A(12.0f);
        o11Var.n(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        o11Var.r(16.0f);
        o11Var.n(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        o11Var.z(6.0f);
        o11Var.m(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        o11Var.l();
        o11Var.u(9.5f, 16.5f);
        o11Var.A(-9.0f);
        o11Var.t(7.0f, 4.5f);
        o11Var.s(9.5f, 16.5f);
        o11Var.l();
        x13.a(x13Var, o11Var.m, 0, br6Var);
        y13 y13VarB = x13Var.b();
        a = y13VarB;
        return y13VarB;
    }

    public static final y13 g() {
        y13 y13Var = b;
        if (y13Var != null) {
            return y13Var;
        }
        x13 x13Var = new x13("Filled.TextFields", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = tm7.a;
        br6 br6Var = new br6(vn0.b);
        o11 o11Var = new o11((byte) 6);
        o11Var.u(2.5f, 4.0f);
        o11Var.A(3.0f);
        o11Var.r(5.0f);
        o11Var.A(12.0f);
        o11Var.r(3.0f);
        o11Var.z(7.0f);
        o11Var.r(5.0f);
        o11Var.z(4.0f);
        o11Var.q(2.5f);
        o11Var.l();
        o11Var.u(21.5f, 9.0f);
        o11Var.r(-9.0f);
        o11Var.A(3.0f);
        o11Var.r(3.0f);
        o11Var.A(7.0f);
        o11Var.r(3.0f);
        o11Var.A(-7.0f);
        o11Var.r(3.0f);
        o11Var.z(9.0f);
        o11Var.l();
        x13.a(x13Var, o11Var.m, 0, br6Var);
        y13 y13VarB = x13Var.b();
        b = y13VarB;
        return y13VarB;
    }

    public static final y13 h() {
        y13 y13Var = c;
        if (y13Var != null) {
            return y13Var;
        }
        x13 x13Var = new x13("Filled.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = tm7.a;
        br6 br6Var = new br6(vn0.b);
        o11 o11Var = new o11((byte) 6);
        o11Var.u(3.0f, 9.0f);
        o11Var.A(6.0f);
        o11Var.r(4.0f);
        o11Var.t(5.0f, 5.0f);
        o11Var.s(12.0f, 4.0f);
        o11Var.s(7.0f, 9.0f);
        o11Var.s(3.0f, 9.0f);
        o11Var.l();
        o11Var.u(16.5f, 12.0f);
        o11Var.n(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        o11Var.A(8.05f);
        o11Var.n(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        o11Var.l();
        o11Var.u(14.0f, 3.23f);
        o11Var.A(2.06f);
        o11Var.n(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        o11Var.w(-2.11f, 5.85f, -5.0f, 6.71f);
        o11Var.A(2.06f);
        o11Var.n(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        o11Var.w(-2.99f, -7.86f, -7.0f, -8.77f);
        o11Var.l();
        x13.a(x13Var, o11Var.m, 0, br6Var);
        y13 y13VarB = x13Var.b();
        c = y13VarB;
        return y13VarB;
    }

    public static long i(tr6 tr6Var, byte b2, long j, int i) {
        String str;
        String str2;
        i76 i76Var;
        long j2;
        long j3;
        int iO;
        long j4;
        long j5 = (i & 4) != 0 ? Long.MAX_VALUE : j;
        tr6Var.getClass();
        long j6 = 0;
        if (0 > j5) {
            if (j5 < 0) {
                str = "startIndex (0) and endIndex (";
                str2 = ") should be non negative";
            } else {
                str = "startIndex (0) is not within the range [0..endIndex(";
                str2 = "))";
            }
            ed0.d(gn4.o(j5, str, str2));
            return 0L;
        }
        if (0 == j5) {
            return -1L;
        }
        long j7 = 0;
        while (j7 < j5 && tr6Var.request(1 + j7)) {
            s80 s80VarB = tr6Var.b();
            long jMin = Math.min(j5, tr6Var.b().n);
            s80VarB.getClass();
            long jMin2 = Math.min(jMin, s80VarB.n);
            e58.h(s80VarB.n, j7, jMin2);
            if (j7 == jMin2 || (i76Var = s80VarB.i) == null) {
                j2 = j6;
                j4 = -1;
                j3 = -1;
            } else {
                j2 = j6;
                long jB = s80VarB.n;
                String str3 = "Check failed.";
                j3 = -1;
                if (jB - j7 < j7) {
                    i76 i76Var2 = s80VarB.m;
                    while (i76Var2 != null && jB > j7) {
                        jB -= (long) (i76Var2.c - i76Var2.b);
                        if (jB <= j7) {
                            break;
                        }
                        i76Var2 = i76Var2.g;
                    }
                    if (jB != -1) {
                        while (true) {
                            if (jMin2 <= jB) {
                                ed0.l(str3);
                                return j2;
                            }
                            i76Var2.getClass();
                            String str4 = str3;
                            iO = pd1.O(i76Var2, b2, Math.max((int) (j7 - jB), 0), Math.min(i76Var2.b(), (int) (jMin2 - jB)));
                            if (iO != -1) {
                                j4 = jB + ((long) iO);
                            } else {
                                jB += (long) i76Var2.b();
                                i76Var2 = i76Var2.f;
                                if (i76Var2 != null && jB < jMin2) {
                                    str3 = str4;
                                }
                            }
                        }
                    }
                    j4 = -1;
                } else {
                    jB = j2;
                    while (i76Var != null) {
                        long j8 = ((long) (i76Var.c - i76Var.b)) + jB;
                        if (j8 > j7) {
                            break;
                        }
                        i76Var = i76Var.f;
                        jB = j8;
                    }
                    if (jB != -1) {
                        while (true) {
                            if (jMin2 <= jB) {
                                ed0.l("Check failed.");
                                return j2;
                            }
                            i76Var.getClass();
                            iO = pd1.O(i76Var, b2, Math.max((int) (j7 - jB), 0), Math.min(i76Var.b(), (int) (jMin2 - jB)));
                            if (iO != -1) {
                                j4 = jB + ((long) iO);
                            } else {
                                jB += (long) i76Var.b();
                                i76Var = i76Var.f;
                                if (i76Var == null || jB >= jMin2) {
                                }
                            }
                        }
                    }
                    j4 = -1;
                }
            }
            if (j4 != j3) {
                return j4;
            }
            j7 = tr6Var.b().n;
            j6 = j2;
        }
        return -1L;
    }

    public static final int j(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final bj6 k(bj6 bj6Var, bj6 bj6Var2, float f) {
        long jA = l13.A(f, bj6Var.a, bj6Var2.a);
        long j = bj6Var.b;
        long j2 = bj6Var2.b;
        float fI0 = be1.i0(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fI1 = be1.i0(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return new bj6(be1.i0(bj6Var.c, bj6Var2.c, f), jA, (Float.floatToRawIntBits(fI0) << 32) | (Float.floatToRawIntBits(fI1) & 4294967295L));
    }

    public static String l(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            ed0.j("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static final byte[] m(tr6 tr6Var, int i) {
        tr6Var.getClass();
        long j = i;
        if (j >= 0) {
            return n(tr6Var, i);
        }
        ed0.d(gn4.o(j, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] n(tr6 tr6Var, int i) {
        if (i == -1) {
            for (long j = 2147483647L; tr6Var.b().n < 2147483647L && tr6Var.request(j); j *= 2) {
            }
            if (tr6Var.b().n >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + tr6Var.b().n).toString());
            }
            i = (int) tr6Var.b().n;
        } else {
            tr6Var.g(i);
        }
        byte[] bArr = new byte[i];
        o(tr6Var.b(), bArr, i);
        return bArr;
    }

    public static final void o(tr6 tr6Var, byte[] bArr, int i) throws EOFException {
        tr6Var.getClass();
        e58.h(bArr.length, 0L, i);
        int i2 = 0;
        while (i2 < i) {
            int iX = tr6Var.X(i2, bArr, i);
            if (iX == -1) {
                throw new EOFException(gn4.k(i, iX, "Source exhausted before reading ", " bytes. Only ", " bytes were read."));
            }
            i2 += iX;
        }
    }

    public static final Object p(ba7 ba7Var, gg2 gg2Var) {
        be1.e0(ba7Var, true, new jh1(jb1.v(ba7Var.p.getContext()).A(ba7Var.q, ba7Var, ba7Var.o)));
        return mj6.o(ba7Var, false, ba7Var, gg2Var);
    }

    public static final long q(String str, long j, long j2, long j3) {
        String property;
        int i = c07.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lO = dw6.O(property);
        if (lO == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lO.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sbT = g21.t("System property '", str, "' should be in range ", j2);
        oj5.A(sbT, "..", j3, ", but is '");
        sbT.append(jLongValue);
        sbT.append('\'');
        throw new IllegalStateException(sbT.toString().toString());
    }

    public static int r(int i, int i2, String str) {
        return (int) q(str, i, 1L, (i2 & 8) != 0 ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : 2097150);
    }

    public static final void s(ji7 ji7Var, Url url) {
        url.getClass();
        ji7Var.d = url.getProtocolOrNull();
        String host = url.getHost();
        host.getClass();
        ji7Var.a = host;
        ji7Var.e(url.getPort());
        xi6.p(ji7Var, url.getEncodedPath());
        ji7Var.e = url.getEncodedUser();
        ji7Var.f = url.getEncodedPassword();
        k35 k35Var = new k35((byte) 4);
        k35Var.d(nb1.C(url.getEncodedQuery()));
        ji7Var.i = k35Var;
        ji7Var.j = new dx6((Object) k35Var, (byte) 9);
        String encodedFragment = url.getEncodedFragment();
        encodedFragment.getClass();
        ji7Var.g = encodedFragment;
        ji7Var.b = url.getTrailingQuery();
    }

    public static final Object t(long j, gg2 gg2Var, dy0 dy0Var) {
        if (j > 0) {
            return p(new ba7(j, dy0Var), gg2Var);
        }
        throw new z97("Timed out immediately", null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object u(long j, gg2 gg2Var, cy0 cy0Var) {
        ca7 ca7Var;
        at5 at5Var;
        if (cy0Var instanceof ca7) {
            ca7Var = (ca7) cy0Var;
            int i = ca7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ca7Var.n = i - Integer.MIN_VALUE;
            } else {
                ca7Var = new ca7(cy0Var);
            }
        } else {
            ca7Var = new ca7(cy0Var);
        }
        Object obj = ca7Var.m;
        int i2 = ca7Var.n;
        if (i2 == 0) {
            mt.R(obj);
            if (j > 0) {
                at5 at5Var2 = new at5();
                try {
                    ca7Var.i = at5Var2;
                    ca7Var.n = 1;
                    ba7 ba7Var = new ba7(j, ca7Var);
                    at5Var2.i = ba7Var;
                    Object objP = p(ba7Var, gg2Var);
                    vz0 vz0Var = vz0.i;
                    return objP == vz0Var ? vz0Var : objP;
                } catch (z97 e) {
                    e = e;
                    at5Var = at5Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        at5Var = ca7Var.i;
        try {
            mt.R(obj);
            return obj;
        } catch (z97 e2) {
            e = e2;
        }
        if (e.i != at5Var.i) {
            throw e;
        }
        return null;
    }

    public static final Object v(long j, gg2 gg2Var, cy0 cy0Var) {
        return u(jb1.P(j), gg2Var, cy0Var);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object w(dy0 dy0Var) {
        Object obj;
        lz0 context = dy0Var.getContext();
        be1.S(context);
        cy0 cy0VarI = zc1.I(dy0Var);
        pg1 pg1Var = cy0VarI instanceof pg1 ? (pg1) cy0VarI : null;
        vz0 vz0Var = vz0.i;
        Unit unit = Unit.a;
        if (pg1Var == null) {
            obj = unit;
        } else {
            nz0 nz0Var = pg1Var.o;
            if (b70.v(nz0Var, context)) {
                pg1Var.q = unit;
                pg1Var.n = 1;
                nz0Var.f0(context, pg1Var);
            } else {
                tv7 tv7Var = new tv7(tv7.n);
                lz0 lz0VarR = context.R(tv7Var);
                pg1Var.q = unit;
                pg1Var.n = 1;
                nz0Var.f0(lz0VarR, pg1Var);
                if (tv7Var.m) {
                    cw1 cw1VarA = t87.a();
                    hr hrVar = cw1VarA.p;
                    if (!(hrVar != null ? hrVar.isEmpty() : true)) {
                        if (cw1VarA.n >= 4294967296L) {
                            pg1Var.q = unit;
                            pg1Var.n = 1;
                            cw1VarA.j0(pg1Var);
                        } else {
                            cw1VarA.k0(true);
                            try {
                                pg1Var.run();
                                do {
                                } while (cw1VarA.m0());
                            } catch (Throwable th) {
                                try {
                                    pg1Var.h(th);
                                } catch (Throwable th2) {
                                    cw1VarA.i0(true);
                                    throw th2;
                                }
                            }
                            cw1VarA.i0(true);
                        }
                    }
                    obj = unit;
                }
            }
            obj = vz0Var;
        }
        return obj == vz0Var ? obj : unit;
    }

    public static sm x() {
        fq0 fq0Var = new fq0(-1, -1, 0, true);
        Parcelable.Creator<sm> creator = sm.CREATOR;
        sm smVar = new sm(fq0Var, false);
        smVar.n = false;
        return smVar;
    }
}
