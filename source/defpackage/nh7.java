package defpackage;

import java.util.List;
import kotlin.reflect.KClass;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nh7 implements df3 {
    public final pe3 i;
    public final List m;
    public final int n;

    public nh7(pe3 pe3Var, List list, int i) {
        list.getClass();
        this.i = pe3Var;
        this.m = list;
        this.n = i;
    }

    public final String b(boolean z) {
        String name;
        pe3 pe3Var = this.i;
        KClass kClass = pe3Var instanceof KClass ? (KClass) pe3Var : null;
        Class clsU = kClass != null ? nb1.u(kClass) : null;
        int i = this.n;
        if (clsU == null) {
            name = pe3Var.toString();
        } else if ((i & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsU.isArray()) {
            name = (z && clsU.isPrimitive()) ? nb1.v((KClass) pe3Var).getName() : clsU.getName();
        } else if (clsU.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsU.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsU.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsU.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsU.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsU.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsU.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsU.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        boolean zIsEmpty = this.m.isEmpty();
        String str = VideoStream.RESOLUTION_UNKNOWN;
        String strS0 = zIsEmpty ? VideoStream.RESOLUTION_UNKNOWN : on0.s0(this.m, ", ", "<", ">", new t67(this), 24);
        if ((i & 1) != 0) {
            str = "?";
        }
        return g21.A(name, strS0, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nh7)) {
            return false;
        }
        nh7 nh7Var = (nh7) obj;
        return this.i.equals(nh7Var.i) && ua3.m(this.m, nh7Var.m) && this.n == nh7Var.n;
    }

    public final int hashCode() {
        return Integer.hashCode(this.n) + gn4.f(this.i.hashCode() * 31, this.m, 31);
    }

    public final String toString() {
        return b(false).concat(" (Kotlin reflection is not available)");
    }
}
