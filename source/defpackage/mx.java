package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mx {
    public final m23 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public mx(m23 m23Var) {
        this.a = m23Var;
        nx nxVar = nx.e;
        this.d = false;
    }

    public final void a() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = false;
        int i = 0;
        while (true) {
            m23 m23Var = this.a;
            if (i >= m23Var.size()) {
                break;
            }
            px pxVar = (px) m23Var.get(i);
            pxVar.flush();
            if (pxVar.c()) {
                arrayList.add(pxVar);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= b(); i2++) {
            this.c[i2] = ((px) arrayList.get(i2)).e();
        }
    }

    public final int b() {
        return this.c.length - 1;
    }

    public final boolean c() {
        return this.d && ((px) this.b.get(b())).d() && !this.c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= b(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    px pxVar = (px) arrayList.get(i);
                    if (!pxVar.d()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : px.a;
                        long jRemaining = byteBuffer2.remaining();
                        pxVar.f(byteBuffer2);
                        this.c[i] = pxVar.e();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < b()) {
                        ((px) arrayList.get(i + 1)).h();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx)) {
            return false;
        }
        m23 m23Var = ((mx) obj).a;
        m23 m23Var2 = this.a;
        if (m23Var2.size() != m23Var.size()) {
            return false;
        }
        for (int i = 0; i < m23Var2.size(); i++) {
            if (m23Var2.get(i) != m23Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
