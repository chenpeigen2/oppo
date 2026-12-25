package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((ConnectedDisplaysStatusBarNotificationIconViewStore.Factory) this.f$0).create(this.f$1);
            default:
                HomeStatusBarViewModel homeStatusBarViewModel = (HomeStatusBarViewModel) this.f$0;
                return homeStatusBarViewModel.getAppHandlesViewModelFactory().create(this.f$1);
        }
    }
}
