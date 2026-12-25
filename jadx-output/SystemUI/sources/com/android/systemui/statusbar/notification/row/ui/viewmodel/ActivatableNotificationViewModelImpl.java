package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivatableNotificationViewModelImpl implements ActivatableNotificationViewModel {
    private final Flow isTouchable;

    public ActivatableNotificationViewModelImpl(AccessibilityInteractor accessibilityInteractor) {
        Flow flowIsTouchExplorationEnabled = accessibilityInteractor.isTouchExplorationEnabled();
        ActivatableNotificationViewModelImpl$special$$inlined$map$1 activatableNotificationViewModelImpl$special$$inlined$map$1 = new ActivatableNotificationViewModelImpl$special$$inlined$map$1();
        activatableNotificationViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsTouchExplorationEnabled;
        VarHandle.storeStoreFence();
        this.isTouchable = activatableNotificationViewModelImpl$special$$inlined$map$1;
    }

    @Override // com.android.systemui.statusbar.notification.row.ui.viewmodel.ActivatableNotificationViewModel
    public Flow isTouchable() {
        return this.isTouchable;
    }
}
