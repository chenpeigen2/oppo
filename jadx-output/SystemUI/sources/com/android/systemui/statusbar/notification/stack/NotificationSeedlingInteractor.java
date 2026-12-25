package com.android.systemui.statusbar.notification.stack;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSeedlingInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NotificationSeedlingInteractor";
    private final MutableStateFlow _hasSeedingOrMediaContainer;
    private final StateFlow hasSeedingOrMediaContainer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NotificationSeedlingInteractor() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._hasSeedingOrMediaContainer = MutableStateFlow;
        this.hasSeedingOrMediaContainer = MutableStateFlow;
    }

    public final StateFlow getHasSeedingOrMediaContainer() {
        return this.hasSeedingOrMediaContainer;
    }

    public final void updateHasSeedingOrMediaContainerValue(boolean z) {
        if (((Boolean) this._hasSeedingOrMediaContainer.getValue()).booleanValue() != z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("[updateHasSeedingOrMediaContainerValue] value = ", "NotificationSeedlingInteractor-->", "SystemUi--Notification", z);
        }
        this._hasSeedingOrMediaContainer.setValue(Boolean.valueOf(z));
    }
}
