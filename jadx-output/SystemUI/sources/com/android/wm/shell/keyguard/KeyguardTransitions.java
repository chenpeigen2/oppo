package com.android.wm.shell.keyguard;

import android.annotation.NonNull;
import android.window.IRemoteTransition;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.shared.annotations.ExternalThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface KeyguardTransitions {
    default void register(@NonNull IRemoteTransition iRemoteTransition, @NonNull IRemoteTransition iRemoteTransition2, @NonNull IRemoteTransition iRemoteTransition3, @NonNull IRemoteTransition iRemoteTransition4, @NonNull IRemoteTransition iRemoteTransition5) {
    }

    default void registerOccludingTaskListener(@NonNull ShellTaskOrganizer.KeyguardOccludingTaskListener keyguardOccludingTaskListener) {
    }

    default void setLaunchingActivityOverLockscreen(boolean z) {
    }

    default void startKeyguardTransition(boolean z, boolean z2) {
    }

    default void unregisterOccludingTaskListener(@NonNull ShellTaskOrganizer.KeyguardOccludingTaskListener keyguardOccludingTaskListener) {
    }
}
