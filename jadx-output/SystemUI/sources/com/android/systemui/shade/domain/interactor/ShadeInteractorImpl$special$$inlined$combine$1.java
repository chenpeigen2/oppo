package com.android.systemui.shade.domain.interactor;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeInteractorImpl$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flows$inlined;
    public /* synthetic */ UserSwitcherInteractor $userSwitcherInteractor$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorImpl$special$$inlined$combine$1$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorImpl$special$$inlined$combine$1$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ UserSwitcherInteractor $userSwitcherInteractor$inlined;
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserSwitcherInteractor userSwitcherInteractor, Continuation continuation) {
            super(3, continuation);
            this.$userSwitcherInteractor$inlined = userSwitcherInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$userSwitcherInteractor$inlined, (Continuation) obj3);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                boolean zBooleanValue = ((Boolean) objArr[5]).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                DisableFlagsModel disableFlagsModel = (DisableFlagsModel) obj2;
                boolean zIsSimpleUserSwitcher = this.$userSwitcherInteractor$inlined.isSimpleUserSwitcher();
                boolean zIsQuickSettingsEnabled = disableFlagsModel.isQuickSettingsEnabled();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isExpandToQsEnabled isShadeEnabled=", " isDozing=", " disableFlags=", zBooleanValue5, zBooleanValue4);
                sbM.append(disableFlagsModel);
                sbM.append(" isDeviceProvisioned=");
                sbM.append(zBooleanValue2);
                sbM.append(" isSimpleUserSwitcher=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(" isQuickSettingsEnabled=", " isUserSetup=", sbM, zIsSimpleUserSwitcher, zIsQuickSettingsEnabled);
                LogUtil.i$default(LogUtil.TAG_QS, "ShadeInteractorImpl", KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, zBooleanValue3, " isOplusQsEnabled=", zBooleanValue), null, 8);
                Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue2 && (zBooleanValue3 || !this.$userSwitcherInteractor$inlined.isSimpleUserSwitcher()) && zBooleanValue5 && disableFlagsModel.isQuickSettingsEnabled() && !zBooleanValue4 && zBooleanValue);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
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
        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(this.$userSwitcherInteractor$inlined, null), continuation);
        return objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
    }
}
