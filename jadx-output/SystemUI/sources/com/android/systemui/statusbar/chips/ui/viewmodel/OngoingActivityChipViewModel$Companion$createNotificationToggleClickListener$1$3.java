package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ StatusBarNotificationChipsInteractor $notifChipsInteractor;
    final /* synthetic */ String $notificationKey;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3(StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, String str, Continuation continuation) {
        super(2, continuation);
        this.$notifChipsInteractor = statusBarNotificationChipsInteractor;
        this.$notificationKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3(this.$notifChipsInteractor, this.$notificationKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = this.$notifChipsInteractor;
            String str = this.$notificationKey;
            this.label = 1;
            if (statusBarNotificationChipsInteractor.onPromotedNotificationChipTapped(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
