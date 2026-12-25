package com.oplus.systemui.statusbar.seeding;

import android.os.UserHandle;
import com.android.systemui.statusbar.chips.ui.model.ChipCardModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.oplus.systemui.statusbar.seeding.LiveAlertChipModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusLiveAlertViewModel$statusBarChips$1$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ LiveAlertChipModel $chip;
    final /* synthetic */ OngoingActivityChipModel $curMode;
    int label;
    final /* synthetic */ OplusLiveAlertViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusLiveAlertViewModel$statusBarChips$1$1$2(LiveAlertChipModel liveAlertChipModel, OplusLiveAlertViewModel oplusLiveAlertViewModel, OngoingActivityChipModel ongoingActivityChipModel, Continuation continuation) {
        super(2, continuation);
        this.$chip = liveAlertChipModel;
        this.this$0 = oplusLiveAlertViewModel;
        this.$curMode = ongoingActivityChipModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusLiveAlertViewModel$statusBarChips$1$1$2(this.$chip, this.this$0, this.$curMode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusLiveAlertViewModel$statusBarChips$1$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LiveAlertChipModel liveAlertChipModel = this.$chip;
        OplusLiveAlertViewModel oplusLiveAlertViewModel = this.this$0;
        ChipCardModel chipCardModel = ((OngoingActivityChipModel.Active) this.$curMode).getChipCardModel();
        return new LiveAlertChipModel.LiveAlertSbnChipModel(liveAlertChipModel.toNotification(OplusLiveAlertViewModel.access$loadAppIcon(oplusLiveAlertViewModel, chipCardModel != null ? chipCardModel.getPackageName() : null), this.this$0.context, UserHandle.ALL), this.$curMode);
    }
}
