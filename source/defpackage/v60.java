package defpackage;

import android.content.Context;
import android.util.Log;
import android.util.LruCache;
import android.webkit.WebView;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import kotlin.Triple;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v60 {
    public static final v60 a = new v60();
    public static volatile long b;
    public static int c;
    public static boolean d;
    public static final hw4 e;
    public static final cn4 f;
    public static Context g;
    public static p60 h;
    public static String i;
    public static String j;
    public static boolean k;
    public static final LruCache l;

    static {
        gw4 gw4Var = new gw4();
        gw4Var.b(15L);
        gw4Var.c(20L);
        e = new hw4(gw4Var);
        f = new cn4();
        l = new LruCache(org.mozilla.javascript.Context.VERSION_ES6);
    }

    public static boolean c() {
        Object dx5Var;
        try {
            dx5Var = Boolean.valueOf(WebView.getCurrentWebViewPackage() != null);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Throwable thA = ex5.a(dx5Var);
        if (thA != null) {
            Log.w("BotGuardTokenGen", "Unable to inspect WebView provider", thA);
        }
        Boolean bool = Boolean.FALSE;
        if (dx5Var instanceof dx5) {
            dx5Var = bool;
        }
        return ((Boolean) dx5Var).booleanValue();
    }

    public static boolean d(String str) {
        p60 p60Var;
        return k && ua3.m(i, str) && j != null && (p60Var = h) != null && System.currentTimeMillis() <= p60Var.f;
    }

    public static void h() {
        int i2 = c + 1;
        c = i2;
        if (i2 < 3 || System.currentTimeMillis() < b) {
            return;
        }
        b = System.currentTimeMillis() + 900000;
        if (d) {
            return;
        }
        d = true;
        Log.w("BotGuardTokenGen", "BotGuard bootstrap failed " + c + "x in a row; pausing PO-token minting for 15 min (playback continues via fallback resolvers)");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, String str, dy0 dy0Var) throws Throwable {
        q60 q60Var;
        if (dy0Var instanceof q60) {
            q60Var = (q60) dy0Var;
            int i2 = q60Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q60Var.n = i2 - Integer.MIN_VALUE;
            } else {
                q60Var = new q60(this, dy0Var);
            }
        } else {
            q60Var = new q60(this, dy0Var);
        }
        Object obj = q60Var.i;
        int i3 = q60Var.n;
        if (i3 == 0) {
            mt.R(obj);
            q60Var.n = 1;
            Serializable serializableB = b(context, str, false, q60Var);
            Serializable serializable = vz0.i;
            if (serializableB == serializable) {
                return serializable;
            }
        } else {
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ad A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #5 {all -> 0x0085, blocks: (B:91:0x0193, B:94:0x019b, B:98:0x01a2, B:101:0x01ad, B:102:0x01b2, B:103:0x01b3, B:104:0x01b8, B:37:0x0080, B:59:0x00ec), top: B:113:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01b3 A[Catch: all -> 0x0085, TryCatch #5 {all -> 0x0085, blocks: (B:91:0x0193, B:94:0x019b, B:98:0x01a2, B:101:0x01ad, B:102:0x01b2, B:103:0x01b3, B:104:0x01b8, B:37:0x0080, B:59:0x00ec), top: B:113:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #2 {all -> 0x00c4, blocks: (B:47:0x00bb, B:55:0x00cb), top: B:109:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:63:0x011d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:83:0x0187  */
    /* JADX WARN: Code duplicated, block: B:90:0x0192  */
    /* JADX WARN: Code duplicated, block: B:94:0x019b A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #5 {all -> 0x0085, blocks: (B:91:0x0193, B:94:0x019b, B:98:0x01a2, B:101:0x01ad, B:102:0x01b2, B:103:0x01b3, B:104:0x01b8, B:37:0x0080, B:59:0x00ec), top: B:113:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v10, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v14, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v8, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v9, types: [an4] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final Serializable b(Context context, String str, boolean z, dy0 dy0Var) throws Throwable {
        r60 r60Var;
        ?? r11;
        String str2;
        boolean z2;
        Context context2;
        an4 an4Var;
        int i2;
        ?? r12;
        yo2 yo2Var;
        si siVar;
        boolean z3;
        String str3;
        ?? r13;
        int i3;
        boolean z4;
        ?? r14;
        p60 p60Var;
        boolean z5;
        p60 p60Var2;
        ?? r15;
        yo2 yo2Var2;
        o60 o60Var;
        p60 p60Var3;
        String str4;
        ?? r16;
        if (dy0Var instanceof r60) {
            r60Var = (r60) dy0Var;
            int i4 = r60Var.u;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r60Var.u = i4 - Integer.MIN_VALUE;
            } else {
                r60Var = new r60(this, dy0Var);
            }
        } else {
            r60Var = new r60(this, dy0Var);
        }
        Object objX0 = r60Var.s;
        vz0 vz0Var = vz0.i;
        int i5 = r60Var.u;
        int i6 = 2;
        byte b2 = 1;
        cy0 cy0Var = null;
        try {
            if (i5 == 0) {
                mt.R(objX0);
                cn4 cn4Var = f;
                r60Var.i = context;
                str2 = str;
                r60Var.m = str2;
                r60Var.n = cn4Var;
                z2 = z;
                r60Var.q = z2;
                r60Var.u = 1;
                if (cn4Var.c(r60Var) != vz0Var) {
                    context2 = context;
                    an4Var = cn4Var;
                }
                return vz0Var;
            }
            if (i5 != 1) {
                if (i5 == 2) {
                    i3 = r60Var.r;
                    z3 = r60Var.q;
                    r11 = r60Var.n;
                    str3 = r60Var.m;
                    context2 = r60Var.i;
                    try {
                        mt.R(objX0);
                        r13 = r11;
                        h = null;
                        i = null;
                        j = null;
                        k = false;
                        l.evictAll();
                        try {
                            l60 l60Var = p60.Companion;
                            r60Var.i = null;
                            r60Var.m = str3;
                            r60Var.n = r13;
                            r60Var.q = z3;
                            r60Var.r = i3;
                            r60Var.u = 3;
                            l60Var.getClass();
                            n91 n91Var = wg1.a;
                            objX0 = ua3.x0(gz3.a, new s(context2, cy0Var, (byte) 14), r60Var);
                            if (objX0 != vz0Var) {
                                z4 = z3;
                                r14 = r13;
                                p60Var = (p60) objX0;
                                r60Var.i = null;
                                r60Var.m = str3;
                                r60Var.n = r14;
                                r60Var.o = p60Var;
                                r60Var.q = z4;
                                r60Var.r = i3;
                                r60Var.u = 4;
                                p60Var.getClass();
                                n91 n91Var2 = wg1.a;
                                objX0 = ua3.x0(gz3.a, new s(p60Var, str3, cy0Var, (byte) 15), r60Var);
                                if (objX0 != vz0Var) {
                                    z5 = z4;
                                    p60Var2 = p60Var;
                                    r16 = r14;
                                    String str5 = (String) objX0;
                                    h = p60Var2;
                                    i = str3;
                                    j = str5;
                                    k = true;
                                    c = 0;
                                    b = 0L;
                                    d = false;
                                    i2 = i3;
                                    r12 = r16;
                                    p60Var3 = h;
                                    if (p60Var3 == null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    str4 = j;
                                    if (str4 == null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    Triple triple = new Triple(p60Var3, str4, Boolean.valueOf(i2 != 0));
                                    r12.e(null);
                                    return triple;
                                }
                            }
                            return vz0Var;
                        } catch (CancellationException e2) {
                            throw e2;
                        } catch (Throwable th) {
                            th = th;
                            h();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11.e(null);
                        throw th;
                    }
                }
                if (i5 == 3) {
                    i3 = r60Var.r;
                    z4 = r60Var.q;
                    an4 an4Var2 = r60Var.n;
                    String str6 = r60Var.m;
                    try {
                        mt.R(objX0);
                        str3 = str6;
                        r14 = an4Var2;
                        p60Var = (p60) objX0;
                        try {
                            r60Var.i = null;
                            r60Var.m = str3;
                            r60Var.n = r14;
                            r60Var.o = p60Var;
                            r60Var.q = z4;
                            r60Var.r = i3;
                            r60Var.u = 4;
                            p60Var.getClass();
                            n91 n91Var3 = wg1.a;
                            objX0 = ua3.x0(gz3.a, new s(p60Var, str3, cy0Var, (byte) 15), r60Var);
                            if (objX0 != vz0Var) {
                                z5 = z4;
                                p60Var2 = p60Var;
                                r16 = r14;
                                String str7 = (String) objX0;
                                h = p60Var2;
                                i = str3;
                                j = str7;
                                k = true;
                                c = 0;
                                b = 0L;
                                d = false;
                                i2 = i3;
                                r12 = r16;
                                p60Var3 = h;
                                if (p60Var3 == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                str4 = j;
                                if (str4 == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                Triple triple2 = new Triple(p60Var3, str4, Boolean.valueOf(i2 != 0));
                                r12.e(null);
                                return triple2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z5 = z4;
                            p60Var2 = p60Var;
                            r15 = r14;
                            n91 n91Var4 = wg1.a;
                            yo2Var2 = gz3.a;
                            o60Var = new o60(p60Var2, cy0Var, b2);
                            r60Var.i = null;
                            r60Var.m = null;
                            r60Var.n = r15;
                            r60Var.o = null;
                            r60Var.p = th;
                            r60Var.q = z5;
                            r60Var.r = i3;
                            r60Var.u = 5;
                            if (ua3.x0(yo2Var2, o60Var, r60Var) != vz0Var) {
                                throw th;
                            }
                            return vz0Var;
                        }
                        return vz0Var;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Throwable th4) {
                        th = th4;
                        h();
                        throw th;
                    }
                }
                if (i5 != 4) {
                    if (i5 != 5) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th5 = r60Var.p;
                    an4 an4Var3 = r60Var.n;
                    try {
                        mt.R(objX0);
                        throw th5;
                    } catch (CancellationException e4) {
                        throw e4;
                    } catch (Throwable th6) {
                        th = th6;
                        h();
                        throw th;
                    }
                }
                i3 = r60Var.r;
                z5 = r60Var.q;
                p60Var2 = r60Var.o;
                an4 an4Var4 = r60Var.n;
                String str8 = r60Var.m;
                try {
                    mt.R(objX0);
                    str3 = str8;
                    r16 = an4Var4;
                    try {
                        String str9 = (String) objX0;
                        h = p60Var2;
                        i = str3;
                        j = str9;
                        k = true;
                        c = 0;
                        b = 0L;
                        d = false;
                        i2 = i3;
                        r12 = r16;
                        p60Var3 = h;
                        if (p60Var3 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        str4 = j;
                        if (str4 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        Triple triple3 = new Triple(p60Var3, str4, Boolean.valueOf(i2 != 0));
                        r12.e(null);
                        return triple3;
                    } catch (Throwable th7) {
                        th = th7;
                        r15 = r16;
                        n91 n91Var5 = wg1.a;
                        yo2Var2 = gz3.a;
                        o60Var = new o60(p60Var2, cy0Var, b2);
                        r60Var.i = null;
                        r60Var.m = null;
                        r60Var.n = r15;
                        r60Var.o = null;
                        r60Var.p = th;
                        r60Var.q = z5;
                        r60Var.r = i3;
                        r60Var.u = 5;
                        if (ua3.x0(yo2Var2, o60Var, r60Var) != vz0Var) {
                            throw th;
                        }
                        return vz0Var;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    r15 = an4Var4;
                    n91 n91Var6 = wg1.a;
                    yo2Var2 = gz3.a;
                    o60Var = new o60(p60Var2, cy0Var, b2);
                    r60Var.i = null;
                    r60Var.m = null;
                    r60Var.n = r15;
                    r60Var.o = null;
                    r60Var.p = th;
                    r60Var.q = z5;
                    r60Var.r = i3;
                    r60Var.u = 5;
                    if (ua3.x0(yo2Var2, o60Var, r60Var) != vz0Var) {
                        throw th;
                    }
                    return vz0Var;
                }
            }
            boolean z6 = r60Var.q;
            an4 an4Var5 = r60Var.n;
            String str10 = r60Var.m;
            context2 = r60Var.i;
            mt.R(objX0);
            z2 = z6;
            an4Var = an4Var5;
            str2 = str10;
            if (z2) {
                if (i2 != 0) {
                    n91 n91Var7 = wg1.a;
                    yo2Var = gz3.a;
                    siVar = new si(i6, cy0Var, b2);
                    r60Var.i = context2;
                    r60Var.m = str2;
                    r60Var.n = an4Var;
                    r60Var.q = z2;
                    r60Var.r = i2;
                    r60Var.u = 2;
                    if (ua3.x0(yo2Var, siVar, r60Var) != vz0Var) {
                        z3 = z2;
                        str3 = str2;
                        r13 = an4Var;
                        i3 = i2;
                        h = null;
                        i = null;
                        j = null;
                        k = false;
                        l.evictAll();
                        l60 l60Var2 = p60.Companion;
                        r60Var.i = null;
                        r60Var.m = str3;
                        r60Var.n = r13;
                        r60Var.q = z3;
                        r60Var.r = i3;
                        r60Var.u = 3;
                        l60Var2.getClass();
                        n91 n91Var8 = wg1.a;
                        objX0 = ua3.x0(gz3.a, new s(context2, cy0Var, (byte) 14), r60Var);
                        if (objX0 != vz0Var) {
                            z4 = z3;
                            r14 = r13;
                            p60Var = (p60) objX0;
                            r60Var.i = null;
                            r60Var.m = str3;
                            r60Var.n = r14;
                            r60Var.o = p60Var;
                            r60Var.q = z4;
                            r60Var.r = i3;
                            r60Var.u = 4;
                            p60Var.getClass();
                            n91 n91Var9 = wg1.a;
                            objX0 = ua3.x0(gz3.a, new s(p60Var, str3, cy0Var, (byte) 15), r60Var);
                            if (objX0 != vz0Var) {
                                z5 = z4;
                                p60Var2 = p60Var;
                                r16 = r14;
                                String str11 = (String) objX0;
                                h = p60Var2;
                                i = str3;
                                j = str11;
                                k = true;
                                c = 0;
                                b = 0L;
                                d = false;
                                i2 = i3;
                                r12 = r16;
                            }
                        }
                    }
                } else {
                    r12 = an4Var;
                }
                p60Var3 = h;
                if (p60Var3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                str4 = j;
                if (str4 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                Triple triple4 = new Triple(p60Var3, str4, Boolean.valueOf(i2 != 0));
                r12.e(null);
                return triple4;
            }
            try {
                i2 = !d(str2) ? 1 : 0;
                if (i2 != 0) {
                    n91 n91Var10 = wg1.a;
                    yo2Var = gz3.a;
                    siVar = new si(i6, cy0Var, b2);
                    r60Var.i = context2;
                    r60Var.m = str2;
                    r60Var.n = an4Var;
                    r60Var.q = z2;
                    r60Var.r = i2;
                    r60Var.u = 2;
                    if (ua3.x0(yo2Var, siVar, r60Var) != vz0Var) {
                        z3 = z2;
                        str3 = str2;
                        r13 = an4Var;
                        i3 = i2;
                        h = null;
                        i = null;
                        j = null;
                        k = false;
                        l.evictAll();
                        l60 l60Var3 = p60.Companion;
                        r60Var.i = null;
                        r60Var.m = str3;
                        r60Var.n = r13;
                        r60Var.q = z3;
                        r60Var.r = i3;
                        r60Var.u = 3;
                        l60Var3.getClass();
                        n91 n91Var11 = wg1.a;
                        objX0 = ua3.x0(gz3.a, new s(context2, cy0Var, (byte) 14), r60Var);
                        if (objX0 != vz0Var) {
                            z4 = z3;
                            r14 = r13;
                            p60Var = (p60) objX0;
                            r60Var.i = null;
                            r60Var.m = str3;
                            r60Var.n = r14;
                            r60Var.o = p60Var;
                            r60Var.q = z4;
                            r60Var.r = i3;
                            r60Var.u = 4;
                            p60Var.getClass();
                            n91 n91Var12 = wg1.a;
                            objX0 = ua3.x0(gz3.a, new s(p60Var, str3, cy0Var, (byte) 15), r60Var);
                            if (objX0 != vz0Var) {
                                z5 = z4;
                                p60Var2 = p60Var;
                                r16 = r14;
                                String str12 = (String) objX0;
                                h = p60Var2;
                                i = str3;
                                j = str12;
                                k = true;
                                c = 0;
                                b = 0L;
                                d = false;
                                i2 = i3;
                                r12 = r16;
                            }
                        }
                    }
                } else {
                    r12 = an4Var;
                }
                p60Var3 = h;
                if (p60Var3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                str4 = j;
                if (str4 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                Triple triple5 = new Triple(p60Var3, str4, Boolean.valueOf(i2 != 0));
                r12.e(null);
                return triple5;
            } catch (Throwable th9) {
                th = th9;
                r11 = an4Var;
                r11.e(null);
                throw th;
            }
            return vz0Var;
        } catch (Throwable th10) {
            th = th10;
            r11 = r60Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, dy0 dy0Var) {
        s60 s60Var;
        Context context;
        String str3;
        String str4;
        cn4 cn4Var;
        long j2;
        Exception exc;
        String str5;
        if (dy0Var instanceof s60) {
            s60Var = (s60) dy0Var;
            int i2 = s60Var.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s60Var.r = i2 - Integer.MIN_VALUE;
            } else {
                s60Var = new s60(this, dy0Var);
            }
        } else {
            s60Var = new s60(this, dy0Var);
        }
        Object objU = s60Var.p;
        vz0 vz0Var = vz0.i;
        int i3 = s60Var.r;
        cy0 cy0Var = null;
        try {
            try {
                try {
                    if (i3 == 0) {
                        mt.R(objU);
                        Context context2 = g;
                        if (context2 == null || !c() || System.currentTimeMillis() < b) {
                            return null;
                        }
                        cn4 cn4Var2 = f;
                        s60Var.i = str;
                        s60Var.m = str2;
                        s60Var.n = context2;
                        s60Var.o = cn4Var2;
                        s60Var.r = 1;
                        if (cn4Var2.c(s60Var) != vz0Var) {
                            context = context2;
                            str3 = str;
                            str4 = str2;
                            cn4Var = cn4Var2;
                        }
                        return vz0Var;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str5 = s60Var.i;
                        try {
                            mt.R(objU);
                            return (dh5) objU;
                        } catch (Exception e2) {
                            exc = e2;
                            Log.w("BotGuardTokenGen", "PO Token minting failed for " + str5 + ": " + exc.getMessage());
                            return null;
                        }
                    }
                    cn4Var = s60Var.o;
                    Context context3 = s60Var.n;
                    String str6 = s60Var.m;
                    String str7 = s60Var.i;
                    mt.R(objU);
                    context = context3;
                    str4 = str6;
                    str3 = str7;
                    c9 c9Var = new c9((Object) context, str3, str4, cy0Var, (byte) 4);
                    s60Var.i = str3;
                    s60Var.m = null;
                    s60Var.n = null;
                    s60Var.o = null;
                    s60Var.r = 2;
                    objU = dj6.u(j2, c9Var, s60Var);
                    if (objU != vz0Var) {
                        str5 = str3;
                        return (dh5) objU;
                    }
                    return vz0Var;
                } catch (Exception e3) {
                    exc = e3;
                    str5 = str3;
                    Log.w("BotGuardTokenGen", "PO Token minting failed for " + str5 + ": " + exc.getMessage());
                    return null;
                }
                if (d(str4)) {
                    String str8 = (String) l.get(str3);
                    String str9 = j;
                    if (str8 != null && str9 != null) {
                        dh5 dh5Var = new dh5(str8, str9);
                        cn4Var.e(null);
                        return dh5Var;
                    }
                }
                cn4Var.e(null);
                j2 = !d(str4) ? 10000L : 3000L;
            } catch (Throwable th) {
                cn4Var.e(null);
                throw th;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(Context context, String str, String str2, boolean z, dy0 dy0Var) throws Throwable {
        t60 t60Var;
        p60 p60Var;
        String str3;
        boolean zBooleanValue;
        Context context2;
        String str4;
        boolean z2;
        boolean z3;
        String str5;
        String str6;
        Throwable th;
        Object objF;
        if (dy0Var instanceof t60) {
            t60Var = (t60) dy0Var;
            int i2 = t60Var.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t60Var.t = i2 - Integer.MIN_VALUE;
            } else {
                t60Var = new t60(this, dy0Var);
            }
        } else {
            t60Var = new t60(this, dy0Var);
        }
        t60 t60Var2 = t60Var;
        Object objB = t60Var2.r;
        int i3 = t60Var2.t;
        cy0 cy0Var = null;
        Object obj = vz0.i;
        try {
            if (i3 == 0) {
                mt.R(objB);
                t60Var2.i = context;
                t60Var2.m = str;
                t60Var2.n = str2;
                t60Var2.p = z;
                t60Var2.t = 1;
                objB = b(context, str2, z, t60Var2);
                if (objB != obj) {
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        mt.R(objB);
                        return objB;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z3 = t60Var2.q;
                z2 = t60Var2.p;
                str6 = t60Var2.o;
                str5 = t60Var2.n;
                str4 = t60Var2.m;
                context2 = t60Var2.i;
                try {
                    mt.R(objB);
                    return new dh5((String) objB, str6);
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    if (!z3) {
                        throw th;
                    }
                    Log.w("BotGuardTokenGen", "Mint failed on existing engine; retrying with fresh engine");
                    t60Var2.i = null;
                    t60Var2.m = null;
                    t60Var2.n = null;
                    t60Var2.o = null;
                    t60Var2.p = z2;
                    t60Var2.q = z3;
                    t60Var2.t = 3;
                    Context context3 = context2;
                    objF = f(context3, str4, str5, true, t60Var2);
                    if (objF != obj) {
                        return obj;
                    }
                    return objF;
                }
            }
            z = t60Var2.p;
            str2 = t60Var2.n;
            str = t60Var2.m;
            context = t60Var2.i;
            mt.R(objB);
            t60Var2.i = context;
            t60Var2.m = str;
            t60Var2.n = str2;
            t60Var2.o = str3;
            t60Var2.p = z;
            t60Var2.q = zBooleanValue;
            t60Var2.t = 2;
            p60Var.getClass();
            n91 n91Var = wg1.a;
            objB = ua3.x0(gz3.a, new s(p60Var, str, cy0Var, (byte) 15), t60Var2);
            if (objB != obj) {
                context2 = context;
                str4 = str;
                z2 = z;
                z3 = zBooleanValue;
                str5 = str2;
                str6 = str3;
                return new dh5((String) objB, str6);
            }
        } catch (Throwable th3) {
            th = th3;
            context2 = context;
            str4 = str;
            z2 = z;
            z3 = zBooleanValue;
            str5 = str2;
            th = th;
            if (!z3) {
                throw th;
            }
            Log.w("BotGuardTokenGen", "Mint failed on existing engine; retrying with fresh engine");
            t60Var2.i = null;
            t60Var2.m = null;
            t60Var2.n = null;
            t60Var2.o = null;
            t60Var2.p = z2;
            t60Var2.q = z3;
            t60Var2.t = 3;
            Context context4 = context2;
            objF = f(context4, str4, str5, true, t60Var2);
            if (objF != obj) {
                return objF;
            }
        }
        Triple triple = (Triple) objB;
        p60Var = (p60) triple.i;
        str3 = (String) triple.m;
        zBooleanValue = ((Boolean) triple.n).booleanValue();
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object g(String str, dy0 dy0Var) {
        u60 u60Var;
        Unit unit = Unit.a;
        if (dy0Var instanceof u60) {
            u60Var = (u60) dy0Var;
            int i2 = u60Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u60Var.n = i2 - Integer.MIN_VALUE;
            } else {
                u60Var = new u60(this, dy0Var);
            }
        } else {
            u60Var = new u60(this, dy0Var);
        }
        Object objU = u60Var.i;
        vz0 vz0Var = vz0.i;
        int i3 = u60Var.n;
        try {
            if (i3 == 0) {
                mt.R(objU);
                Context context = g;
                if (context != null && !wv6.f0(str) && c() && System.currentTimeMillis() >= b) {
                    u uVar = new u((Object) this, (Object) context, (Object) str, (cy0) null, (byte) 12);
                    u60Var.n = 1;
                    objU = dj6.u(10000L, uVar, u60Var);
                    if (objU == vz0Var) {
                        return vz0Var;
                    }
                }
                return unit;
            }
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objU);
        } catch (Throwable unused) {
        }
        return unit;
    }
}
