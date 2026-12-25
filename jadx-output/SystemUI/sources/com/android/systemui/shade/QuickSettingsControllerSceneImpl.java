package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsControllerSceneImpl implements QuickSettingsController {
    private final EditModeViewModel editModeViewModel;
    private final ShadeInteractor shadeInteractor;

    public QuickSettingsControllerSceneImpl(ShadeInteractor shadeInteractor, EditModeViewModel editModeViewModel) {
        this.shadeInteractor = shadeInteractor;
        this.editModeViewModel = editModeViewModel;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQs() {
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQsCustomizer() {
        this.editModeViewModel.stopEditing();
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public /* bridge */ /* synthetic */ void flingQs(float f, int i, Runnable runnable, boolean z) {
        super.flingQs(f, i, runnable, z);
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public boolean getExpanded() {
        return ((Boolean) this.shadeInteractor.isQsExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public /* bridge */ /* synthetic */ boolean getFullyExpanded() {
        return super.getFullyExpanded();
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public /* bridge */ /* synthetic */ int getMinExpansionHeight() {
        return super.getMinExpansionHeight();
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public /* bridge */ /* synthetic */ QS getQs() {
        return super.getQs();
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean isCustomizing() {
        return ((Boolean) this.editModeViewModel.isEditing().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    @Deprecated
    public void setPanelExpanded(boolean z) {
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    @Deprecated
    public boolean shouldQuickSettingsIntercept(float f, float f2, float f3, MotionEvent motionEvent) {
        throw new UnsupportedOperationException();
    }
}
