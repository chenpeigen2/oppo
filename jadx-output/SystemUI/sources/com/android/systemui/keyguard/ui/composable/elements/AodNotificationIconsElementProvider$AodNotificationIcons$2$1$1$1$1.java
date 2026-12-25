package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.AlwaysOnDisplayNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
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
final class AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationIconContainer $nic;
    int label;
    final /* synthetic */ AodNotificationIconsElementProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1(NotificationIconContainer notificationIconContainer, AodNotificationIconsElementProvider aodNotificationIconsElementProvider, Continuation continuation) {
        super(2, continuation);
        this.$nic = notificationIconContainer;
        this.this$0 = aodNotificationIconsElementProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1(this.$nic, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationIconContainerViewBinder notificationIconContainerViewBinder = NotificationIconContainerViewBinder.INSTANCE;
            NotificationIconContainer notificationIconContainer = this.$nic;
            NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = this.this$0.nicAodViewModel;
            ConfigurationState configurationState = this.this$0.configurationState;
            SystemBarUtilsState systemBarUtilsState = this.this$0.systemBarUtilsState;
            StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.this$0.iconBindingFailureTracker;
            AlwaysOnDisplayNotificationIconViewStore alwaysOnDisplayNotificationIconViewStore = this.this$0.nicAodIconViewStore;
            this.label = 1;
            if (notificationIconContainerViewBinder.bind(notificationIconContainer, notificationIconContainerAlwaysOnDisplayViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, alwaysOnDisplayNotificationIconViewStore, this) == coroutine_suspended) {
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
