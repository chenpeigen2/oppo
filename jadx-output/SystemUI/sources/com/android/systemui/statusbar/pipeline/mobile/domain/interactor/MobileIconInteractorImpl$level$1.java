package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MobileIconInteractorImpl$level$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ MobileConnectionRepository $connectionRepository;
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileIconInteractorImpl$level$1(MobileConnectionRepository mobileConnectionRepository, Continuation continuation) {
        super(5, continuation);
        this.$connectionRepository = mobileConnectionRepository;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        MobileIconInteractorImpl$level$1 mobileIconInteractorImpl$level$1 = new MobileIconInteractorImpl$level$1(this.$connectionRepository, (Continuation) obj5);
        mobileIconInteractorImpl$level$1.Z$0 = zBooleanValue;
        mobileIconInteractorImpl$level$1.I$0 = iIntValue;
        mobileIconInteractorImpl$level$1.I$1 = iIntValue2;
        mobileIconInteractorImpl$level$1.Z$1 = zBooleanValue2;
        return mobileIconInteractorImpl$level$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        int i = this.I$0;
        int i2 = this.I$1;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MobileConnectionRepository mobileConnectionRepository = this.$connectionRepository;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            StringBuilder sb = new StringBuilder("MobileIconInteractor-->");
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("mobile signal level subId:", mobileConnectionRepository.getSubId(), " isGsm:", "  primaryLevel:", z);
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, " alwaysUseCdmaLevel:", " cdmaLevel:", sbM, z2);
            sbM.append(i2);
            sb.append(sbM.toString());
            Log.d("SystemUi--Statusbar", sb.toString());
        }
        if (!z && z2) {
            i = i2;
        }
        return Boxing.boxInt(i);
    }
}
