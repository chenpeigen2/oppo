package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.appcompat.app.AlertDialog;
import com.android.compose.animation.TransitionDelegate;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.ui.OplusChipBackgroundAnimator;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ DialogCuj f$2;
    public /* synthetic */ StatusBarChipsUiEventLogger f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ InstanceId f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ OplusChipBackgroundAnimator f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewRootImpl viewRoot;
        View view;
        LogBuffer logBuffer = this.f$0;
        String str = this.f$1;
        DialogCuj dialogCuj = this.f$2;
        StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.f$3;
        String str2 = this.f$4;
        InstanceId instanceId = this.f$5;
        Function1 function1 = this.f$6;
        OplusChipBackgroundAnimator oplusChipBackgroundAnimator = this.f$7;
        Expandable expandable = (Expandable) obj;
        LogLevel logLevel = LogLevel.INFO;
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3(0);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str, logLevel, ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3, null));
        }
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable.dialogTransitionController(dialogCuj);
        Context context = (controllerDialogTransitionController == null || (viewRoot = controllerDialogTransitionController.getViewRoot()) == null || (view = viewRoot.getView()) == null) ? null : view.getContext();
        Object dialogIdentity = controllerDialogTransitionController != null ? controllerDialogTransitionController.getDialogIdentity() : null;
        TransitionDelegate transitionDelegate = dialogIdentity instanceof TransitionDelegate ? (TransitionDelegate) dialogIdentity : null;
        View androidView = transitionDelegate != null ? transitionDelegate.getAndroidView() : null;
        if (context != null && androidView != null) {
            statusBarChipsUiEventLogger.logChipTapToShow(str2, instanceId);
            SystemUIDialog.OplusDelegate oplusDelegate = (SystemUIDialog.OplusDelegate) function1.invoke(context);
            OplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1 oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1 = new OplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1();
            oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1.$chipBackgroundView = androidView;
            oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1.$chipBackgroundAnimator = oplusChipBackgroundAnimator;
            VarHandle.storeStoreFence();
            AlertDialog alertDialogCreateOplusDialog = oplusDelegate.createOplusDialog(oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1);
            if (alertDialogCreateOplusDialog != null) {
                alertDialogCreateOplusDialog.show();
                oplusChipBackgroundAnimator.startTransitionAnimation(androidView, false);
            }
        }
        return Unit.INSTANCE;
    }
}
