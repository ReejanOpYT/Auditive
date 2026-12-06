package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qp4 {
    public static final /* synthetic */ int s = 0;
    public final String i;
    public sp4 m;
    public final ArrayList n;
    public final es6 o;
    public final LinkedHashMap p;
    public int q;
    public String r;

    static {
        new LinkedHashMap();
    }

    public qp4(er4 er4Var) {
        LinkedHashMap linkedHashMap = fr4.b;
        this.i = bc1.z(er4Var.getClass());
        this.n = new ArrayList();
        this.o = new es6(0);
        this.p = new LinkedHashMap();
    }

    public final void a(op4 op4Var) {
        op4Var.getClass();
        ArrayList arrayListM = fd1.M(this.p, new zj((Object) op4Var, (byte) 10));
        if (arrayListM.isEmpty()) {
            this.n.add(op4Var);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + op4Var.a + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayListM).toString());
    }

    public final Bundle b(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.p;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            cp4 cp4Var = (cp4) entry.getValue();
            cp4Var.getClass();
            str.getClass();
            if (cp4Var.b) {
                cp4Var.a.e(bundle2, str, cp4Var.c);
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                cp4 cp4Var2 = (cp4) entry2.getValue();
                cp4Var2.getClass();
                qq4 qq4Var = cp4Var2.a;
                str2.getClass();
                if (!bundle2.containsKey(str2) || bundle2.get(str2) != null) {
                    try {
                        qq4Var.a(str2, bundle2);
                    } catch (ClassCastException unused) {
                    }
                }
                b54.h(oj5.s("Wrong argument type for '", str2, "' in argument bundle. "), qq4Var.b(), " expected.");
                return null;
            }
        }
        return bundle2;
    }

    public final boolean d(String str, Bundle bundle) {
        Object objA;
        Object objA2;
        str.getClass();
        if (ua3.m(this.r, str)) {
            return true;
        }
        pp4 pp4VarG = g(str);
        if (!equals(pp4VarG != null ? pp4VarG.i : null)) {
            return false;
        }
        Bundle bundle2 = pp4VarG.m;
        if (bundle == null || bundle2 == null) {
            return false;
        }
        Set<String> setKeySet = bundle2.keySet();
        setKeySet.getClass();
        for (String str2 : setKeySet) {
            if (!bundle.containsKey(str2)) {
                return false;
            }
            cp4 cp4Var = (cp4) pp4VarG.i.p.get(str2);
            qq4 qq4Var = cp4Var != null ? cp4Var.a : null;
            if (qq4Var != null) {
                str2.getClass();
                objA = qq4Var.a(str2, bundle2);
            } else {
                objA = null;
            }
            if (qq4Var != null) {
                str2.getClass();
                objA2 = qq4Var.a(str2, bundle);
            } else {
                objA2 = null;
            }
            if (!ua3.m(objA, objA2)) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof qp4)) {
                qp4 qp4Var = (qp4) obj;
                es6 es6Var = qp4Var.o;
                LinkedHashMap linkedHashMap = qp4Var.p;
                boolean zEquals = this.n.equals(qp4Var.n);
                es6 es6Var2 = this.o;
                if (es6Var2.d() != es6Var.d()) {
                    z = false;
                    break;
                }
                Iterator it = ((xv0) ka6.O(new fs6(es6Var2))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!ua3.m(ta3.u(es6Var2, iIntValue), ta3.u(es6Var, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                LinkedHashMap linkedHashMap2 = this.p;
                if (linkedHashMap2.size() != linkedHashMap.size()) {
                    z2 = false;
                    break;
                }
                Iterator it2 = ((Iterable) on0.b0(linkedHashMap2.entrySet()).b).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!linkedHashMap.containsKey(entry.getKey()) || !ua3.m(linkedHashMap.get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (this.q != qp4Var.q || !ua3.m(this.r, qp4Var.r) || !zEquals || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0145  */
    /* JADX WARN: Code duplicated, block: B:77:0x0161  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    /* JADX WARN: Code duplicated, block: B:82:0x0181  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, op4] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    public pp4 f(dm0 dm0Var) {
        Bundle bundle;
        Bundle bundle2;
        String str;
        int size;
        String str2;
        Bundle bundle3;
        pp4 pp4Var;
        Bundle bundle4;
        Pattern pattern;
        ?? Matcher;
        this = this;
        ArrayList<??> arrayList = this.n;
        Bundle bundle5 = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        pp4 pp4Var2 = null;
        for (?? r0 : arrayList) {
            Uri uri = (Uri) dm0Var.m;
            LinkedHashMap linkedHashMap = this.p;
            boolean z = false;
            if (uri != null) {
                r0.getClass();
                Pattern pattern2 = (Pattern) r0.d.getValue();
                ?? Matcher2 = pattern2 != null ? pattern2.matcher(uri.toString()) : bundle5;
                if (Matcher2 != 0 && Matcher2.matches()) {
                    bundle2 = new Bundle();
                    if (r0.b(Matcher2, bundle2, linkedHashMap) && (!((Boolean) r0.e.getValue()).booleanValue() || r0.c(uri, bundle2, linkedHashMap))) {
                        String fragment = uri.getFragment();
                        Pattern pattern3 = (Pattern) r0.k.getValue();
                        ?? Matcher3 = pattern3 != null ? pattern3.matcher(String.valueOf(fragment)) : bundle5;
                        if (Matcher3 != 0 && Matcher3.matches()) {
                            List list = (List) r0.i.getValue();
                            ArrayList arrayList2 = new ArrayList(pn0.S(list, 10));
                            int i = 0;
                            for (Object obj : list) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    ?? r17 = bundle5;
                                    o90.O();
                                    throw r17;
                                }
                                String str3 = (String) obj;
                                String strDecode = Uri.decode(Matcher3.group(i2));
                                bundle = bundle5;
                                cp4 cp4Var = (cp4) linkedHashMap.get(str3);
                                try {
                                    strDecode.getClass();
                                    op4.d(bundle2, str3, strDecode, cp4Var);
                                    arrayList2.add(Unit.a);
                                    i = i2;
                                    bundle5 = bundle;
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                            bundle = bundle5;
                        } else {
                            bundle = bundle5;
                        }
                        if (!fd1.M(linkedHashMap, new np4(bundle2, (byte) 0)).isEmpty()) {
                        }
                    } else {
                        bundle2 = bundle5;
                        bundle = bundle2;
                    }
                } else {
                    bundle2 = bundle5;
                    bundle = bundle2;
                }
                str = r0.a;
                if (uri != null) {
                    List<String> pathSegments = uri.getPathSegments();
                    List<String> pathSegments2 = Uri.parse(str).getPathSegments();
                    pathSegments.getClass();
                    pathSegments2.getClass();
                    size = on0.p0(pathSegments, pathSegments2).size();
                } else {
                    size = 0;
                }
                str2 = (String) dm0Var.n;
                bundle3 = bundle;
                if (str2 != null && str2.equals(bundle3)) {
                    z = true;
                }
                if (bundle2 != null) {
                    pp4Var = new pp4(this, bundle2, r0.l, size, z);
                    if (pp4Var2 != null || pp4Var.compareTo(pp4Var2) > 0) {
                        pp4Var2 = pp4Var;
                    }
                } else if (z) {
                    bundle4 = new Bundle();
                    if (uri != null) {
                        pattern = (Pattern) r0.d.getValue();
                        if (pattern != null) {
                            Matcher = pattern.matcher(uri.toString());
                        } else {
                            Matcher = bundle3;
                        }
                        if (Matcher != 0 && Matcher.matches()) {
                            r0.b(Matcher, bundle4, linkedHashMap);
                            if (((Boolean) r0.e.getValue()).booleanValue()) {
                                r0.c(uri, bundle4, linkedHashMap);
                            }
                        }
                    }
                    if (fd1.M(linkedHashMap, new np4(bundle4, (byte) 1)).isEmpty()) {
                        pp4Var = new pp4(this, bundle2, r0.l, size, z);
                        if (pp4Var2 != null) {
                        }
                        pp4Var2 = pp4Var;
                    }
                }
                bundle5 = bundle3;
            } else {
                bundle = bundle5;
            }
            bundle2 = bundle;
            str = r0.a;
            if (uri != null) {
                List<String> pathSegments3 = uri.getPathSegments();
                List<String> pathSegments4 = Uri.parse(str).getPathSegments();
                pathSegments3.getClass();
                pathSegments4.getClass();
                size = on0.p0(pathSegments3, pathSegments4).size();
            } else {
                size = 0;
            }
            str2 = (String) dm0Var.n;
            bundle3 = bundle;
            if (str2 != null) {
                z = true;
            }
            if (bundle2 != null) {
                pp4Var = new pp4(this, bundle2, r0.l, size, z);
                if (pp4Var2 != null) {
                }
                pp4Var2 = pp4Var;
            } else if (z) {
                bundle4 = new Bundle();
                if (uri != null) {
                    pattern = (Pattern) r0.d.getValue();
                    if (pattern != null) {
                        Matcher = pattern.matcher(uri.toString());
                    } else {
                        Matcher = bundle3;
                    }
                    if (Matcher != 0) {
                        r0.b(Matcher, bundle4, linkedHashMap);
                        if (((Boolean) r0.e.getValue()).booleanValue()) {
                            r0.c(uri, bundle4, linkedHashMap);
                        }
                    }
                }
                if (fd1.M(linkedHashMap, new np4(bundle4, (byte) 1)).isEmpty()) {
                    pp4Var = new pp4(this, bundle2, r0.l, size, z);
                    if (pp4Var2 != null) {
                    }
                    pp4Var2 = pp4Var;
                }
            }
            bundle5 = bundle3;
        }
        return pp4Var2;
    }

    public final pp4 g(String str) {
        str.getClass();
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Object obj = null;
        dm0 dm0Var = new dm0((Object) uri, obj, obj, (byte) 16);
        return this instanceof sp4 ? ((sp4) this).k(dm0Var) : f(dm0Var);
    }

    public int hashCode() {
        int i = this.q * 31;
        String str = this.r;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            iHashCode = (((op4) it.next()).a.hashCode() + (iHashCode * 31)) * 961;
        }
        es6 es6Var = this.o;
        if (es6Var.d() > 0) {
            es6Var.e(0).getClass();
            cr4.a();
            return 0;
        }
        LinkedHashMap linkedHashMap = this.p;
        for (String str2 : linkedHashMap.keySet()) {
            int iD = gn4.d(iHashCode * 31, 31, str2);
            Object obj = linkedHashMap.get(str2);
            iHashCode = iD + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.q));
        sb.append(")");
        String str = this.r;
        if (str != null && !wv6.f0(str)) {
            sb.append(" route=");
            sb.append(this.r);
        }
        return sb.toString();
    }
}
