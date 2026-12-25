package com.android.systemui.shade.domain.interactor;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PanelExpansionInteractorImpl implements PanelExpansionInteractor {
    private final SceneInteractor sceneInteractor;
    private final ShadeAnimationInteractor shadeAnimationInteractor;
    private final ShadeInteractor shadeInteractor;
    private final SysuiStatusBarStateController statusBarStateController;

    public PanelExpansionInteractorImpl(SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, ShadeAnimationInteractor shadeAnimationInteractor, SysuiStatusBarStateController sysuiStatusBarStateController) {
        this.sceneInteractor = sceneInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeAnimationInteractor = shadeAnimationInteractor;
        this.statusBarStateController = sysuiStatusBarStateController;
    }

    @Deprecated
    public static /* synthetic */ void getBarState$annotations() {
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public int getBarState() {
        return this.statusBarStateController.getState();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isCollapsing() {
        return ((Boolean) this.shadeAnimationInteractor.isAnyCloseAnimationRunning().getValue()).booleanValue() || ((Boolean) this.shadeAnimationInteractor.isLaunchingActivity().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyCollapsed() {
        return !((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyExpanded() {
        return ((Boolean) this.shadeInteractor.isAnyFullyExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isPanelExpanded() {
        return ((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isTracking() {
        return ((Boolean) this.sceneInteractor.isTransitionUserInputOngoing().getValue()).booleanValue();
    }
}
