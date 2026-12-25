package com.android.systemui.bouncer.ui.composable;

import com.android.systemui.bouncer.ui.composable.PinAccessibilityEvent;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PinBouncerViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PinBouncerViewModel pinBouncerViewModel = this.f$0;
        switch (i) {
            case 0:
                pinBouncerViewModel.onDown();
                return Unit.INSTANCE;
            case 1:
                return new PinAccessibilityEvent.TextCleared(pinBouncerViewModel.getEnteredPinLength());
            case 2:
                return new PinAccessibilityEvent.CharacterDeleted(pinBouncerViewModel.getEnteredPinLength());
            default:
                return new PinAccessibilityEvent.DigitAdded(pinBouncerViewModel.getEnteredPinLength(), 0);
        }
    }
}
