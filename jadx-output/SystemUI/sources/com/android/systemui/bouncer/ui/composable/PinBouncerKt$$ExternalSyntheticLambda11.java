package com.android.systemui.bouncer.ui.composable;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;
    public /* synthetic */ AccessibilityManager f$1;
    public /* synthetic */ PinBouncerViewModel f$2;

    public /* synthetic */ PinBouncerKt$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                View view = this.f$0;
                AccessibilityManager accessibilityManager = this.f$1;
                PinBouncerViewModel pinBouncerViewModel = this.f$2;
                int iIntValue = ((Integer) obj).intValue();
                accessibilityManager.getClass();
                PinBouncerKt$$ExternalSyntheticLambda8 pinBouncerKt$$ExternalSyntheticLambda8 = new PinBouncerKt$$ExternalSyntheticLambda8(1);
                pinBouncerKt$$ExternalSyntheticLambda8.f$0 = pinBouncerViewModel;
                pinBouncerKt$$ExternalSyntheticLambda8.f$1 = iIntValue;
                VarHandle.storeStoreFence();
                PinBouncerKt.sendAccessibilityEvent(view, accessibilityManager, pinBouncerKt$$ExternalSyntheticLambda8);
                pinBouncerViewModel.onPinButtonClicked(iIntValue);
                break;
            default:
                View view2 = this.f$0;
                AccessibilityManager accessibilityManager2 = this.f$1;
                PinBouncerViewModel pinBouncerViewModel2 = this.f$2;
                ((Integer) obj).getClass();
                accessibilityManager2.getClass();
                PinBouncerKt$$ExternalSyntheticLambda15 pinBouncerKt$$ExternalSyntheticLambda15 = new PinBouncerKt$$ExternalSyntheticLambda15(3);
                pinBouncerKt$$ExternalSyntheticLambda15.f$0 = pinBouncerViewModel2;
                VarHandle.storeStoreFence();
                PinBouncerKt.sendAccessibilityEvent(view2, accessibilityManager2, pinBouncerKt$$ExternalSyntheticLambda15);
                pinBouncerViewModel2.onPinButtonClicked(0);
                break;
        }
        return Unit.INSTANCE;
    }
}
