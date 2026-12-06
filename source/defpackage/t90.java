package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t90 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ SnapshotStateList m;

    public /* synthetic */ t90(SnapshotStateList snapshotStateList, byte b) {
        this.i = b;
        this.m = snapshotStateList;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        byte b = this.i;
        Unit unit = Unit.a;
        SnapshotStateList snapshotStateList = this.m;
        switch (b) {
            case 0:
                m83 m83Var = (m83) obj;
                if (m83Var instanceof wu2) {
                    snapshotStateList.add(m83Var);
                } else if (m83Var instanceof xu2) {
                    snapshotStateList.remove(((xu2) m83Var).a);
                } else if (m83Var instanceof u92) {
                    snapshotStateList.add(m83Var);
                } else if (m83Var instanceof v92) {
                    snapshotStateList.remove(((v92) m83Var).a);
                } else if (m83Var instanceof ck5) {
                    snapshotStateList.add(m83Var);
                } else if (m83Var instanceof dk5) {
                    snapshotStateList.remove(((dk5) m83Var).a);
                } else if (m83Var instanceof bk5) {
                    snapshotStateList.remove(((bk5) m83Var).a);
                }
                break;
            case 1:
                m83 m83Var2 = (m83) obj;
                if (m83Var2 instanceof wu2) {
                    snapshotStateList.add(m83Var2);
                } else if (m83Var2 instanceof xu2) {
                    snapshotStateList.remove(((xu2) m83Var2).a);
                } else if (m83Var2 instanceof u92) {
                    snapshotStateList.add(m83Var2);
                } else if (m83Var2 instanceof v92) {
                    snapshotStateList.remove(((v92) m83Var2).a);
                } else if (m83Var2 instanceof ck5) {
                    snapshotStateList.add(m83Var2);
                } else if (m83Var2 instanceof dk5) {
                    snapshotStateList.remove(((dk5) m83Var2).a);
                } else if (m83Var2 instanceof bk5) {
                    snapshotStateList.remove(((bk5) m83Var2).a);
                } else if (m83Var2 instanceof vn1) {
                    snapshotStateList.add(m83Var2);
                } else if (m83Var2 instanceof wn1) {
                    snapshotStateList.remove(((wn1) m83Var2).a);
                } else if (m83Var2 instanceof un1) {
                    snapshotStateList.remove(((un1) m83Var2).a);
                }
                break;
            case 2:
                m83 m83Var3 = (m83) obj;
                if (m83Var3 instanceof wu2) {
                    snapshotStateList.add(m83Var3);
                } else if (m83Var3 instanceof xu2) {
                    snapshotStateList.remove(((xu2) m83Var3).a);
                } else if (m83Var3 instanceof u92) {
                    snapshotStateList.add(m83Var3);
                } else if (m83Var3 instanceof v92) {
                    snapshotStateList.remove(((v92) m83Var3).a);
                } else if (m83Var3 instanceof ck5) {
                    snapshotStateList.add(m83Var3);
                } else if (m83Var3 instanceof dk5) {
                    snapshotStateList.remove(((dk5) m83Var3).a);
                } else if (m83Var3 instanceof bk5) {
                    snapshotStateList.remove(((bk5) m83Var3).a);
                } else if (m83Var3 instanceof vn1) {
                    snapshotStateList.add(m83Var3);
                } else if (m83Var3 instanceof wn1) {
                    snapshotStateList.remove(((wn1) m83Var3).a);
                } else if (m83Var3 instanceof un1) {
                    snapshotStateList.remove(((un1) m83Var3).a);
                }
                break;
            case 3:
                m83 m83Var4 = (m83) obj;
                if (m83Var4 instanceof wu2) {
                    snapshotStateList.add(m83Var4);
                } else if (m83Var4 instanceof xu2) {
                    snapshotStateList.remove(((xu2) m83Var4).a);
                } else if (m83Var4 instanceof u92) {
                    snapshotStateList.add(m83Var4);
                } else if (m83Var4 instanceof v92) {
                    snapshotStateList.remove(((v92) m83Var4).a);
                } else if (m83Var4 instanceof ck5) {
                    snapshotStateList.add(m83Var4);
                } else if (m83Var4 instanceof dk5) {
                    snapshotStateList.remove(((dk5) m83Var4).a);
                } else if (m83Var4 instanceof bk5) {
                    snapshotStateList.remove(((bk5) m83Var4).a);
                } else if (m83Var4 instanceof vn1) {
                    snapshotStateList.add(m83Var4);
                } else if (m83Var4 instanceof wn1) {
                    snapshotStateList.remove(((wn1) m83Var4).a);
                } else if (m83Var4 instanceof un1) {
                    snapshotStateList.remove(((un1) m83Var4).a);
                }
                break;
            default:
                m83 m83Var5 = (m83) obj;
                if (m83Var5 instanceof ck5) {
                    snapshotStateList.add(m83Var5);
                } else if (m83Var5 instanceof dk5) {
                    snapshotStateList.remove(((dk5) m83Var5).a);
                } else if (m83Var5 instanceof bk5) {
                    snapshotStateList.remove(((bk5) m83Var5).a);
                } else if (m83Var5 instanceof vn1) {
                    snapshotStateList.add(m83Var5);
                } else if (m83Var5 instanceof wn1) {
                    snapshotStateList.remove(((wn1) m83Var5).a);
                } else if (m83Var5 instanceof un1) {
                    snapshotStateList.remove(((un1) m83Var5).a);
                }
                break;
        }
        return unit;
    }
}
