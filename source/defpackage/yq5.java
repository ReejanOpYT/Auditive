package defpackage;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yq5 implements Comparator {
    public final /* synthetic */ byte i;
    public final /* synthetic */ yz2 m;

    public /* synthetic */ yq5(yz2 yz2Var, byte b) {
        this.i = b;
        this.m = yz2Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.i;
        yz2 yz2Var = this.m;
        switch (b) {
            case 0:
                u27 u27Var = (u27) yz2Var.d;
                LinkedHashMap linkedHashMap = u27Var.j;
                String string = wv6.I0((String) obj2).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                lowerCase.getClass();
                Double d = (Double) linkedHashMap.get(lowerCase);
                Double dValueOf = Double.valueOf(d != null ? d.doubleValue() : 0.0d);
                LinkedHashMap linkedHashMap2 = u27Var.j;
                String lowerCase2 = wv6.I0((String) obj).toString().toLowerCase(locale);
                lowerCase2.getClass();
                Double d2 = (Double) linkedHashMap2.get(lowerCase2);
                return dValueOf.compareTo(Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d));
            case 1:
                LinkedHashMap linkedHashMap3 = ((u27) yz2Var.d).j;
                String string2 = wv6.I0((String) obj2).toString();
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = string2.toLowerCase(locale2);
                lowerCase3.getClass();
                Double d3 = (Double) linkedHashMap3.get(lowerCase3);
                Double dValueOf2 = Double.valueOf(d3 != null ? d3.doubleValue() : 0.0d);
                LinkedHashMap linkedHashMap4 = ((u27) yz2Var.d).j;
                String lowerCase4 = wv6.I0((String) obj).toString().toLowerCase(locale2);
                lowerCase4.getClass();
                Double d4 = (Double) linkedHashMap4.get(lowerCase4);
                return dValueOf2.compareTo(Double.valueOf(d4 != null ? d4.doubleValue() : 0.0d));
            default:
                u27 u27Var2 = (u27) yz2Var.d;
                LinkedHashMap linkedHashMap5 = u27Var2.j;
                String string3 = wv6.I0((String) obj2).toString();
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = string3.toLowerCase(locale3);
                lowerCase5.getClass();
                Double d5 = (Double) linkedHashMap5.get(lowerCase5);
                Double dValueOf3 = Double.valueOf(d5 != null ? d5.doubleValue() : 0.0d);
                LinkedHashMap linkedHashMap6 = u27Var2.j;
                String lowerCase6 = wv6.I0((String) obj).toString().toLowerCase(locale3);
                lowerCase6.getClass();
                Double d6 = (Double) linkedHashMap6.get(lowerCase6);
                return dValueOf3.compareTo(Double.valueOf(d6 != null ? d6.doubleValue() : 0.0d));
        }
    }
}
