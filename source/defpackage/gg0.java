package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gg0 implements Map.Entry, ve3 {
    public final /* synthetic */ byte i = 0;
    public Object m;
    public Object n;
    public final /* synthetic */ se3 o;

    public gg0(lu6 lu6Var) {
        this.o = lu6Var;
        Map.Entry entry = lu6Var.o;
        entry.getClass();
        this.m = entry.getKey();
        Map.Entry entry2 = lu6Var.o;
        entry2.getClass();
        this.n = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (((String) this.n).equals(entry.getKey()) && this.m.equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.i) {
            case 0:
                return (String) this.n;
            default:
                return this.m;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.i) {
            case 0:
                return this.m;
            default:
                return this.n;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.i) {
            case 0:
                return this.m.hashCode() ^ ((String) this.n).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        byte b = this.i;
        se3 se3Var = this.o;
        switch (b) {
            case 0:
                obj.getClass();
                Object obj2 = this.m;
                this.m = obj;
                ig0 ig0Var = (ig0) se3Var;
                int iA = ig0Var.a((String) this.n);
                if (iA >= 0) {
                    ig0Var.m[iA] = obj;
                }
                return obj2;
            default:
                lu6 lu6Var = (lu6) se3Var;
                SnapshotStateMap snapshotStateMap = lu6Var.i;
                if (snapshotStateMap.d().d != lu6Var.n) {
                    ed0.i();
                    return null;
                }
                Object obj3 = this.n;
                snapshotStateMap.put(this.m, obj);
                this.n = obj;
                return obj3;
        }
    }

    public String toString() {
        switch (this.i) {
            case 0:
                return ((String) this.n) + '=' + this.m;
            default:
                return super.toString();
        }
    }

    public gg0(ig0 ig0Var, String str, Object obj) {
        this.o = ig0Var;
        this.n = str;
        this.m = obj;
    }
}
