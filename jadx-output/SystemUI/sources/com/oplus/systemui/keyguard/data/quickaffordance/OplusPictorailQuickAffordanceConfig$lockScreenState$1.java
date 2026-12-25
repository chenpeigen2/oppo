package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusPictorailQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OplusPictorailQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusPictorailQuickAffordanceConfig$lockScreenState$1(OplusPictorailQuickAffordanceConfig oplusPictorailQuickAffordanceConfig, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusPictorailQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OplusPictorailQuickAffordanceConfig$lockScreenState$1 oplusPictorailQuickAffordanceConfig$lockScreenState$1 = new OplusPictorailQuickAffordanceConfig$lockScreenState$1(this.this$0, (Continuation) obj4);
        oplusPictorailQuickAffordanceConfig$lockScreenState$1.Z$0 = zBooleanValue;
        return oplusPictorailQuickAffordanceConfig$lockScreenState$1.invokeSuspend(Unit.INSTANCE);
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
        if (!this.this$0.isStartButtonShow() || z || KeyguardCustomizeManager.Companion.getInstance().needDisableFlashlightPictorial()) {
            return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
        }
        this.this$0.getClass();
        return ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isPictorialEnable(false) ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_magazine_new, new ContentDescription.Resource(R.string.kgd_pictorial_application)), ActivationState.Inactive.INSTANCE) : KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }
}
