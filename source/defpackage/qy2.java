package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import com.auditive.app.LastWaveApplication;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qy2 implements i70, ey0, kc1, yl0 {
    public static gq5 E;
    public static volatile File Q;
    public final /* synthetic */ byte i;
    public static final u40 m = new u40(-1.0f, -1.0f);
    public static final u40 n = new u40(0.0f, -1.0f);
    public static final u40 o = new u40(1.0f, -1.0f);
    public static final u40 p = new u40(-1.0f, 0.0f);
    public static final u40 q = new u40(0.0f, 0.0f);
    public static final u40 r = new u40(1.0f, 0.0f);
    public static final u40 s = new u40(-1.0f, 1.0f);
    public static final u40 t = new u40(0.0f, 1.0f);
    public static final u40 u = new u40(1.0f, 1.0f);
    public static final t40 v = new t40(-1.0f);
    public static final t40 w = new t40(0.0f);
    public static final t40 x = new t40(1.0f);
    public static final s40 y = new s40(-1.0f);
    public static final s40 z = new s40(0.0f);
    public static final s40 A = new s40(1.0f);
    public static final qy2 B = new qy2(2);
    public static final qy2 C = new qy2(3);
    public static final qy2 D = new qy2(4);
    public static final qy2 F = new qy2(5);
    public static final qy2 G = new qy2(6);
    public static final qy2 H = new qy2(7);
    public static final /* synthetic */ qy2 I = new qy2(8);
    public static final qy2 J = new qy2(9);
    public static final qy2 K = new qy2(10);
    public static final qy2 L = new qy2(11);
    public static final qy2 M = new qy2(12);
    public static final qy2 N = new qy2(13);
    public static final qy2 O = new qy2(14);
    public static final qy2 P = new qy2(15);
    public static final qy2 R = new qy2(16);
    public static final mt7 S = new mt7();
    public static final qy2 T = new qy2(18);
    public static final qy2 U = new qy2(19);
    public static final qy2 V = new qy2(20);
    public static final qy2 W = new qy2(21);
    public static final qy2 X = new qy2(22);
    public static final qy2 Y = new qy2(23);
    public static final qy2 Z = new qy2(24);
    public static final qy2 a0 = new qy2(25);
    public static final qy2 b0 = new qy2(26);
    public static final qy2 c0 = new qy2(27);
    public static final qy2 d0 = new qy2(28);
    public static final qy2 e0 = new qy2(29);

    public /* synthetic */ qy2(byte b) {
        this.i = b;
    }

    public static final gq5 b(Context context) {
        gq5 gq5Var = E;
        if (gq5Var != null) {
            return gq5Var;
        }
        synchronized (D) {
            try {
                gq5 gq5Var2 = E;
                if (gq5Var2 != null) {
                    return gq5Var2;
                }
                Context applicationContext = context.getApplicationContext();
                LastWaveApplication lastWaveApplication = applicationContext instanceof LastWaveApplication ? (LastWaveApplication) applicationContext : null;
                gq5 gq5VarC = lastWaveApplication != null ? lastWaveApplication.c() : new vn(context).e();
                E = gq5VarC;
                return gq5VarC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(String str) {
        try {
            File file = Q;
            if (file == null) {
                return;
            }
            String str2 = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US).format(new Date());
            synchronized (P) {
                String str3 = str2 + Stream.ID_UNKNOWN + str + "\n";
                Charset charset = cj0.a;
                charset.getClass();
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    c62.b0(fileOutputStream, str3, charset);
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m35.k(fileOutputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static String f(Context context) {
        Object dx5Var;
        context.getClass();
        try {
            File file = new File(context.getApplicationInfo().dataDir, "auditive_startup_trail.log");
            if (file.exists()) {
                String strS0 = on0.s0(on0.N0(60, c62.U(file, cj0.a)), "\n", null, null, null, 62);
                boolean zF0 = wv6.f0(strS0);
                dx5Var = strS0;
                if (zF0) {
                    dx5Var = "(empty startup trail)";
                }
            } else {
                dx5Var = "(no startup trail)";
            }
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Throwable thA = ex5.a(dx5Var);
        Object objO = dx5Var;
        if (thA != null) {
            objO = g21.o("(startup trail unreadable: ", thA.getMessage(), ")");
        }
        return (String) objO;
    }

    @Override // defpackage.i70
    public Rect a(Activity activity) throws Exception {
        h70 h70Var = i70.a;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            h70Var.getClass();
            Log.w(h70.b, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                    throw e2;
                }
                h70Var.getClass();
                Log.w(h70.b, e2);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    @Override // defpackage.kc1
    public float c(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yl0
    public void d(nw2 nw2Var, uy6 uy6Var) {
        cy0 cy0Var = null;
        switch (this.i) {
            case 14:
                nw2Var.o.f(dy2.i, new zb(uy6Var, cy0Var, (byte) 5));
                break;
            default:
                nw2Var.p.f(dy2.p, new p7((kg2) uy6Var, cy0Var, (byte) 4));
                break;
        }
    }

    @Override // defpackage.ey0
    public Object g(Object obj) {
        ((vw5) obj).close();
        return Unit.a;
    }

    public String toString() {
        switch (this.i) {
            case 8:
                return "Modifier";
            default:
                return super.toString();
        }
    }
}
