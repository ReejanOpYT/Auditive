package defpackage;

import com.auditive.app.data.backup.BackupFile;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z10 extends dy0 {
    public BackupFile i;
    public Map m;
    public String n;
    public List o;
    public List p;
    public Exception q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ b20 t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z10(b20 b20Var, dy0 dy0Var) {
        super(dy0Var);
        this.t = b20Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return this.t.a(null, false, this);
    }
}
