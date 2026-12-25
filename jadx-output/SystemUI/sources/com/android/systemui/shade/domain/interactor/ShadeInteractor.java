package com.android.systemui.shade.domain.interactor;

import android.graphics.Rect;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeInteractor extends BaseShadeInteractor {
    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void addShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void collapseEitherShade(String str, TransitionKey transitionKey);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void collapseNotificationsShade(String str, TransitionKey transitionKey);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void expandNotificationsShade(String str, TransitionKey transitionKey);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void expandQuickSettingsShade(String str, TransitionKey transitionKey);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow getAnyExpansion();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow getQsExpansion();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow getSeparateQsExpansion();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow getShadeExpansion();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow isAnyExpanded();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow isAnyExpansionGreaterThanZero();

    StateFlow isAnyFullyCollapsed();

    StateFlow isAnyFullyExpanded();

    Flow isExpandToQsEnabled();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow isNotificationsExpanded();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ Flow isQsBypassingShade();

    StateFlow isQsEnabled();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow isQsExpanded();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ Flow isQsFullscreen();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ StateFlow isSeparateQsExpanded();

    StateFlow isShadeAnyExpanded();

    StateFlow isShadeEnabled();

    Flow isShadeFullyCollapsed();

    Flow isShadeFullyExpanded();

    Flow isShadeTouchable();

    StateFlow isUserInteracting();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ Flow isUserInteractingWithQs();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ Flow isUserInteractingWithShade();

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void removeShadeOverlayBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void setShadeOverlayBounds(Rect rect);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void toggleNotificationsShade(String str, TransitionKey transitionKey);

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    /* synthetic */ void toggleQuickSettingsShade(String str, TransitionKey transitionKey);
}
