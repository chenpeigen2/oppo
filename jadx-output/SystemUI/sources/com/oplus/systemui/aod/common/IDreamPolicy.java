package com.oplus.systemui.aod.common;

import com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDreamPolicy {
    boolean addCurvedDisplayView(OplusAodCurvedDisplayView oplusAodCurvedDisplayView);

    void hideAodClock();

    void notifyAodSceneViewSeedling(boolean z);

    void onFpTouchDown();

    void onFpTouchUp();

    void onWakingUpAnimationStart();

    void removeCurvedDisplayView(OplusAodCurvedDisplayView oplusAodCurvedDisplayView);

    void removeDream();

    void resetBurninPosition();

    void shouldHideRootLayoutOrNot(boolean z);

    void updateNextPosition(int i);

    void updateNotificationIconData();

    void updateRootBgColor();
}
