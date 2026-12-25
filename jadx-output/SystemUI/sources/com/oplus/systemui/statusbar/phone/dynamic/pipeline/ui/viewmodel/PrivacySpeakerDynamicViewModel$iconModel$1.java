package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.content.Context;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class PrivacySpeakerDynamicViewModel$iconModel$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ PrivacySpeakerDynamicViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySpeakerDynamicViewModel$iconModel$1(PrivacySpeakerDynamicViewModel privacySpeakerDynamicViewModel, Context context, Continuation continuation) {
        super(3, continuation);
        this.this$0 = privacySpeakerDynamicViewModel;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PrivacySpeakerDynamicViewModel$iconModel$1 privacySpeakerDynamicViewModel$iconModel$1 = new PrivacySpeakerDynamicViewModel$iconModel$1(this.this$0, this.$context, (Continuation) obj3);
        privacySpeakerDynamicViewModel$iconModel$1.Z$0 = zBooleanValue;
        return privacySpeakerDynamicViewModel$iconModel$1.invokeSuspend(Unit.INSTANCE);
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
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("iconModel=", "PrivacySpeakerDynamicViewModel-->", "SystemUi--Statusbar", z);
        }
        if (!z) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PrivacySpeakerDynamicViewModel privacySpeakerDynamicViewModel = this.this$0;
        boolean z2 = jCurrentTimeMillis - privacySpeakerDynamicViewModel.lastTimeStamp > 5000;
        privacySpeakerDynamicViewModel.lastTimeStamp = jCurrentTimeMillis;
        return DynamicIconModel.copy$default(privacySpeakerDynamicViewModel.defaultIconModel, this.$context.getResources().getString(R.string.oplus_call_privacy_protection), z2, this.$context.getResources().getString(R.string.oplus_call_privacy_protection), jCurrentTimeMillis, 107);
    }
}
