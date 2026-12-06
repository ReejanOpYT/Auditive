package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class th7 extends ReplacementSpan {
    public final sh7 m;
    public TextPaint p;
    public final Paint.FontMetricsInt i = new Paint.FontMetricsInt();
    public short n = -1;
    public float o = 1.0f;

    public th7(sh7 sh7Var) {
        vf1.o(sh7Var, "rasterizer cannot be null");
        this.m = sh7Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.p;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.p = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.n, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        os1.a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        sh7 sh7Var = this.m;
        je7 je7Var = sh7Var.b;
        Typeface typeface = (Typeface) je7Var.o;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) je7Var.m, sh7Var.a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.i;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        sh7 sh7Var = this.m;
        tb4 tb4VarB = sh7Var.b();
        int iA = tb4VarB.a(14);
        this.o = fAbs / (iA != 0 ? ((ByteBuffer) tb4VarB.o).getShort(iA + tb4VarB.i) : (short) 0);
        tb4 tb4VarB2 = sh7Var.b();
        int iA2 = tb4VarB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) tb4VarB2.o).getShort(iA2 + tb4VarB2.i);
        }
        tb4 tb4VarB3 = sh7Var.b();
        int iA3 = tb4VarB3.a(12);
        short s = (short) ((iA3 != 0 ? ((ByteBuffer) tb4VarB3.o).getShort(iA3 + tb4VarB3.i) : (short) 0) * this.o);
        this.n = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
