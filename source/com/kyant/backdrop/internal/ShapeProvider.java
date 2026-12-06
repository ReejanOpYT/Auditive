package com.kyant.backdrop.internal;

import defpackage.a05;
import defpackage.en6;
import defpackage.ij6;
import defpackage.jc1;
import defpackage.qf2;
import defpackage.th3;
import defpackage.ua3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeProvider {
    public static final int $stable = 0;
    private Float _density;
    private th3 _layoutDirection;
    private a05 _outline;
    private ij6 _shape;
    private long _size;
    private final ij6 shape;
    private final qf2 shapeBlock;

    public ShapeProvider(qf2 qf2Var) {
        qf2Var.getClass();
        this.shapeBlock = qf2Var;
        this._size = 9205357640488583168L;
        this.shape = new ij6() { // from class: com.kyant.backdrop.internal.ShapeProvider$shape$1
            /* JADX WARN: Code duplicated, block: B:16:0x005a  */
            @Override // defpackage.ij6
            /* JADX INFO: renamed from: createOutline-Pq9zytI, reason: not valid java name */
            public a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
                th3Var.getClass();
                jc1Var.getClass();
                ij6 ij6Var = (ij6) this.this$0.getShapeBlock().b();
                if (!ua3.m(this.this$0._shape, ij6Var)) {
                    this.this$0._shape = ij6Var;
                    this.this$0._outline = null;
                }
                if (this.this$0._outline != null && en6.a(this.this$0._size, j) && this.this$0._layoutDirection == th3Var) {
                    Float f = this.this$0._density;
                    float density = jc1Var.getDensity();
                    if (f == null || f.floatValue() != density) {
                        this.this$0._size = j;
                        this.this$0._layoutDirection = th3Var;
                        this.this$0._density = Float.valueOf(jc1Var.getDensity());
                        this.this$0._outline = ij6Var.mo88createOutlinePq9zytI(j, th3Var, jc1Var);
                    }
                } else {
                    this.this$0._size = j;
                    this.this$0._layoutDirection = th3Var;
                    this.this$0._density = Float.valueOf(jc1Var.getDensity());
                    this.this$0._outline = ij6Var.mo88createOutlinePq9zytI(j, th3Var, jc1Var);
                }
                a05 a05Var = this.this$0._outline;
                a05Var.getClass();
                return a05Var;
            }
        };
    }

    public final ij6 getInnerShape() {
        return (ij6) this.shapeBlock.b();
    }

    public final ij6 getShape() {
        return this.shape;
    }

    public final qf2 getShapeBlock() {
        return this.shapeBlock;
    }
}
