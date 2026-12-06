package com.kyant.shapes;

import defpackage.a05;
import defpackage.en6;
import defpackage.hm1;
import defpackage.jc1;
import defpackage.th3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedRectangle implements RoundedRectangularShape {
    public static final int $stable = 0;
    private final float cornerRadius;
    private final RoundedCornerStyle style;

    private RoundedRectangle(float f, RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        this.cornerRadius = f;
        this.style = roundedCornerStyle;
    }

    /* JADX INFO: renamed from: copy-D5KLDUw$default, reason: not valid java name */
    public static /* synthetic */ RoundedRectangle m134copyD5KLDUw$default(RoundedRectangle roundedRectangle, float f, RoundedCornerStyle roundedCornerStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            f = roundedRectangle.cornerRadius;
        }
        if ((i & 2) != 0) {
            roundedCornerStyle = roundedRectangle.getStyle();
        }
        return roundedRectangle.m135copyD5KLDUw(f, roundedCornerStyle);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public RoundedRectangle copy(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new RoundedRectangle(this.cornerRadius, roundedCornerStyle, null);
    }

    /* JADX INFO: renamed from: copy-D5KLDUw, reason: not valid java name */
    public final RoundedRectangle m135copyD5KLDUw(float f, RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new RoundedRectangle(f, roundedCornerStyle, null);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    /* JADX INFO: renamed from: corners-Pq9zytI */
    public RoundedRectangularShape.Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        float fMo16toPx0680j_4 = jc1Var.mo16toPx0680j_4(this.cornerRadius);
        float fC = en6.c(j) * 0.5f;
        if (fMo16toPx0680j_4 < 0.0f) {
            fMo16toPx0680j_4 = 0.0f;
        }
        if (fMo16toPx0680j_4 <= fC) {
            fC = fMo16toPx0680j_4;
        }
        return new RoundedRectangularShape.Corners(fC, fC, fC, fC);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape, defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        float fMo16toPx0680j_4 = jc1Var.mo16toPx0680j_4(this.cornerRadius);
        float fC = en6.c(j) * 0.5f;
        if (fMo16toPx0680j_4 < 0.0f) {
            fMo16toPx0680j_4 = 0.0f;
        }
        if (fMo16toPx0680j_4 <= fC) {
            fC = fMo16toPx0680j_4;
        }
        return RoundedRectangleOutlineKt.m142roundedRectangleOutlinePq9zytI(j, fC, getStyle());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundedRectangle)) {
            return false;
        }
        RoundedRectangle roundedRectangle = (RoundedRectangle) obj;
        return hm1.b(this.cornerRadius, roundedRectangle.cornerRadius) && getStyle() == roundedRectangle.getStyle();
    }

    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m136getCornerRadiusD9Ej5fM() {
        return this.cornerRadius;
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public RoundedCornerStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        return getStyle().hashCode() + (Float.hashCode(this.cornerRadius) * 31);
    }

    public String toString() {
        return "RoundedRectangle(cornerRadius=" + hm1.c(this.cornerRadius) + ", style=" + getStyle() + ")";
    }

    public /* synthetic */ RoundedRectangle(float f, RoundedCornerStyle roundedCornerStyle, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, roundedCornerStyle);
    }

    public /* synthetic */ RoundedRectangle(float f, RoundedCornerStyle roundedCornerStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i & 2) != 0 ? RoundedCornerStyle.Continuous : roundedCornerStyle, null);
    }
}
