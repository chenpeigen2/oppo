package com.android.systemui.scene.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OnBootTransitionInteractor {
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final KeyguardEnabledInteractor keyguardEnabledInteractor;
    private final SceneInteractor sceneInteractor;

    public OnBootTransitionInteractor(DeviceEntryInteractor deviceEntryInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, SceneInteractor sceneInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor) {
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.sceneInteractor = sceneInteractor;
        this.keyguardEnabledInteractor = keyguardEnabledInteractor;
    }

    public final DeviceEntryInteractor getDeviceEntryInteractor() {
        return this.deviceEntryInteractor;
    }

    public final DeviceProvisioningInteractor getDeviceProvisioningInteractor() {
        return this.deviceProvisioningInteractor;
    }

    public final KeyguardEnabledInteractor getKeyguardEnabledInteractor() {
        return this.keyguardEnabledInteractor;
    }

    public final SceneInteractor getSceneInteractor() {
        return this.sceneInteractor;
    }

    public final void maybeChangeInitialScene() {
        if (showLockscreenOnBoot()) {
            return;
        }
        this.sceneInteractor.snapToScene(Scenes.Gone, "No authentication on boot", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
    }

    public final boolean showLockscreenOnBoot() {
        if (((Boolean) this.keyguardEnabledInteractor.isKeyguardEnabled().getValue()).booleanValue()) {
            return this.deviceProvisioningInteractor.m6859isDeviceProvisioned() || this.deviceEntryInteractor.isAuthenticationRequired();
        }
        return false;
    }
}
