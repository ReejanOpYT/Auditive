package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gx {
    private static final ex Companion = new ex();
    public final cn4 a;
    public final c90 b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile bv3 g;
    public volatile float h;
    public volatile dv5 i;

    public gx(tv1 tv1Var, ve6 ve6Var, uz0 uz0Var, nv3 nv3Var) {
        tv1Var.getClass();
        ve6Var.getClass();
        uz0Var.getClass();
        this.a = new cn4();
        cy0 cy0Var = null;
        this.b = vx4.I(-1, 6, null);
        new vv1();
        this.g = bv3.OFF;
        n91 n91Var = wg1.a;
        ua3.Y(uz0Var, n91Var, null, new o9(this, cy0Var, (byte) 1), 2);
        ua3.Y(uz0Var, n91Var, null, new s(tv1Var, this, cy0Var, (byte) 8), 2);
        ua3.Y(uz0Var, n91Var, null, new s(ve6Var, this, cy0Var, (byte) 9), 2);
        ua3.Y(uz0Var, n91Var, null, new s(nv3Var, this, cy0Var, (byte) 10), 2);
    }

    public final void a() {
        dv5 dv5Var = this.i;
        bv3 bv3Var = this.g;
        float f = this.h;
        bv3Var.getClass();
        if (bv3Var == bv3.OFF || dv5Var == null) {
            return;
        }
        Float f2 = dv5Var.c;
        Float f3 = dv5Var.d;
        Float f4 = dv5Var.b;
        Float f5 = dv5Var.a;
        if (f5 == null && f4 == null) {
            return;
        }
        int[] iArr = cv3.a;
        if (iArr[bv3Var.ordinal()] != 1 ? f5 != null : f4 == null) {
            f4 = f5;
        }
        if (f4 != null) {
            float fFloatValue = f4.floatValue();
            if (iArr[bv3Var.ordinal()] != 1 ? f2 == null : f3 != null) {
                f2 = f3;
            }
            float fL = zc1.l(fFloatValue + (Math.abs(f) <= Float.MAX_VALUE ? zc1.l(f, -12.0f, 12.0f) : 0.0f), -15.0f, 15.0f);
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                if (Math.abs(fFloatValue2) > Float.MAX_VALUE || fFloatValue2 <= 0.0f || Math.abs(fL) > Float.MAX_VALUE) {
                    return;
                }
                Math.abs(((float) Math.log10(1.0f / fFloatValue2)) * 20.0f);
            }
        }
    }

    public final void b() {
        this.b.o(Unit.a);
    }

    public final void c(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        b();
    }

    public final void d(pc2 pc2Var) {
        String lowerCase;
        dv5 dv5Var;
        ob4 ob4Var;
        String str;
        if (pc2Var == null || (str = pc2Var.w) == null) {
            lowerCase = null;
        } else {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = VideoStream.RESOLUTION_UNKNOWN;
        }
        if (!wv6.P(lowerCase, "eac3", false) && !wv6.P(lowerCase, "ec-3", false) && !wv6.P(lowerCase, "ac-3", false)) {
            wv6.P(lowerCase, "ac3", false);
        }
        if (pc2Var == null || (ob4Var = pc2Var.u) == null) {
            dv5Var = new dv5(null, null, null, null);
        } else {
            nb4[] nb4VarArr = ob4Var.i;
            if (nb4VarArr.length == 0) {
                dv5Var = new dv5(null, null, null, null);
            } else {
                HashMap map = new HashMap();
                for (nb4 nb4Var : nb4VarArr) {
                    nb4Var.getClass();
                    if (nb4Var instanceof dq7) {
                        dq7 dq7Var = (dq7) nb4Var;
                        String str2 = dq7Var.i;
                        str2.getClass();
                        String string = wv6.I0(str2).toString();
                        if (string.length() > 0 && !map.containsKey(string)) {
                            map.put(string, dq7Var.m);
                        }
                    } else if (nb4Var instanceof g67) {
                        g67 g67Var = (g67) nb4Var;
                        String str3 = g67Var.i;
                        if (ua3.m(str3, "TXXX")) {
                            str3 = g67Var.m;
                            if (str3 == null) {
                                str3 = VideoStream.RESOLUTION_UNKNOWN;
                            }
                        } else {
                            str3.getClass();
                        }
                        String str4 = g67Var.n;
                        if (str4 == null) {
                            str4 = null;
                        } else if (wv6.f0(str4)) {
                            m23 m23Var = g67Var.o;
                            m23Var.getClass();
                            String str5 = (String) on0.m0(m23Var);
                            str4 = str5 == null ? VideoStream.RESOLUTION_UNKNOWN : str5;
                        }
                        if (str4 == null) {
                            str4 = VideoStream.RESOLUTION_UNKNOWN;
                        }
                        if (!wv6.f0(str3) && !wv6.f0(str4) && !map.containsKey(str3)) {
                            map.put(str3, str4);
                        }
                    }
                }
                if (map.isEmpty()) {
                    dv5Var = new dv5(null, null, null, null);
                } else {
                    HashMap map2 = new HashMap(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        String str6 = (String) entry.getKey();
                        String str7 = (String) entry.getValue();
                        String upperCase = wv6.I0(str6).toString().toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        if (upperCase.length() > 0 && !map2.containsKey(upperCase)) {
                            map2.put(upperCase, str7);
                        }
                    }
                    dv5Var = new dv5(be1.l0((String) map2.get("REPLAYGAIN_TRACK_GAIN")), be1.l0((String) map2.get("REPLAYGAIN_ALBUM_GAIN")), be1.n0((String) map2.get("REPLAYGAIN_TRACK_PEAK")), be1.n0((String) map2.get("REPLAYGAIN_ALBUM_PEAK")));
                }
            }
        }
        this.i = dv5Var;
        a();
        b();
    }
}
