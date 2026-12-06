package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m17 implements pg2, pu5 {
    public static final /* synthetic */ m17 i = new m17();

    public static n17 a(int i2) {
        if (768 <= i2 && i2 < 772) {
            return (n17) n17.n.get(i2 - 768);
        }
        ed0.j(gn4.l(i2, "Invalid TLS version code "));
        return null;
    }

    public static Typeface b(Context context, List list, int i2) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyD = d((dc2[]) list.get(0), contentResolver);
            if (fontFamilyD == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyD);
            for (int i3 = 1; i3 < list.size(); i3++) {
                FontFamily fontFamilyD2 = d((dc2[]) list.get(i3), contentResolver);
                if (fontFamilyD2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyD2);
                }
            }
            return customFallbackBuilder.setStyle(c(fontFamilyD, i2).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    public static Font c(FontFamily fontFamily, int i2) {
        FontStyle fontStyle = new FontStyle((i2 & 1) != 0 ? 700 : 400, (i2 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iE = e(fontStyle, font.getStyle());
        for (int i3 = 1; i3 < fontFamily.getSize(); i3++) {
            Font font2 = fontFamily.getFont(i3);
            int iE2 = e(fontStyle, font2.getStyle());
            if (iE2 < iE) {
                font = font2;
                iE = iE2;
            }
        }
        return font;
    }

    public static FontFamily d(dc2[] dc2VarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (dc2 dc2Var : dc2VarArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(dc2Var.a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(dc2Var.c).setSlant(dc2Var.d ? 1 : 0).setTtcIndex(dc2Var.b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static int e(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // defpackage.pu5
    public void accept(Object obj, Object obj2) {
        rt3 rt3Var = r58.G;
        s38 s38Var = (s38) ((ne8) obj).i();
        sm smVarX = dj6.x();
        Parcel parcelE = s38Var.e();
        a68.b(parcelE, smVarX);
        s38Var.n(parcelE, 1);
        ((n27) obj2).b(null);
    }
}
