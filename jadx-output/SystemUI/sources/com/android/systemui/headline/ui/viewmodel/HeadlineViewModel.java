package com.android.systemui.headline.ui.viewmodel;

import android.widget.ImageView;
import androidx.compose.ui.geometry.Rect;
import com.android.compose.animation.scene.HoistedSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface HeadlineViewModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SceneKey GoneScene = HeadlineItemKey.m5802x1aae359b(HeadlineItemKey.Companion.m5805getNoneZHqxNPE(), "HeadlineViewModel.GoneScene");

        public final SceneKey getGoneScene() {
            return GoneScene;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        HeadlineViewModel create();
    }

    List<HeadlineItem> getItems();

    HoistedSceneTransitionLayoutState getState();

    Rect getUiBounds();

    ImageView iconView(String str);

    void onItemClicked(HeadlineItem headlineItem);

    void setUiBounds(Rect rect);
}
