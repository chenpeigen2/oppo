package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.ui.OplusChipBackgroundAnimator;
import com.android.systemui.statusbar.chips.ui.view.ChipBackgroundContainer;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusOngoingActivityChipViewModel$Companion$createOplusDialogLaunchOnClickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusChipBackgroundAnimator $chipBackgroundAnimator;
    public /* synthetic */ SystemUIDialog.OplusDelegate $dialogDelegate;
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ String $key;
    public /* synthetic */ LogBuffer $logger;
    public /* synthetic */ String $tag;
    public /* synthetic */ StatusBarChipsUiEventLogger $uiEventLogger;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LogBuffer logBuffer = this.$logger;
        String str = this.$tag;
        LogLevel logLevel = LogLevel.INFO;
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3(0);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str, logLevel, ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3, null));
        }
        this.$uiEventLogger.logChipTapToShow(this.$key, this.$instanceId);
        ChipBackgroundContainer chipBackgroundContainer = (ChipBackgroundContainer) view.requireViewById(R.id.ongoing_activity_chip_background);
        SystemUIDialog.OplusDelegate oplusDelegate = this.$dialogDelegate;
        OplusChipBackgroundAnimator oplusChipBackgroundAnimator = this.$chipBackgroundAnimator;
        OplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1 oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1 = new OplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1();
        oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1.$chipBackgroundView = chipBackgroundContainer;
        oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1.$chipBackgroundAnimator = oplusChipBackgroundAnimator;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreateOplusDialog = oplusDelegate.createOplusDialog(oplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1);
        if (alertDialogCreateOplusDialog != null) {
            alertDialogCreateOplusDialog.show();
            if (chipBackgroundContainer != null) {
                oplusChipBackgroundAnimator.startTransitionAnimation(chipBackgroundContainer, false);
            }
        }
    }
}
