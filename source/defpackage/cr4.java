package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayList;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Slot;
import org.mozilla.javascript.SlotMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cr4 implements m90, sh1, yz5, kw0, SlotMap.SlotComputer {
    public final /* synthetic */ byte i;

    public /* synthetic */ cr4(byte b) {
        this.i = b;
    }

    public static /* synthetic */ void a() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void b(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void d(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void h(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void k(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void l(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void m() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void n(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void o(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalArgumentException(str + obj + '.');
    }

    public static /* synthetic */ void r(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // defpackage.kw0
    public void accept(Object obj) {
        ((u06) obj).b.a();
    }

    @Override // defpackage.yz5
    public Object apply(Object obj) {
        Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                dm0 dm0VarA = l00.a();
                dm0VarA.p0(cursorRawQuery.getString(1));
                dm0VarA.o = mk5.b(cursorRawQuery.getInt(2));
                String string = cursorRawQuery.getString(3);
                dm0VarA.n = string == null ? null : Base64.decode(string, 0);
                arrayList.add(dm0VarA.C());
            }
            return arrayList;
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // defpackage.m90
    public n90 c(Bundle bundle) {
        switch (this.i) {
            case 5:
                l5.f(bundle.getInt(yo5.i, -1) == 1);
                float f = bundle.getFloat(u55.o, -1.0f);
                return f == -1.0f ? new u55() : new u55(f);
            default:
                int i = bundle.getInt(yo5.i, -1);
                if (i == 0) {
                    return (yo5) bq2.r.c(bundle);
                }
                if (i == 1) {
                    return (yo5) u55.p.c(bundle);
                }
                if (i == 2) {
                    return (yo5) vt6.r.c(bundle);
                }
                if (i == 3) {
                    return (yo5) h97.r.c(bundle);
                }
                ed0.j(gn4.l(i, "Unknown RatingType: "));
                return null;
        }
    }

    @Override // org.mozilla.javascript.SlotMap.SlotComputer
    public Slot compute(Object obj, int i, Slot slot) {
        switch (this.i) {
            case 20:
                return ScriptableObject.checkSlotRemoval(obj, i, slot);
            case 21:
                return ScriptableObject.ensureLazySlot(obj, i, slot);
            case 22:
                return ScriptableObject.ensureAccessorSlot(obj, i, slot);
            default:
                return ScriptableObject.ensureLambdaSlot(obj, i, slot);
        }
    }

    @Override // defpackage.sh1
    public double e(double d) {
        return d;
    }
}
