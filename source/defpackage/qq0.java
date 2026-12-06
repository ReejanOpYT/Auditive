package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qq0 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ rq2 h;

    public qq0(rq2 rq2Var) {
        this.h = rq2Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        o5 o5Var = (o5) this.e.get(str);
        if ((o5Var != null ? o5Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                o5Var.a.a(o5Var.b.M(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new j5(intent, i2));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public final void b(int i, l5 l5Var, Object obj) {
        t3 t3Var;
        int i2;
        byte b = l5Var.a;
        Bundle bundleExtra = null;
        rq2 rq2Var = this.h;
        switch (b) {
            case 0:
                ((String) obj).getClass();
                t3Var = null;
                break;
            case 1:
                ((String[]) obj).getClass();
                t3Var = null;
                break;
            case 2:
                t3Var = null;
                break;
            case 3:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    t3Var = new t3(qt1.i);
                } else {
                    int length = strArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            int iJ = r04.J(strArr.length);
                            if (iJ < 16) {
                                iJ = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
                            for (String str : strArr) {
                                linkedHashMap.put(str, Boolean.TRUE);
                            }
                            t3Var = new t3(linkedHashMap);
                        } else if (oe.n(rq2Var, strArr[i3]) != 0) {
                            t3Var = null;
                        } else {
                            i3++;
                        }
                    }
                }
                break;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                if (oe.n(rq2Var, str2) == 0) {
                    t3Var = new t3(Boolean.TRUE);
                } else {
                    t3Var = null;
                }
                break;
            default:
                t3Var = null;
                break;
        }
        if (t3Var != null) {
            new Handler(Looper.getMainLooper()).post(new pq0(this, i, t3Var, (byte) 0));
            return;
        }
        Intent intentQ = l5Var.q(rq2Var, obj);
        if (intentQ.getExtras() != null) {
            Bundle extras = intentQ.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentQ.setExtrasClassLoader(rq2Var.getClassLoader());
            }
        }
        if (intentQ.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentQ.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentQ.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentQ.getAction())) {
            String[] stringArrayExtra = intentQ.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < stringArrayExtra.length; i4++) {
                if (TextUtils.isEmpty(stringArrayExtra[i4])) {
                    ed0.j(oj5.o(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                    return;
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i4], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i4));
                }
            }
            int size = hashSet.size();
            String[] strArr2 = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i5 = 0;
                for (int i6 = 0; i6 < stringArrayExtra.length; i6++) {
                    if (!hashSet.contains(Integer.valueOf(i6))) {
                        strArr2[i5] = stringArrayExtra[i6];
                        i5++;
                    }
                }
            }
            rq2Var.requestPermissions(stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentQ.getAction())) {
            rq2Var.startActivityForResult(intentQ, i, bundle);
            return;
        }
        l83 l83Var = (l83) intentQ.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            l83Var.getClass();
            i2 = i;
            try {
                rq2Var.startIntentSenderForResult(l83Var.i, i2, l83Var.m, l83Var.n, l83Var.o, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new pq0(this, i2, e, (byte) 1));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final r5 c(String str, l5 l5Var, k5 k5Var) {
        str.getClass();
        d(str);
        this.e.put(str, new o5(k5Var, l5Var));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            k5Var.a(obj);
        }
        Bundle bundle = this.g;
        j5 j5Var = (j5) kh7.x(bundle, str, j5.class);
        if (j5Var != null) {
            bundle.remove(str);
            k5Var.a(l5Var.M(j5Var.m, j5Var.i));
        }
        return new r5(this, str, l5Var, (byte) 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : new xv0(new nh1(q5.n, new z56((byte) 9), (byte) 2))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        hs6.h("Sequence contains no element matching the predicate.");
    }

    public final void e(String str) {
        Integer num;
        str.getClass();
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbS = oj5.s("Dropping pending result for request ", str, ": ");
            sbS.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbS.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((j5) kh7.x(bundle, str, j5.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        p5 p5Var = (p5) linkedHashMap2.get(str);
        if (p5Var != null) {
            ArrayList arrayList = p5Var.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                p5Var.a.s((vm3) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
