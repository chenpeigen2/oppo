package com.android.systemui.statusbar.notification.domain.interactor;

import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.notification.data.repository.NotificationLaunchAnimationRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationLaunchAnimationInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationLaunchAnimationInteractor";
    private final NotificationLaunchAnimationRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationLaunchAnimationInteractor(NotificationLaunchAnimationRepository notificationLaunchAnimationRepository) {
        this.repository = notificationLaunchAnimationRepository;
    }

    public final StateFlow isLaunchAnimationRunning() {
        return this.repository.isLaunchAnimationRunning();
    }

    public final void setIsLaunchAnimationRunning(boolean z) {
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d(TAG, "setIsLaunchAnimationRunning(running=" + z + ")");
        }
        this.repository.isLaunchAnimationRunning().setValue(Boolean.valueOf(z));
    }
}
