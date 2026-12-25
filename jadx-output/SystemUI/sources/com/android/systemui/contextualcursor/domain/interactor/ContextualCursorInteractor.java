package com.android.systemui.contextualcursor.domain.interactor;

import com.android.systemui.CoreStartable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.contextualcursor.domain.interactor.GestureDetectionInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualCursorInteractor implements CoreStartable {
    private final CoroutineScope backgroundScope;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final GestureDetectionInteractor gestureDetectionInteractor;
    private final ShakeGestureListener shakeGestureListener;
    private final UserLogoutInteractor userLogoutInteractor;
    private final UserSetupInteractor userSetupInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShakeGestureListener implements GestureDetectionInteractor.OnShakeGestureListener {
        private final LauncherProxyService launcherProxyService;

        public ShakeGestureListener(LauncherProxyService launcherProxyService) {
            this.launcherProxyService = launcherProxyService;
        }
    }

    public ContextualCursorInteractor(DeviceEntryInteractor deviceEntryInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, UserLogoutInteractor userLogoutInteractor, UserSetupInteractor userSetupInteractor, GestureDetectionInteractor gestureDetectionInteractor, LauncherProxyService launcherProxyService, CoroutineScope coroutineScope) {
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.userLogoutInteractor = userLogoutInteractor;
        this.userSetupInteractor = userSetupInteractor;
        this.gestureDetectionInteractor = gestureDetectionInteractor;
        this.backgroundScope = coroutineScope;
        this.shakeGestureListener = new ShakeGestureListener(launcherProxyService);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
