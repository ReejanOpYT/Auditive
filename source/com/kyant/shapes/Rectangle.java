package com.kyant.shapes;

import defpackage.a05;
import defpackage.jc1;
import defpackage.th3;
import defpackage.tr5;
import defpackage.yz4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Rectangle implements RoundedRectangularShape {
    public static final int $stable = 0;
    public static final Rectangle INSTANCE = new Rectangle();

    private Rectangle() {
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    /* JADX INFO: renamed from: corners-Pq9zytI */
    public RoundedRectangularShape.Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        return new RoundedRectangularShape.Corners(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape, defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        th3Var.getClass();
        jc1Var.getClass();
        return new yz4(new tr5(0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))));
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof Rectangle);
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public /* bridge */ RoundedCornerStyle getStyle() {
        return super.getStyle();
    }

    public int hashCode() {
        return -616806923;
    }

    public String toString() {
        return "Rectangle";
    }

    @Override // com.kyant.shapes.RoundedRectangularShape
    public Rectangle copy(RoundedCornerStyle roundedCornerStyle) {
        roundedCornerStyle.getClass();
        return this;
    }
}
