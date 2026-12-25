package com.android.systemui.statusbar.notification.stack.data.repository;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationViewHeightRepository {
    private final MutableStateFlow isCurrentGestureExpandingNotification;
    private final MutableStateFlow isCurrentGestureInGuts;
    private final MutableStateFlow syntheticScroll = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));

    public NotificationViewHeightRepository() {
        Boolean bool = Boolean.FALSE;
        this.isCurrentGestureExpandingNotification = StateFlowKt.MutableStateFlow(bool);
        this.isCurrentGestureInGuts = StateFlowKt.MutableStateFlow(bool);
    }

    public final MutableStateFlow getSyntheticScroll() {
        return this.syntheticScroll;
    }

    public final MutableStateFlow isCurrentGestureExpandingNotification() {
        return this.isCurrentGestureExpandingNotification;
    }

    public final MutableStateFlow isCurrentGestureInGuts() {
        return this.isCurrentGestureInGuts;
    }
}
