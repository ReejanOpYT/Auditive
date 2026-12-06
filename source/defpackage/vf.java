package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vf implements ns1, by6 {
    public Context i;

    public vf(Context context, byte b) {
        switch (b) {
            case 3:
                this.i = context.getApplicationContext();
                break;
            default:
                this.i = context.getApplicationContext();
                break;
        }
    }

    @Override // defpackage.ns1
    public void a(ad1 ad1Var) {
        fu0 fu0Var = new fu0("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), fu0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ki((Object) this, (Object) ad1Var, (Object) threadPoolExecutor, (byte) 6));
    }

    public z21 b() {
        Context context = this.i;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        z21 z21Var = new z21();
        z21Var.i = rh1.a(m35.v);
        p73 p73Var = new p73(context);
        z21Var.m = p73Var;
        byte b = 0;
        z21Var.n = rh1.a(new rb4(p73Var, new lw1(p73Var, (byte) 2), b));
        p73 p73Var2 = z21Var.m;
        byte b2 = 1;
        tm5 tm5VarA = rh1.a(new rb4(new lw1(p73Var2, b2), new lw1(p73Var2, b), b2));
        z21Var.o = tm5VarA;
        bx1 bx1Var = new bx1(b2);
        p73 p73Var3 = z21Var.m;
        v26 v26Var = new v26(p73Var3, tm5VarA, bx1Var, b);
        tm5 tm5Var = z21Var.i;
        tm5 tm5Var2 = z21Var.n;
        z21Var.p = rh1.a(new v26(new p91(tm5Var, tm5Var2, v26Var, tm5VarA, tm5VarA), new kk7(p73Var3, tm5Var2, tm5VarA, v26Var, tm5Var, tm5VarA, tm5VarA), new su7(tm5Var, tm5VarA, v26Var, tm5VarA), b2));
        return z21Var;
    }

    @Override // defpackage.by6
    public cy6 c(eg1 eg1Var) {
        Context context = this.i;
        String str = (String) eg1Var.m;
        gw gwVar = (gw) eg1Var.o;
        gwVar.getClass();
        if (str == null || str.length() == 0) {
            ed0.j("Must set a non-null database name to a configuration that uses the no backup directory.");
            return null;
        }
        eg1 eg1Var2 = new eg1(context, str, gwVar, true);
        return new pe2((Context) eg1Var2.n, (String) eg1Var2.m, (gw) eg1Var2.o, eg1Var2.i);
    }

    public Typeface d(gw5 gw5Var) {
        Context context = this.i;
        if (!(gw5Var instanceof gw5)) {
            return null;
        }
        Typeface typefaceA = ow5.a(context);
        typefaceA.getClass();
        zb2 zb2Var = gw5Var.b;
        ThreadLocal threadLocal = rh7.a;
        if (typefaceA == null) {
            return null;
        }
        if (zb2Var.a.isEmpty()) {
            return typefaceA;
        }
        ThreadLocal threadLocal2 = rh7.a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typefaceA);
        paint.setFontVariationSettings(se.x(zb2Var, context));
        return paint.getTypeface();
    }

    public /* synthetic */ vf(Context context, char c) {
        this.i = context;
    }
}
