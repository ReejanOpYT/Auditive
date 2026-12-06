package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w24 {
    public final Object a;
    public boolean b;
    public boolean c;
    public byte d;

    public w24(Object obj) {
        this.a = obj;
    }

    public void a() {
        boolean z = this.b;
        Object obj = this.a;
        if (z) {
            ed0.l(oj5.j(obj, "detach() called when detach() had already been called for: "));
        } else if (this.c) {
            ed0.l(oj5.j(obj, "detach() called when sendResult() had already been called for: "));
        } else {
            this.b = true;
        }
    }

    public final boolean b() {
        return this.b || this.c;
    }

    public abstract void c(Object obj);

    public final void d(List list) {
        if (this.c) {
            cr4.s(this.a, "sendResult() called when either sendResult() or sendError() had already been called for: ");
        } else {
            this.c = true;
            c(list);
        }
    }
}
