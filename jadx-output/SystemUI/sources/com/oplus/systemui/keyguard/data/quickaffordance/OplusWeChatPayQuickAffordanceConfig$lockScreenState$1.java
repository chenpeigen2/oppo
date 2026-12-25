package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusWeChatPayQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusWeChatPayQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWeChatPayQuickAffordanceConfig$lockScreenState$1(OplusWeChatPayQuickAffordanceConfig oplusWeChatPayQuickAffordanceConfig, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusWeChatPayQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OplusWeChatPayQuickAffordanceConfig$lockScreenState$1 oplusWeChatPayQuickAffordanceConfig$lockScreenState$1 = new OplusWeChatPayQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj3);
        oplusWeChatPayQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        return oplusWeChatPayQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!this.this$0.isStartButtonShow()) {
            return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
        }
        if (!this.this$0.isInBrickMode() && !z && this.this$0.isAvailable()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion()) {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_wechat_pay_new, new ContentDescription.Resource(R.string.affordance_wechat_payment)), ActivationState.Inactive.INSTANCE);
            }
        }
        return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }
}
