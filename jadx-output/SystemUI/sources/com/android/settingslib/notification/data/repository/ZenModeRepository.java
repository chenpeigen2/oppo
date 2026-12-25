package com.android.settingslib.notification.data.repository;

import com.android.settingslib.notification.modes.ZenMode;
import java.time.Duration;
import java.util.List;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ZenModeRepository {
    void activateMode(ZenMode zenMode, Duration duration);

    void deactivateMode(ZenMode zenMode);

    StateFlow getConsolidatedNotificationPolicy();

    StateFlow getGlobalZenMode();

    MutableStateFlow getHasNextAlarm();

    List<ZenMode> getModes();

    /* renamed from: getModes, reason: collision with other method in class */
    StateFlow mo5373getModes();
}
