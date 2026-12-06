package defpackage;

import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vb6 {
    public final z31 a;
    public final rp5 b;
    public final rp5 c;

    public vb6(z31 z31Var, uz0 uz0Var) {
        z31Var.getClass();
        uz0Var.getClass();
        this.a = z31Var;
        ze1 ze1Var = new ze1(jb1.K(z31Var.getData(), "SessionPreferences"), (byte) 6);
        za6 za6Var = new za6(VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, false);
        i98 i98Var = yk6.a;
        this.b = vf1.M(ze1Var, uz0Var, i98Var, za6Var);
        this.c = vf1.M(new ze1(jb1.K(z31Var.getData(), "SessionPreferences.guestMode"), (byte) 7), uz0Var, i98Var, Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var) {
        jb6 jb6Var;
        if (dy0Var instanceof jb6) {
            jb6Var = (jb6) dy0Var;
            int i = jb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                jb6Var.n = i - Integer.MIN_VALUE;
            } else {
                jb6Var = new jb6(this, dy0Var);
            }
        } else {
            jb6Var = new jb6(this, dy0Var);
        }
        Object obj = jb6Var.i;
        int i2 = jb6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            b60 b60Var = new b60(2, cy0Var, (byte) 3);
            jb6Var.n = 1;
            Object objP = ob1.p(this.a, b60Var, jb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(dy0 dy0Var) {
        kb6 kb6Var;
        if (dy0Var instanceof kb6) {
            kb6Var = (kb6) dy0Var;
            int i = kb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                kb6Var.n = i - Integer.MIN_VALUE;
            } else {
                kb6Var = new kb6(this, dy0Var);
            }
        } else {
            kb6Var = new kb6(this, dy0Var);
        }
        Object obj = kb6Var.i;
        int i2 = kb6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            b60 b60Var = new b60(2, cy0Var, (byte) 4);
            kb6Var.n = 1;
            Object objP = ob1.p(this.a, b60Var, kb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(dy0 dy0Var) {
        lb6 lb6Var;
        if (dy0Var instanceof lb6) {
            lb6Var = (lb6) dy0Var;
            int i = lb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lb6Var.n = i - Integer.MIN_VALUE;
            } else {
                lb6Var = new lb6(this, dy0Var);
            }
        } else {
            lb6Var = new lb6(this, dy0Var);
        }
        Object obj = lb6Var.i;
        int i2 = lb6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            b60 b60Var = new b60(2, cy0Var, (byte) 5);
            lb6Var.n = 1;
            Object objP = ob1.p(this.a, b60Var, lb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, String str3, String str4, dy0 dy0Var) {
        mb6 mb6Var;
        if (dy0Var instanceof mb6) {
            mb6Var = (mb6) dy0Var;
            int i = mb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                mb6Var.n = i - Integer.MIN_VALUE;
            } else {
                mb6Var = new mb6(this, dy0Var);
            }
        } else {
            mb6Var = new mb6(this, dy0Var);
        }
        Object obj = mb6Var.i;
        int i2 = mb6Var.n;
        if (i2 == 0) {
            mt.R(obj);
            g80 g80Var = new g80(str, str2, str3, str4, null, (byte) 3);
            mb6Var.n = 1;
            Object objP = ob1.p(this.a, g80Var, mb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, dy0 dy0Var) {
        nb6 nb6Var;
        if (dy0Var instanceof nb6) {
            nb6Var = (nb6) dy0Var;
            int i = nb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nb6Var.n = i - Integer.MIN_VALUE;
            } else {
                nb6Var = new nb6(this, dy0Var);
            }
        } else {
            nb6Var = new nb6(this, dy0Var);
        }
        Object obj = nb6Var.i;
        int i2 = nb6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            ob6 ob6Var = new ob6(str, str2, cy0Var, (byte) 0);
            nb6Var.n = 1;
            Object objP = ob1.p(this.a, ob6Var, nb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, dy0 dy0Var) {
        pb6 pb6Var;
        if (dy0Var instanceof pb6) {
            pb6Var = (pb6) dy0Var;
            int i = pb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pb6Var.n = i - Integer.MIN_VALUE;
            } else {
                pb6Var = new pb6(this, dy0Var);
            }
        } else {
            pb6Var = new pb6(this, dy0Var);
        }
        Object obj = pb6Var.i;
        int i2 = pb6Var.n;
        cy0 cy0Var = null;
        byte b = 1;
        if (i2 == 0) {
            mt.R(obj);
            ew3 ew3Var = new ew3(str, cy0Var, b);
            pb6Var.n = 1;
            Object objP = ob1.p(this.a, ew3Var, pb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(dy0 dy0Var) {
        qb6 qb6Var;
        if (dy0Var instanceof qb6) {
            qb6Var = (qb6) dy0Var;
            int i = qb6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qb6Var.n = i - Integer.MIN_VALUE;
            } else {
                qb6Var = new qb6(this, dy0Var);
            }
        } else {
            qb6Var = new qb6(this, dy0Var);
        }
        Object obj = qb6Var.i;
        int i2 = qb6Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            b60 b60Var = new b60(2, cy0Var, (byte) 6);
            qb6Var.n = 1;
            Object objP = ob1.p(this.a, b60Var, qb6Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }
}
