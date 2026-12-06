package defpackage;

import com.auditive.app.R;
import kotlin.Unit;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ma2 extends ug2 implements gg2 {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(vi6 vi6Var, byte b) {
        super(2, vi6Var, vi6.class, "previewEqBandGain", "previewEqBandGain(IF)V", 0);
        this.i = b;
        switch (b) {
            case 5:
                super(2, vi6Var, vi6.class, "setEqBandGain", "setEqBandGain(IF)V", 0);
                break;
            case 6:
                super(2, vi6Var, vi6.class, "togglePlaylistSync", "togglePlaylistSync(JZ)V", 0);
                break;
            case 7:
                super(2, vi6Var, vi6.class, "setYtLibraryPlaylistVisible", "setYtLibraryPlaylistVisible(Ljava/lang/String;Z)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        boolean zB;
        boolean zB2;
        Object value;
        byte b = this.i;
        kk3 kk3Var = null;
        Object[] objArr = 0;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                ka2 ka2Var = (ka2) obj;
                ka2 ka2Var2 = (ka2) obj2;
                na2 na2Var = (na2) this.receiver;
                if (na2Var.isAttached() && (zB = ka2Var2.b()) != ka2Var.b()) {
                    if (zB) {
                        at5 at5Var = new at5();
                        y81.N(na2Var, new md(at5Var, na2Var, (byte) 25));
                        kk3 kk3Var2 = (kk3) at5Var.i;
                        if (kk3Var2 != null) {
                            kk3Var2.a();
                            kk3Var = kk3Var2;
                        }
                        na2Var.o = kk3Var;
                    } else {
                        kk3 kk3Var3 = na2Var.o;
                        if (kk3Var3 != null) {
                            kk3Var3.b();
                        }
                        na2Var.o = null;
                    }
                }
                return unit;
            case 1:
                ka2 ka2Var3 = (ka2) obj;
                ka2 ka2Var4 = (ka2) obj2;
                ua2 ua2Var = (ua2) this.receiver;
                if (ua2Var.isAttached() && (zB2 = ka2Var4.b()) != ka2Var3.b()) {
                    sf2 sf2Var = ua2Var.o;
                    if (sf2Var != null) {
                        sf2Var.invoke(Boolean.valueOf(zB2));
                    }
                    if (zB2) {
                        ua3.Y(ua2Var.getCoroutineScope(), null, xz0.o, new tq6((Object) ua2Var, (cy0) (objArr == true ? 1 : 0), (byte) 11), 1);
                        at5 at5Var2 = new at5();
                        y81.N(ua2Var, new md(at5Var2, ua2Var, (byte) 27));
                        kk3 kk3Var4 = (kk3) at5Var2.i;
                        if (kk3Var4 != null) {
                            kk3Var4.a();
                        } else {
                            kk3Var4 = null;
                        }
                        ua2Var.q = kk3Var4;
                        kt4 kt4Var = ua2Var.r;
                        if (kt4Var != null && kt4Var.g()) {
                            ua2Var.n0();
                        }
                    } else {
                        kk3 kk3Var5 = ua2Var.q;
                        if (kk3Var5 != null) {
                            kk3Var5.b();
                        }
                        ua2Var.q = null;
                        ua2Var.n0();
                    }
                    nb1.J(ua2Var).H();
                    rl4 rl4Var = ua2Var.n;
                    if (rl4Var != null) {
                        u92 u92Var = ua2Var.p;
                        if (zB2) {
                            if (u92Var != null) {
                                ua2Var.m0(rl4Var, new v92(u92Var));
                                ua2Var.p = null;
                            }
                            u92 u92Var2 = new u92();
                            ua2Var.m0(rl4Var, u92Var2);
                            ua2Var.p = u92Var2;
                        } else if (u92Var != null) {
                            ua2Var.m0(rl4Var, new v92(u92Var));
                            ua2Var.p = null;
                        }
                    }
                }
                return unit;
            case 2:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                int iIntValue = ((Number) obj2).intValue();
                serialDescriptor.getClass();
                ld3 ld3Var = (ld3) this.receiver;
                ld3Var.getClass();
                boolean z = !serialDescriptor.j(iIntValue) && serialDescriptor.i(iIntValue).c();
                ld3Var.b = z;
                return Boolean.valueOf(z);
            case 3:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                vi6 vi6Var = (vi6) this.receiver;
                vi6Var.getClass();
                String string = wv6.I0(str).toString();
                String string2 = wv6.I0(str2).toString();
                if (string.length() < 16 || string2.length() < 16) {
                    iu6 iu6Var = vi6Var.g0;
                    do {
                        value = iu6Var.getValue();
                    } while (!iu6Var.c(value, lh6.a((lh6) value, 0, vi6Var.C.getString(R.string.toast_key_short), false, false, false, null, null, null, null, null, false, 32751)));
                } else {
                    vi6Var.l("save API credentials", new wb((Object) vi6Var, (Object) string, (Object) string2, (cy0) null, (byte) 3));
                }
                return unit;
            case 4:
                ((vi6) this.receiver).n(((Number) obj).intValue(), ((Number) obj2).floatValue());
                return unit;
            case 5:
                int iIntValue2 = ((Number) obj).intValue();
                float fFloatValue = ((Number) obj2).floatValue();
                vi6 vi6Var2 = (vi6) this.receiver;
                if (iIntValue2 < 0) {
                    vi6Var2.getClass();
                } else if (iIntValue2 < vi6Var2.c0.length) {
                    vi6Var2.n(iIntValue2, fFloatValue);
                    vi6Var2.l("update the equalizer band", new ji6(vi6Var2, iIntValue2, fFloatValue, null));
                }
                return unit;
            case 6:
                long jLongValue = ((Number) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                vi6 vi6Var3 = (vi6) this.receiver;
                vi6Var3.getClass();
                vi6Var3.l("update playlist sync", new ui6(vi6Var3, jLongValue, zBooleanValue, null));
                return unit;
            case 7:
                String str3 = (String) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                str3.getClass();
                vi6 vi6Var4 = (vi6) this.receiver;
                vi6Var4.getClass();
                vi6Var4.l("update YouTube playlist visibility", new mi6(vi6Var4, str3, zBooleanValue2, null));
                return unit;
            case 8:
                return ((bv6) this.receiver).a((String) obj, (cy0) obj2);
            default:
                return ((bv6) this.receiver).a((String) obj, (cy0) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ma2(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.i = b;
    }
}
