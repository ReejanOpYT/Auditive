package androidx.work.impl;

import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import defpackage.sy5;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends sy5 {
    public abstract DependencyDao s();

    public abstract PreferenceDao t();

    public abstract SystemIdInfoDao u();

    public abstract WorkNameDao v();

    public abstract WorkProgressDao w();

    public abstract WorkSpecDao x();

    public abstract WorkTagDao y();
}
