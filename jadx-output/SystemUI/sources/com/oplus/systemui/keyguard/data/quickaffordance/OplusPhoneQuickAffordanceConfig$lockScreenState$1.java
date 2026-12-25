package com.oplus.systemui.keyguard.data.quickaffordance;

import android.telecom.TelecomManager;
import android.text.TextUtils;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusPhoneQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusPhoneQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusPhoneQuickAffordanceConfig$lockScreenState$1(OplusPhoneQuickAffordanceConfig oplusPhoneQuickAffordanceConfig, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusPhoneQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OplusPhoneQuickAffordanceConfig$lockScreenState$1 oplusPhoneQuickAffordanceConfig$lockScreenState$1 = new OplusPhoneQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj3);
        oplusPhoneQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        return oplusPhoneQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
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
        boolean zIsInBrickMode = this.this$0.isInBrickMode();
        OplusPhoneQuickAffordanceConfig oplusPhoneQuickAffordanceConfig = this.this$0;
        return (!oplusPhoneQuickAffordanceConfig.getContext().getPackageManager().hasSystemFeature("android.hardware.telephony") || TextUtils.isEmpty(((TelecomManager) oplusPhoneQuickAffordanceConfig.getContext().getSystemService("telecom")).getDefaultDialerPackage()) || zIsInBrickMode || z) ? KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE : new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_dial_new, new ContentDescription.Loaded(this.this$0.pickerName())), ActivationState.Inactive.INSTANCE);
    }
}
