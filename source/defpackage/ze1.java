package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ze1 implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ d82 m;

    public /* synthetic */ ze1(d82 d82Var, byte b) {
        this.i = b;
        this.m = d82Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:144:0x0233  */
    /* JADX WARN: Code duplicated, block: B:159:0x026c  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x0149  */
    /* JADX WARN: Code duplicated, block: B:99:0x0184  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        xe1 xe1Var;
        rv1 rv1Var;
        q93 q93Var;
        t93 t93Var;
        jv3 jv3Var;
        w36 w36Var;
        rb6 rb6Var;
        tb6 tb6Var;
        d87 d87Var;
        al7 al7Var;
        qz7 qz7Var;
        sz7 sz7Var;
        uz7 uz7Var;
        byte b = this.i;
        byte b2 = 22;
        byte b3 = 23;
        byte b4 = 26;
        Unit unit = Unit.a;
        d82 d82Var = this.m;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof xe1) {
                    xe1Var = (xe1) cy0Var;
                    int i = xe1Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xe1Var.m = i - Integer.MIN_VALUE;
                    } else {
                        xe1Var = new xe1(this, cy0Var);
                    }
                } else {
                    xe1Var = new xe1(this, cy0Var);
                }
                Object obj = xe1Var.i;
                int i2 = xe1Var.m;
                if (i2 == 0) {
                    mt.R(obj);
                    xc xcVar = new xc(s72Var, (byte) 4);
                    xe1Var.m = 1;
                    return d82Var.collect(xcVar, xe1Var) == vz0Var ? vz0Var : unit;
                }
                if (i2 == 1) {
                    mt.R(obj);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (cy0Var instanceof rv1) {
                    rv1Var = (rv1) cy0Var;
                    int i3 = rv1Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        rv1Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        rv1Var = new rv1(this, cy0Var);
                    }
                } else {
                    rv1Var = new rv1(this, cy0Var);
                }
                Object obj2 = rv1Var.i;
                int i4 = rv1Var.m;
                if (i4 == 0) {
                    mt.R(obj2);
                    xc xcVar2 = new xc(s72Var, (byte) 17);
                    rv1Var.m = 1;
                    return d82Var.collect(xcVar2, rv1Var) == vz0Var ? vz0Var : unit;
                }
                if (i4 == 1) {
                    mt.R(obj2);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (cy0Var instanceof q93) {
                    q93Var = (q93) cy0Var;
                    int i5 = q93Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        q93Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        q93Var = new q93(this, cy0Var);
                    }
                } else {
                    q93Var = new q93(this, cy0Var);
                }
                Object obj3 = q93Var.i;
                int i6 = q93Var.m;
                if (i6 == 0) {
                    mt.R(obj3);
                    xc xcVar3 = new xc(s72Var, b2);
                    q93Var.m = 1;
                    return d82Var.collect(xcVar3, q93Var) == vz0Var ? vz0Var : unit;
                }
                if (i6 == 1) {
                    mt.R(obj3);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (cy0Var instanceof t93) {
                    t93Var = (t93) cy0Var;
                    int i7 = t93Var.m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        t93Var.m = i7 - Integer.MIN_VALUE;
                    } else {
                        t93Var = new t93(this, cy0Var);
                    }
                } else {
                    t93Var = new t93(this, cy0Var);
                }
                Object obj4 = t93Var.i;
                int i8 = t93Var.m;
                if (i8 == 0) {
                    mt.R(obj4);
                    xc xcVar4 = new xc(s72Var, b3);
                    t93Var.m = 1;
                    return d82Var.collect(xcVar4, t93Var) == vz0Var ? vz0Var : unit;
                }
                if (i8 == 1) {
                    mt.R(obj4);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (cy0Var instanceof jv3) {
                    jv3Var = (jv3) cy0Var;
                    int i9 = jv3Var.m;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        jv3Var.m = i9 - Integer.MIN_VALUE;
                    } else {
                        jv3Var = new jv3(this, cy0Var);
                    }
                } else {
                    jv3Var = new jv3(this, cy0Var);
                }
                Object obj5 = jv3Var.i;
                int i10 = jv3Var.m;
                if (i10 == 0) {
                    mt.R(obj5);
                    xc xcVar5 = new xc(s72Var, b4);
                    jv3Var.m = 1;
                    return d82Var.collect(xcVar5, jv3Var) == vz0Var ? vz0Var : unit;
                }
                if (i10 == 1) {
                    mt.R(obj5);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (cy0Var instanceof w36) {
                    w36Var = (w36) cy0Var;
                    int i11 = w36Var.m;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        w36Var.m = i11 - Integer.MIN_VALUE;
                    } else {
                        w36Var = new w36(this, cy0Var);
                    }
                } else {
                    w36Var = new w36(this, cy0Var);
                }
                Object obj6 = w36Var.i;
                int i12 = w36Var.m;
                if (i12 == 0) {
                    mt.R(obj6);
                    ok4 ok4Var = new ok4(s72Var, (byte) 11);
                    w36Var.m = 1;
                    return d82Var.collect(ok4Var, w36Var) == vz0Var ? vz0Var : unit;
                }
                if (i12 == 1) {
                    mt.R(obj6);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (cy0Var instanceof rb6) {
                    rb6Var = (rb6) cy0Var;
                    int i13 = rb6Var.m;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        rb6Var.m = i13 - Integer.MIN_VALUE;
                    } else {
                        rb6Var = new rb6(this, cy0Var);
                    }
                } else {
                    rb6Var = new rb6(this, cy0Var);
                }
                Object obj7 = rb6Var.i;
                int i14 = rb6Var.m;
                if (i14 == 0) {
                    mt.R(obj7);
                    ok4 ok4Var2 = new ok4(s72Var, (byte) 12);
                    rb6Var.m = 1;
                    return d82Var.collect(ok4Var2, rb6Var) == vz0Var ? vz0Var : unit;
                }
                if (i14 == 1) {
                    mt.R(obj7);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (cy0Var instanceof tb6) {
                    tb6Var = (tb6) cy0Var;
                    int i15 = tb6Var.m;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        tb6Var.m = i15 - Integer.MIN_VALUE;
                    } else {
                        tb6Var = new tb6(this, cy0Var);
                    }
                } else {
                    tb6Var = new tb6(this, cy0Var);
                }
                Object obj8 = tb6Var.i;
                int i16 = tb6Var.m;
                if (i16 == 0) {
                    mt.R(obj8);
                    ok4 ok4Var3 = new ok4(s72Var, (byte) 13);
                    tb6Var.m = 1;
                    return d82Var.collect(ok4Var3, tb6Var) == vz0Var ? vz0Var : unit;
                }
                if (i16 == 1) {
                    mt.R(obj8);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (cy0Var instanceof d87) {
                    d87Var = (d87) cy0Var;
                    int i17 = d87Var.m;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        d87Var.m = i17 - Integer.MIN_VALUE;
                    } else {
                        d87Var = new d87(this, cy0Var);
                    }
                } else {
                    d87Var = new d87(this, cy0Var);
                }
                Object obj9 = d87Var.i;
                int i18 = d87Var.m;
                if (i18 == 0) {
                    mt.R(obj9);
                    ok4 ok4Var4 = new ok4(s72Var, b2);
                    d87Var.m = 1;
                    return d82Var.collect(ok4Var4, d87Var) == vz0Var ? vz0Var : unit;
                }
                if (i18 == 1) {
                    mt.R(obj9);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (cy0Var instanceof al7) {
                    al7Var = (al7) cy0Var;
                    int i19 = al7Var.m;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        al7Var.m = i19 - Integer.MIN_VALUE;
                    } else {
                        al7Var = new al7(this, cy0Var);
                    }
                } else {
                    al7Var = new al7(this, cy0Var);
                }
                Object obj10 = al7Var.i;
                int i20 = al7Var.m;
                if (i20 == 0) {
                    mt.R(obj10);
                    ok4 ok4Var5 = new ok4(s72Var, b3);
                    al7Var.m = 1;
                    return d82Var.collect(ok4Var5, al7Var) == vz0Var ? vz0Var : unit;
                }
                if (i20 == 1) {
                    mt.R(obj10);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (cy0Var instanceof qz7) {
                    qz7Var = (qz7) cy0Var;
                    int i21 = qz7Var.m;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        qz7Var.m = i21 - Integer.MIN_VALUE;
                    } else {
                        qz7Var = new qz7(this, cy0Var);
                    }
                } else {
                    qz7Var = new qz7(this, cy0Var);
                }
                Object obj11 = qz7Var.i;
                int i22 = qz7Var.m;
                if (i22 == 0) {
                    mt.R(obj11);
                    ok4 ok4Var6 = new ok4(s72Var, (byte) 24);
                    qz7Var.m = 1;
                    return d82Var.collect(ok4Var6, qz7Var) == vz0Var ? vz0Var : unit;
                }
                if (i22 == 1) {
                    mt.R(obj11);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (cy0Var instanceof sz7) {
                    sz7Var = (sz7) cy0Var;
                    int i23 = sz7Var.m;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        sz7Var.m = i23 - Integer.MIN_VALUE;
                    } else {
                        sz7Var = new sz7(this, cy0Var);
                    }
                } else {
                    sz7Var = new sz7(this, cy0Var);
                }
                Object obj12 = sz7Var.i;
                int i24 = sz7Var.m;
                if (i24 == 0) {
                    mt.R(obj12);
                    ok4 ok4Var7 = new ok4(s72Var, (byte) 25);
                    sz7Var.m = 1;
                    return d82Var.collect(ok4Var7, sz7Var) == vz0Var ? vz0Var : unit;
                }
                if (i24 == 1) {
                    mt.R(obj12);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (cy0Var instanceof uz7) {
                    uz7Var = (uz7) cy0Var;
                    int i25 = uz7Var.m;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        uz7Var.m = i25 - Integer.MIN_VALUE;
                    } else {
                        uz7Var = new uz7(this, cy0Var);
                    }
                } else {
                    uz7Var = new uz7(this, cy0Var);
                }
                Object obj13 = uz7Var.i;
                int i26 = uz7Var.m;
                if (i26 == 0) {
                    mt.R(obj13);
                    ok4 ok4Var8 = new ok4(s72Var, b4);
                    uz7Var.m = 1;
                    return d82Var.collect(ok4Var8, uz7Var) == vz0Var ? vz0Var : unit;
                }
                if (i26 == 1) {
                    mt.R(obj13);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
