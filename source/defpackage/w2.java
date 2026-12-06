package defpackage;

import java.util.Arrays;
import kotlin.Unit;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w2 {
    public x2[] i;
    public int m;
    public int n;
    public ww6 o;

    public final x2 b() {
        x2 x2VarD;
        ww6 ww6Var;
        synchronized (this) {
            try {
                x2[] x2VarArrG = this.i;
                if (x2VarArrG == null) {
                    x2VarArrG = g();
                    this.i = x2VarArrG;
                } else if (this.m >= x2VarArrG.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(x2VarArrG, x2VarArrG.length * 2);
                    this.i = (x2[]) objArrCopyOf;
                    x2VarArrG = (x2[]) objArrCopyOf;
                }
                int i = this.n;
                do {
                    x2VarD = x2VarArrG[i];
                    if (x2VarD == null) {
                        x2VarD = d();
                        x2VarArrG[i] = x2VarD;
                    }
                    i++;
                    if (i >= x2VarArrG.length) {
                        i = 0;
                    }
                } while (!x2VarD.a(this));
                this.n = i;
                this.m++;
                ww6Var = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ww6Var != null) {
            ww6Var.w(1);
        }
        return x2VarD;
    }

    public x2 d() {
        vk6 vk6Var = new vk6();
        vk6Var.a = -1L;
        return vk6Var;
    }

    public x2[] g() {
        return new vk6[2];
    }

    public final ww6 h() {
        ww6 ww6Var;
        synchronized (this) {
            ww6Var = this.o;
            if (ww6Var == null) {
                int i = this.m;
                ww6Var = new ww6(1, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE, v80.m);
                ww6Var.f(Integer.valueOf(i));
                this.o = ww6Var;
            }
        }
        return ww6Var;
    }

    public final void i(x2 x2Var) {
        ww6 ww6Var;
        int i;
        cy0[] cy0VarArrB;
        synchronized (this) {
            try {
                int i2 = this.m - 1;
                this.m = i2;
                ww6Var = this.o;
                if (i2 == 0) {
                    this.n = 0;
                }
                x2Var.getClass();
                cy0VarArrB = x2Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (cy0 cy0Var : cy0VarArrB) {
            if (cy0Var != null) {
                cy0Var.resumeWith(Unit.a);
            }
        }
        if (ww6Var != null) {
            ww6Var.w(-1);
        }
    }
}
