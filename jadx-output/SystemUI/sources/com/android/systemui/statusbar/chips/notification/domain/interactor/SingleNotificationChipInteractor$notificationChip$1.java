package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.activity.data.model.AppVisibilityModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SingleNotificationChipInteractor$notificationChip$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SingleNotificationChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleNotificationChipInteractor$notificationChip$1(SingleNotificationChipInteractor singleNotificationChipInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = singleNotificationChipInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SingleNotificationChipInteractor$notificationChip$1 singleNotificationChipInteractor$notificationChip$1 = new SingleNotificationChipInteractor$notificationChip$1(this.this$0, (Continuation) obj3);
        singleNotificationChipInteractor$notificationChip$1.L$0 = (ActiveNotificationModel) obj;
        singleNotificationChipInteractor$notificationChip$1.L$1 = (AppVisibilityModel) obj2;
        return singleNotificationChipInteractor$notificationChip$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) this.L$0;
        AppVisibilityModel appVisibilityModel = (AppVisibilityModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return SingleNotificationChipInteractor.access$toNotificationChipModel(this.this$0, activeNotificationModel, appVisibilityModel);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
