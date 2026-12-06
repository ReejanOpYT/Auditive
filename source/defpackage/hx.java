package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hx {
    public static final hx i;
    public static final hx m;
    public static final hx n;
    public static final hx o;
    public static final hx p;
    public static final /* synthetic */ hx[] q;

    static {
        hx hxVar = new hx("Restore", 0);
        i = hxVar;
        hx hxVar2 = new hx("PausePermanently", 1);
        m = hxVar2;
        hx hxVar3 = new hx("PauseTransiently", 2);
        n = hxVar3;
        hx hxVar4 = new hx("Duck", 3);
        o = hxVar4;
        hx hxVar5 = new hx("KeepPlaying", 4);
        p = hxVar5;
        q = new hx[]{hxVar, hxVar2, hxVar3, hxVar4, hxVar5};
    }

    public static hx valueOf(String str) {
        return (hx) Enum.valueOf(hx.class, str);
    }

    public static hx[] values() {
        return (hx[]) q.clone();
    }
}
