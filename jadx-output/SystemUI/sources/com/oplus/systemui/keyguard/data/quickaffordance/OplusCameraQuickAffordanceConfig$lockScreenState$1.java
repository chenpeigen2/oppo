package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class OplusCameraQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusCameraQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusCameraQuickAffordanceConfig$lockScreenState$1(OplusCameraQuickAffordanceConfig oplusCameraQuickAffordanceConfig, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusCameraQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        OplusCameraQuickAffordanceConfig$lockScreenState$1 oplusCameraQuickAffordanceConfig$lockScreenState$1 = new OplusCameraQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj4);
        oplusCameraQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        return oplusCameraQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            OplusCameraQuickAffordanceConfig$lockScreenState$1$isCameraButtonCanShow$1 oplusCameraQuickAffordanceConfig$lockScreenState$1$isCameraButtonCanShow$1 = new OplusCameraQuickAffordanceConfig$lockScreenState$1$isCameraButtonCanShow$1(this.this$0, null);
            this.Z$0 = z;
            this.label = 1;
            obj = BuildersKt.withContext(io2, oplusCameraQuickAffordanceConfig$lockScreenState$1$isCameraButtonCanShow$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!z && zBooleanValue) {
            return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_camera_new, new ContentDescription.Resource(R.string.accessibility_camera_button)), ActivationState.Inactive.INSTANCE);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isChildrenMode = ", "OplusCameraQuickAffordanceConfig-->", "SystemUi--Keyguard", z);
        }
        return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }
}
