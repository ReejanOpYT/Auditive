package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public enum oo4 {
    PCM_I16(0, 2),
    PCM_I24_PACKED(1, 3),
    PCM_I32(2, 4),
    PCM_FLOAT(3, 4);

    public final byte i;
    public final byte m;

    /* JADX WARN: Multi-variable type inference failed */
    oo4(int i, int i2) {
        this.i = i;
        this.m = i2;
    }
}
