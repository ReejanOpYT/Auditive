package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hs3 extends dy0 {
    public int i;
    public Set m;
    public String n;
    public List o;
    public List p;
    public Set q;
    public List r;
    public Object s;
    public Set t;
    public Map u;
    public Iterator v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ is3 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs3(is3 is3Var, dy0 dy0Var) {
        super(dy0Var);
        this.y = is3Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(0, this);
    }
}
