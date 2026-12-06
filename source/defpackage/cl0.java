package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cl0 {
    public static final bl0 a;
    public static final List b;

    static {
        bl0 bl0Var = new bl0(0, "reference", "Reference", "Unmodified shipping curve; every stage trim is 0 dB.", new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        a = bl0Var;
        b = o90.E(bl0Var, new bl0(1, "speaker", "Speaker", "Reduced sub-bass lift (-1.5 dB) and gentler air (-0.5 dB) for small drivers.", new float[]{0.0f, -1.5f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f}), new bl0(2, "headphone", "Headphone", "Lighter bass (-0.5 dB) and softer presence (-1.0 dB) for close-coupled drivers.", new float[]{0.0f, -0.5f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f}), new bl0(3, "dac", "DAC", "Gentler air (-1.5 dB shelf, -1.0 dB exciter) for revealing chains.", new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.5f, 0.0f, -1.0f}));
    }

    public static bl0 a(int i) {
        Object next;
        Iterator it = b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((bl0) next).a != i);
        bl0 bl0Var = (bl0) next;
        return bl0Var == null ? a : bl0Var;
    }
}
