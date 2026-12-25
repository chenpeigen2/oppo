package com.oplus.systemui.notification.container;

import android.content.Context;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusNotificationContainerEx {
    public Flow alphaForShadeAndQsExpansion(Flow flow) {
        return flow;
    }

    public Flow bouncerToGoneTransition(Flow flow) {
        return flow;
    }

    public Flow dozingToDreamingTransition(Flow flow) {
        return flow;
    }

    public Flow dozingToLockscreenTransition(Flow flow) {
        return flow;
    }

    public Flow dozingToOccludedTransition(Flow flow) {
        return flow;
    }

    public Flow dozingToPrimaryBouncerTransition(Flow flow) {
        return flow;
    }

    public Flow lockscreenToGoneTransition(Flow flow) {
        return flow;
    }

    public Flow lockscreenToOccludedTransition(Flow flow) {
        return flow;
    }

    public Flow lockscreenToPrimaryBouncerTransition(Flow flow) {
        return flow;
    }

    public Flow mapNotificationKeyguardAlphaFlow(Flow flow) {
        return flow;
    }

    public Flow occludedToLockscreenTransition(Flow flow) {
        return flow;
    }

    public Flow offToLockscreenTransition(Flow flow) {
        return flow;
    }

    public SharedNotificationContainerInteractor.ConfigurationBasedDimensions onConfigurationBasedDimensions(Context context, SharedNotificationContainerInteractor.ConfigurationBasedDimensions configurationBasedDimensions) {
        return configurationBasedDimensions;
    }

    public void onMaxAlphaForKeyguard(float f) {
    }

    public NotificationContainerBounds onNotificationContainerBounds(boolean z, NotificationContainerBounds notificationContainerBounds, int i, float f, boolean z2, float f2) {
        return notificationContainerBounds;
    }

    public Flow primaryBouncerToLockscreenTransition(Flow flow) {
        return flow;
    }

    public void setMaxAllowedKeyguardNotifications(int i) {
    }
}
