package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ LogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ StatusBarChipsUiEventLogger f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ InstanceId f$4;
    public /* synthetic */ DialogCuj f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ DialogTransitionAnimator f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewRootImpl viewRoot;
        View view;
        LogBuffer logBuffer = this.f$0;
        String str = this.f$1;
        StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.f$2;
        String str2 = this.f$3;
        InstanceId instanceId = this.f$4;
        DialogCuj dialogCuj = this.f$5;
        Function1 function1 = this.f$6;
        DialogTransitionAnimator dialogTransitionAnimator = this.f$7;
        Expandable expandable = (Expandable) obj;
        LogLevel logLevel = LogLevel.INFO;
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3(0);
        LogBuffer.Companion.getClass();
        Context context = null;
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str, logLevel, ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3, null));
        }
        statusBarChipsUiEventLogger.logChipTapToShow(str2, instanceId);
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable.dialogTransitionController(dialogCuj);
        if (controllerDialogTransitionController != null && (viewRoot = controllerDialogTransitionController.getViewRoot()) != null && (view = viewRoot.getView()) != null) {
            context = view.getContext();
        }
        if (context != null) {
            SystemUIDialog systemUIDialogCreateDialog = ((SystemUIDialog.Delegate) function1.invoke(context)).createDialog();
            TransitionAnimator.Companion.getClass();
            systemUIDialogCreateDialog.getClass();
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            dialogTransitionAnimator.show((Dialog) systemUIDialogCreateDialog, controllerDialogTransitionController, false);
        }
        return Unit.INSTANCE;
    }
}
