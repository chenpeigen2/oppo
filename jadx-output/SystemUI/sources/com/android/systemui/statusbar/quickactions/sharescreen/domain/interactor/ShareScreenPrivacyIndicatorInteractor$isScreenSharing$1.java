package com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor;

import com.android.systemui.mediaprojection.MediaProjectionUtils;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class ShareScreenPrivacyIndicatorInteractor$isScreenSharing$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ShareScreenPrivacyIndicatorInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareScreenPrivacyIndicatorInteractor$isScreenSharing$1(ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shareScreenPrivacyIndicatorInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShareScreenPrivacyIndicatorInteractor$isScreenSharing$1 shareScreenPrivacyIndicatorInteractor$isScreenSharing$1 = new ShareScreenPrivacyIndicatorInteractor$isScreenSharing$1(this.this$0, (Continuation) obj3);
        shareScreenPrivacyIndicatorInteractor$isScreenSharing$1.L$0 = (MediaProjectionState) obj;
        shareScreenPrivacyIndicatorInteractor$isScreenSharing$1.L$1 = (ScreenRecordModel) obj2;
        return shareScreenPrivacyIndicatorInteractor$isScreenSharing$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaProjectionState mediaProjectionState = (MediaProjectionState) this.L$0;
        ScreenRecordModel screenRecordModel = (ScreenRecordModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z = false;
        if (!(mediaProjectionState instanceof MediaProjectionState.Projecting)) {
            return Boxing.boxBoolean(false);
        }
        boolean z2 = screenRecordModel instanceof ScreenRecordModel.Recording;
        String hostPackage = ((MediaProjectionState.Projecting) mediaProjectionState).getHostPackage();
        boolean zAreEqual = Intrinsics.areEqual(hostPackage, this.this$0.context.getPackageName());
        if (!z2 && !zAreEqual && !MediaProjectionUtils.INSTANCE.packageHasCastingCapabilities(this.this$0.packageManager, hostPackage)) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }
}
