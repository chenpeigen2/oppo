package com.android.systemui.shade.domain.interactor;

import kotlin.Deprecated;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeLockscreenInteractor {
    void blockExpansionForCurrentTouch();

    boolean enableKeyguardClockDragAnim();

    void expandToNotifications();

    default float getEmptyDragAmount() {
        return 0.0f;
    }

    StateFlow getUdfpsTransitionToFullShadeProgress();

    boolean isExpanded();

    void resetViewGroupFade();

    void resetViews(boolean z);

    void setBlockClockDragFlag(boolean z);

    void setEmptyDragAmount(float f);

    @Deprecated
    void setKeyguardStatusBarAlpha(float f);

    @Deprecated
    void setOverStretchAmount(float f);

    @Deprecated
    void setPulsing(boolean z);

    void showAodUi();

    void transitionToExpandedShade(long j);
}
