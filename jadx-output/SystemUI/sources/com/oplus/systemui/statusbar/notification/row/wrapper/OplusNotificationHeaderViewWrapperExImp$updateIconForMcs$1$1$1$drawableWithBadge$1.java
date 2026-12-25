package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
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
final class OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Drawable $it;
    int label;
    final /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1(OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp, Drawable drawable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusNotificationHeaderViewWrapperExImp;
        this.$it = drawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp = this.this$0;
        Drawable drawable = this.$it;
        this.label = 1;
        Object objAccess$getIconWithBadge = OplusNotificationHeaderViewWrapperExImp.access$getIconWithBadge(oplusNotificationHeaderViewWrapperExImp, drawable, this);
        return objAccess$getIconWithBadge == coroutine_suspended ? coroutine_suspended : objAccess$getIconWithBadge;
    }
}
