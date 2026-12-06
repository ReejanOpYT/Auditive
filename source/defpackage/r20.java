package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r20 implements px {
    public nx b;
    public nx c;
    public nx d;
    public nx e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public r20() {
        ByteBuffer byteBuffer = px.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        nx nxVar = nx.e;
        this.d = nxVar;
        this.e = nxVar;
        this.b = nxVar;
        this.c = nxVar;
    }

    public nx a(nx nxVar) throws ox {
        int i = nxVar.c;
        if (i == 536870912 || i == 1342177280 || i == 805306368 || i == 1610612736 || i == 4) {
            return i != 4 ? new nx(nxVar.a, nxVar.b, 4) : nx.e;
        }
        throw new ox(nxVar);
    }

    public void b() {
    }

    @Override // defpackage.px
    public boolean c() {
        return this.e != nx.e;
    }

    @Override // defpackage.px
    public boolean d() {
        return this.h && this.g == px.a;
    }

    @Override // defpackage.px
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = px.a;
        return byteBuffer;
    }

    @Override // defpackage.px
    public final void flush() {
        this.g = px.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // defpackage.px
    public final nx g(nx nxVar) {
        this.d = nxVar;
        this.e = a(nxVar);
        return c() ? this.e : nx.e;
    }

    @Override // defpackage.px
    public final void h() {
        this.h = true;
        i();
    }

    public void i() {
    }

    public void j() {
    }

    public final ByteBuffer k(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.px
    public final void reset() {
        flush();
        this.f = px.a;
        nx nxVar = nx.e;
        this.d = nxVar;
        this.e = nxVar;
        this.b = nxVar;
        this.c = nxVar;
        j();
    }
}
