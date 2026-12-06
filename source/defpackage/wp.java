package defpackage;

import android.app.LocaleManager;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wp {
    public static final tp Companion = new tp();
    public final Context a;
    public final ve6 b;
    public final uz0 c;
    public volatile boolean d;

    public wp(Context context, ve6 ve6Var, uz0 uz0Var) {
        ve6Var.getClass();
        uz0Var.getClass();
        this.a = context;
        this.b = ve6Var;
        this.c = uz0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(dy0 dy0Var) {
        up upVar;
        ve6 ve6Var = this.b;
        if (dy0Var instanceof up) {
            upVar = (up) dy0Var;
            int i = upVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                upVar.n = i - Integer.MIN_VALUE;
            } else {
                upVar = new up(this, dy0Var);
            }
        } else {
            upVar = new up(this, dy0Var);
        }
        Object objX0 = upVar.i;
        int i2 = upVar.n;
        Unit unit = Unit.a;
        byte b = 1;
        cy0 cy0Var = null;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(objX0);
                if (Build.VERSION.SDK_INT >= 33) {
                    n91 n91Var = wg1.a;
                    e81 e81Var = e81.n;
                    z6 z6Var = new z6(this, cy0Var, b);
                    upVar.n = 1;
                    objX0 = ua3.x0(e81Var, z6Var, upVar);
                    if (objX0 == vz0Var) {
                    }
                    return vz0Var;
                }
                return unit;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    mt.R(objX0);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
            sp.Companion.getClass();
            sp spVarA = rp.a((String) objX0);
            if (spVarA != rp.a(ve6Var.d())) {
                upVar.n = 2;
                if (ve6Var.f(spVarA, upVar) == vz0Var) {
                    return vz0Var;
                }
            }
        } catch (Exception | LinkageError unused) {
        }
        return unit;
    }

    public final void b(String str) {
        try {
            LocaleManager localeManager = (LocaleManager) this.a.getSystemService(LocaleManager.class);
            if (localeManager == null) {
                return;
            }
            localeManager.setApplicationLocales((str == null || wv6.f0(str)) ? LocaleList.getEmptyLocaleList() : LocaleList.forLanguageTags(str));
        } catch (Exception | LinkageError unused) {
        }
    }
}
