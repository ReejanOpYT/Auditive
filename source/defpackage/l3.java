package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l3 {
    public Object a;
    public Object b;

    public l3() {
        this.b = new int[2];
    }

    public void c() {
        pn pnVar = (pn) this.a;
        if (pnVar != null) {
            try {
                ((sn) this.b).p.unregisterReceiver(pnVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int[] e(int i);

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof yx6)) {
            return menuItem;
        }
        yx6 yx6Var = (yx6) menuItem;
        bm6 bm6Var = (bm6) this.b;
        if (bm6Var == null) {
            bm6Var = new bm6(0);
            this.b = bm6Var;
        }
        MenuItem menuItem2 = (MenuItem) bm6Var.get(yx6Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ca4 ca4Var = new ca4((Context) this.a, yx6Var);
        ((bm6) this.b).put(yx6Var, ca4Var);
        return ca4Var;
    }

    public int[] h(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public String i() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        ua3.s0("text");
        throw null;
    }

    public abstract void j();

    public abstract int[] k(int i);

    public void l() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        pn pnVar = (pn) this.a;
        if (pnVar == null) {
            pnVar = new pn(this, (byte) 0);
            this.a = pnVar;
        }
        ((sn) this.b).p.registerReceiver(pnVar, intentFilterD);
    }

    public l3(Context context) {
        this.a = context;
    }

    public l3(sn snVar) {
        this.b = snVar;
    }
}
