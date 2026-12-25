package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.assist.AssistManager$$ExternalSyntheticLambda4;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAssistantQuickAffordanceConfig$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Context $context$inlined;
    public /* synthetic */ Flow[] $flows$inlined;
    public /* synthetic */ OplusAssistantQuickAffordanceConfig this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusAssistantQuickAffordanceConfig$special$$inlined$combine$1$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new String[this.$flows.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusAssistantQuickAffordanceConfig$special$$inlined$combine$1$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ Context $context$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OplusAssistantQuickAffordanceConfig this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, OplusAssistantQuickAffordanceConfig oplusAssistantQuickAffordanceConfig, Context context) {
            super(3, continuation);
            this.this$0 = oplusAssistantQuickAffordanceConfig;
            this.$context$inlined = context;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.this$0, this.$context$inlined);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object visible;
            int i;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.isStartButtonShow()) {
                    OplusAssistantQuickAffordanceConfig oplusAssistantQuickAffordanceConfig = this.this$0;
                    oplusAssistantQuickAffordanceConfig.getClass();
                    AssistManager assistManager = (AssistManager) Dependency.sDependency.getDependencyInner(AssistManager.class);
                    assistManager.getClass();
                    AssistManager$$ExternalSyntheticLambda4 assistManager$$ExternalSyntheticLambda4 = new AssistManager$$ExternalSyntheticLambda4();
                    assistManager$$ExternalSyntheticLambda4.f$0 = assistManager;
                    VarHandle.storeStoreFence();
                    oplusAssistantQuickAffordanceConfig.mLeftIsVoiceAssist = ((Boolean) DejankUtils.whitelistIpcs(assistManager$$ExternalSyntheticLambda4)).booleanValue();
                    OplusLockIconView$$ExternalSyntheticOutline0.m5137m("mLeftIsVoiceAssis: ", "OplusAssistantQuickAffordanceConfig", this.this$0.mLeftIsVoiceAssist);
                    OplusAssistantQuickAffordanceConfig oplusAssistantQuickAffordanceConfig2 = this.this$0;
                    if (oplusAssistantQuickAffordanceConfig2.mLeftIsVoiceAssist) {
                        FeatureOption.INSTANCE.getClass();
                        boolean zIsExpRegion = FeatureOption.isExpRegion();
                        if (zIsExpRegion) {
                            i = AppInfoUtil.isSystemApp(this.$context$inlined) ? R.drawable.affordance_digital_assistant_new : R.drawable.affordance_assistant_new;
                        } else {
                            if (zIsExpRegion) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            i = R.drawable.affordance_voice_new;
                        }
                        visible = new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(i, new ContentDescription.Resource(R.string.affordance_settings_assistant)), ActivationState.Inactive.INSTANCE);
                    } else {
                        boolean zIsInBrickMode = oplusAssistantQuickAffordanceConfig2.isInBrickMode();
                        KeyguardVFXController$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("isPhoneVisible: ", "  brickMode: ", "  assistant: ", OplusAssistantQuickAffordanceConfig.access$isPhoneVisible(this.this$0), zIsInBrickMode), this.this$0.assistant, "OplusAssistantQuickAffordanceConfig");
                        visible = (OplusAssistantQuickAffordanceConfig.access$isPhoneVisible(this.this$0) && !zIsInBrickMode && TextUtils.isEmpty(this.this$0.assistant)) ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_dial_new, new ContentDescription.Resource(R.string.accessibility_phone_button)), ActivationState.Active.INSTANCE) : KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
                    }
                } else {
                    visible = KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.label = 1;
                if (flowCollector.emit(visible, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow[] flowArr = this.$flows$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$flows = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(null, this.this$0, this.$context$inlined), continuation);
        return objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
    }
}
