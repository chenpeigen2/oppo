package com.android.systemui.shade.domain.interactor;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.shared.model.StatusBarState;
import com.android.systemui.statusbar.PulseExpansionHandlerExt;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class ShadeInteractorImpl$isOplusQsEnabled$1 extends SuspendLambda implements Function6 {
    final /* synthetic */ KeyguardRepository $keyguardRepository;
    final /* synthetic */ PulseExpansionHandlerExt $pulseExpansionHandlerExt;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeInteractorImpl$isOplusQsEnabled$1(KeyguardRepository keyguardRepository, PulseExpansionHandlerExt pulseExpansionHandlerExt, Continuation continuation) {
        super(6, continuation);
        this.$keyguardRepository = keyguardRepository;
        this.$pulseExpansionHandlerExt = pulseExpansionHandlerExt;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        ((Boolean) obj5).booleanValue();
        ShadeInteractorImpl$isOplusQsEnabled$1 shadeInteractorImpl$isOplusQsEnabled$1 = new ShadeInteractorImpl$isOplusQsEnabled$1(this.$keyguardRepository, this.$pulseExpansionHandlerExt, (Continuation) obj6);
        shadeInteractorImpl$isOplusQsEnabled$1.L$0 = (StatusBarState) obj;
        shadeInteractorImpl$isOplusQsEnabled$1.Z$0 = zBooleanValue;
        shadeInteractorImpl$isOplusQsEnabled$1.Z$1 = zBooleanValue2;
        shadeInteractorImpl$isOplusQsEnabled$1.Z$2 = zBooleanValue3;
        return shadeInteractorImpl$isOplusQsEnabled$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StatusBarState statusBarState = (StatusBarState) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zM5959isKeyguardShowing = ((KeyguardRepositoryImpl) this.$keyguardRepository).m5959isKeyguardShowing();
        boolean zIsDisableDragSbWhenInKg = this.$pulseExpansionHandlerExt.isDisableDragSbWhenInKg();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isOplusQsEnabled isSuperPowerSave=", " isWellBeingAssistant=", " isKeyguardShowing=", z, z2);
        sbM.append(zM5959isKeyguardShowing);
        sbM.append(" statusBarState=");
        sbM.append(statusBarState);
        sbM.append(" isDisableDragSbWhenInKg=");
        LogUtil.i$default(LogUtil.TAG_QS, "ShadeInteractorImpl", KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, zIsDisableDragSbWhenInKg, " isSeparate=", z3), null, 8);
        return this.$pulseExpansionHandlerExt.isDisableDragSbWhenInKg() ? Boxing.boxBoolean(false) : ((statusBarState == StatusBarState.SHADE || statusBarState == StatusBarState.SHADE_LOCKED) && (z || z2)) ? Boxing.boxBoolean(false) : z3 ? Boxing.boxBoolean(false) : Boxing.boxBoolean(true);
    }
}
