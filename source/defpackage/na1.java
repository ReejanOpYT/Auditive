package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class na1 extends ge7 {
    public static final /* synthetic */ int d0 = 0;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public final boolean U;
    public final boolean V;
    public final boolean W;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final boolean a0;
    public final SparseArray b0;
    public final SparseBooleanArray c0;

    static {
        new na1(new ma1());
        int i = nl7.a;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(1012, 36);
        Integer.toString(1013, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    public na1(ma1 ma1Var) {
        super(ma1Var);
        this.M = ma1Var.B;
        this.N = ma1Var.C;
        this.O = ma1Var.D;
        this.P = ma1Var.E;
        this.Q = ma1Var.F;
        this.R = ma1Var.G;
        this.S = ma1Var.H;
        this.T = ma1Var.I;
        this.U = ma1Var.J;
        this.V = ma1Var.K;
        this.W = ma1Var.L;
        this.X = ma1Var.M;
        this.Y = ma1Var.N;
        this.Z = ma1Var.O;
        this.a0 = ma1Var.P;
        this.b0 = ma1Var.Q;
        this.c0 = ma1Var.R;
    }

    @Override // defpackage.ge7
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && na1.class == obj.getClass()) {
            na1 na1Var = (na1) obj;
            if (super.equals(na1Var) && this.M == na1Var.M && this.N == na1Var.N && this.O == na1Var.O && this.P == na1Var.P && this.Q == na1Var.Q && this.R == na1Var.R && this.S == na1Var.S && this.T == na1Var.T && this.U == na1Var.U && this.V == na1Var.V && this.W == na1Var.W && this.X == na1Var.X && this.Y == na1Var.Y && this.Z == na1Var.Z && this.a0 == na1Var.a0) {
                SparseBooleanArray sparseBooleanArray = na1Var.c0;
                SparseBooleanArray sparseBooleanArray2 = this.c0;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = na1Var.b0;
                    SparseArray sparseArray2 = this.b0;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i2);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        qd7 qd7Var = (qd7) entry.getKey();
                                        if (!map2.containsKey(qd7Var) || !nl7.a(entry.getValue(), map2.get(qd7Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.ge7
    public final int hashCode() {
        return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.M ? 1 : 0)) * 31) + (this.N ? 1 : 0)) * 31) + (this.O ? 1 : 0)) * 31) + (this.P ? 1 : 0)) * 31) + (this.Q ? 1 : 0)) * 31) + (this.R ? 1 : 0)) * 31) + (this.S ? 1 : 0)) * 31) + (this.T ? 1 : 0)) * 31) + (this.U ? 1 : 0)) * 31) + (this.V ? 1 : 0)) * 31) + (this.W ? 1 : 0)) * 31) + (this.X ? 1 : 0)) * 31) + (this.Y ? 1 : 0)) * 31) + (this.Z ? 1 : 0)) * 31) + (this.a0 ? 1 : 0);
    }
}
