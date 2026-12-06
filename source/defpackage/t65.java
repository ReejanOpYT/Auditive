package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t65 {
    public final ArrayList a;
    public int b;
    public boolean c;
    public oh1 d;
    private volatile /* synthetic */ Object interceptors$delegate;

    public t65(oh1... oh1VarArr) {
        fu4.F(true);
        this.a = o90.I(Arrays.copyOf(oh1VarArr, oh1VarArr.length));
        this.interceptors$delegate = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[LOOP:2: B:33:0x007f->B:34:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[LOOP:1: B:26:0x005d->B:36:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[EDGE_INSN: B:48:0x0090->B:37:0x0090 BREAK  A[LOOP:1: B:26:0x005d->B:36:0x008d], SYNTHETIC] */
    public final Object a(Object obj, Object obj2, dy0 dy0Var) {
        ArrayList arrayList;
        int size;
        int i;
        Object obj3;
        p65 p65Var;
        List list;
        int size2;
        int i2;
        int size3;
        lz0 context = dy0Var.getContext();
        if (((List) this.interceptors$delegate) == null) {
            int i3 = this.b;
            if (i3 == 0) {
                this.interceptors$delegate = pt1.i;
                this.c = false;
                this.d = null;
            } else {
                ArrayList arrayList2 = this.a;
                if (i3 != 1 || (size3 = arrayList2.size() - 1) < 0) {
                    arrayList = new ArrayList();
                    size = arrayList2.size() - 1;
                    if (size >= 0) {
                        i = 0;
                        while (true) {
                            obj3 = arrayList2.get(i);
                            if (obj3 instanceof p65) {
                                p65Var = (p65) obj3;
                            } else {
                                p65Var = null;
                            }
                            if (p65Var != null) {
                                list = p65Var.c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size2 = list.size();
                                for (i2 = 0; i2 < size2; i2++) {
                                    arrayList.add(list.get(i2));
                                }
                            }
                            if (i != size) {
                                break;
                            }
                            i++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.c = false;
                    this.d = null;
                } else {
                    int i4 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i4);
                        p65 p65Var2 = obj4 instanceof p65 ? (p65) obj4 : null;
                        if (p65Var2 != null && !p65Var2.c.isEmpty()) {
                            List list2 = p65Var2.c;
                            p65Var2.d = true;
                            this.interceptors$delegate = list2;
                            this.c = false;
                            this.d = p65Var2.a;
                        } else if (i4 != size3) {
                            i4++;
                        } else {
                            arrayList = new ArrayList();
                            size = arrayList2.size() - 1;
                            if (size >= 0) {
                                i = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i);
                                    if (obj3 instanceof p65) {
                                        p65Var = (p65) obj3;
                                    } else {
                                        p65Var = null;
                                    }
                                    if (p65Var != null) {
                                        list = p65Var.c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size2 = list.size();
                                        while (i2 < size2) {
                                            arrayList.add(list.get(i2));
                                        }
                                    }
                                    if (i != size) {
                                        break;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.c = false;
                            this.d = null;
                        }
                    }
                }
            }
        }
        this.c = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zD = d();
        obj.getClass();
        obj2.getClass();
        context.getClass();
        return ((v65.a || zD) ? new g51(obj, list3, obj2, context) : new ty6(obj2, obj, list3)).a(obj2, dy0Var);
    }

    public final p65 b(oh1 oh1Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == oh1Var) {
                p65 p65Var = new p65(oh1Var, y65.h);
                arrayList.set(i, p65Var);
                return p65Var;
            }
            if (obj instanceof p65) {
                p65 p65Var2 = (p65) obj;
                if (p65Var2.a == oh1Var) {
                    return p65Var2;
                }
            }
        }
        return null;
    }

    public final int c(oh1 oh1Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == oh1Var || ((obj instanceof p65) && ((p65) obj).a == oh1Var)) {
                return i;
            }
        }
        return -1;
    }

    public abstract boolean d();

    public final boolean e(oh1 oh1Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == oh1Var) {
                return true;
            }
            if ((obj instanceof p65) && ((p65) obj).a == oh1Var) {
                return true;
            }
        }
        return false;
    }

    public final void f(oh1 oh1Var, ig2 ig2Var) {
        oh1Var.getClass();
        p65 p65VarB = b(oh1Var);
        if (p65VarB == null) {
            throw new m0("Phase " + oh1Var + " was not registered for this pipeline", (byte) 2);
        }
        List list = (List) this.interceptors$delegate;
        if (!this.a.isEmpty() && list != null && !this.c && (!(list instanceof se3) || (list instanceof ue3))) {
            if (ua3.m(this.d, oh1Var)) {
                list.add(ig2Var);
            } else if (oh1Var == on0.t0(this.a) || c(oh1Var) == this.a.size() - 1) {
                p65 p65VarB2 = b(oh1Var);
                p65VarB2.getClass();
                if (p65VarB2.d) {
                    p65VarB2.c = new ArrayList(p65VarB2.c);
                    p65VarB2.d = false;
                }
                p65VarB2.c.add(ig2Var);
                list.add(ig2Var);
            }
            this.b++;
            return;
        }
        if (p65VarB.d) {
            p65VarB.c = new ArrayList(p65VarB.c);
            p65VarB.d = false;
        }
        p65VarB.c.add(ig2Var);
        this.b++;
        this.interceptors$delegate = null;
        this.c = false;
        this.d = null;
    }
}
