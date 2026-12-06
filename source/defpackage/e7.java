package defpackage;

import android.util.Log;
import com.auditive.app.data.lossless.NativeSecrets;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e7 {
    public static final w6 Companion = new w6();
    public final hw4 a;
    public final NativeSecrets b;
    public final String c;
    public final rd3 d;

    public e7(String str, hw4 hw4Var, NativeSecrets nativeSecrets, int i) {
        if ((i & 2) != 0) {
            gw4 gw4Var = new gw4();
            gw4Var.b(6L);
            gw4Var.c(8L);
            hw4Var = new hw4(gw4Var);
        }
        str.getClass();
        this.a = hw4Var;
        this.b = nativeSecrets;
        Companion.getClass();
        this.c = w6.a(str);
        this.d = y81.m(new u2((byte) 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var) {
        y6 y6Var;
        if (dy0Var instanceof y6) {
            y6Var = (y6) dy0Var;
            int i = y6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                y6Var.n = i - Integer.MIN_VALUE;
            } else {
                y6Var = new y6(this, dy0Var);
            }
        } else {
            y6Var = new y6(this, dy0Var);
        }
        Object objX0 = y6Var.i;
        int i2 = y6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            z6 z6Var = new z6(this, cy0Var, (byte) 0);
            y6Var.n = 1;
            objX0 = ua3.x0(e81Var, z6Var, y6Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(dy0 dy0Var) {
        a7 a7Var;
        if (dy0Var instanceof a7) {
            a7Var = (a7) dy0Var;
            int i = a7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                a7Var.n = i - Integer.MIN_VALUE;
            } else {
                a7Var = new a7(this, dy0Var);
            }
        } else {
            a7Var = new a7(this, dy0Var);
        }
        Object objX0 = a7Var.i;
        int i2 = a7Var.n;
        cy0 cy0Var = null;
        byte b = 1;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            tq6 tq6Var = new tq6(this, cy0Var, b);
            a7Var.n = 1;
            objX0 = ua3.x0(e81Var, tq6Var, a7Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, boolean z, dy0 dy0Var) {
        b7 b7Var;
        if (dy0Var instanceof b7) {
            b7Var = (b7) dy0Var;
            int i = b7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                b7Var.n = i - Integer.MIN_VALUE;
            } else {
                b7Var = new b7(this, dy0Var);
            }
        } else {
            b7Var = new b7(this, dy0Var);
        }
        Object objX0 = b7Var.i;
        int i2 = b7Var.n;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            c6 c6Var = new c6(this, str, z, str2, (cy0) null);
            b7Var.n = 1;
            objX0 = ua3.x0(e81Var, c6Var, b7Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    public final void d(String str, xn0 xn0Var) {
        String str2;
        NativeSecrets nativeSecrets = this.b;
        Pair pairA = nativeSecrets != null ? nativeSecrets.a(str) : null;
        if (pairA != null) {
            xn0Var.A("X-LW-TS", (String) pairA.i);
            xn0Var.A("X-LW-Sign", (String) pairA.m);
            return;
        }
        try {
            String path = new URI(str).getPath();
            if (path == null) {
                path = "/";
            }
            Pattern patternCompile = Pattern.compile("/a/([^/]+)");
            patternCompile.getClass();
            Matcher matcher = patternCompile.matcher(path);
            matcher.getClass();
            f14 f14VarQ = ob1.q(matcher, 0, path);
            if (f14VarQ != null && (str2 = (String) ((d14) f14VarQ.a()).get(1)) != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
                String upperCase = "GET".toUpperCase(Locale.ROOT);
                upperCase.getClass();
                String str3 = strValueOf + "\n" + upperCase + "\n" + path + "\n" + str2;
                Mac mac = Mac.getInstance("HmacSHA256");
                Charset charset = cj0.a;
                byte[] bytes = "36d96a751b12ee481c281a8a8e64c482d0c1634a22061ab72f40175017818b85".getBytes(charset);
                bytes.getClass();
                mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
                byte[] bytes2 = str3.getBytes(charset);
                bytes2.getClass();
                byte[] bArrDoFinal = mac.doFinal(bytes2);
                bArrDoFinal.getClass();
                String strC0 = qr.c0(bArrDoFinal, VideoStream.RESOLUTION_UNKNOWN, new u2((byte) 4), 30);
                xn0Var.A("X-LW-TS", strValueOf);
                xn0Var.A("X-LW-Sign", strC0);
            }
        } catch (Exception e) {
            Log.w("AddonClient", "Failed to sign addon request: " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, boolean z, boolean z2, dy0 dy0Var) {
        c7 c7Var;
        if (dy0Var instanceof c7) {
            c7Var = (c7) dy0Var;
            int i = c7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7Var.n = i - Integer.MIN_VALUE;
            } else {
                c7Var = new c7(this, dy0Var);
            }
        } else {
            c7Var = new c7(this, dy0Var);
        }
        Object objX0 = c7Var.i;
        int i2 = c7Var.n;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            d7 d7Var = new d7(this, str, z, str2, z2, (cy0) null);
            c7Var.n = 1;
            objX0 = ua3.x0(e81Var, d7Var, c7Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }
}
