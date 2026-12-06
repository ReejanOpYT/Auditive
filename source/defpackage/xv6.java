package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xv6 extends pk6 {
    public static String s(String str, String str2) {
        return ka6.S(new w17(new sr(str, (byte) 5), new kt(str2, (byte) 26), (byte) 1), "\n", null, 62);
    }

    public static String t(String str) {
        int length;
        List listJ0 = wv6.j0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ0) {
            if (!wv6.f0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(pn0.S(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!kh7.C(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) on0.y0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listJ0.size();
        int size = listJ0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listJ0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                on0.r0(arrayList3, sb, "\n", null, Token.IMPORT);
                return sb.toString();
            }
            Object next = it2.next();
            int i = length + 1;
            if (length < 0) {
                o90.O();
                throw null;
            }
            String str3 = (String) next;
            String strS = ((length == 0 || length == size) && wv6.f0(str3)) ? null : wv6.S(iIntValue, str3);
            if (strS != null) {
                arrayList3.add(strS);
            }
            length = i;
        }
    }

    public static String u(String str) {
        if (wv6.f0("|")) {
            ed0.j("marginPrefix must be non-blank string.");
            return null;
        }
        List listJ0 = wv6.j0(str);
        int length = str.length();
        listJ0.size();
        int size = listJ0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listJ0) {
            int i2 = i + 1;
            if (i < 0) {
                o90.O();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && wv6.f0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!kh7.C(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && dw6.J(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        on0.r0(arrayList, sb, "\n", null, Token.IMPORT);
        return sb.toString();
    }
}
