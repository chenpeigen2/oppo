package com.android.wm.shell.shared;

import android.annotation.NonNull;
import android.os.Bundle;
import android.os.IBinder;
import android.window.RemoteTransition;
import com.android.wm.shell.shared.annotations.ExternalThread;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface ShellTransitions {
    default void forceCancelRecentsTransition() {
    }

    default void notifyLauncherStateChange(int i, Bundle bundle) {
    }

    default void registerRemote(@NonNull RemoteTransition remoteTransition) {
    }

    default void registerRemoteForTakeover(@NonNull RemoteTransition remoteTransition) {
    }

    default void registerRemoteTaskListener(@NonNull IOplusTaskListener iOplusTaskListener) {
    }

    default void setFocusTransitionListener(@NonNull FocusTransitionListener focusTransitionListener, Executor executor) {
    }

    default void unregisterRemote(@NonNull RemoteTransition remoteTransition) {
    }

    default void unregisterRemoteTaskListener(@NonNull IOplusTaskListener iOplusTaskListener) {
    }

    default void unsetFocusTransitionListener(@NonNull FocusTransitionListener focusTransitionListener) {
    }

    default void updateRemoteTransitionState(IBinder iBinder) {
    }
}
