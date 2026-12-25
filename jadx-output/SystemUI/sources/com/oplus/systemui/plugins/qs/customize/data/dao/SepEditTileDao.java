package com.oplus.systemui.plugins.qs.customize.data.dao;

import com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SepEditTileDao {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TILE_TABLE_NAME = "sep_edit_info_table";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TILE_TABLE_NAME = "sep_edit_info_table";
    }

    Object deleteAll(Continuation continuation);

    Object deleteTileInfoBySpec(int i, String str, Continuation continuation);

    Object deleteTileInfoByUserID(int i, Continuation continuation);

    Object insertTileInfo(SepTileEntity sepTileEntity, Continuation continuation);

    Flow queryTileInfoByFlow(int i);

    List<SepTileEntity> queryTileInfoByUserId(int i);

    SepTileEntity queryTileInfoByUserIdAndSpec(int i, String str);

    Object updateTileInfo(SepTileEntity sepTileEntity, Continuation continuation);
}
