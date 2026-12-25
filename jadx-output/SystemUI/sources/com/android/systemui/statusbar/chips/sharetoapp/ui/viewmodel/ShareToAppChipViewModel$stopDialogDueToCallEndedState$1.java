package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShareToAppChipViewModel$stopDialogDueToCallEndedState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShareToAppChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareToAppChipViewModel$stopDialogDueToCallEndedState$1(ShareToAppChipViewModel shareToAppChipViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shareToAppChipViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShareToAppChipViewModel$stopDialogDueToCallEndedState$1 shareToAppChipViewModel$stopDialogDueToCallEndedState$1 = new ShareToAppChipViewModel$stopDialogDueToCallEndedState$1(this.this$0, (Continuation) obj3);
        shareToAppChipViewModel$stopDialogDueToCallEndedState$1.L$0 = (ProjectionChipModel) obj2;
        return shareToAppChipViewModel$stopDialogDueToCallEndedState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProjectionChipModel projectionChipModel = (ProjectionChipModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (projectionChipModel instanceof ProjectionChipModel.NotProjecting) {
            return MediaProjectionStopDialogModel.Hidden.INSTANCE;
        }
        if (!(projectionChipModel instanceof ProjectionChipModel.Projecting)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        ProjectionChipModel.Projecting projecting = (ProjectionChipModel.Projecting) projectionChipModel;
        int iOrdinal = projecting.getReceiver().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return MediaProjectionStopDialogModel.Hidden.INSTANCE;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int iOrdinal2 = projecting.getContentType().ordinal();
        if (iOrdinal2 == 0) {
            return ShareToAppChipViewModel.access$createShareScreenToAppStopDialog(this.this$0, projecting);
        }
        if (iOrdinal2 == 1) {
            return ShareToAppChipViewModel.access$createGenericShareScreenToAppStopDialog(this.this$0, projecting);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
