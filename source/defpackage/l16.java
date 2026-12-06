package defpackage;

import com.auditive.app.data.local.db.SavedPlaylistDao;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l16 extends dy0 {
    public SavedPlaylistDao i;
    public Iterator m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ SavedPlaylistDao p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l16(SavedPlaylistDao savedPlaylistDao, dy0 dy0Var) {
        super(dy0Var);
        this.p = savedPlaylistDao;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return SavedPlaylistDao.j(this.p, 0, this);
    }
}
