package com.kyant.shapes;

import defpackage.a05;
import defpackage.g21;
import defpackage.ij6;
import defpackage.jc1;
import defpackage.th3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface RoundedRectangularShape extends ij6 {

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Corners {
        public static final int $stable = 0;
        private final float bottomLeft;
        private final float bottomRight;
        private final float topLeft;
        private final float topRight;

        public Corners(float f, float f2, float f3, float f4) {
            this.topLeft = f;
            this.topRight = f2;
            this.bottomRight = f3;
            this.bottomLeft = f4;
        }

        public static /* synthetic */ Corners copy$default(Corners corners, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = corners.topLeft;
            }
            if ((i & 2) != 0) {
                f2 = corners.topRight;
            }
            if ((i & 4) != 0) {
                f3 = corners.bottomRight;
            }
            if ((i & 8) != 0) {
                f4 = corners.bottomLeft;
            }
            return corners.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.topLeft;
        }

        public final float component2() {
            return this.topRight;
        }

        public final float component3() {
            return this.bottomRight;
        }

        public final float component4() {
            return this.bottomLeft;
        }

        public final Corners copy(float f, float f2, float f3, float f4) {
            return new Corners(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Corners)) {
                return false;
            }
            Corners corners = (Corners) obj;
            return Float.compare(this.topLeft, corners.topLeft) == 0 && Float.compare(this.topRight, corners.topRight) == 0 && Float.compare(this.bottomRight, corners.bottomRight) == 0 && Float.compare(this.bottomLeft, corners.bottomLeft) == 0;
        }

        public final float getBottomLeft() {
            return this.bottomLeft;
        }

        public final float getBottomRight() {
            return this.bottomRight;
        }

        public final float getTopLeft() {
            return this.topLeft;
        }

        public final float getTopRight() {
            return this.topRight;
        }

        public int hashCode() {
            return Float.hashCode(this.bottomLeft) + g21.b(this.bottomRight, g21.b(this.topRight, Float.hashCode(this.topLeft) * 31, 31), 31);
        }

        public String toString() {
            float f = this.topLeft;
            float f2 = this.topRight;
            float f3 = this.bottomRight;
            float f4 = this.bottomLeft;
            StringBuilder sbS = g21.s("Corners(topLeft=", f, ", topRight=", f2, ", bottomRight=");
            sbS.append(f3);
            sbS.append(", bottomLeft=");
            sbS.append(f4);
            sbS.append(")");
            return sbS.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
        @Deprecated
        public static RoundedCornerStyle getStyle(RoundedRectangularShape roundedRectangularShape) {
            return RoundedRectangularShape.super.getStyle();
        }
    }

    RoundedRectangularShape copy(RoundedCornerStyle roundedCornerStyle);

    /* JADX INFO: renamed from: corners-Pq9zytI */
    Corners mo109cornersPq9zytI(long j, th3 th3Var, jc1 jc1Var);

    @Override // defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    /* synthetic */ a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var);

    default RoundedCornerStyle getStyle() {
        return null;
    }
}
