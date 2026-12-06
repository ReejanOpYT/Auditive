package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv1 {
    public static final lv1 a;
    public static final List b;

    static {
        Float fValueOf = Float.valueOf(5.0f);
        Float fValueOf2 = Float.valueOf(-1.0f);
        Float fValueOf3 = Float.valueOf(4.5f);
        Float fValueOf4 = Float.valueOf(4.0f);
        Float fValueOf5 = Float.valueOf(3.5f);
        Float fValueOf6 = Float.valueOf(-0.5f);
        Float fValueOf7 = Float.valueOf(0.5f);
        Float fValueOf8 = Float.valueOf(3.0f);
        Float fValueOf9 = Float.valueOf(2.5f);
        Float fValueOf10 = Float.valueOf(1.0f);
        Float fValueOf11 = Float.valueOf(1.5f);
        Float fValueOf12 = Float.valueOf(2.0f);
        Float fValueOf13 = Float.valueOf(0.0f);
        ArrayList arrayList = new ArrayList(15);
        for (int i = 0; i < 15; i++) {
            arrayList.add(fValueOf13);
        }
        lv1 lv1Var = new lv1("Default", arrayList);
        a = lv1Var;
        b = o90.E(lv1Var, new lv1("Studio Master", o90.E(Float.valueOf(2.6f), Float.valueOf(2.8f), Float.valueOf(2.2f), Float.valueOf(0.6f), Float.valueOf(-1.8f), Float.valueOf(-2.6f), Float.valueOf(-1.2f), fValueOf13, Float.valueOf(1.2f), Float.valueOf(2.4f), Float.valueOf(3.6f), fValueOf4, Float.valueOf(4.2f), fValueOf3, Float.valueOf(4.8f))), new lv1("Acoustic", o90.E(fValueOf8, fValueOf9, fValueOf12, fValueOf11, fValueOf7, fValueOf10, fValueOf11, fValueOf12, fValueOf12, fValueOf11, fValueOf10, fValueOf10, fValueOf10, fValueOf11, fValueOf11)), new lv1("Vocal Clarity", o90.E(Float.valueOf(-1.5f), fValueOf2, fValueOf6, fValueOf13, fValueOf7, fValueOf10, fValueOf12, fValueOf8, fValueOf5, fValueOf8, fValueOf9, fValueOf12, fValueOf11, fValueOf11, fValueOf10)), new lv1("Classical", o90.E(fValueOf8, fValueOf9, fValueOf12, fValueOf11, fValueOf7, fValueOf13, fValueOf13, fValueOf13, fValueOf7, fValueOf10, fValueOf11, fValueOf12, fValueOf9, fValueOf8, fValueOf8)), new lv1("Jazz", o90.E(fValueOf9, fValueOf12, fValueOf11, fValueOf10, fValueOf13, fValueOf6, fValueOf13, fValueOf7, fValueOf10, fValueOf11, fValueOf12, fValueOf12, fValueOf9, fValueOf9, fValueOf9)), new lv1("Rock", o90.E(fValueOf4, fValueOf5, fValueOf8, fValueOf11, fValueOf13, fValueOf2, fValueOf2, fValueOf6, fValueOf7, fValueOf11, fValueOf9, fValueOf8, fValueOf5, fValueOf4, fValueOf4)), new lv1("Pop", o90.E(fValueOf2, fValueOf6, fValueOf13, fValueOf10, fValueOf11, fValueOf12, fValueOf12, fValueOf11, fValueOf10, fValueOf7, fValueOf7, fValueOf10, fValueOf11, fValueOf12, fValueOf9)), new lv1("Treble Air", o90.E(fValueOf13, fValueOf13, fValueOf13, fValueOf6, fValueOf6, fValueOf6, fValueOf13, fValueOf7, fValueOf10, fValueOf11, fValueOf12, fValueOf8, fValueOf5, fValueOf3, fValueOf)), new lv1("Deep Bass Clean", o90.E(fValueOf, fValueOf3, fValueOf5, fValueOf9, fValueOf10, fValueOf13, fValueOf6, fValueOf6, fValueOf13, fValueOf13, fValueOf13, fValueOf13, fValueOf7, fValueOf7, fValueOf7)), new lv1("Electronic", o90.E(fValueOf3, fValueOf4, fValueOf8, fValueOf12, fValueOf7, fValueOf6, fValueOf13, fValueOf10, fValueOf12, fValueOf9, fValueOf9, fValueOf9, fValueOf8, fValueOf5, fValueOf4)), new lv1("R&B", o90.E(fValueOf, fValueOf3, fValueOf5, fValueOf12, fValueOf10, fValueOf6, fValueOf2, fValueOf6, fValueOf7, fValueOf11, fValueOf12, fValueOf9, fValueOf8, fValueOf8, fValueOf8)));
    }

    public static lv1 a(String str) {
        Object next;
        str.getClass();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((lv1) next).a.equalsIgnoreCase(str)) {
                return (lv1) next;
            }
        }
        next = null;
        return (lv1) next;
    }
}
