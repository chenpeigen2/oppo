package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BounceableInfoKt {
    public static final BounceableInfo bounceableInfo(List<BounceableTileViewModel> list, SizedTile sizedTile, int i, int i2, int i3, boolean z, boolean z2) {
        boolean z3 = i2 == i3 - sizedTile.getWidth();
        BounceableTileViewModel bounceableTileViewModel = (BounceableTileViewModel) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
        BounceableTileViewModel bounceableTileViewModel2 = null;
        if (bounceableTileViewModel == null || z) {
            bounceableTileViewModel = null;
        }
        BounceableTileViewModel bounceableTileViewModel3 = (BounceableTileViewModel) CollectionsKt___CollectionsKt.getOrNull(list, i + 1);
        if (bounceableTileViewModel3 != null && !z2) {
            bounceableTileViewModel2 = bounceableTileViewModel3;
        }
        return new BounceableInfo(list.get(i), bounceableTileViewModel, bounceableTileViewModel2, true ^ z3);
    }
}
