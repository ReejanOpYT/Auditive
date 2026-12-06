package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ed0;
import defpackage.pn7;
import defpackage.qn7;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(pn7 pn7Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = -1;
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.e = 0;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = IconCompat.k;
        iconCompat.i = null;
        iconCompat.a = pn7Var.f(-1, 1);
        byte[] bArr = iconCompat.c;
        if (pn7Var.e(2)) {
            Parcel parcel = ((qn7) pn7Var).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = pn7Var.g(iconCompat.d, 3);
        iconCompat.e = pn7Var.f(iconCompat.e, 4);
        iconCompat.f = pn7Var.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) pn7Var.g(iconCompat.g, 6);
        String string = iconCompat.i;
        if (pn7Var.e(7)) {
            string = ((qn7) pn7Var).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (pn7Var.e(8)) {
            string2 = ((qn7) pn7Var).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                ed0.j("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, pn7 pn7Var) {
        pn7Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            pn7Var.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            pn7Var.i(2);
            Parcel parcel = ((qn7) pn7Var).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            pn7Var.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            pn7Var.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            pn7Var.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            pn7Var.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            pn7Var.i(7);
            ((qn7) pn7Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            pn7Var.i(8);
            ((qn7) pn7Var).e.writeString(str2);
        }
    }
}
