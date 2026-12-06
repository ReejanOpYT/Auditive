package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yc implements r72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ r72 m;

    public /* synthetic */ yc(r72 r72Var, byte b) {
        this.i = b;
        this.m = r72Var;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0189  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:153:0x0239  */
    /* JADX WARN: Code duplicated, block: B:169:0x0274  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:201:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:217:0x0326  */
    /* JADX WARN: Code duplicated, block: B:233:0x0362  */
    /* JADX WARN: Code duplicated, block: B:249:0x039e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:285:0x0426  */
    /* JADX WARN: Code duplicated, block: B:301:0x0462  */
    /* JADX WARN: Code duplicated, block: B:317:0x049e  */
    /* JADX WARN: Code duplicated, block: B:333:0x04da  */
    /* JADX WARN: Code duplicated, block: B:349:0x0516  */
    /* JADX WARN: Code duplicated, block: B:365:0x0552  */
    /* JADX WARN: Code duplicated, block: B:381:0x058e  */
    /* JADX WARN: Code duplicated, block: B:397:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:413:0x0602  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:429:0x063c  */
    /* JADX WARN: Code duplicated, block: B:445:0x0676  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x014e  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // defpackage.r72
    public final Object collect(s72 s72Var, cy0 cy0Var) {
        vc vcVar;
        fi1 fi1Var;
        kl1 kl1Var;
        ml1 ml1Var;
        rl1 rl1Var;
        tl1 tl1Var;
        vl1 vl1Var;
        xl1 xl1Var;
        zl1 zl1Var;
        bm1 bm1Var;
        dm1 dm1Var;
        l42 l42Var;
        pt2 pt2Var;
        du2 du2Var;
        xg3 xg3Var;
        dz3 dz3Var;
        mf4 mf4Var;
        co4 co4Var;
        fo4 fo4Var;
        ho4 ho4Var;
        jc5 jc5Var;
        lc5 lc5Var;
        nc5 nc5Var;
        pc5 pc5Var;
        zc5 zc5Var;
        bd5 bd5Var;
        dd5 dd5Var;
        ni6 ni6Var;
        byte b = this.i;
        byte b2 = 5;
        byte b3 = 7;
        byte b4 = 8;
        byte b5 = 10;
        byte b6 = 19;
        Unit unit = Unit.a;
        r72 r72Var = this.m;
        vz0 vz0Var = vz0.i;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (cy0Var instanceof vc) {
                    vcVar = (vc) cy0Var;
                    int i = vcVar.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        vcVar.m = i - Integer.MIN_VALUE;
                    } else {
                        vcVar = new vc(this, cy0Var);
                    }
                } else {
                    vcVar = new vc(this, cy0Var);
                }
                Object obj = vcVar.i;
                int i2 = vcVar.m;
                if (i2 == 0) {
                    mt.R(obj);
                    xc xcVar = new xc(s72Var, (byte) 0);
                    vcVar.m = 1;
                    if (r72Var.collect(xcVar, vcVar) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i2 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj);
                }
                return unit;
            case 1:
                if (cy0Var instanceof fi1) {
                    fi1Var = (fi1) cy0Var;
                    int i3 = fi1Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        fi1Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        fi1Var = new fi1(this, cy0Var);
                    }
                } else {
                    fi1Var = new fi1(this, cy0Var);
                }
                Object obj2 = fi1Var.i;
                int i4 = fi1Var.m;
                if (i4 == 0) {
                    mt.R(obj2);
                    xc xcVar2 = new xc(s72Var, b2);
                    fi1Var.m = 1;
                    if (r72Var.collect(xcVar2, fi1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i4 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj2);
                }
                return unit;
            case 2:
                if (cy0Var instanceof kl1) {
                    kl1Var = (kl1) cy0Var;
                    int i5 = kl1Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        kl1Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        kl1Var = new kl1(this, cy0Var);
                    }
                } else {
                    kl1Var = new kl1(this, cy0Var);
                }
                Object obj3 = kl1Var.i;
                int i6 = kl1Var.m;
                if (i6 == 0) {
                    mt.R(obj3);
                    xc xcVar3 = new xc(s72Var, b3);
                    kl1Var.m = 1;
                    if (r72Var.collect(xcVar3, kl1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i6 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj3);
                }
                return unit;
            case 3:
                if (cy0Var instanceof ml1) {
                    ml1Var = (ml1) cy0Var;
                    int i7 = ml1Var.m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ml1Var.m = i7 - Integer.MIN_VALUE;
                    } else {
                        ml1Var = new ml1(this, cy0Var);
                    }
                } else {
                    ml1Var = new ml1(this, cy0Var);
                }
                Object obj4 = ml1Var.i;
                int i8 = ml1Var.m;
                if (i8 == 0) {
                    mt.R(obj4);
                    xc xcVar4 = new xc(s72Var, b4);
                    ml1Var.m = 1;
                    if (r72Var.collect(xcVar4, ml1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i8 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj4);
                }
                return unit;
            case 4:
                if (cy0Var instanceof rl1) {
                    rl1Var = (rl1) cy0Var;
                    int i9 = rl1Var.m;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        rl1Var.m = i9 - Integer.MIN_VALUE;
                    } else {
                        rl1Var = new rl1(this, cy0Var);
                    }
                } else {
                    rl1Var = new rl1(this, cy0Var);
                }
                Object obj5 = rl1Var.i;
                int i10 = rl1Var.m;
                if (i10 == 0) {
                    mt.R(obj5);
                    xc xcVar5 = new xc(s72Var, b5);
                    rl1Var.m = 1;
                    if (r72Var.collect(xcVar5, rl1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i10 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj5);
                }
                return unit;
            case 5:
                if (cy0Var instanceof tl1) {
                    tl1Var = (tl1) cy0Var;
                    int i11 = tl1Var.m;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        tl1Var.m = i11 - Integer.MIN_VALUE;
                    } else {
                        tl1Var = new tl1(this, cy0Var);
                    }
                } else {
                    tl1Var = new tl1(this, cy0Var);
                }
                Object obj6 = tl1Var.i;
                int i12 = tl1Var.m;
                if (i12 == 0) {
                    mt.R(obj6);
                    xc xcVar6 = new xc(s72Var, (byte) 11);
                    tl1Var.m = 1;
                    if (r72Var.collect(xcVar6, tl1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i12 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj6);
                }
                return unit;
            case 6:
                if (cy0Var instanceof vl1) {
                    vl1Var = (vl1) cy0Var;
                    int i13 = vl1Var.m;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        vl1Var.m = i13 - Integer.MIN_VALUE;
                    } else {
                        vl1Var = new vl1(this, cy0Var);
                    }
                } else {
                    vl1Var = new vl1(this, cy0Var);
                }
                Object obj7 = vl1Var.i;
                int i14 = vl1Var.m;
                if (i14 == 0) {
                    mt.R(obj7);
                    xc xcVar7 = new xc(s72Var, (byte) 12);
                    vl1Var.m = 1;
                    if (r72Var.collect(xcVar7, vl1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i14 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj7);
                }
                return unit;
            case 7:
                if (cy0Var instanceof xl1) {
                    xl1Var = (xl1) cy0Var;
                    int i15 = xl1Var.m;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        xl1Var.m = i15 - Integer.MIN_VALUE;
                    } else {
                        xl1Var = new xl1(this, cy0Var);
                    }
                } else {
                    xl1Var = new xl1(this, cy0Var);
                }
                Object obj8 = xl1Var.i;
                int i16 = xl1Var.m;
                if (i16 == 0) {
                    mt.R(obj8);
                    xc xcVar8 = new xc(s72Var, (byte) 13);
                    xl1Var.m = 1;
                    if (r72Var.collect(xcVar8, xl1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i16 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj8);
                }
                return unit;
            case 8:
                if (cy0Var instanceof zl1) {
                    zl1Var = (zl1) cy0Var;
                    int i17 = zl1Var.m;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        zl1Var.m = i17 - Integer.MIN_VALUE;
                    } else {
                        zl1Var = new zl1(this, cy0Var);
                    }
                } else {
                    zl1Var = new zl1(this, cy0Var);
                }
                Object obj9 = zl1Var.i;
                int i18 = zl1Var.m;
                if (i18 == 0) {
                    mt.R(obj9);
                    xc xcVar9 = new xc(s72Var, (byte) 14);
                    zl1Var.m = 1;
                    if (r72Var.collect(xcVar9, zl1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i18 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj9);
                }
                return unit;
            case 9:
                if (cy0Var instanceof bm1) {
                    bm1Var = (bm1) cy0Var;
                    int i19 = bm1Var.m;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        bm1Var.m = i19 - Integer.MIN_VALUE;
                    } else {
                        bm1Var = new bm1(this, cy0Var);
                    }
                } else {
                    bm1Var = new bm1(this, cy0Var);
                }
                Object obj10 = bm1Var.i;
                int i20 = bm1Var.m;
                if (i20 == 0) {
                    mt.R(obj10);
                    xc xcVar10 = new xc(s72Var, (byte) 15);
                    bm1Var.m = 1;
                    if (r72Var.collect(xcVar10, bm1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i20 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj10);
                }
                return unit;
            case 10:
                if (cy0Var instanceof dm1) {
                    dm1Var = (dm1) cy0Var;
                    int i21 = dm1Var.m;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        dm1Var.m = i21 - Integer.MIN_VALUE;
                    } else {
                        dm1Var = new dm1(this, cy0Var);
                    }
                } else {
                    dm1Var = new dm1(this, cy0Var);
                }
                Object obj11 = dm1Var.i;
                int i22 = dm1Var.m;
                if (i22 == 0) {
                    mt.R(obj11);
                    xc xcVar11 = new xc(s72Var, (byte) 16);
                    dm1Var.m = 1;
                    if (r72Var.collect(xcVar11, dm1Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i22 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj11);
                }
                return unit;
            case 11:
                if (cy0Var instanceof l42) {
                    l42Var = (l42) cy0Var;
                    int i23 = l42Var.m;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        l42Var.m = i23 - Integer.MIN_VALUE;
                    } else {
                        l42Var = new l42(this, cy0Var);
                    }
                } else {
                    l42Var = new l42(this, cy0Var);
                }
                Object obj12 = l42Var.i;
                int i24 = l42Var.m;
                if (i24 == 0) {
                    mt.R(obj12);
                    xc xcVar12 = new xc(s72Var, (byte) 18);
                    l42Var.m = 1;
                    if (r72Var.collect(xcVar12, l42Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i24 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj12);
                }
                return unit;
            case 12:
                Object objCollect = r72Var.collect(new j82(b7, s72Var, new ys5()), cy0Var);
                return objCollect == vz0Var ? objCollect : unit;
            case 13:
                if (cy0Var instanceof pt2) {
                    pt2Var = (pt2) cy0Var;
                    int i25 = pt2Var.m;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        pt2Var.m = i25 - Integer.MIN_VALUE;
                    } else {
                        pt2Var = new pt2(this, cy0Var);
                    }
                } else {
                    pt2Var = new pt2(this, cy0Var);
                }
                Object obj13 = pt2Var.i;
                int i26 = pt2Var.m;
                if (i26 == 0) {
                    mt.R(obj13);
                    xc xcVar13 = new xc(s72Var, b6);
                    pt2Var.m = 1;
                    if (r72Var.collect(xcVar13, pt2Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i26 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj13);
                }
                return unit;
            case 14:
                if (cy0Var instanceof du2) {
                    du2Var = (du2) cy0Var;
                    int i27 = du2Var.m;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        du2Var.m = i27 - Integer.MIN_VALUE;
                    } else {
                        du2Var = new du2(this, cy0Var);
                    }
                } else {
                    du2Var = new du2(this, cy0Var);
                }
                Object obj14 = du2Var.i;
                int i28 = du2Var.m;
                if (i28 == 0) {
                    mt.R(obj14);
                    xc xcVar14 = new xc(s72Var, (byte) 21);
                    du2Var.m = 1;
                    if (r72Var.collect(xcVar14, du2Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i28 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj14);
                }
                return unit;
            case 15:
                if (cy0Var instanceof xg3) {
                    xg3Var = (xg3) cy0Var;
                    int i29 = xg3Var.m;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        xg3Var.m = i29 - Integer.MIN_VALUE;
                    } else {
                        xg3Var = new xg3(this, cy0Var);
                    }
                } else {
                    xg3Var = new xg3(this, cy0Var);
                }
                Object obj15 = xg3Var.i;
                int i30 = xg3Var.m;
                if (i30 == 0) {
                    mt.R(obj15);
                    xc xcVar15 = new xc(s72Var, (byte) 24);
                    xg3Var.m = 1;
                    if (r72Var.collect(xcVar15, xg3Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i30 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj15);
                }
                return unit;
            case 16:
                if (cy0Var instanceof dz3) {
                    dz3Var = (dz3) cy0Var;
                    int i31 = dz3Var.m;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        dz3Var.m = i31 - Integer.MIN_VALUE;
                    } else {
                        dz3Var = new dz3(this, cy0Var);
                    }
                } else {
                    dz3Var = new dz3(this, cy0Var);
                }
                Object obj16 = dz3Var.i;
                int i32 = dz3Var.m;
                if (i32 == 0) {
                    mt.R(obj16);
                    xc xcVar16 = new xc(s72Var, (byte) 28);
                    dz3Var.m = 1;
                    if (r72Var.collect(xcVar16, dz3Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i32 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj16);
                }
                return unit;
            case 17:
                if (cy0Var instanceof mf4) {
                    mf4Var = (mf4) cy0Var;
                    int i33 = mf4Var.m;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        mf4Var.m = i33 - Integer.MIN_VALUE;
                    } else {
                        mf4Var = new mf4(this, cy0Var);
                    }
                } else {
                    mf4Var = new mf4(this, cy0Var);
                }
                Object obj17 = mf4Var.i;
                int i34 = mf4Var.m;
                if (i34 == 0) {
                    mt.R(obj17);
                    xc xcVar17 = new xc(s72Var, (byte) 29);
                    mf4Var.m = 1;
                    if (r72Var.collect(xcVar17, mf4Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i34 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj17);
                }
                return unit;
            case 18:
                if (cy0Var instanceof co4) {
                    co4Var = (co4) cy0Var;
                    int i35 = co4Var.m;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        co4Var.m = i35 - Integer.MIN_VALUE;
                    } else {
                        co4Var = new co4(this, cy0Var);
                    }
                } else {
                    co4Var = new co4(this, cy0Var);
                }
                Object obj18 = co4Var.i;
                int i36 = co4Var.m;
                if (i36 == 0) {
                    mt.R(obj18);
                    ok4 ok4Var = new ok4(s72Var, b7);
                    co4Var.m = 1;
                    if (r72Var.collect(ok4Var, co4Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i36 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj18);
                }
                return unit;
            case 19:
                if (cy0Var instanceof fo4) {
                    fo4Var = (fo4) cy0Var;
                    int i37 = fo4Var.m;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        fo4Var.m = i37 - Integer.MIN_VALUE;
                    } else {
                        fo4Var = new fo4(this, cy0Var);
                    }
                } else {
                    fo4Var = new fo4(this, cy0Var);
                }
                Object obj19 = fo4Var.i;
                int i38 = fo4Var.m;
                if (i38 == 0) {
                    mt.R(obj19);
                    ok4 ok4Var2 = new ok4(s72Var, (byte) 2);
                    fo4Var.m = 1;
                    if (r72Var.collect(ok4Var2, fo4Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i38 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj19);
                }
                return unit;
            case 20:
                if (cy0Var instanceof ho4) {
                    ho4Var = (ho4) cy0Var;
                    int i39 = ho4Var.m;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        ho4Var.m = i39 - Integer.MIN_VALUE;
                    } else {
                        ho4Var = new ho4(this, cy0Var);
                    }
                } else {
                    ho4Var = new ho4(this, cy0Var);
                }
                Object obj20 = ho4Var.i;
                int i40 = ho4Var.m;
                if (i40 == 0) {
                    mt.R(obj20);
                    ok4 ok4Var3 = new ok4(s72Var, (byte) 3);
                    ho4Var.m = 1;
                    if (r72Var.collect(ok4Var3, ho4Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i40 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj20);
                }
                return unit;
            case 21:
                if (cy0Var instanceof jc5) {
                    jc5Var = (jc5) cy0Var;
                    int i41 = jc5Var.m;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        jc5Var.m = i41 - Integer.MIN_VALUE;
                    } else {
                        jc5Var = new jc5(this, cy0Var);
                    }
                } else {
                    jc5Var = new jc5(this, cy0Var);
                }
                Object obj21 = jc5Var.i;
                int i42 = jc5Var.m;
                if (i42 == 0) {
                    mt.R(obj21);
                    ok4 ok4Var4 = new ok4(s72Var, (byte) 4);
                    jc5Var.m = 1;
                    if (r72Var.collect(ok4Var4, jc5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i42 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj21);
                }
                return unit;
            case 22:
                if (cy0Var instanceof lc5) {
                    lc5Var = (lc5) cy0Var;
                    int i43 = lc5Var.m;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        lc5Var.m = i43 - Integer.MIN_VALUE;
                    } else {
                        lc5Var = new lc5(this, cy0Var);
                    }
                } else {
                    lc5Var = new lc5(this, cy0Var);
                }
                Object obj22 = lc5Var.i;
                int i44 = lc5Var.m;
                if (i44 == 0) {
                    mt.R(obj22);
                    ok4 ok4Var5 = new ok4(s72Var, b2);
                    lc5Var.m = 1;
                    if (r72Var.collect(ok4Var5, lc5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i44 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj22);
                }
                return unit;
            case 23:
                if (cy0Var instanceof nc5) {
                    nc5Var = (nc5) cy0Var;
                    int i45 = nc5Var.m;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        nc5Var.m = i45 - Integer.MIN_VALUE;
                    } else {
                        nc5Var = new nc5(this, cy0Var);
                    }
                } else {
                    nc5Var = new nc5(this, cy0Var);
                }
                Object obj23 = nc5Var.i;
                int i46 = nc5Var.m;
                if (i46 == 0) {
                    mt.R(obj23);
                    ok4 ok4Var6 = new ok4(s72Var, (byte) 6);
                    nc5Var.m = 1;
                    if (r72Var.collect(ok4Var6, nc5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i46 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj23);
                }
                return unit;
            case 24:
                if (cy0Var instanceof pc5) {
                    pc5Var = (pc5) cy0Var;
                    int i47 = pc5Var.m;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        pc5Var.m = i47 - Integer.MIN_VALUE;
                    } else {
                        pc5Var = new pc5(this, cy0Var);
                    }
                } else {
                    pc5Var = new pc5(this, cy0Var);
                }
                Object obj24 = pc5Var.i;
                int i48 = pc5Var.m;
                if (i48 == 0) {
                    mt.R(obj24);
                    ok4 ok4Var7 = new ok4(s72Var, b3);
                    pc5Var.m = 1;
                    if (r72Var.collect(ok4Var7, pc5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i48 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj24);
                }
                return unit;
            case 25:
                if (cy0Var instanceof zc5) {
                    zc5Var = (zc5) cy0Var;
                    int i49 = zc5Var.m;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        zc5Var.m = i49 - Integer.MIN_VALUE;
                    } else {
                        zc5Var = new zc5(this, cy0Var);
                    }
                } else {
                    zc5Var = new zc5(this, cy0Var);
                }
                Object obj25 = zc5Var.i;
                int i50 = zc5Var.m;
                if (i50 == 0) {
                    mt.R(obj25);
                    ok4 ok4Var8 = new ok4(s72Var, b4);
                    zc5Var.m = 1;
                    if (r72Var.collect(ok4Var8, zc5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i50 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj25);
                }
                return unit;
            case 26:
                if (cy0Var instanceof bd5) {
                    bd5Var = (bd5) cy0Var;
                    int i51 = bd5Var.m;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        bd5Var.m = i51 - Integer.MIN_VALUE;
                    } else {
                        bd5Var = new bd5(this, cy0Var);
                    }
                } else {
                    bd5Var = new bd5(this, cy0Var);
                }
                Object obj26 = bd5Var.i;
                int i52 = bd5Var.m;
                if (i52 == 0) {
                    mt.R(obj26);
                    ok4 ok4Var9 = new ok4(s72Var, (byte) 9);
                    bd5Var.m = 1;
                    if (r72Var.collect(ok4Var9, bd5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i52 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj26);
                }
                return unit;
            case 27:
                if (cy0Var instanceof dd5) {
                    dd5Var = (dd5) cy0Var;
                    int i53 = dd5Var.m;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        dd5Var.m = i53 - Integer.MIN_VALUE;
                    } else {
                        dd5Var = new dd5(this, cy0Var);
                    }
                } else {
                    dd5Var = new dd5(this, cy0Var);
                }
                Object obj27 = dd5Var.i;
                int i54 = dd5Var.m;
                if (i54 == 0) {
                    mt.R(obj27);
                    ok4 ok4Var10 = new ok4(s72Var, b5);
                    dd5Var.m = 1;
                    if (r72Var.collect(ok4Var10, dd5Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i54 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj27);
                }
                return unit;
            default:
                if (cy0Var instanceof ni6) {
                    ni6Var = (ni6) cy0Var;
                    int i55 = ni6Var.m;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        ni6Var.m = i55 - Integer.MIN_VALUE;
                    } else {
                        ni6Var = new ni6(this, cy0Var);
                    }
                } else {
                    ni6Var = new ni6(this, cy0Var);
                }
                Object obj28 = ni6Var.i;
                int i56 = ni6Var.m;
                if (i56 == 0) {
                    mt.R(obj28);
                    ok4 ok4Var11 = new ok4(s72Var, b6);
                    ni6Var.m = 1;
                    if (r72Var.collect(ok4Var11, ni6Var) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (i56 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj28);
                }
                return unit;
        }
    }
}
