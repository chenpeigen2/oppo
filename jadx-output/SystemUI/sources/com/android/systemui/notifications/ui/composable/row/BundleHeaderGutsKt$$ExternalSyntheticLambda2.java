package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderGutsKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4080getSwitcho7Vup1c());
        SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, bundleHeaderGutsViewModel.getSwitchState() ? ToggleableState.On : ToggleableState.Off);
        return Unit.INSTANCE;
    }
}
