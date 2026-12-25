package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.CastDetailsViewModel;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DialogKt;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CastTile f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ CastTile$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        switch (this.$r8$classId) {
            case 0:
                CastTile castTile = this.f$0;
                Consumer consumer = (Consumer) this.f$1;
                CastDetailsViewModel castDetailsViewModel = (CastDetailsViewModel) this.f$2;
                if (!((KeyguardStateControllerImpl) castTile.mKeyguard).mShowing) {
                    consumer.accept(castDetailsViewModel);
                    break;
                } else {
                    ActivityStarter activityStarter = castTile.mActivityStarter;
                    CastTile$$ExternalSyntheticLambda4 castTile$$ExternalSyntheticLambda4 = new CastTile$$ExternalSyntheticLambda4();
                    castTile$$ExternalSyntheticLambda4.f$0 = consumer;
                    castTile$$ExternalSyntheticLambda4.f$1 = castDetailsViewModel;
                    VarHandle.storeStoreFence();
                    activityStarter.dismissKeyguardThenExecute(castTile$$ExternalSyntheticLambda4, null, true);
                    break;
                }
            default:
                CastTile castTile2 = this.f$0;
                Expandable expandable = (Expandable) this.f$1;
                Dialog dialog = (Dialog) this.f$2;
                if (expandable != null && (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "cast"))) != null) {
                    TransitionAnimator.Companion.getClass();
                    castTile2.mDialogTransitionAnimator.show(dialog, controllerDialogTransitionController);
                    break;
                } else {
                    if (dialog.getWindow() != null) {
                        DialogKt.registerAnimationOnBackInvoked(dialog, dialog.getWindow().getDecorView());
                    }
                    dialog.show();
                    break;
                }
                break;
        }
    }
}
