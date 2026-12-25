package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.view.View;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.chips.ui.OplusChipBackgroundAnimator;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusOngoingActivityChipViewModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Function1 createOplusDialogLaunchOnClickCallback(Function1 function1, OplusChipBackgroundAnimator oplusChipBackgroundAnimator, DialogCuj dialogCuj, String str, InstanceId instanceId, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, LogBuffer logBuffer, String str2) {
            OplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 = new OplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0();
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$0 = logBuffer;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$1 = str2;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$2 = dialogCuj;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$3 = statusBarChipsUiEventLogger;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$4 = str;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$5 = instanceId;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$6 = function1;
            oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$7 = oplusChipBackgroundAnimator;
            VarHandle.storeStoreFence();
            return oplusOngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0;
        }

        public final View.OnClickListener createOplusDialogLaunchOnClickListener(SystemUIDialog.OplusDelegate oplusDelegate, OplusChipBackgroundAnimator oplusChipBackgroundAnimator, DialogCuj dialogCuj, String str, InstanceId instanceId, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, LogBuffer logBuffer, String str2) {
            OplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1 oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1 = new OplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1();
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$logger = logBuffer;
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$tag = str2;
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$uiEventLogger = statusBarChipsUiEventLogger;
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$key = str;
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$instanceId = instanceId;
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$dialogDelegate = oplusDelegate;
            oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1.$chipBackgroundAnimator = oplusChipBackgroundAnimator;
            VarHandle.storeStoreFence();
            return oplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1;
        }
    }
}
