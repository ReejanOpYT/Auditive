package defpackage;

import com.auditive.app.R;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class th6 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ vi6 m;

    public th6(vi6 vi6Var, uz0 uz0Var) {
        this.i = (byte) 4;
        this.m = vi6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object a(za6 za6Var, cy0 cy0Var) {
        sh6 sh6Var;
        Object objH;
        vi6 vi6Var = this.m;
        iu6 iu6Var = vi6Var.S;
        if (cy0Var instanceof sh6) {
            sh6Var = (sh6) cy0Var;
            int i = sh6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                sh6Var.n = i - Integer.MIN_VALUE;
            } else {
                sh6Var = new sh6(this, cy0Var);
            }
        } else {
            sh6Var = new sh6(this, cy0Var);
        }
        Object obj = sh6Var.i;
        int i2 = sh6Var.n;
        if (i2 == 0) {
            mt.R(obj);
            if (wv6.f0(za6Var.d)) {
                iu6Var.setValue(null);
            } else {
                us2 us2Var = vi6Var.d;
                String str = za6Var.d;
                sh6Var.n = 1;
                objH = us2.h(us2Var, str, sh6Var, 2);
                vz0 vz0Var = vz0.i;
                if (objH == vz0Var) {
                    return vz0Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        objH = ((ex5) obj).i;
        if (!(objH instanceof dx5)) {
            iu6Var.setValue(((tt2) objH).e);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    public Object b(String str, cy0 cy0Var) throws Throwable {
        uh6 uh6Var;
        vh6 vh6Var;
        Object value;
        Object objA;
        Object value2;
        lh6 lh6Var;
        String message;
        byte b = this.i;
        vz0 vz0Var = vz0.i;
        vi6 vi6Var = this.m;
        Unit unit = Unit.a;
        cy0 cy0Var2 = null;
        switch (b) {
            case 1:
                iu6 iu6Var = vi6Var.X;
                if (cy0Var instanceof uh6) {
                    uh6Var = (uh6) cy0Var;
                    int i = uh6Var.n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        uh6Var.n = i - Integer.MIN_VALUE;
                    } else {
                        uh6Var = new uh6(this, cy0Var);
                    }
                } else {
                    uh6Var = new uh6(this, cy0Var);
                }
                Object objX0 = uh6Var.i;
                int i2 = uh6Var.n;
                if (i2 == 0) {
                    mt.R(objX0);
                    if (wv6.f0(str)) {
                        iu6Var.getClass();
                        iu6Var.j(null, pt1.i);
                    } else {
                        n91 n91Var = wg1.a;
                        z6 z6Var = new z6(str, cy0Var2, (byte) 15);
                        uh6Var.n = 1;
                        objX0 = ua3.x0(n91Var, z6Var, uh6Var);
                        if (objX0 == vz0Var) {
                            return vz0Var;
                        }
                    }
                    return unit;
                }
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objX0);
                iu6Var.setValue((List) objX0);
                return unit;
            default:
                iu6 iu6Var2 = vi6Var.g0;
                iu6 iu6Var3 = vi6Var.l0;
                iu6 iu6Var4 = vi6Var.n0;
                if (cy0Var instanceof vh6) {
                    vh6Var = (vh6) cy0Var;
                    int i3 = vh6Var.n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        vh6Var.n = i3 - Integer.MIN_VALUE;
                    } else {
                        vh6Var = new vh6(this, cy0Var);
                    }
                } else {
                    vh6Var = new vh6(this, cy0Var);
                }
                Object obj = vh6Var.i;
                int i4 = vh6Var.n;
                try {
                    try {
                        if (i4 != 0) {
                            if (i4 == 1) {
                                mt.R(obj);
                                objA = ((ex5) obj).i;
                            } else {
                                if (i4 != 2) {
                                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mt.R(obj);
                            }
                            do {
                                value = iu6Var2.getValue();
                            } while (!iu6Var2.c(value, lh6.a((lh6) value, 0, vi6Var.C.getString(R.string.toast_lfm_ok), false, false, false, null, null, null, null, null, false, 32751)));
                            Boolean bool = Boolean.FALSE;
                            iu6Var4.getClass();
                            iu6Var4.j(null, bool);
                            iu6Var3.setValue(null);
                            return unit;
                        }
                        mt.R(obj);
                        if (str != null && (iu6Var3.getValue() != null || ((Boolean) iu6Var4.getValue()).booleanValue())) {
                            vi6Var.c.b(str);
                            Boolean bool2 = Boolean.TRUE;
                            iu6Var4.getClass();
                            iu6Var4.j(null, bool2);
                            yy yyVar = vi6Var.b;
                            vh6Var.n = 1;
                            objA = yyVar.a(str, vh6Var);
                            if (objA == vz0Var) {
                                return vz0Var;
                            }
                        }
                        return unit;
                        if (objA instanceof dx5) {
                            do {
                                value2 = iu6Var2.getValue();
                                lh6Var = (lh6) value2;
                                Throwable thA = ex5.a(objA);
                                if (thA == null || (message = thA.getMessage()) == null) {
                                    message = "Could not connect Last.fm";
                                }
                            } while (!iu6Var2.c(value2, lh6.a(lh6Var, 0, message, false, false, false, null, null, null, null, null, false, 32751)));
                        } else {
                            vb6 vb6Var = vi6Var.e;
                            vh6Var.n = 2;
                            if (vb6Var.c(vh6Var) == vz0Var) {
                                return vz0Var;
                            }
                            do {
                                value = iu6Var2.getValue();
                            } while (!iu6Var2.c(value, lh6.a((lh6) value, 0, vi6Var.C.getString(R.string.toast_lfm_ok), false, false, false, null, null, null, null, null, false, 32751)));
                        }
                    } catch (Throwable unused) {
                    }
                    Boolean bool3 = Boolean.FALSE;
                    iu6Var4.getClass();
                    iu6Var4.j(null, bool3);
                    iu6Var3.setValue(null);
                    return unit;
                } catch (Throwable th) {
                    Boolean bool4 = Boolean.FALSE;
                    iu6Var4.getClass();
                    iu6Var4.j(null, bool4);
                    iu6Var3.setValue(null);
                    throw th;
                }
        }
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        Object value;
        byte b = this.i;
        Unit unit = Unit.a;
        vi6 vi6Var = this.m;
        switch (b) {
            case 0:
                return a((za6) obj, cy0Var);
            case 1:
                return b((String) obj, cy0Var);
            case 2:
                vv1 vv1Var = (vv1) obj;
                vi6Var.d0 = vv1Var.a;
                vi6Var.c0 = on0.Q0(vv1Var.c);
                return unit;
            case 3:
                List list = (List) obj;
                iu6 iu6Var = vi6Var.g0;
                do {
                    value = iu6Var.getValue();
                } while (!iu6Var.c(value, lh6.a((lh6) value, list.size(), null, false, false, false, null, null, null, null, null, false, 32759)));
                return unit;
            default:
                return b((String) obj, cy0Var);
        }
    }

    public /* synthetic */ th6(vi6 vi6Var, byte b) {
        this.i = b;
        this.m = vi6Var;
    }
}
