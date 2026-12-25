package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.runtime.State;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((OplusStackedMobileIconViewModel.Factory) this.f$0).create((StackedMobileIconViewModel) this.f$1);
            default:
                ((SingleBindableStatusBarComposeIconView) this.f$0).setLastComposeTint(((Number) ((State) this.f$1).getValue()).intValue());
                return Unit.INSTANCE;
        }
    }
}
