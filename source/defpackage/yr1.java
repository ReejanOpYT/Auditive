package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class yr1 implements yl0, ey0, dr2, kz0 {
    public static final cr4 A;
    public static final cr4 B;
    public static final cr4 C;
    public static final cr4 D;
    public static dq5 F;
    public static final hs6 I;
    public static final yr1 R;
    public static final yr1 S;
    public static final yr1 T;
    public static final yr1 U;
    public static final yr1 m;
    public static final ve q;
    public final /* synthetic */ byte i;
    public static final yr1 n = new yr1(3);
    public static final ed0 o = new ed0((byte) 24);
    public static final ve p = new ve(0);
    public static final ve r = new ve(2);
    public static final int[] s = {8, 13, 11, 2, 0, 1, 7};
    public static final yr1 t = new yr1(7);
    public static final tr5 u = new tr5(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final /* synthetic */ yr1 v = new yr1(9);
    public static final /* synthetic */ yr1 w = new yr1(10);
    public static final yr1 x = new yr1(11);
    public static final /* synthetic */ yr1 y = new yr1(12);
    public static final yr1 z = new yr1(13);
    public static final yr1 E = new yr1(15);
    public static final hs6 G = new hs6(5);
    public static final hs6 H = new hs6(6);
    public static final yr1 J = new yr1(18);
    public static final yr1 K = new yr1(19);
    public static final yr1 L = new yr1(20);
    public static final yr1 M = new yr1(21);
    public static final yr1 N = new yr1(22);
    public static final yr1 O = new yr1(23);
    public static final yr1 P = new yr1(24);
    public static final yr1 Q = new yr1(25);

    static {
        byte b = 1;
        m = new yr1(b);
        q = new ve(b);
        byte b2 = 26;
        A = new cr4(b2);
        byte b3 = 27;
        B = new cr4(b3);
        byte b4 = 28;
        C = new cr4(b4);
        byte b5 = 29;
        D = new cr4(b5);
        I = new hs6(b2);
        R = new yr1(b2);
        S = new yr1(b3);
        T = new yr1(b4);
        U = new yr1(b5);
    }

    public /* synthetic */ yr1(byte b) {
        this.i = b;
    }

    public static void a(ArrayList arrayList, int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= 7) {
                i2 = -1;
                break;
            } else if (s[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    public static Bitmap b(int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(540, 720, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 540.0f, 720.0f, new int[]{i, -15591910, -16250098}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 540.0f, 720.0f, paint);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yl0
    public void d(nw2 nw2Var, uy6 uy6Var) {
        cy0 cy0Var = null;
        switch (this.i) {
            case 1:
                nw2Var.r.f(dy2.h, new p7((gg2) uy6Var, cy0Var, (byte) 0));
                break;
            default:
                nw2Var.o.f(dy2.l, new q7((ig2) uy6Var, cy0Var, (byte) 1));
                break;
        }
    }

    @Override // defpackage.ey0
    public Object g(Object obj) {
        return (mv5) obj;
    }

    public String toString() {
        switch (this.i) {
            case 11:
                return "coil.request.NullRequestData";
            default:
                return super.toString();
        }
    }
}
