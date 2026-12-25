package com.oplus.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardBottomAreaViewModel$button$1$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ KeyguardQuickAffordancePosition $position;
    final /* synthetic */ OplusKeyguardBottomAreaViewModel.PreviewMode $previewMode;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusKeyguardBottomAreaViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardBottomAreaViewModel$button$1$1(KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardBottomAreaViewModel.PreviewMode previewMode, Continuation continuation) {
        super(5, continuation);
        this.$position = keyguardQuickAffordancePosition;
        this.this$0 = oplusKeyguardBottomAreaViewModel;
        this.$previewMode = previewMode;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OplusKeyguardBottomAreaViewModel$button$1$1 oplusKeyguardBottomAreaViewModel$button$1$1 = new OplusKeyguardBottomAreaViewModel$button$1$1(this.$position, this.this$0, this.$previewMode, (Continuation) obj5);
        oplusKeyguardBottomAreaViewModel$button$1$1.L$0 = (KeyguardQuickAffordanceModel) obj;
        oplusKeyguardBottomAreaViewModel$button$1$1.Z$0 = zBooleanValue;
        oplusKeyguardBottomAreaViewModel$button$1$1.L$1 = (String) obj3;
        oplusKeyguardBottomAreaViewModel$button$1$1.L$2 = (ExtendAction) obj4;
        return oplusKeyguardBottomAreaViewModel$button$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        KeyguardQuickAffordanceModel keyguardQuickAffordanceModel = (KeyguardQuickAffordanceModel) this.L$0;
        boolean z3 = this.Z$0;
        String str = (String) this.L$1;
        ExtendAction extendAction = (ExtendAction) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        String slotId = this.$position.toSlotId();
        boolean zAreEqual = Intrinsics.areEqual(str, slotId);
        OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = this.this$0;
        OplusKeyguardBottomAreaViewModel.PreviewMode previewMode = this.$previewMode;
        boolean z4 = previewMode.isInPreviewMode;
        if (z4 || !z3) {
            z = z4;
            z2 = false;
        } else {
            z = z4;
            z2 = true;
        }
        boolean z5 = z && previewMode.getShouldHighlightSelectedAffordance() && zAreEqual;
        OplusKeyguardBottomAreaViewModel.PreviewMode previewMode2 = this.$previewMode;
        boolean z6 = previewMode2.isInPreviewMode && previewMode2.getShouldHighlightSelectedAffordance() && !zAreEqual;
        boolean z7 = this.$previewMode.isInPreviewMode;
        oplusKeyguardBottomAreaViewModel.getClass();
        if (!(keyguardQuickAffordanceModel instanceof KeyguardQuickAffordanceModel.Visible)) {
            if (keyguardQuickAffordanceModel instanceof KeyguardQuickAffordanceModel.Hidden) {
                return new KeyguardQuickAffordanceViewModel(null, false, null, null, false, false, false, false, false, slotId, 14335);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        KeyguardQuickAffordanceModel.Visible visible = (KeyguardQuickAffordanceModel.Visible) keyguardQuickAffordanceModel;
        String configKey = visible.getConfigKey();
        Icon icon = visible.getIcon();
        boolean z8 = !z7 && (visible.getActivationState() instanceof ActivationState.Active);
        String pickerName = visible.getPickerName();
        OplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda0 oplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda0 = new OplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda0();
        oplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda0.f$0 = oplusKeyguardBottomAreaViewModel;
        VarHandle.storeStoreFence();
        OplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda1 oplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda1 = new OplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda1();
        oplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda1.f$0 = oplusKeyguardBottomAreaViewModel;
        VarHandle.storeStoreFence();
        return new KeyguardQuickAffordanceViewModel(configKey, true, z2, icon, oplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda0, false, z8, z5, false, z6, pickerName, slotId, extendAction, oplusKeyguardBottomAreaViewModel$$ExternalSyntheticLambda1);
    }
}
