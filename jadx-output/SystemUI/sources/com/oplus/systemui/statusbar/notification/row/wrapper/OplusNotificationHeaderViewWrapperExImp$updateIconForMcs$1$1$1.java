package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.systemui.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Drawable $it;
    int label;
    final /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1(OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp, Drawable drawable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusNotificationHeaderViewWrapperExImp;
        this.$it = drawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1 oplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1 = new OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1(this.this$0, this.$it, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, oplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1$drawableWithBadge$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp = this.this$0;
        oplusNotificationHeaderViewWrapperExImp.applyExpandedCanvasIconWithBadge((Drawable) obj, oplusNotificationHeaderViewWrapperExImp.resolveHeaderIconContentSizePx(), this.this$0.getContext().getResources().getDimensionPixelSize(R.dimen.notification_header_icon_badge_overflow), null);
        ImageView mRightIcon = this.this$0.getMRightIcon();
        if (mRightIcon != null) {
            mRightIcon.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
