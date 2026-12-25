package com.oplus.keyguard.covermanager;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusPhoneQuickAffordanceConfig;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusCoverNotificationView$updateNotificationIconDrawable$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ View $childView;
    final /* synthetic */ int $i;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusCoverNotificationView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusCoverNotificationView$updateNotificationIconDrawable$1(OplusCoverNotificationView oplusCoverNotificationView, int i, View view, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusCoverNotificationView;
        this.$i = i;
        this.$childView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusCoverNotificationView$updateNotificationIconDrawable$1(this.this$0, this.$i, this.$childView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusCoverNotificationView$updateNotificationIconDrawable$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
        ImageView imageView2;
        UserHandle user;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Integer numBoxInt = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusCoverNotificationView-->[updateNotificationIconDrawable] fetchPackageIcon and set");
            }
            String str = (String) this.this$0.mIconPkgList.get(this.$i);
            boolean zEquals = OplusPhoneQuickAffordanceConfig.PKG_PHONE.equals(this.this$0.mIconPkgList.get(this.$i));
            View view = this.$childView;
            if (zEquals) {
                ImageView imageView3 = (ImageView) view;
                NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
                StatusBarNotification statusBarNotification = (StatusBarNotification) this.this$0.mIconPkgMap.get(str);
                if (statusBarNotification != null && (user = statusBarNotification.getUser()) != null) {
                    numBoxInt = Boxing.boxInt(user.getIdentifier());
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = imageView3;
                this.label = 1;
                obj = notificationResolverEx.getPackageIconWithUserId("com.android.incallui", numBoxInt, this);
                if (obj != coroutine_suspended) {
                    imageView2 = imageView3;
                    imageView2.setImageDrawable((Drawable) obj);
                }
            } else {
                ImageView imageView4 = (ImageView) view;
                NotificationResolverEx notificationResolverEx2 = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
                StatusBarNotification statusBarNotification2 = (StatusBarNotification) this.this$0.mIconPkgMap.get(str);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = imageView4;
                this.label = 2;
                obj = notificationResolverEx2.getPackageIconForNotification(statusBarNotification2, this);
                if (obj != coroutine_suspended) {
                    imageView = imageView4;
                    imageView.setImageDrawable((Drawable) obj);
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            imageView2 = (ImageView) this.L$1;
            ResultKt.throwOnFailure(obj);
            imageView2.setImageDrawable((Drawable) obj);
        } else {
            if (i != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            imageView = (ImageView) this.L$1;
            ResultKt.throwOnFailure(obj);
            imageView.setImageDrawable((Drawable) obj);
        }
        return Unit.INSTANCE;
    }
}
