package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;
import com.auditive.app.playback.PlayableTrack;
import java.util.regex.Pattern;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pf0 {
    private static final hf0 Companion = new hf0();
    public static final gt5 e = new gt5("\\((?:from|official|lyrical|video|audio)[^)]*\\)|\\[[^]]*]|\\b(?:official (?:video|audio|music video)|lyrical|full song|4k video)\\b", ht5.IGNORE_CASE);
    public final hw4 a;
    public final es4 b;
    public final tc c;
    public final cn4 d;

    public pf0(hw4 hw4Var, es4 es4Var) {
        hw4Var.getClass();
        es4Var.getClass();
        this.a = hw4Var;
        this.b = es4Var;
        this.c = new tc(64, 0.75f, true, (byte) 1);
        this.d = new cn4();
    }

    public static String b(String str) {
        String strD0 = wv6.D0(e.g(str, Stream.ID_UNKNOWN), " | ");
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strD0).replaceAll(Stream.ID_UNKNOWN);
        strReplaceAll.getClass();
        String string = wv6.I0(strReplaceAll).toString();
        return wv6.f0(string) ? str : string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public final Object a(PlayableTrack playableTrack, boolean z, n63 n63Var) {
        if0 if0Var;
        Object dx5Var;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        String strB = b(playableTrack.getTitle());
        String strB2 = b(playableTrack.getArtist());
        if (!wv6.f0(strB) && !wv6.f0(strB2)) {
            String album = playableTrack.getAlbum();
            String str = (album == null || wv6.f0(album)) ? null : album;
            String videoId = playableTrack.getVideoId();
            if (videoId == null) {
                videoId = g21.o(strB2, "-", strB);
            } else {
                if (wv6.f0(videoId)) {
                    videoId = null;
                }
                if (videoId == null) {
                    videoId = g21.o(strB2, "-", strB);
                }
            }
            String strB3 = b(strB);
            String strB4 = b(strB2);
            if (!wv6.f0(strB3) && !wv6.f0(strB4)) {
                String strConcat = "song|".concat(videoId);
                synchronized (this.c) {
                    if0Var = (if0) this.c.get(strConcat);
                }
                if (if0Var != null) {
                    boolean z2 = str != null;
                    se0 se0Var = if0Var.a;
                    if (se0Var != null || if0Var.b || !z2) {
                        return se0Var;
                    }
                }
                if (!z) {
                    es4 es4Var = this.b;
                    es4Var.getClass();
                    try {
                        ConnectivityManager connectivityManager = es4Var.a;
                        dx5Var = Boolean.valueOf((connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) ? false : networkCapabilities.hasTransport(0));
                    } catch (Throwable th) {
                        dx5Var = new dx5(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (dx5Var instanceof dx5) {
                        dx5Var = obj;
                    }
                    if (((Boolean) dx5Var).booleanValue()) {
                        Log.d("CanvasRepository", "Skipping online canvas fetch on cellular connection (cellularAllowed=false)");
                        if (if0Var != null) {
                            return if0Var.a;
                        }
                        return null;
                    }
                }
                return d(strConcat, str != null, new lf0(this, strB3, strB4, str, null), n63Var);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005a -> B:26:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.sf2[] r11, defpackage.jf0 r12, defpackage.dy0 r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.mf0
            if (r0 == 0) goto L13
            r0 = r13
            mf0 r0 = (defpackage.mf0) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            mf0 r0 = new mf0
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r10 = r0.p
            int r13 = r0.r
            r1 = 1
            r2 = 0
            if (r13 == 0) goto L38
            if (r13 != r1) goto L32
            int r11 = r0.o
            int r12 = r0.n
            sf2 r13 = r0.m
            java.lang.Object[] r3 = r0.i
            sf2[] r3 = (defpackage.sf2[]) r3
            defpackage.mt.R(r10)     // Catch: java.lang.Throwable -> L30
            goto L5d
        L30:
            r10 = move-exception
            goto L64
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r10)
            return r2
        L38:
            defpackage.mt.R(r10)
            int r10 = r11.length
            r13 = 0
            r9 = r11
            r11 = r10
            r10 = r9
            r9 = r13
            r13 = r12
            r12 = r9
        L43:
            if (r12 >= r11) goto Lb2
            r3 = r10[r12]
            r0.i = r10     // Catch: java.lang.Throwable -> L60
            r0.m = r13     // Catch: java.lang.Throwable -> L60
            r0.n = r12     // Catch: java.lang.Throwable -> L60
            r0.o = r11     // Catch: java.lang.Throwable -> L60
            r0.r = r1     // Catch: java.lang.Throwable -> L60
            java.lang.Object r3 = r3.invoke(r0)     // Catch: java.lang.Throwable -> L60
            vz0 r4 = defpackage.vz0.i
            if (r3 != r4) goto L5a
            return r4
        L5a:
            r9 = r3
            r3 = r10
            r10 = r9
        L5d:
            se0 r10 = (defpackage.se0) r10     // Catch: java.lang.Throwable -> L30
            goto L6a
        L60:
            r3 = move-exception
            r9 = r3
            r3 = r10
            r10 = r9
        L64:
            dx5 r4 = new dx5
            r4.<init>(r10)
            r10 = r4
        L6a:
            java.lang.Throwable r4 = defpackage.ex5.a(r10)
            java.lang.String r5 = "CanvasRepository"
            if (r4 == 0) goto L87
            java.lang.String r4 = r4.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Source lookup failed: "
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            android.util.Log.d(r5, r4)
        L87:
            boolean r4 = r10 instanceof defpackage.dx5
            if (r4 == 0) goto L8c
            r10 = r2
        L8c:
            se0 r10 = (defpackage.se0) r10
            if (r10 != 0) goto L91
            goto Lae
        L91:
            java.lang.Object r4 = r13.invoke(r10)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto Lb1
            java.lang.String r4 = r10.d
            java.lang.String r10 = r10.e
            java.lang.String r6 = "' by '"
            java.lang.String r7 = "'"
            java.lang.String r8 = "Rejected canvas mismatch: '"
            java.lang.String r10 = defpackage.gn4.q(r8, r4, r6, r10, r7)
            android.util.Log.d(r5, r10)
        Lae:
            int r12 = r12 + r1
            r10 = r3
            goto L43
        Lb1:
            return r10
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf0.c(sf2[], jf0, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, boolean z, lf0 lf0Var, dy0 dy0Var) throws Throwable {
        nf0 nf0Var;
        an4 an4Var;
        an4 an4Var2;
        String str2;
        boolean z2;
        se0 se0Var;
        if (dy0Var instanceof nf0) {
            nf0Var = (nf0) dy0Var;
            int i = nf0Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                nf0Var.r = i - Integer.MIN_VALUE;
            } else {
                nf0Var = new nf0(this, dy0Var);
            }
        } else {
            nf0Var = new nf0(this, dy0Var);
        }
        Object obj = nf0Var.p;
        vz0 vz0Var = vz0.i;
        int i2 = nf0Var.r;
        boolean z3 = true;
        cy0 cy0Var = null;
        try {
            if (i2 == 0) {
                mt.R(obj);
                an4Var = this.d;
                nf0Var.i = str;
                nf0Var.m = lf0Var;
                nf0Var.n = an4Var;
                nf0Var.o = z;
                nf0Var.r = 1;
                if (an4Var.c(nf0Var) != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = nf0Var.o;
                an4Var2 = nf0Var.n;
                str2 = nf0Var.i;
                try {
                    mt.R(obj);
                    se0Var = (se0) obj;
                    synchronized (this.c) {
                        this.c.put(str2, new if0(se0Var, z2));
                    }
                    an4Var = an4Var2;
                    an4Var.e(null);
                    return se0Var;
                } catch (Throwable th) {
                    th = th;
                    an4Var2.e(null);
                    throw th;
                }
            }
            z = nf0Var.o;
            an4 an4Var3 = nf0Var.n;
            lf0Var = nf0Var.m;
            String str3 = nf0Var.i;
            mt.R(obj);
            an4Var = an4Var3;
            str = str3;
            synchronized (this.c) {
                if0 if0Var = (if0) this.c.get(str);
                byte b = 0;
                if (if0Var != null) {
                    se0Var = if0Var.a;
                    if (se0Var == null && !if0Var.b && z) {
                        z3 = false;
                    }
                    if (z3) {
                    }
                }
                n91 n91Var = wg1.a;
                e81 e81Var = e81.n;
                of0 of0Var = new of0(b, cy0Var, lf0Var);
                nf0Var.i = str;
                nf0Var.m = null;
                nf0Var.n = an4Var;
                nf0Var.o = z;
                nf0Var.r = 2;
                Object objX0 = ua3.x0(e81Var, of0Var, nf0Var);
                if (objX0 != vz0Var) {
                    str2 = str;
                    z2 = z;
                    an4Var2 = an4Var;
                    obj = objX0;
                    se0Var = (se0) obj;
                    synchronized (this.c) {
                        this.c.put(str2, new if0(se0Var, z2));
                        an4Var = an4Var2;
                    }
                }
                return vz0Var;
            }
            an4Var.e(null);
            return se0Var;
        } catch (Throwable th2) {
            th = th2;
            an4Var2 = an4Var;
            an4Var2.e(null);
            throw th;
        }
    }
}
