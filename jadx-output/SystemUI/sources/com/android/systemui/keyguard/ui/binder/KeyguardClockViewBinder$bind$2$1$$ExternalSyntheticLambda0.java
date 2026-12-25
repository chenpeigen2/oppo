package com.android.systemui.keyguard.ui.binder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ ConstraintLayout f$1;
    public /* synthetic */ KeyguardClockViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        KeyguardClockViewBinder.INSTANCE.cleanupClockViews((ClockController) ref$ObjectRef.element, this.f$1, this.f$2.getBurnInLayer());
        ref$ObjectRef.element = null;
        return Unit.INSTANCE;
    }
}
