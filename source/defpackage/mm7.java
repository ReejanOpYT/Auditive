package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mm7 extends lm7 {
    public k55[] a;
    public String b;
    public int c;

    public mm7(mm7 mm7Var) {
        this.a = null;
        this.c = 0;
        this.b = mm7Var.b;
        k55[] k55VarArr = mm7Var.a;
        k55[] k55VarArr2 = new k55[k55VarArr.length];
        for (int i = 0; i < k55VarArr.length; i++) {
            k55VarArr2[i] = new k55(k55VarArr[i]);
        }
        this.a = k55VarArr2;
    }

    public k55[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(k55[] k55VarArr) {
        k55[] k55VarArr2 = this.a;
        if (k55VarArr2 != null && k55VarArr != null && k55VarArr2.length == k55VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= k55VarArr2.length) {
                    k55[] k55VarArr3 = this.a;
                    for (int i2 = 0; i2 < k55VarArr.length; i2++) {
                        k55VarArr3[i2].a = k55VarArr[i2].a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = k55VarArr[i2].b;
                            if (i3 < fArr.length) {
                                k55VarArr3[i2].b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                k55 k55Var = k55VarArr2[i];
                char c = k55Var.a;
                k55 k55Var2 = k55VarArr[i];
                if (c != k55Var2.a || k55Var.b.length != k55Var2.b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        k55[] k55VarArr4 = new k55[k55VarArr.length];
        for (int i4 = 0; i4 < k55VarArr.length; i4++) {
            k55VarArr4[i4] = new k55(k55VarArr[i4]);
        }
        this.a = k55VarArr4;
    }

    public mm7() {
        this.a = null;
        this.c = 0;
    }
}
