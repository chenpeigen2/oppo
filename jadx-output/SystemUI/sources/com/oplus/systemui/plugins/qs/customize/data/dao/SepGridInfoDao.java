package com.oplus.systemui.plugins.qs.customize.data.dao;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SepGridInfoDao {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TABLE_NAME = "sep_edit_grid_size_table";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TABLE_NAME = "sep_edit_grid_size_table";
    }

    Object insertGridInfo(GridInfoEntity gridInfoEntity, Continuation continuation);

    GridInfoEntity queryGridInfo(int i);

    List<GridInfoEntity> queryGridInfos();

    Object updateGridInfo(GridInfoEntity gridInfoEntity, Continuation continuation);
}
