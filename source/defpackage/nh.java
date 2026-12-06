package defpackage;

import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nh implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ArrayList m;

    public /* synthetic */ nh(ArrayList arrayList, byte b) {
        this.i = b;
        this.m = arrayList;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        ArrayList arrayList = this.m;
        switch (b) {
            case 0:
                z65 z65Var = (z65) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        z65.j(z65Var, (a75) arrayList.get(i), 0, 0);
                        if (i != size) {
                            i++;
                        }
                    }
                }
                return Unit.a;
            case 1:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 2:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 3:
                arrayList.get(((Number) obj).intValue());
                return null;
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
