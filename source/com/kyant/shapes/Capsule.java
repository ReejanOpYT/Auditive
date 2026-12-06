package com.kyant.shapes;

import defpackage.a05;
import defpackage.en6;
import defpackage.jc1;
import defpackage.th3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Capsule implements RoundedRectangularShape {
    public static final int $stable = 0;
    private final RoundedCornerStyle style;

    public /* synthetic */ Capsule(RoundedCornerStyle roundedCornerStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RoundedCornerStyle.Continuous : roundedCornerStyle);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public Capsule copy(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return new Capsule(roundedCornerStyle);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    /* JADX INFO: renamed from: corners-Pq9zytI, reason: not valid java name */
    public RoundedRectangularShape.Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        float fC = en6.c(j) * 0.5f;
        return new RoundedRectangularShape.Corners(fC, fC, fC, fC);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape, defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        return RoundedRectangleOutlineKt.m142roundedRectangleOutlinePq9zytI(j, en6.c(j) * 0.5f, getStyle());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Capsule) && getStyle() == ((Capsule) obj).getStyle();
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public RoundedCornerStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        return getStyle().hashCode();
    }

    public String toString() {
        return "Capsule(style=" + getStyle() + ")";
    }

    public Capsule(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        this.style = roundedCornerStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Capsule() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
