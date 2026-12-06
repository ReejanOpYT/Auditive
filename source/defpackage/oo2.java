package defpackage;

import android.util.SparseArray;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oo2 {
    public final ae7 a;
    public final boolean b;
    public final boolean c;
    public final hh0 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public long l;
    public boolean o;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public no2 m = new no2();
    public no2 n = new no2();

    public oo2(ae7 ae7Var, boolean z, boolean z2) {
        this.a = ae7Var;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[Token.CASE];
        this.g = bArr;
        this.f = new hh0(0, bArr, 0);
        this.k = false;
        this.o = false;
        no2 no2Var = this.n;
        no2Var.b = false;
        no2Var.a = false;
    }
}
