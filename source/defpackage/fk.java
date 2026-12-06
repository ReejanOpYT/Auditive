package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fk extends ig3 implements gg2 {
    public static final fk n;
    public static final fk o;
    public static final fk p;
    public static final fk q;
    public final /* synthetic */ byte m;

    static {
        int i = 2;
        n = new fk(i, (byte) 0);
        o = new fk(i, (byte) 1);
        p = new fk(i, (byte) 2);
        q = new fk(i, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(Context context, cq cqVar) {
        super(2);
        this.m = (byte) 4;
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        Bundle bundle;
        boolean z = false;
        switch (this.m) {
            case 0:
                long j = ((j83) obj).a;
                long j2 = ((j83) obj2).a;
                Map map = xp7.a;
                return b70.x(0.0f, 400.0f, new j83(4294967297L), 1);
            case 1:
                ou1 ou1Var = (ou1) obj2;
                if (((ou1) obj) == ou1Var && ou1Var == ou1.n) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                eq4 eq4Var = (eq4) obj2;
                LinkedHashMap linkedHashMap = eq4Var.n;
                LinkedHashMap linkedHashMap2 = eq4Var.m;
                hr hrVar = eq4Var.g;
                ArrayList<String> arrayList = new ArrayList<>();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : r04.T(eq4Var.v.a).entrySet()) {
                    ((er4) entry.getValue()).getClass();
                }
                if (arrayList.isEmpty()) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
                    bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
                }
                if (!hrVar.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    Parcelable[] parcelableArr = new Parcelable[hrVar.n];
                    Iterator<E> it = hrVar.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        parcelableArr[i] = new gp4((ep4) it.next());
                        i++;
                    }
                    bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    int[] iArr = new int[linkedHashMap2.size()];
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    int i2 = 0;
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        int iIntValue = ((Number) entry2.getKey()).intValue();
                        String str = (String) entry2.getValue();
                        iArr[i2] = iIntValue;
                        arrayList2.add(str);
                        i2++;
                    }
                    bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    ArrayList<String> arrayList3 = new ArrayList<>();
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        String str2 = (String) entry3.getKey();
                        hr hrVar2 = (hr) entry3.getValue();
                        arrayList3.add(str2);
                        Parcelable[] parcelableArr2 = new Parcelable[hrVar2.n];
                        int i3 = 0;
                        for (Object obj3 : hrVar2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                o90.O();
                                throw null;
                            }
                            parcelableArr2[i3] = (gp4) obj3;
                            i3 = i4;
                        }
                        bundle.putParcelableArray(gn4.p("android-support-nav:controller:backStackStates:", str2), parcelableArr2);
                    }
                    bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
                }
                if (eq4Var.f) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putBoolean("android-support-nav:controller:deepLinkHandled", eq4Var.f);
                }
                return bundle;
            case 3:
                l45 l45Var = (l45) obj;
                l45Var.getClass();
                ((u52) obj2).getClass();
                return new pm6(b98.i(l45Var.i.q(), true).i.q());
            default:
                ct0 ct0Var = (ct0) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    dh2 dh2Var = (dh2) ct0Var;
                    if (dh2Var.E()) {
                        dh2Var.V();
                        return Unit.a;
                    }
                }
                zt0.a.getClass();
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(int i, byte b) {
        super(i);
        this.m = b;
    }
}
