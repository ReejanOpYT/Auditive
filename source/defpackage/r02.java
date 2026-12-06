package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r02 extends FrameLayout {
    public float i;
    public final Paint m;
    public LinearGradient n;
    public int o;

    public r02(Context context) {
        super(context);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.m = paint;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        float f = this.i;
        float height = getHeight();
        if (f <= 0.001f || height <= 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        Shader shader = this.n;
        if (shader == null) {
            LinearGradient linearGradient = new LinearGradient(0.0f, (1.0f - f) * height, 0.0f, height, -16777216, 0, Shader.TileMode.CLAMP);
            this.n = linearGradient;
            this.o = getHeight();
            shader = linearGradient;
        } else {
            if (this.o != getHeight()) {
                shader = null;
            }
            if (shader == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, (1.0f - f) * height, 0.0f, height, -16777216, 0, Shader.TileMode.CLAMP);
                this.n = linearGradient2;
                this.o = getHeight();
                shader = linearGradient2;
            }
        }
        Paint paint = this.m;
        paint.setShader(shader);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.n = null;
    }
}
