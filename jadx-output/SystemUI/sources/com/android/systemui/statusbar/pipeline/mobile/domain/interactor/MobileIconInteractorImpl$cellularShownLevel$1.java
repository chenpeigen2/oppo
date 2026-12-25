package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MobileIconInteractorImpl$cellularShownLevel$1 extends SuspendLambda implements Function4 {
    final /* synthetic */ MobileConnectionRepository $connectionRepository;
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileIconInteractorImpl$cellularShownLevel$1(MobileConnectionRepository mobileConnectionRepository, Continuation continuation) {
        super(4, continuation);
        this.$connectionRepository = mobileConnectionRepository;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        MobileIconInteractorImpl$cellularShownLevel$1 mobileIconInteractorImpl$cellularShownLevel$1 = new MobileIconInteractorImpl$cellularShownLevel$1(this.$connectionRepository, (Continuation) obj4);
        mobileIconInteractorImpl$cellularShownLevel$1.I$0 = iIntValue;
        mobileIconInteractorImpl$cellularShownLevel$1.Z$0 = zBooleanValue;
        mobileIconInteractorImpl$cellularShownLevel$1.Z$1 = zBooleanValue2;
        return mobileIconInteractorImpl$cellularShownLevel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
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
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("mobile signal level shownLevel subId:", mobileConnectionRepository.getSubId(), " isInService:", " level:", z);
            sbM.append(i);
            sbM.append(" inflate:");
            sbM.append(z2);
            sb.append(sbM.toString());
            Log.d("SystemUi--Statusbar", sb.toString());
        }
        if (!z) {
            i = 0;
        }
        return Boxing.boxInt(i);
    }
}
