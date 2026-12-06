package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tk5 {
    public final int a;

    public tk5(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tk5) {
            return this.a == ((tk5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
