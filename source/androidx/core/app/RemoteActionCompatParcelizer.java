package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.pn7;
import defpackage.qn7;
import defpackage.rn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(pn7 pn7Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        rn7 rn7VarH = remoteActionCompat.a;
        boolean z = true;
        if (pn7Var.e(1)) {
            rn7VarH = pn7Var.h();
        }
        remoteActionCompat.a = (IconCompat) rn7VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (pn7Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qn7) pn7Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (pn7Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qn7) pn7Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) pn7Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (pn7Var.e(5)) {
            z2 = ((qn7) pn7Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!pn7Var.e(6)) {
            z = z3;
        } else if (((qn7) pn7Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, pn7 pn7Var) {
        pn7Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        pn7Var.i(1);
        pn7Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        pn7Var.i(2);
        Parcel parcel = ((qn7) pn7Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        pn7Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        pn7Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        pn7Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        pn7Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
