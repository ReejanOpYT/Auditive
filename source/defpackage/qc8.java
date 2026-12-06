package defpackage;

import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qc8 extends pe8 {
    private static final qc8 zzm;
    private int zzb;
    private String zzd = VideoStream.RESOLUTION_UNKNOWN;
    private String zze = VideoStream.RESOLUTION_UNKNOWN;
    private String zzf = VideoStream.RESOLUTION_UNKNOWN;
    private String zzg = VideoStream.RESOLUTION_UNKNOWN;
    private String zzh = VideoStream.RESOLUTION_UNKNOWN;
    private String zzi = VideoStream.RESOLUTION_UNKNOWN;
    private boolean zzj;
    private int zzk;
    private boolean zzl;

    static {
        qc8 qc8Var = new qc8();
        zzm = qc8Var;
        pe8.g(qc8.class, qc8Var);
    }

    public static pc8 l() {
        return (pc8) zzm.d();
    }

    @Override // defpackage.pe8
    public final Object i(int i, pe8 pe8Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new if8(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\b᠌\u0007\tဇ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", yr1.M, "zzl"});
        }
        if (i2 == 3) {
            return new qc8();
        }
        if (i2 == 4) {
            return new pc8(zzm);
        }
        if (i2 == 5) {
            return zzm;
        }
        throw null;
    }

    public final /* synthetic */ void m(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void n(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void o(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void p(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzg = str;
    }

    public final /* synthetic */ void q(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzh = str;
    }

    public final /* synthetic */ void r(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzi = str;
    }

    public final /* synthetic */ void s(int i) {
        this.zzk = i - 1;
        this.zzb |= Token.CASE;
    }
}
