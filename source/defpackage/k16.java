package defpackage;

import com.auditive.app.data.local.db.SavedPlaylistDao;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k16 extends dy0 {
    public SavedPlaylistDao i;
    public List m;
    public /* synthetic */ Object n;
    public final /* synthetic */ SavedPlaylistDao o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k16(SavedPlaylistDao savedPlaylistDao, dy0 dy0Var) {
        super(dy0Var);
        this.o = savedPlaylistDao;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return SavedPlaylistDao.l(this.o, null, this);
    }
}
