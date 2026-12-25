package com.android.systemui.animation;

import android.os.RemoteException;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.SurfaceControl;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$0;
    public /* synthetic */ ActivityTransitionAnimator.LegacyAnimationDelegate f$1;

    public /* synthetic */ ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$0;
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) obj;
        switch (i) {
            case 0:
                if (iRemoteAnimationFinishedCallback != null) {
                    try {
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                break;
            default:
                if (iRemoteAnimationFinishedCallback != null) {
                    try {
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                if (transaction != null) {
                    transaction.apply();
                }
                if (transaction != null) {
                    transaction.close();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
