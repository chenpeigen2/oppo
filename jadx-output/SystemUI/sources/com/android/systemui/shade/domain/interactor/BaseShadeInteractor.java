package com.android.systemui.shade.domain.interactor;

import android.graphics.Rect;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BaseShadeInteractor {
    static /* synthetic */ void collapseQuickSettingsShade$default(BaseShadeInteractor baseShadeInteractor, String str, TransitionKey transitionKey, int i) {
        if ((i & 2) != 0) {
            transitionKey = null;
        }
        baseShadeInteractor.collapseQuickSettingsShade(str, transitionKey, false);
    }

    void addShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener);

    void collapseEitherShade(String str, TransitionKey transitionKey);

    void collapseNotificationsShade(String str, TransitionKey transitionKey);

    void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z);

    void expandNotificationsShade(String str, TransitionKey transitionKey);

    void expandQuickSettingsShade(String str, TransitionKey transitionKey);

    StateFlow getAnyExpansion();

    StateFlow getQsExpansion();

    StateFlow getSeparateQsExpansion();

    StateFlow getShadeExpansion();

    StateFlow isAnyExpanded();

    StateFlow isAnyExpansionGreaterThanZero();

    StateFlow isNotificationsExpanded();

    Flow isQsBypassingShade();

    StateFlow isQsExpanded();

    Flow isQsFullscreen();

    StateFlow isSeparateQsExpanded();

    Flow isUserInteractingWithQs();

    Flow isUserInteractingWithShade();

    void removeShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener);

    void setShadeOverlayBounds(Rect rect);

    void toggleNotificationsShade(String str, TransitionKey transitionKey);

    void toggleQuickSettingsShade(String str, TransitionKey transitionKey);
}
