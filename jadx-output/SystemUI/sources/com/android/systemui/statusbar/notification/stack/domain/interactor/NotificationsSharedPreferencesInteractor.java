package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.domain.interactor.SharedPreferencesInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationsSharedPreferencesInteractor {
    private final StateFlow sharedPreferences;

    public NotificationsSharedPreferencesInteractor(SharedPreferencesInteractor sharedPreferencesInteractor, CoroutineScope coroutineScope) {
        this.sharedPreferences = FlowKt.stateIn(sharedPreferencesInteractor.sharedPreferences("notifs_prefs", 0), coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    public final StateFlow getSharedPreferences() {
        return this.sharedPreferences;
    }
}
