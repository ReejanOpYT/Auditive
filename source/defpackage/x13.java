package defpackage;

import java.util.ArrayList;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x13 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final w13 j;
    public boolean k;

    public x13(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str;
        long j2 = (i2 & 32) != 0 ? vn0.g : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & Token.CASE) != 0 ? false : z;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z2;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        w13 w13Var = new w13(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = w13Var;
        arrayList.add(w13Var);
    }

    public static void a(x13 x13Var, ArrayList arrayList, int i, br6 br6Var) {
        if (x13Var.k) {
            c43.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((w13) oj5.f(x13Var.i, 1)).j.add(new wm7(VideoStream.RESOLUTION_UNKNOWN, arrayList, i, br6Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final y13 b() {
        if (this.k) {
            c43.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                w13 w13Var = this.j;
                y13 y13Var = new y13(this.a, this.b, this.c, this.d, this.e, new sm7(w13Var.a, w13Var.b, w13Var.c, w13Var.d, w13Var.e, w13Var.f, w13Var.g, w13Var.h, w13Var.i, w13Var.j), this.f, this.g, this.h);
                this.k = true;
                return y13Var;
            }
            if (this.k) {
                c43.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            w13 w13Var2 = (w13) arrayList.remove(arrayList.size() - 1);
            ((w13) oj5.f(arrayList, 1)).j.add(new sm7(w13Var2.a, w13Var2.b, w13Var2.c, w13Var2.d, w13Var2.e, w13Var2.f, w13Var2.g, w13Var2.h, w13Var2.i, w13Var2.j));
        }
    }
}
