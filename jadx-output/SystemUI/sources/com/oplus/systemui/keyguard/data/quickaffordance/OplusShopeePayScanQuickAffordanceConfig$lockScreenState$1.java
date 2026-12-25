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
final class OplusShopeePayScanQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusShopeePayScanQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusShopeePayScanQuickAffordanceConfig$lockScreenState$1(OplusShopeePayScanQuickAffordanceConfig oplusShopeePayScanQuickAffordanceConfig, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusShopeePayScanQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OplusShopeePayScanQuickAffordanceConfig$lockScreenState$1 oplusShopeePayScanQuickAffordanceConfig$lockScreenState$1 = new OplusShopeePayScanQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj4);
        oplusShopeePayScanQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        oplusShopeePayScanQuickAffordanceConfig$lockScreenState$1.L$0 = (Set) obj3;
        return oplusShopeePayScanQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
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
        if (!this.this$0.isInBrickMode() && !z) {
            OplusShopeePayScanQuickAffordanceConfig oplusShopeePayScanQuickAffordanceConfig = this.this$0;
            oplusShopeePayScanQuickAffordanceConfig.getClass();
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion() && oplusShopeePayScanQuickAffordanceConfig.isAvailable() && !set.contains("com.shopeepay.id")) {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_shopeepay_scan_new, new ContentDescription.Resource(R.string.fingerprint_ql_shopeepay_scan_title)), ActivationState.Inactive.INSTANCE);
            }
        }
        return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }
}
