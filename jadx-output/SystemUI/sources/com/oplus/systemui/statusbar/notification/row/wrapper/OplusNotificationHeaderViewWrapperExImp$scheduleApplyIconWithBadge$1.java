package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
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
final class OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ Drawable $origin;
    final /* synthetic */ ExpandableNotificationRow $row;
    int I$0;
    int I$1;
    int label;
    final /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1(OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp, String str, ExpandableNotificationRow expandableNotificationRow, Drawable drawable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusNotificationHeaderViewWrapperExImp;
        this.$cacheKey = str;
        this.$row = expandableNotificationRow;
        this.$origin = drawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1(this.this$0, this.$cacheKey, this.$row, this.$origin, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        int i;
        int i2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int iResolveHeaderIconContentSizePx = this.this$0.resolveHeaderIconContentSizePx();
            int dimensionPixelSize = this.this$0.getContext().getResources().getDimensionPixelSize(R.dimen.notification_header_icon_badge_overflow);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1 oplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1 = new OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1(this.$row, this.this$0, this.$origin, iResolveHeaderIconContentSizePx, null);
            this.I$0 = iResolveHeaderIconContentSizePx;
            this.I$1 = dimensionPixelSize;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(coroutineDispatcher, oplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = dimensionPixelSize;
            obj = objWithContext;
            i2 = iResolveHeaderIconContentSizePx;
        } else {
            if (i3 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.I$1;
            i2 = this.I$0;
            ResultKt.throwOnFailure(obj);
        }
        Drawable drawable = (Drawable) obj;
        if (drawable == null) {
            return Unit.INSTANCE;
        }
        this.this$0.applyExpandedCanvasIconWithBadge(drawable, i2, i, this.$cacheKey);
        this.this$0.hideRightIconForBadge();
        return Unit.INSTANCE;
    }
}
