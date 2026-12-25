package com.android.systemui.bouncer.ui.composable;

import com.android.systemui.bouncer.ui.composable.PinAccessibilityEvent;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Function1) this.f$0).invoke(Integer.valueOf(this.f$1));
                return Unit.INSTANCE;
            default:
                PinBouncerViewModel pinBouncerViewModel = (PinBouncerViewModel) this.f$0;
                return new PinAccessibilityEvent.DigitAdded(pinBouncerViewModel.getEnteredPinLength(), this.f$1);
        }
    }
}
