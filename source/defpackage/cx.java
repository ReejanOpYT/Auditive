package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cx {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    public cx(Context context, s5 s5Var) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = s5Var;
        int i = nl7.a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.d = handler;
        int i2 = nl7.a;
        this.e = i2 >= 23 ? new ax(this, (byte) 0) : null;
        this.f = i2 >= 21 ? new pn(this, (byte) 1) : null;
        yw ywVar = yw.c;
        if (i2 >= 17) {
            String str = nl7.c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
            } else {
                uriFor = null;
            }
        } else {
            uriFor = null;
        }
        this.g = uriFor != null ? new bx(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public void a(th3 th3Var) {
        xn0 xn0Var = (xn0) this.g;
        if (xn0Var == null || th3Var != ((th3) this.h) || xn0Var.a()) {
            this.h = th3Var;
            xn0Var = new xn0((ul) this.b, (jc1) this.d, (xa2) this.e, jl6.h((k77) this.c, th3Var), (List) this.f, this.a);
        }
        this.g = xn0Var;
    }

    public void b(yw ywVar) {
        if (!this.a || ywVar.equals((yw) this.h)) {
            return;
        }
        this.h = ywVar;
        l61 l61Var = (l61) ((s5) this.c).m;
        l5.j(l61Var.g0 == Looper.myLooper());
        if (ywVar.equals(l61Var.E())) {
            return;
        }
        l61Var.x = ywVar;
        vx vxVar = l61Var.s;
        if (vxVar != null) {
            vxVar.j();
        }
    }

    public FileInputStream c(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((al5) this.c).l();
            return null;
        }
    }

    public void d(int i, Serializable serializable) {
        ((Executor) this.b).execute(new yc1(this, i, serializable));
    }

    public cx(ul ulVar, jc1 jc1Var, xa2 xa2Var, k77 k77Var, List list, boolean z) {
        this.b = ulVar;
        this.c = k77Var;
        this.a = z;
        this.d = jc1Var;
        this.e = xa2Var;
        this.f = list;
    }

    public cx(AssetManager assetManager, Executor executor, al5 al5Var, String str, File file) {
        byte[] bArr;
        this.a = false;
        this.b = executor;
        this.c = al5Var;
        this.f = str;
        this.e = file;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            bArr = dr7.K0;
        } else {
            bArr = (i == 29 || i == 30) ? dr7.L0 : null;
        }
        this.d = bArr;
    }
}
