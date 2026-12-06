package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p25 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public p25(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iF = qo0.f(4.5f, -1, i);
        int iF2 = qo0.f(3.0f, -1, i);
        if (iF != -1 && iF2 != -1) {
            this.h = qo0.i(-1, iF);
            this.g = qo0.i(-1, iF2);
            this.f = true;
            return;
        }
        int iF3 = qo0.f(4.5f, -16777216, i);
        int iF4 = qo0.f(3.0f, -16777216, i);
        if (iF3 == -1 || iF4 == -1) {
            this.h = iF != -1 ? qo0.i(-1, iF) : qo0.i(-16777216, iF3);
            this.g = iF2 != -1 ? qo0.i(-1, iF2) : qo0.i(-16777216, iF4);
            this.f = true;
        } else {
            this.h = qo0.i(-16777216, iF3);
            this.g = qo0.i(-16777216, iF4);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        qo0.a(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p25.class == obj.getClass()) {
            p25 p25Var = (p25) obj;
            if (this.e == p25Var.e && this.d == p25Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(p25.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
