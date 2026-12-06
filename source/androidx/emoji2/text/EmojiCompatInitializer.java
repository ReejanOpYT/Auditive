package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.dm0;
import defpackage.ib2;
import defpackage.os1;
import defpackage.ps1;
import defpackage.ts0;
import defpackage.vf;
import defpackage.y33;
import defpackage.ym3;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements y33 {
    @Override // defpackage.y33
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.y33
    public final Object b(Context context) {
        Object objI;
        ib2 ib2Var = new ib2(new vf(context, (byte) 3));
        ib2Var.b = true;
        if (os1.k == null) {
            synchronized (os1.j) {
                try {
                    if (os1.k == null) {
                        os1.k = new os1(ib2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        dm0 dm0VarT = dm0.T(context);
        dm0VarT.getClass();
        synchronized (dm0.q) {
            try {
                objI = ((HashMap) dm0VarT.m).get(ProcessLifecycleInitializer.class);
                if (objI == null) {
                    objI = dm0VarT.I(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ts0 ts0VarH = ((ym3) objI).h();
        ts0VarH.a(new ps1(this, ts0VarH));
        return Boolean.TRUE;
    }
}
