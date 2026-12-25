package com.android.systemui.bouncer.ui.composable;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;
    public /* synthetic */ AccessibilityManager f$1;
    public /* synthetic */ PinBouncerViewModel f$2;

    public /* synthetic */ PinBouncerKt$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                View view = this.f$0;
                AccessibilityManager accessibilityManager = this.f$1;
                PinBouncerViewModel pinBouncerViewModel = this.f$2;
                accessibilityManager.getClass();
                PinBouncerKt$$ExternalSyntheticLambda15 pinBouncerKt$$ExternalSyntheticLambda15 = new PinBouncerKt$$ExternalSyntheticLambda15(2);
                pinBouncerKt$$ExternalSyntheticLambda15.f$0 = pinBouncerViewModel;
                VarHandle.storeStoreFence();
                PinBouncerKt.sendAccessibilityEvent(view, accessibilityManager, pinBouncerKt$$ExternalSyntheticLambda15);
                pinBouncerViewModel.onBackspaceButtonClicked();
                break;
            default:
                View view2 = this.f$0;
                AccessibilityManager accessibilityManager2 = this.f$1;
                PinBouncerViewModel pinBouncerViewModel2 = this.f$2;
                accessibilityManager2.getClass();
                PinBouncerKt$$ExternalSyntheticLambda15 pinBouncerKt$$ExternalSyntheticLambda152 = new PinBouncerKt$$ExternalSyntheticLambda15(1);
                pinBouncerKt$$ExternalSyntheticLambda152.f$0 = pinBouncerViewModel2;
                VarHandle.storeStoreFence();
                PinBouncerKt.sendAccessibilityEvent(view2, accessibilityManager2, pinBouncerKt$$ExternalSyntheticLambda152);
                pinBouncerViewModel2.getBouncerHapticPlayer().playDeleteKeyLongPressedFeedback();
                pinBouncerViewModel2.clearInput();
                break;
        }
        return Unit.INSTANCE;
    }
}
