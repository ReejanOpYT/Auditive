package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wk implements s72 {
    public final /* synthetic */ byte i;
    public final Object m;
    public final Object n;
    public final Object o;

    public wk(s72 s72Var, lz0 lz0Var) {
        this.i = (byte) 5;
        this.m = lz0Var;
        this.n = f18.G(lz0Var);
        this.o = new ui7(s72Var, null, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0165  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) throws Throwable {
        kh1 kh1Var;
        l82 l82Var;
        d92 d92Var;
        s72 s72Var;
        Object obj2 = obj;
        byte b = this.i;
        Object[] objArr = 0;
        Object obj3 = vz0.i;
        cy0 cy0Var2 = null;
        Unit unit = Unit.a;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                jf7 jf7Var = (jf7) obj5;
                ((yk5) obj6).setValue(Boolean.valueOf(((Boolean) obj2).booleanValue() ? ((Boolean) ((gg2) ((MutableState) obj4).getValue()).invoke(jf7Var.c(), jf7Var.d.getValue())).booleanValue() : false));
                return unit;
            case 1:
                at5 at5Var = (at5) obj5;
                lh1 lh1Var = (lh1) obj6;
                if (cy0Var instanceof kh1) {
                    kh1Var = (kh1) cy0Var;
                    int i = kh1Var.n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        kh1Var.n = i - Integer.MIN_VALUE;
                    } else {
                        kh1Var = new kh1(this, cy0Var);
                    }
                } else {
                    kh1Var = new kh1(this, cy0Var);
                }
                Object obj7 = kh1Var.i;
                int i2 = kh1Var.n;
                if (i2 == 0) {
                    mt.R(obj7);
                    Object obj8 = at5Var.i;
                    if (obj8 == fu4.l0 || !((Boolean) lh1Var.m.invoke(obj8, obj2)).booleanValue()) {
                        at5Var.i = obj2;
                        kh1Var.n = 1;
                        if (((s72) obj4).emit(obj2, kh1Var) == obj3) {
                            return obj3;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj7);
                }
                return unit;
            case 2:
                s72 s72Var2 = (s72) obj5;
                vs5 vs5Var = (vs5) obj6;
                if (cy0Var instanceof l82) {
                    l82Var = (l82) cy0Var;
                    int i3 = l82Var.o;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        l82Var.o = i3 - Integer.MIN_VALUE;
                    } else {
                        l82Var = new l82(this, cy0Var);
                    }
                } else {
                    l82Var = new l82(this, cy0Var);
                }
                Object objInvoke = l82Var.m;
                int i4 = l82Var.o;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            obj2 = l82Var.i;
                            mt.R(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                vs5Var.i = true;
                                l82Var.i = null;
                                l82Var.o = 3;
                                if (s72Var2.emit(obj2, l82Var) == obj3) {
                                    return obj3;
                                }
                            }
                        } else if (i4 != 3) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    mt.R(objInvoke);
                } else {
                    mt.R(objInvoke);
                    if (vs5Var.i) {
                        l82Var.i = null;
                        l82Var.o = 1;
                        if (s72Var2.emit(obj2, l82Var) == obj3) {
                            return obj3;
                        }
                    } else {
                        l82Var.i = obj2;
                        l82Var.o = 2;
                        objInvoke = ((gg2) obj4).invoke(obj2, l82Var);
                        if (objInvoke == obj3) {
                            return obj3;
                        }
                        if (!((Boolean) objInvoke).booleanValue()) {
                            vs5Var.i = true;
                            l82Var.i = null;
                            l82Var.o = 3;
                            if (s72Var2.emit(obj2, l82Var) == obj3) {
                                return obj3;
                            }
                        }
                    }
                }
                return unit;
            case 3:
                if (cy0Var instanceof d92) {
                    d92Var = (d92) cy0Var;
                    int i5 = d92Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        d92Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        d92Var = new d92(this, cy0Var);
                    }
                } else {
                    d92Var = new d92(this, cy0Var);
                }
                Object obj9 = d92Var.i;
                int i6 = d92Var.m;
                if (i6 != 0) {
                    if (i6 == 1) {
                        s72Var = d92Var.n;
                        mt.R(obj9);
                    } else {
                        if (i6 != 2) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mt.R(obj9);
                    }
                    return unit;
                }
                mt.R(obj9);
                s72 s72Var3 = (s72) obj6;
                d92Var.n = s72Var3;
                d92Var.m = 1;
                Object objG0 = ua3.g0(d92Var, (sf2) obj4, (sy5) obj5, true, false);
                if (objG0 == obj3) {
                    return obj3;
                }
                s72Var = s72Var3;
                obj9 = objG0;
                d92Var.n = null;
                d92Var.m = 2;
                if (s72Var.emit(obj9, d92Var) == obj3) {
                    return obj3;
                }
                return unit;
            case 4:
                String str = (String) obj2;
                ku2 ku2Var = (ku2) obj5;
                iu6 iu6Var = ku2Var.j;
                vs5 vs5Var2 = (vs5) obj6;
                if (vs5Var2.i) {
                    vs5Var2.i = false;
                } else {
                    vt2 vt2Var = (vt2) iu6Var.getValue();
                    if (!vt2Var.b() && !ua3.m(str, vt2Var.c)) {
                        while (true) {
                            Object value = iu6Var.getValue();
                            String str2 = str;
                            if (iu6Var.c(value, vt2.a((vt2) value, false, false, str2, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, false, null, false, 4194299))) {
                                ku2.Companion.getClass();
                                if (fu2.a(str2)) {
                                    ku2Var.e(str2);
                                } else {
                                    n91 n91Var = wg1.a;
                                    ua3.Y((uz0) obj4, e81.n, null, new wt2(ku2Var, str2, cy0Var2, objArr == true ? 1 : 0), 2);
                                }
                            } else {
                                str = str2;
                            }
                        }
                    }
                }
                return unit;
            default:
                Object objG1 = fu4.g0((lz0) obj6, obj2, obj5, (ui7) obj4, cy0Var);
                return objG1 == obj3 ? objG1 : unit;
        }
    }

    public /* synthetic */ wk(Object obj, Object obj2, Object obj3, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }
}
