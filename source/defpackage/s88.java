package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s88 implements n28 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ eb8 m;

    public /* synthetic */ s88(eb8 eb8Var, byte b) {
        this.i = b;
        this.m = eb8Var;
    }

    @Override // defpackage.n28
    public final void b(Bitmap bitmap) {
        byte b = this.i;
        eb8 eb8Var = this.m;
        switch (b) {
            case 0:
                rt3 rt3Var = eb8.v;
                Bitmap bitmap2 = null;
                if (bitmap != null) {
                    int width = bitmap.getWidth();
                    float f = width;
                    int height = bitmap.getHeight();
                    int i = (int) (((9.0f * f) / 16.0f) + 0.5f);
                    float f2 = (i - height) / 2.0f;
                    RectF rectF = new RectF(0.0f, f2, f, height + f2);
                    Bitmap.Config config = bitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, i, config);
                    new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
                    bitmap2 = bitmapCreateBitmap;
                }
                eb8Var.c(bitmap2, 0);
                break;
            default:
                eb8Var.c(bitmap, 3);
                break;
        }
    }
}
