package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.icon.SharedIconManager;
import com.oplus.systemui.notification.row.wrapper.LayerDrawableWithAppIconKt;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $contentSizePx;
    final /* synthetic */ Drawable $origin;
    final /* synthetic */ ExpandableNotificationRow $row;
    int label;
    final /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1(ExpandableNotificationRow expandableNotificationRow, OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp, Drawable drawable, int i, Continuation continuation) {
        super(2, continuation);
        this.$row = expandableNotificationRow;
        this.this$0 = oplusNotificationHeaderViewWrapperExImp;
        this.$origin = drawable;
        this.$contentSizePx = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1(this.$row, this.this$0, this.$origin, this.$contentSizePx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1$drawableWithBadge$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedIconManager sharedIconManager = (SharedIconManager) DependencyEx.sDependency.getDependency(SharedIconManager.class);
            NotificationEntry entry = this.$row.getEntry();
            this.label = 1;
            obj = sharedIconManager.getSharedNotificationIcon(entry, true, this);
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
        Drawable drawable = this.$origin;
        int i2 = this.$contentSizePx;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Drawable drawableCreateBackgroundWithAppIcon = LayerDrawableWithAppIconKt.createBackgroundWithAppIcon(oplusNotificationHeaderViewWrapperExImp.getContext(), drawable, (Drawable) obj, "OplusNotificationHeaderViewWrapperExImp", Boxing.boxInt(i2));
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusNotificationHeaderViewWrapperExImp", "applyIconWithBadgeForRightIcon cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", pkg=" + this.$row.getEntry().getSbn().getPackageName(), null, 8);
        return drawableCreateBackgroundWithAppIcon;
    }
}
