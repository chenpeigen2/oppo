package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShareToAppChipViewModel$chip$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ShareToAppChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareToAppChipViewModel$chip$1(ShareToAppChipViewModel shareToAppChipViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shareToAppChipViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShareToAppChipViewModel$chip$1 shareToAppChipViewModel$chip$1 = new ShareToAppChipViewModel$chip$1(this.this$0, (Continuation) obj3);
        shareToAppChipViewModel$chip$1.L$0 = (OngoingActivityChipModel) obj;
        shareToAppChipViewModel$chip$1.L$1 = (MediaProjectionStopDialogModel) obj2;
        return shareToAppChipViewModel$chip$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingActivityChipModel ongoingActivityChipModel = (OngoingActivityChipModel) this.L$0;
        MediaProjectionStopDialogModel mediaProjectionStopDialogModel = (MediaProjectionStopDialogModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        StatusBarFeatureOption.INSTANCE.getClass();
        if (!StatusBarFeatureOption.isStatusBarChipSupport) {
            return new OngoingActivityChipModel.Inactive(3);
        }
        if (!(mediaProjectionStopDialogModel instanceof MediaProjectionStopDialogModel.Shown)) {
            return ongoingActivityChipModel;
        }
        LogBuffer logBuffer = this.this$0.logger;
        String str = ShareToAppChipViewModel.TAG;
        LogLevel logLevel = LogLevel.INFO;
        ShareToAppChipViewModel$$ExternalSyntheticLambda0 shareToAppChipViewModel$$ExternalSyntheticLambda0 = new ShareToAppChipViewModel$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str, logLevel, shareToAppChipViewModel$$ExternalSyntheticLambda0, null));
        }
        return new OngoingActivityChipModel.Inactive(3);
    }
}
