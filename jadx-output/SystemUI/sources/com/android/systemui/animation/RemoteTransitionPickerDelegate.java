package com.android.systemui.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionAddon;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteTransitionPickerDelegate extends IRemoteTransitionAddon.Stub {
    private IRemoteTransition currentRemoteTransition;
    private final Function1 remoteTransitionPicker;

    public RemoteTransitionPickerDelegate(Function1 function1) {
        this.remoteTransitionPicker = function1;
    }

    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        IRemoteTransition iRemoteTransition = this.currentRemoteTransition;
        if (iRemoteTransition != null) {
            iRemoteTransition.mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, iRemoteTransitionFinishedCallback);
        }
    }

    public void onTransitionConsumed(IBinder iBinder, boolean z) {
        IRemoteTransition iRemoteTransition = this.currentRemoteTransition;
        if (iRemoteTransition != null) {
            iRemoteTransition.onTransitionConsumed(iBinder, z);
        }
    }

    public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, final IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        this.currentRemoteTransition = (IRemoteTransition) this.remoteTransitionPicker.invoke(transitionInfo);
        IRemoteTransitionFinishedCallback.Stub stub = new IRemoteTransitionFinishedCallback.Stub() { // from class: com.android.systemui.animation.RemoteTransitionPickerDelegate$startAnimation$delegatingCallback$1
            public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction2) {
                this.this$0.currentRemoteTransition = null;
                iRemoteTransitionFinishedCallback.onTransitionFinished(windowContainerTransaction, transaction2);
            }
        };
        IRemoteTransition iRemoteTransition = this.currentRemoteTransition;
        if (iRemoteTransition != null) {
            iRemoteTransition.startAnimation(iBinder, transitionInfo, transaction, stub);
        }
    }

    public void takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, WindowAnimationState[] windowAnimationStateArr) {
        IRemoteTransition iRemoteTransition = this.currentRemoteTransition;
        if (iRemoteTransition != null) {
            iRemoteTransition.takeOverAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback, windowAnimationStateArr);
        }
    }
}
