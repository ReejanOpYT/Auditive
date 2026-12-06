package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r98 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ r98(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                na8 na8Var = (na8) obj;
                SharedPreferences sharedPreferences = na8Var.b;
                HashSet hashSet = na8Var.f;
                if (!hashSet.isEmpty()) {
                    HashSet hashSet2 = na8Var.g;
                    long j = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j2 = na8Var.h;
                    if (j2 == 0 || jCurrentTimeMillis - j2 >= j) {
                        na8.i.b("Upload the feature usage report.", new Object[0]);
                        t98 t98VarL = u98.l();
                        String str = na8.j;
                        t98VarL.a();
                        ((u98) t98VarL.m).n(str);
                        String str2 = na8Var.c;
                        t98VarL.a();
                        ((u98) t98VarL.m).m(str2);
                        u98 u98Var = (u98) t98VarL.b();
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        m98 m98VarL = n98.l();
                        m98VarL.a();
                        ((n98) m98VarL.m).n(arrayList);
                        m98VarL.a();
                        ((n98) m98VarL.m).m(u98Var);
                        n98 n98Var = (n98) m98VarL.b();
                        ca8 ca8VarM = da8.m();
                        ca8VarM.a();
                        ((da8) ca8VarM.m).y(n98Var);
                        na8Var.a.a((da8) ca8VarM.b(), 243);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String string = Integer.toString(((k98) it.next()).i);
                                String strP = gn4.p("feature_usage_timestamp_reported_feature_", string);
                                if (!sharedPreferences.contains(strP)) {
                                    strP = gn4.p("feature_usage_timestamp_detected_feature_", string);
                                }
                                String strP2 = gn4.p("feature_usage_timestamp_reported_feature_", string);
                                if (!TextUtils.equals(strP, strP2)) {
                                    long j3 = sharedPreferences.getLong(strP, 0L);
                                    editorEdit.remove(strP);
                                    if (j3 != 0) {
                                        editorEdit.putLong(strP2, j3);
                                    }
                                }
                            }
                        }
                        na8Var.h = jCurrentTimeMillis;
                        editorEdit.putLong("feature_usage_last_report_time", jCurrentTimeMillis).apply();
                    }
                    break;
                }
                break;
            default:
                ((eb8) obj).i(false);
                break;
        }
    }
}
