package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardQuickAffordancesCombinedViewModel$button$1$1 extends SuspendLambda implements Function6 {
    final /* synthetic */ KeyguardQuickAffordancePosition $position;
    final /* synthetic */ KeyguardQuickAffordancesCombinedViewModel.PreviewMode $previewMode;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ KeyguardQuickAffordancesCombinedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordancesCombinedViewModel$button$1$1(KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, KeyguardQuickAffordancesCombinedViewModel.PreviewMode previewMode, Continuation continuation) {
        super(6, continuation);
        this.$position = keyguardQuickAffordancePosition;
        this.this$0 = keyguardQuickAffordancesCombinedViewModel;
        this.$previewMode = previewMode;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        KeyguardQuickAffordancesCombinedViewModel$button$1$1 keyguardQuickAffordancesCombinedViewModel$button$1$1 = new KeyguardQuickAffordancesCombinedViewModel$button$1$1(this.$position, this.this$0, this.$previewMode, (Continuation) obj6);
        keyguardQuickAffordancesCombinedViewModel$button$1$1.L$0 = (KeyguardQuickAffordanceModel) obj;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.Z$0 = zBooleanValue;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.Z$1 = zBooleanValue2;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.L$1 = (String) obj4;
        keyguardQuickAffordancesCombinedViewModel$button$1$1.Z$2 = zBooleanValue3;
        return keyguardQuickAffordancesCombinedViewModel$button$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardQuickAffordancesCombinedViewModel.PreviewMode previewMode;
        boolean z;
        boolean z2;
        KeyguardQuickAffordanceModel keyguardQuickAffordanceModel = (KeyguardQuickAffordanceModel) this.L$0;
        boolean z3 = this.Z$0;
        boolean z4 = this.Z$1;
        String str = (String) this.L$1;
        boolean z5 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        String slotId = this.$position.toSlotId();
        boolean zAreEqual = Intrinsics.areEqual(str, slotId);
        KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = this.this$0;
        KeyguardQuickAffordancesCombinedViewModel.PreviewMode previewMode2 = this.$previewMode;
        boolean z6 = previewMode2.isInPreviewMode;
        boolean z7 = true;
        if (z6 || !z3) {
            previewMode = previewMode2;
            z = false;
        } else {
            previewMode = previewMode2;
            z = true;
        }
        if (!z4 || z6) {
            z2 = true;
            z7 = false;
        } else {
            z2 = true;
        }
        boolean z8 = (z6 && previewMode.getShouldHighlightSelectedAffordance() && zAreEqual) ? z2 : false;
        KeyguardQuickAffordancesCombinedViewModel.PreviewMode previewMode3 = this.$previewMode;
        boolean z9 = (previewMode3.isInPreviewMode && previewMode3.getShouldHighlightSelectedAffordance() && !zAreEqual) ? z2 : false;
        boolean z10 = this.$previewMode.isInPreviewMode;
        keyguardQuickAffordancesCombinedViewModel.getClass();
        if (!(keyguardQuickAffordanceModel instanceof KeyguardQuickAffordanceModel.Visible)) {
            if (keyguardQuickAffordanceModel instanceof KeyguardQuickAffordanceModel.Hidden) {
                return new KeyguardQuickAffordanceViewModel(null, false, null, null, false, false, false, false, false, slotId, 14335);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        KeyguardQuickAffordanceModel.Visible visible = (KeyguardQuickAffordanceModel.Visible) keyguardQuickAffordanceModel;
        String configKey = visible.getConfigKey();
        Icon iconNonTintedIcon = keyguardQuickAffordancesCombinedViewModel.nonTintedIcon(visible.getIcon());
        KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1 keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1 = new KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1();
        keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1.f$0 = keyguardQuickAffordancesCombinedViewModel;
        VarHandle.storeStoreFence();
        return new KeyguardQuickAffordanceViewModel(configKey, z, iconNonTintedIcon, keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1, z7, (z10 || !(visible.getActivationState() instanceof ActivationState.Active)) ? false : z2, z8, z5, z9, slotId, 13312);
    }
}
