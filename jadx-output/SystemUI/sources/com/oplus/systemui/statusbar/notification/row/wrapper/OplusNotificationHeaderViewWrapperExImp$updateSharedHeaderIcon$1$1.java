package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.graphics.drawable.Drawable;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.NotificationRowIconView;
import com.android.internal.widget.NotificationRowIconViewAddon;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.oplus.systemui.notification.icon.SharedIconManager;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusNotificationHeaderViewWrapperExImp$updateSharedHeaderIcon$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationEntry $entry;
    final /* synthetic */ NotificationHeaderViewWrapper $this_apply;
    int label;
    final /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationHeaderViewWrapperExImp$updateSharedHeaderIcon$1$1(NotificationEntry notificationEntry, OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp, NotificationHeaderViewWrapper notificationHeaderViewWrapper, Continuation continuation) {
        super(2, continuation);
        this.$entry = notificationEntry;
        this.this$0 = oplusNotificationHeaderViewWrapperExImp;
        this.$this_apply = notificationHeaderViewWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusNotificationHeaderViewWrapperExImp$updateSharedHeaderIcon$1$1(this.$entry, this.this$0, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusNotificationHeaderViewWrapperExImp$updateSharedHeaderIcon$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedIconManager sharedIconManager = (SharedIconManager) DependencyEx.sDependency.getDependency(SharedIconManager.class);
            NotificationEntry notificationEntry = this.$entry;
            this.label = 1;
            obj = sharedIconManager.getSharedNotificationIcon(notificationEntry, false, this);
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
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.$this_apply;
            OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp = this.this$0;
            CachingIconView cachingIconView = notificationHeaderViewWrapper.mIcon;
            NotificationRowIconViewAddon.updateAppIcon(cachingIconView instanceof NotificationRowIconView ? (NotificationRowIconView) cachingIconView : null, drawable);
            CachingIconView cachingIconView2 = notificationHeaderViewWrapper.mIcon;
            if (cachingIconView2 != null) {
                cachingIconView2.setImageDrawable(drawable);
            }
            OplusNotificationHeaderViewWrapperExImp.access$updateRightIconWithAppIconIfNeeded(oplusNotificationHeaderViewWrapperExImp, drawable);
        }
        OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp2 = this.this$0;
        oplusNotificationHeaderViewWrapperExImp2.getClass();
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC()) {
            oplusNotificationHeaderViewWrapperExImp2.updateIconRoundness(oplusNotificationHeaderViewWrapperExImp2.updateIconColor());
        } else {
            oplusNotificationHeaderViewWrapperExImp2.updateIconRoundness(false);
            oplusNotificationHeaderViewWrapperExImp2.updateIconColor();
        }
        return Unit.INSTANCE;
    }
}
