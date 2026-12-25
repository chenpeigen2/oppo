package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.View;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.policy.Clock;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ HomeStatusBarViewModel f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ Clock f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeStatusBarViewModel homeStatusBarViewModel = this.f$0;
        return homeStatusBarViewModel.getStatusBarBoundsViewModelFactory().create(this.f$1, this.f$2);
    }
}
