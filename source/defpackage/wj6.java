package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wj6 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public wj6() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.b;
        float f5 = this.c;
        sj6 sj6Var = new sj6(f4, f5, f4, f5);
        sj6Var.f = this.d;
        sj6Var.g = f3;
        this.g.add(new qj6(sj6Var));
        this.d = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((uj6) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        tj6 tj6Var = new tj6();
        tj6Var.b = f;
        tj6Var.c = f2;
        this.f.add(tj6Var);
        rj6 rj6Var = new rj6(tj6Var, this.b, this.c);
        float fA = rj6Var.a() + 270.0f;
        float fA2 = rj6Var.a() + 270.0f;
        a(fA);
        this.g.add(rj6Var);
        this.d = fA2;
        this.b = f;
        this.c = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.a = f;
        this.b = 0.0f;
        this.c = f;
        this.d = f2;
        this.e = (f2 + f3) % 360.0f;
        this.f.clear();
        this.g.clear();
    }
}
