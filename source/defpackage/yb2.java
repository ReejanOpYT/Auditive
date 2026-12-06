package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yb2 implements wb2 {
    public final int a;

    public yb2(int i) {
        this.a = i;
    }

    @Override // defpackage.wb2
    public final float a() {
        return this.a;
    }

    @Override // defpackage.wb2
    public final String b() {
        return "wght";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yb2) && this.a == ((yb2) obj).a;
    }

    public final int hashCode() {
        return 113071012 + this.a;
    }

    public final String toString() {
        return gn4.m(this.a, "FontVariation.Setting(axisName='wght', value=", ")");
    }
}
