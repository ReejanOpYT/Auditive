package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pq0 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ int n;
    public final /* synthetic */ Object o;

    public /* synthetic */ pq0(Object obj, int i, Object obj2, byte b) {
        this.i = b;
        this.m = obj;
        this.n = i;
        this.o = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        Object obj = this.o;
        int i = this.n;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                qq0 qq0Var = (qq0) obj2;
                Object obj3 = ((t3) obj).a;
                String str = (String) qq0Var.a.get(Integer.valueOf(i));
                if (str != null) {
                    o5 o5Var = (o5) qq0Var.e.get(str);
                    if ((o5Var != null ? o5Var.a : null) == null) {
                        qq0Var.g.remove(str);
                        qq0Var.f.put(str, obj3);
                    } else {
                        k5 k5Var = o5Var.a;
                        if (qq0Var.d.remove(str)) {
                            k5Var.a(obj3);
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((qq0) obj2).a(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            default:
                hq3 hq3Var = (hq3) obj;
                for (jq3 jq3Var : (CopyOnWriteArraySet) obj2) {
                    if (!jq3Var.d) {
                        if (i != -1) {
                            jq3Var.b.a(i);
                        }
                        jq3Var.c = true;
                        hq3Var.invoke(jq3Var.a);
                    }
                }
                break;
        }
    }
}
