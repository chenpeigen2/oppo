package com.android.systemui.bouncer.ui.composable;

import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda43 implements Function0 {
    public /* synthetic */ BouncerOverlayContentViewModel f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$0;
        Function1 function1 = this.f$1;
        boolean z = this.f$2;
        bouncerOverlayContentViewModel.onUserSwitcherDropdown();
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }
}
