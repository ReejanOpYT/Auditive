package defpackage;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f10 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public f10(BackEvent backEvent) {
        mm mmVar = mm.a;
        float fD = mmVar.d(backEvent);
        float fE = mmVar.e(backEvent);
        float fB = mmVar.b(backEvent);
        int iC = mmVar.c(backEvent);
        this.a = fD;
        this.b = fE;
        this.c = fB;
        this.d = iC;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(", swipeEdge=");
        return oj5.n(sb, this.d, '}');
    }
}
