package com.oplus.systemui.shutdown;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Log;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusGlobalActionsDialog$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 1;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OplusGlobalActionsDialog oplusGlobalActionsDialog = (OplusGlobalActionsDialog) obj;
                oplusGlobalActionsDialog.createActionItems();
                OplusGlobalActionsDialog.ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                if (actionsDialog != null && actionsDialog.isShowing() && oplusGlobalActionsDialog.mRotation != oplusGlobalActionsDialog.mDialog.getContext().getResources().getConfiguration().orientation) {
                    OplusGlobalActionsDialog.ActionsDialog actionsDialog2 = oplusGlobalActionsDialog.mDialog;
                    actionsDialog2.mContext.getResources().getConfiguration().orientation = oplusGlobalActionsDialog.mContext.getResources().getConfiguration().orientation;
                }
                OplusGlobalActionsDialog.ActionsDialog actionsDialog3 = oplusGlobalActionsDialog.mDialog;
                if (actionsDialog3 != null) {
                    actionsDialog3.setShutdownView(OplusGlobalActionsDialog.mOplusShutdownView);
                }
                Log.d("GlobalActionsDialog", "onRotate");
                break;
            case 1:
                OplusGlobalActionsDialog.ActionsDialog actionsDialog4 = (OplusGlobalActionsDialog.ActionsDialog) obj;
                int i3 = OplusGlobalActionsDialog.ActionsDialog.$r8$clinit;
                PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionsDialog4.mContainer, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat.setDuration(417L);
                OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2 oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2 = new OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2(0);
                oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2.f$0 = actionsDialog4;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.addUpdateListener(oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionsDialog4.mContainer, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.9f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(actionsDialog4.mContainer, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.9f);
                objectAnimatorOfFloat2.setDuration(417L);
                objectAnimatorOfFloat3.setDuration(417L);
                objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                animatorSet.addListener(new OplusGlobalActionsDialog.ActionsDialog.AnonymousClass3(actionsDialog4, i2));
                animatorSet.start();
                break;
            default:
                ((OplusGlobalActionsDialog.AnonymousClass3) obj).this$0.mSeparateQSManager.collapseQSPanel(true, true, false, null);
                break;
        }
    }
}
