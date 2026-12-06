package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce8 {
    protected transient int zza;

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(ArrayList arrayList, ue8 ue8Var) {
        Charset charset = ve8.a;
        int size = arrayList.size();
        if (ue8Var instanceof ArrayList) {
            ((ArrayList) ue8Var).ensureCapacity(ue8Var.size() + size);
        } else if (ue8Var instanceof hf8) {
            hf8 hf8Var = (hf8) ue8Var;
            int i = hf8Var.n + size;
            int length = hf8Var.m.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = ph7.c(length, 3, 2, 1, 10);
                    }
                    hf8Var.m = Arrays.copyOf(hf8Var.m, length);
                } else {
                    hf8Var.m = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = ue8Var.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                int size4 = ue8Var.size() - size2;
                StringBuilder sb = new StringBuilder(String.valueOf(size4).length() + 26);
                sb.append("Element at index ");
                sb.append(size4);
                sb.append(" is null.");
                String string = sb.toString();
                int size5 = ue8Var.size();
                while (true) {
                    size5--;
                    if (size5 < size2) {
                        cr4.o(string);
                        return;
                    }
                    ue8Var.remove(size5);
                }
            } else {
                ue8Var.add(obj);
            }
        }
    }

    public abstract int a();

    public abstract int b(jf8 jf8Var);
}
