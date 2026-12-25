package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import com.android.settingslib.notification.modes.ZenMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModesDialogViewModel$tiles$1$1$1 implements Function0 {
    public /* synthetic */ ZenMode $mode;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ModesDialogViewModel this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ModesDialogViewModel modesDialogViewModel = this.this$0;
                ZenMode zenMode = this.$mode;
                if (!zenMode.mRule.isEnabled()) {
                    ModesDialogViewModel.access$openSettings(modesDialogViewModel, zenMode);
                } else if (zenMode.isActive()) {
                    modesDialogViewModel.dialogEventLogger.logModeOff(zenMode);
                    modesDialogViewModel.zenModeInteractor.deactivateMode(zenMode);
                } else if (zenMode.mRule.isManualInvocationAllowed()) {
                    if (modesDialogViewModel.zenModeInteractor.shouldAskForZenDuration(zenMode)) {
                        modesDialogViewModel.dialogEventLogger.logOpenDurationDialog(zenMode);
                        modesDialogViewModel.dialogDelegate.makeDndDurationDialog().show();
                    } else {
                        modesDialogViewModel.dialogEventLogger.logModeOn(zenMode);
                        modesDialogViewModel.zenModeInteractor.activateMode(zenMode);
                    }
                }
                break;
            default:
                ModesDialogViewModel.access$openSettings(this.this$0, this.$mode);
                break;
        }
        return Unit.INSTANCE;
    }
}
