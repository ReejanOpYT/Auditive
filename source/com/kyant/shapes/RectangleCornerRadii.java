package com.kyant.shapes;

import defpackage.g21;
import defpackage.hm1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RectangleCornerRadii {
    public static final int $stable = 0;
    private final float bottomEnd;
    private final float bottomStart;
    private final float topEnd;
    private final float topStart;

    private RectangleCornerRadii(float f, float f2, float f3, float f4) {
        this.topStart = f;
        this.topEnd = f2;
        this.bottomEnd = f3;
        this.bottomStart = f4;
    }

    /* JADX INFO: renamed from: copy-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ RectangleCornerRadii m124copya9UjIt4$default(RectangleCornerRadii rectangleCornerRadii, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = rectangleCornerRadii.topStart;
        }
        if ((i & 2) != 0) {
            f2 = rectangleCornerRadii.topEnd;
        }
        if ((i & 4) != 0) {
            f3 = rectangleCornerRadii.bottomEnd;
        }
        if ((i & 8) != 0) {
            f4 = rectangleCornerRadii.bottomStart;
        }
        return rectangleCornerRadii.m129copya9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m125component1D9Ej5fM() {
        return this.topStart;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m126component2D9Ej5fM() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m127component3D9Ej5fM() {
        return this.bottomEnd;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m128component4D9Ej5fM() {
        return this.bottomStart;
    }

    /* JADX INFO: renamed from: copy-a9UjIt4, reason: not valid java name */
    public final RectangleCornerRadii m129copya9UjIt4(float f, float f2, float f3, float f4) {
        return new RectangleCornerRadii(f, f2, f3, f4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RectangleCornerRadii)) {
            return false;
        }
        RectangleCornerRadii rectangleCornerRadii = (RectangleCornerRadii) obj;
        return hm1.b(this.topStart, rectangleCornerRadii.topStart) && hm1.b(this.topEnd, rectangleCornerRadii.topEnd) && hm1.b(this.bottomEnd, rectangleCornerRadii.bottomEnd) && hm1.b(this.bottomStart, rectangleCornerRadii.bottomStart);
    }

    /* JADX INFO: renamed from: getBottomEnd-D9Ej5fM, reason: not valid java name */
    public final float m130getBottomEndD9Ej5fM() {
        return this.bottomEnd;
    }

    /* JADX INFO: renamed from: getBottomStart-D9Ej5fM, reason: not valid java name */
    public final float m131getBottomStartD9Ej5fM() {
        return this.bottomStart;
    }

    /* JADX INFO: renamed from: getTopEnd-D9Ej5fM, reason: not valid java name */
    public final float m132getTopEndD9Ej5fM() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: getTopStart-D9Ej5fM, reason: not valid java name */
    public final float m133getTopStartD9Ej5fM() {
        return this.topStart;
    }

    public int hashCode() {
        return Float.hashCode(this.bottomStart) + g21.b(this.bottomEnd, g21.b(this.topEnd, Float.hashCode(this.topStart) * 31, 31), 31);
    }

    public String toString() {
        String strC = hm1.c(this.topStart);
        String strC2 = hm1.c(this.topEnd);
        return g21.q(g21.u("RectangleCornerRadii(topStart=", strC, ", topEnd=", strC2, ", bottomEnd="), hm1.c(this.bottomEnd), ", bottomStart=", hm1.c(this.bottomStart), ")");
    }

    public /* synthetic */ RectangleCornerRadii(float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4);
    }
}
