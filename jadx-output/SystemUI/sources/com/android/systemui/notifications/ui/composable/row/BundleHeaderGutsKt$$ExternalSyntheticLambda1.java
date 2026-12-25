package com.android.systemui.notifications.ui.composable.row;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderGutsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
        switch (i) {
            case 0:
                bundleHeaderGutsViewModel.setSwitchState(!bundleHeaderGutsViewModel.getSwitchState());
                break;
            case 1:
                bundleHeaderGutsViewModel.onDismissClicked();
                break;
            default:
                bundleHeaderGutsViewModel.onDoneOrApplyClicked();
                break;
        }
        return Unit.INSTANCE;
    }
}
