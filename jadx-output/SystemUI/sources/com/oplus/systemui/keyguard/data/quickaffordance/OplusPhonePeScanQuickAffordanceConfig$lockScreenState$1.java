package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusPhonePeScanQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusPhonePeScanQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusPhonePeScanQuickAffordanceConfig$lockScreenState$1(OplusPhonePeScanQuickAffordanceConfig oplusPhonePeScanQuickAffordanceConfig, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusPhonePeScanQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OplusPhonePeScanQuickAffordanceConfig$lockScreenState$1 oplusPhonePeScanQuickAffordanceConfig$lockScreenState$1 = new OplusPhonePeScanQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj4);
        oplusPhonePeScanQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        oplusPhonePeScanQuickAffordanceConfig$lockScreenState$1.L$0 = (Set) obj3;
        return oplusPhonePeScanQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Set set = (Set) this.L$0;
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
            if (FeatureOption.isExpRegion() && !set.contains("com.phonepe.app")) {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_phonepe_scan_new, new ContentDescription.Resource(R.string.fingerprint_ql_phonepe_scan_title)), ActivationState.Inactive.INSTANCE);
            }
        }
        return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }
}
