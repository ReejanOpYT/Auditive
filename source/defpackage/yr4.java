package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yr4 {
    public static final SparseArray i;
    public static final /* synthetic */ yr4[] m;

    /* JADX INFO: Fake field, exist only in values array */
    yr4 EF1;

    static {
        yr4 yr4Var = new yr4("MOBILE", 0);
        yr4 yr4Var2 = new yr4("WIFI", 1);
        yr4 yr4Var3 = new yr4("MOBILE_MMS", 2);
        yr4 yr4Var4 = new yr4("MOBILE_SUPL", 3);
        yr4 yr4Var5 = new yr4("MOBILE_DUN", 4);
        yr4 yr4Var6 = new yr4("MOBILE_HIPRI", 5);
        yr4 yr4Var7 = new yr4("WIMAX", 6);
        yr4 yr4Var8 = new yr4("BLUETOOTH", 7);
        yr4 yr4Var9 = new yr4("DUMMY", 8);
        yr4 yr4Var10 = new yr4("ETHERNET", 9);
        yr4 yr4Var11 = new yr4("MOBILE_FOTA", 10);
        yr4 yr4Var12 = new yr4("MOBILE_IMS", 11);
        yr4 yr4Var13 = new yr4("MOBILE_CBS", 12);
        yr4 yr4Var14 = new yr4("WIFI_P2P", 13);
        yr4 yr4Var15 = new yr4("MOBILE_IA", 14);
        yr4 yr4Var16 = new yr4("MOBILE_EMERGENCY", 15);
        yr4 yr4Var17 = new yr4("PROXY", 16);
        yr4 yr4Var18 = new yr4("VPN", 17);
        yr4 yr4Var19 = new yr4("NONE", 18);
        m = new yr4[]{yr4Var, yr4Var2, yr4Var3, yr4Var4, yr4Var5, yr4Var6, yr4Var7, yr4Var8, yr4Var9, yr4Var10, yr4Var11, yr4Var12, yr4Var13, yr4Var14, yr4Var15, yr4Var16, yr4Var17, yr4Var18, yr4Var19};
        SparseArray sparseArray = new SparseArray();
        i = sparseArray;
        sparseArray.put(0, yr4Var);
        sparseArray.put(1, yr4Var2);
        sparseArray.put(2, yr4Var3);
        sparseArray.put(3, yr4Var4);
        sparseArray.put(4, yr4Var5);
        sparseArray.put(5, yr4Var6);
        sparseArray.put(6, yr4Var7);
        sparseArray.put(7, yr4Var8);
        sparseArray.put(8, yr4Var9);
        sparseArray.put(9, yr4Var10);
        sparseArray.put(10, yr4Var11);
        sparseArray.put(11, yr4Var12);
        sparseArray.put(12, yr4Var13);
        sparseArray.put(13, yr4Var14);
        sparseArray.put(14, yr4Var15);
        sparseArray.put(15, yr4Var16);
        sparseArray.put(16, yr4Var17);
        sparseArray.put(17, yr4Var18);
        sparseArray.put(-1, yr4Var19);
    }

    public static yr4 valueOf(String str) {
        return (yr4) Enum.valueOf(yr4.class, str);
    }

    public static yr4[] values() {
        return (yr4[]) m.clone();
    }
}
