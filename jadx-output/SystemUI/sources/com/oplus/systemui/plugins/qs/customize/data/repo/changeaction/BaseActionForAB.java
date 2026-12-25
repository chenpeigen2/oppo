package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseActionForAB extends BaseAction {
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    public final Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, List<TileConfig> list2, Continuation continuation) {
        if (gridInfoEntity == null) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("[apply] gridInfo is null for ", ShareTransitionProperty.Companion.simpleNameAndHash(this)));
            return null;
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if (list2 == null) {
            list2 = CollectionsKt__CollectionsKt.emptyList();
        }
        return applyAB(list, gridInfoEntity, list2, continuation);
    }

    public abstract Object applyAB(List<TileConfig> list, GridInfoEntity gridInfoEntity, List<TileConfig> list2, Continuation continuation);
}
