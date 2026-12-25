package com.android.systemui.volume.dialog;

import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogPluginViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        VolumeDialogPluginViewModel volumeDialogPluginViewModel = this.f$0;
        switch (i) {
            case 0:
                volumeDialogPluginViewModel.onSafetyWarningDismissed();
                break;
            default:
                volumeDialogPluginViewModel.onCsdWarningDismissed();
                break;
        }
        return Unit.INSTANCE;
    }
}
