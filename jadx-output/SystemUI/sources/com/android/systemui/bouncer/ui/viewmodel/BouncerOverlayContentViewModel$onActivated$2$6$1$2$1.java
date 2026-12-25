package com.android.systemui.bouncer.ui.viewmodel;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.user.ui.viewmodel.UserActionViewModel;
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
final class BouncerOverlayContentViewModel$onActivated$2$6$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserActionViewModel $action;
    int label;
    final /* synthetic */ BouncerOverlayContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerOverlayContentViewModel$onActivated$2$6$1$2$1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, UserActionViewModel userActionViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bouncerOverlayContentViewModel;
        this.$action = userActionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BouncerOverlayContentViewModel$onActivated$2$6$1$2$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BouncerOverlayContentViewModel$onActivated$2$6$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new Icon.Loaded(this.this$0.applicationContext.getResources().getDrawable(this.$action.getIconResourceId()), (ContentDescription) null, (Integer) null, 12);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
