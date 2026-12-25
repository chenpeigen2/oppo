package com.android.systemui.shade.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeBackActionInteractorImpl implements ShadeBackActionInteractor {
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final SceneInteractor sceneInteractor;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    public ShadeBackActionInteractorImpl(ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, SceneInteractor sceneInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.sceneInteractor = sceneInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void animateCollapseQs(boolean z) {
        if (((Boolean) this.shadeInteractor.isQsExpanded().getValue()).booleanValue()) {
            SceneInteractor.changeScene$default(this.sceneInteractor, (this.shadeModeInteractor.isDualShade() || this.shadeModeInteractor.isSplitShade()) ? SceneFamilies.Home : Scenes.Shade, "animateCollapseQs", null, null, false, null, 60);
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final boolean canBeCollapsed$1() {
        return ((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue() && !((Boolean) this.shadeInteractor.isUserInteracting().getValue()).booleanValue();
    }

    public final DeviceEntryInteractor getDeviceEntryInteractor() {
        return this.deviceEntryInteractor;
    }

    public final SceneInteractor getSceneInteractor() {
        return this.sceneInteractor;
    }

    public final ShadeInteractor getShadeInteractor() {
        return this.shadeInteractor;
    }

    public final ShadeModeInteractor getShadeModeInteractor() {
        return this.shadeModeInteractor;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void onBackPressed() {
        animateCollapseQs(false);
    }
}
