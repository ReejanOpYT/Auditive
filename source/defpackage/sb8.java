package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sb8 {
    public static final rt3 a = new rt3("MediaSessionUtils", null);

    public static ArrayList a(p68 p68Var) {
        try {
            Parcel parcelF = p68Var.f(p68Var.e(), 3);
            ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(eu4.CREATOR);
            parcelF.recycle();
            return arrayListCreateTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", p68.class.getSimpleName()};
            rt3 rt3Var = a;
            Log.e(rt3Var.a, rt3Var.c("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(p68 p68Var) {
        try {
            Parcel parcelF = p68Var.f(p68Var.e(), 4);
            int[] iArrCreateIntArray = parcelF.createIntArray();
            parcelF.recycle();
            return iArrCreateIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", p68.class.getSimpleName()};
            rt3 rt3Var = a;
            Log.e(rt3Var.a, rt3Var.c("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
