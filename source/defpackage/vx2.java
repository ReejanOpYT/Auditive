package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vx2 {
    public static final Set a = qr.m0(new Character[]{'/', '?', '#', '@'});
    public static final az5 b;

    static {
        List list = tn3.b;
        b = l13.m(o90.E("HTTP/1.0", "HTTP/1.1"), new eq((byte) 14), new k8((byte) 9));
    }

    public static final void a(CharSequence charSequence, char c) {
        throw new xl0("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charSequence), (byte) 4);
    }

    public static final int b(qi0 qi0Var, n02 n02Var) {
        int i = n02Var.c;
        for (int i2 = n02Var.b; i2 < i; i2++) {
            char cCharAt = qi0Var.charAt(i2);
            if (cCharAt == ':' && i2 != n02Var.b) {
                n02Var.b = i2 + 1;
                return i2;
            }
            if (ua3.x(cCharAt, 32) <= 0 || wv6.Q("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i3 = n02Var.b;
                if (cCharAt == ':') {
                    throw new xl0("Empty header names are not allowed as per RFC7230.", (byte) 4);
                }
                if (i2 == i3) {
                    throw new xl0("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.", (byte) 4);
                }
                a(qi0Var, cCharAt);
                throw null;
            }
        }
        throw new xl0("No colon in HTTP header in " + qi0Var.subSequence(n02Var.b, n02Var.c).toString() + " in builder: \n" + ((Object) qi0Var), (byte) 4);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:24:0x006b, B:26:0x0077, B:30:0x007f, B:34:0x008c, B:37:0x0098, B:40:0x00a4, B:42:0x00a9, B:58:0x00d2, B:19:0x0053, B:45:0x00b1, B:54:0x00c5, B:55:0x00c8, B:56:0x00c9, B:57:0x00cc, B:59:0x00dc, B:60:0x00e3, B:61:0x00e4, B:63:0x00ec), top: B:69:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:24:0x006b, B:26:0x0077, B:30:0x007f, B:34:0x008c, B:37:0x0098, B:40:0x00a4, B:42:0x00a9, B:58:0x00d2, B:19:0x0053, B:45:0x00b1, B:54:0x00c5, B:55:0x00c8, B:56:0x00c9, B:57:0x00cc, B:59:0x00dc, B:60:0x00e3, B:61:0x00e4, B:63:0x00ec), top: B:69:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:24:0x006b, B:26:0x0077, B:30:0x007f, B:34:0x008c, B:37:0x0098, B:40:0x00a4, B:42:0x00a9, B:58:0x00d2, B:19:0x0053, B:45:0x00b1, B:54:0x00c5, B:55:0x00c8, B:56:0x00c9, B:57:0x00cc, B:59:0x00dc, B:60:0x00e3, B:61:0x00e4, B:63:0x00ec), top: B:69:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0098 A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:24:0x006b, B:26:0x0077, B:30:0x007f, B:34:0x008c, B:37:0x0098, B:40:0x00a4, B:42:0x00a9, B:58:0x00d2, B:19:0x0053, B:45:0x00b1, B:54:0x00c5, B:55:0x00c8, B:56:0x00c9, B:57:0x00cc, B:59:0x00dc, B:60:0x00e3, B:61:0x00e4, B:63:0x00ec), top: B:69:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9 A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:24:0x006b, B:26:0x0077, B:30:0x007f, B:34:0x008c, B:37:0x0098, B:40:0x00a4, B:42:0x00a9, B:58:0x00d2, B:19:0x0053, B:45:0x00b1, B:54:0x00c5, B:55:0x00c8, B:56:0x00c9, B:57:0x00cc, B:59:0x00dc, B:60:0x00e3, B:61:0x00e4, B:63:0x00ec), top: B:69:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1 A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:24:0x006b, B:26:0x0077, B:30:0x007f, B:34:0x008c, B:37:0x0098, B:40:0x00a4, B:42:0x00a9, B:58:0x00d2, B:19:0x0053, B:45:0x00b1, B:54:0x00c5, B:55:0x00c8, B:56:0x00c9, B:57:0x00cc, B:59:0x00dc, B:60:0x00e3, B:61:0x00e4, B:63:0x00ec), top: B:69:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0066 -> B:69:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.xa0 r17, defpackage.qi0 r18, defpackage.n02 r19, defpackage.dy0 r20) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx2.c(xa0, qi0, n02, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0087 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #0 {all -> 0x00d3, blocks: (B:29:0x007a, B:32:0x0087), top: B:50:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: all -> 0x00ca, TryCatch #3 {all -> 0x00ca, blocks: (B:36:0x00bf, B:38:0x00c3, B:42:0x00cd), top: B:56:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object d(xa0 xa0Var, dy0 dy0Var) {
        ux2 ux2Var;
        n02 n02Var;
        qi0 qi0Var;
        qi0 qi0Var2;
        String strF;
        int iE;
        CharSequence charSequenceSubSequence;
        Object objC;
        String str;
        qi0 qi0Var3;
        int i;
        CharSequence charSequence;
        mx2 mx2Var;
        xa0 xa0Var2 = xa0Var;
        if (dy0Var instanceof ux2) {
            ux2Var = (ux2) dy0Var;
            int i2 = ux2Var.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ux2Var.s = i2 - Integer.MIN_VALUE;
            } else {
                ux2Var = new ux2(dy0Var);
            }
        } else {
            ux2Var = new ux2(dy0Var);
        }
        Object obj = ux2Var.r;
        int i3 = ux2Var.s;
        vz0 vz0Var = vz0.i;
        if (i3 == 0) {
            mt.R(obj);
            qi0 qi0Var4 = new qi0();
            n02Var = new n02();
            try {
                ux2Var.i = xa0Var2;
                ux2Var.m = qi0Var4;
                ux2Var.n = n02Var;
                ux2Var.s = 1;
                Object objS = j90.S(xa0Var2, qi0Var4, ux2Var);
                if (objS != vz0Var) {
                    qi0Var2 = qi0Var4;
                    obj = objS;
                    if (((Number) obj).longValue() == -1) {
                        return null;
                    }
                    n02Var.c = qi0Var2.r;
                    strF = f(qi0Var2, n02Var);
                    iE = e(qi0Var2, n02Var);
                    ek6.w(qi0Var2, n02Var);
                    charSequenceSubSequence = qi0Var2.subSequence(n02Var.b, n02Var.c);
                    n02Var.b = n02Var.c;
                    ux2Var.i = null;
                    ux2Var.m = qi0Var2;
                    ux2Var.n = null;
                    ux2Var.o = strF;
                    ux2Var.p = (pi0) charSequenceSubSequence;
                    ux2Var.q = iE;
                    ux2Var.s = 2;
                    objC = c(xa0Var2, qi0Var2, n02Var, ux2Var);
                    if (objC != vz0Var) {
                        str = strF;
                        qi0Var3 = qi0Var2;
                        i = iE;
                        charSequence = charSequenceSubSequence;
                        obj = objC;
                        mx2Var = (mx2) obj;
                        if (mx2Var == null) {
                            mx2Var = new mx2(qi0Var3);
                        }
                        return new tw5(str, i, charSequence, mx2Var, qi0Var3);
                    }
                }
                return vz0Var;
            } catch (Throwable th) {
                th = th;
                qi0Var = qi0Var4;
            }
        } else if (i3 == 1) {
            n02 n02Var2 = ux2Var.n;
            qi0 qi0Var5 = ux2Var.m;
            xa0 xa0Var3 = ux2Var.i;
            try {
                mt.R(obj);
                n02Var = n02Var2;
                xa0Var2 = xa0Var3;
                qi0Var2 = qi0Var5;
                try {
                    if (((Number) obj).longValue() == -1) {
                        return null;
                    }
                    n02Var.c = qi0Var2.r;
                    strF = f(qi0Var2, n02Var);
                    iE = e(qi0Var2, n02Var);
                    ek6.w(qi0Var2, n02Var);
                    charSequenceSubSequence = qi0Var2.subSequence(n02Var.b, n02Var.c);
                    n02Var.b = n02Var.c;
                    ux2Var.i = null;
                    ux2Var.m = qi0Var2;
                    ux2Var.n = null;
                    ux2Var.o = strF;
                    ux2Var.p = (pi0) charSequenceSubSequence;
                    ux2Var.q = iE;
                    ux2Var.s = 2;
                    objC = c(xa0Var2, qi0Var2, n02Var, ux2Var);
                    if (objC != vz0Var) {
                        str = strF;
                        qi0Var3 = qi0Var2;
                        i = iE;
                        charSequence = charSequenceSubSequence;
                        obj = objC;
                        mx2Var = (mx2) obj;
                        if (mx2Var == null) {
                            mx2Var = new mx2(qi0Var3);
                        }
                        return new tw5(str, i, charSequence, mx2Var, qi0Var3);
                    }
                    return vz0Var;
                } catch (Throwable th2) {
                    th = th2;
                    qi0Var = qi0Var2;
                }
            } catch (Throwable th3) {
                th = th3;
                qi0Var = qi0Var5;
            }
        } else {
            if (i3 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = ux2Var.q;
            pi0 pi0Var = ux2Var.p;
            String str2 = ux2Var.o;
            qi0Var = ux2Var.m;
            try {
                mt.R(obj);
                i = i4;
                qi0Var3 = qi0Var;
                charSequence = pi0Var;
                str = str2;
                try {
                    mx2Var = (mx2) obj;
                    if (mx2Var == null) {
                        mx2Var = new mx2(qi0Var3);
                    }
                    return new tw5(str, i, charSequence, mx2Var, qi0Var3);
                } catch (Throwable th4) {
                    th = th4;
                    qi0Var = qi0Var3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        qi0Var.e();
        throw th;
    }

    public static final int e(qi0 qi0Var, n02 n02Var) {
        ek6.w(qi0Var, n02Var);
        int i = n02Var.c;
        int i2 = 0;
        for (int i3 = n02Var.b; i3 < i; i3++) {
            char cCharAt = qi0Var.charAt(i3);
            if (cCharAt == ' ') {
                if (i2 >= 100 && i2 <= 999) {
                    i = i3;
                    break;
                }
                throw new xl0("Status-code must be 3-digit. Status received: " + i2 + '.', (byte) 4);
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + qi0Var.subSequence(n02Var.b, ek6.h(qi0Var, n02Var)).toString());
            }
            i2 = (i2 * 10) + (cCharAt - '0');
        }
        n02Var.b = i;
        return i2;
    }

    public static final String f(qi0 qi0Var, n02 n02Var) {
        ek6.w(qi0Var, n02Var);
        int i = n02Var.b;
        int i2 = n02Var.c;
        if (i >= i2) {
            cr4.g(qi0Var, "Failed to parse version: ");
            return null;
        }
        String str = (String) on0.J0(az5.Q(b, qi0Var, i, i2, new ed1((byte) 19), 8));
        if (str != null) {
            n02Var.b = str.length() + n02Var.b;
            return str;
        }
        int iH = ek6.h(qi0Var, n02Var);
        CharSequence charSequenceSubSequence = qi0Var.subSequence(n02Var.b, iH);
        n02Var.b = iH;
        throw new xl0("Unsupported HTTP version: " + ((Object) charSequenceSubSequence), (byte) 4);
    }

    public static final void g(pi0 pi0Var) {
        if (wv6.U(pi0Var, ":")) {
            throw new xl0("Host header with ':' should contains port: " + ((Object) pi0Var), (byte) 4);
        }
        for (int i = 0; i < pi0Var.length(); i++) {
            Character chValueOf = Character.valueOf(pi0Var.charAt(i));
            Set set = a;
            if (set.contains(chValueOf)) {
                throw new xl0("Host cannot contain any of the following symbols: " + set, (byte) 4);
            }
        }
    }
}
