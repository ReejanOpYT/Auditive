package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g36 extends ts0 {
    public long m;
    public long[] n;
    public long[] o;

    public static Serializable x(int i, y35 y35Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(y35Var.o()));
        }
        if (i == 1) {
            return Boolean.valueOf(y35Var.u() == 1);
        }
        if (i == 2) {
            return z(y35Var);
        }
        if (i != 3) {
            if (i == 8) {
                return y(y35Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(y35Var.o()));
                y35Var.G(2);
                return date;
            }
            int iX = y35Var.x();
            ArrayList arrayList = new ArrayList(iX);
            for (int i2 = 0; i2 < iX; i2++) {
                Serializable serializableX = x(y35Var.u(), y35Var);
                if (serializableX != null) {
                    arrayList.add(serializableX);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strZ = z(y35Var);
            int iU = y35Var.u();
            if (iU == 9) {
                return map;
            }
            Serializable serializableX2 = x(iU, y35Var);
            if (serializableX2 != null) {
                map.put(strZ, serializableX2);
            }
        }
    }

    public static HashMap y(y35 y35Var) {
        int iX = y35Var.x();
        HashMap map = new HashMap(iX);
        for (int i = 0; i < iX; i++) {
            String strZ = z(y35Var);
            Serializable serializableX = x(y35Var.u(), y35Var);
            if (serializableX != null) {
                map.put(strZ, serializableX);
            }
        }
        return map;
    }

    public static String z(y35 y35Var) {
        int iZ = y35Var.z();
        int i = y35Var.b;
        y35Var.G(iZ);
        return new String(y35Var.a, i, iZ);
    }
}
