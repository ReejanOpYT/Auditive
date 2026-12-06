package defpackage;

import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a91 implements b76 {
    public final /* synthetic */ b91 a;

    public a91(b91 b91Var) {
        this.a = b91Var;
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        b91 b91Var = this.a;
        long j2 = (((long) b91Var.o.i) * j) / 1000000;
        long j3 = b91Var.m;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
        long j4 = b91Var.n;
        d76 d76Var = new d76(j, nl7.k((bigIntegerValueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(b91Var.q)).longValue() + j3) - SabrMediaStream.MAX_BACKOFF_MS, b91Var.m, j4 - 1));
        return new a76(d76Var, d76Var);
    }

    @Override // defpackage.b76
    public final long i() {
        b91 b91Var = this.a;
        return (b91Var.q * 1000000) / ((long) b91Var.o.i);
    }
}
