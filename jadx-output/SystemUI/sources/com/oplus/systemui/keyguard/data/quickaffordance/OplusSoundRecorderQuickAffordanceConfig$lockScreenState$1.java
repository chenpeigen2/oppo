package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusSoundRecorderQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ OplusSoundRecorderQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusSoundRecorderQuickAffordanceConfig$lockScreenState$1(OplusSoundRecorderQuickAffordanceConfig oplusSoundRecorderQuickAffordanceConfig, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusSoundRecorderQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        OplusSoundRecorderQuickAffordanceConfig$lockScreenState$1 oplusSoundRecorderQuickAffordanceConfig$lockScreenState$1 = new OplusSoundRecorderQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj4);
        oplusSoundRecorderQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        oplusSoundRecorderQuickAffordanceConfig$lockScreenState$1.Z$1 = zBooleanValue2;
        return oplusSoundRecorderQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!this.this$0.isStartButtonShow() || !this.this$0.isEnabledForPickerStateOption$10()) {
            return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
        }
        if (this.this$0.isInBrickMode() || z) {
            return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
        }
        if (!z2) {
            return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_sound_recorder_new, new ContentDescription.Loaded(this.this$0.getTitle())), ActivationState.Inactive.INSTANCE);
        }
        int animLevel = ScrimUtil.getAnimLevel();
        OplusSoundRecorderQuickAffordanceConfig oplusSoundRecorderQuickAffordanceConfig = this.this$0;
        return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(animLevel <= 2 ? new Icon.Resource(R.drawable.affordance_sound_recorder_on_new, new ContentDescription.Loaded(oplusSoundRecorderQuickAffordanceConfig.getTitle())) : new Icon.Resource(R.drawable.affordance_sound_recorder_on_new_low, new ContentDescription.Loaded(oplusSoundRecorderQuickAffordanceConfig.getTitle())), ActivationState.Active.INSTANCE);
    }
}
