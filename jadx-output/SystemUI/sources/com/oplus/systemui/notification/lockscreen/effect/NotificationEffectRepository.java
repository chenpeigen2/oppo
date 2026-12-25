package com.oplus.systemui.notification.lockscreen.effect;

import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SystemSettings;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationEffectRepository {
    public static final Companion Companion = new Companion();
    private static final String STROKE_ENABLE_KEY = "system_material_stroke_enable";
    private static final String TAG = "CapsuleEffectRepository";
    public static boolean isSupportBlurStroke;
    private final StateFlow isStrokeLineEnable;
    private final SystemSettings systemSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationEffectRepository(SystemSettings systemSettings, SelectedUserInteractor selectedUserInteractor) {
        this.systemSettings = systemSettings;
        this.isStrokeLineEnable = FlowKt.stateIn(FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new NotificationEffectRepository$special$$inlined$flatMapLatest$1(null, this)), systemSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }

    public static final boolean access$iSupportStrokeSettingEnabled(NotificationEffectRepository notificationEffectRepository, int i) {
        return notificationEffectRepository.systemSettings.getIntForUser("system_material_stroke_enable", 0, i) == 1;
    }

    public final StateFlow isStrokeLineEnable() {
        return this.isStrokeLineEnable;
    }
}
