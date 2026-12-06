package defpackage;

import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yv0 {
    public final ArrayList a = new ArrayList();
    public Object b;
    public final bw0 c;
    public ju7 d;

    public yv0(bw0 bw0Var) {
        this.c = bw0Var;
    }

    public boolean a(WorkSpec workSpec) {
        return workSpec.constraints.a == 5;
    }

    public boolean b(Object obj) {
        hs4 hs4Var = (hs4) obj;
        return (hs4Var.a && hs4Var.c) ? false : true;
    }

    public final void c(Iterable iterable) {
        this.a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            WorkSpec workSpec = (WorkSpec) it.next();
            if (a(workSpec)) {
                this.a.add(workSpec.id);
            }
        }
        boolean zIsEmpty = this.a.isEmpty();
        bw0 bw0Var = this.c;
        if (zIsEmpty) {
            bw0Var.b(this);
        } else {
            synchronized (bw0Var.c) {
                try {
                    if (bw0Var.d.add(this)) {
                        if (bw0Var.d.size() == 1) {
                            bw0Var.e = bw0Var.a();
                            pt3.e().b(bw0.f, String.format("%s: initial state = %s", bw0Var.getClass().getSimpleName(), bw0Var.e), new Throwable[0]);
                            bw0Var.d();
                        }
                        Object obj = bw0Var.e;
                        this.b = obj;
                        d(this.d, obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(this.d, this.b);
    }

    public final void d(ju7 ju7Var, Object obj) {
        if (this.a.isEmpty() || ju7Var == null) {
            return;
        }
        if (obj == null || b(obj)) {
            ArrayList arrayList = this.a;
            synchronized (ju7Var.c) {
                try {
                    iu7 iu7Var = ju7Var.a;
                    if (iu7Var != null) {
                        iu7Var.e(arrayList);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        ArrayList<String> arrayList2 = this.a;
        synchronized (ju7Var.c) {
            try {
                ArrayList arrayList3 = new ArrayList();
                for (String str : arrayList2) {
                    if (ju7Var.a(str)) {
                        pt3.e().b(ju7.d, "Constraints met for " + str, new Throwable[0]);
                        arrayList3.add(str);
                    }
                }
                iu7 iu7Var2 = ju7Var.a;
                if (iu7Var2 != null) {
                    iu7Var2.f(arrayList3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
