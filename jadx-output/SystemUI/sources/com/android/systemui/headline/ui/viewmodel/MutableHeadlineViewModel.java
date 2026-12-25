package com.android.systemui.headline.ui.viewmodel;

import android.widget.ImageView;
import androidx.compose.ui.geometry.Rect;
import com.android.compose.animation.scene.HoistedSceneTransitionLayoutState;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MutableHeadlineViewModel extends HeadlineViewModel {
    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    /* synthetic */ List getItems();

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    /* synthetic */ HoistedSceneTransitionLayoutState getState();

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    /* synthetic */ Rect getUiBounds();

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    /* synthetic */ ImageView iconView(String str);

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    /* synthetic */ void onItemClicked(HeadlineItem headlineItem);

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    /* synthetic */ void setUiBounds(Rect rect);

    void updateItems(List<? extends HeadlineItem> list);
}
