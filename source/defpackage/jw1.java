package defpackage;

import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class jw1 implements qt3, Serializable {
    public xw6 i;
    public LinkedBlockingQueue m;

    @Override // defpackage.qt3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.qt3
    public final boolean b() {
        return true;
    }

    @Override // defpackage.qt3
    public final boolean c() {
        return true;
    }

    @Override // defpackage.qt3
    public final boolean d() {
        return true;
    }

    @Override // defpackage.qt3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.qt3
    public final void f(String str, Throwable th) {
        j(4);
    }

    @Override // defpackage.qt3
    public final void g(String str) {
        j(2);
    }

    @Override // defpackage.qt3
    public final void h(String str) {
        j(5);
    }

    public final void j(int i) {
        zw6 zw6Var = new zw6();
        System.currentTimeMillis();
        zw6Var.a = i;
        zw6Var.b = this.i;
        Thread.currentThread().getName();
        this.m.add(zw6Var);
    }
}
