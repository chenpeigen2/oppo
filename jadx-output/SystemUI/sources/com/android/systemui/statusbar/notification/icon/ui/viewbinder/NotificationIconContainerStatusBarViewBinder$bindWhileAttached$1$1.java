package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ int $displayId;
    final /* synthetic */ NotificationIconContainer $view;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationIconContainerStatusBarViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationState $configurationState;
        final /* synthetic */ int $displayId;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $viewStore;
        int label;
        final /* synthetic */ NotificationIconContainerStatusBarViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, NotificationIconContainerViewBinder.IconViewStore iconViewStore, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
            this.$view = notificationIconContainer;
            this.this$0 = notificationIconContainerStatusBarViewBinder;
            this.$configurationState = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$viewStore = iconViewStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$displayId, this.$view, this.this$0, this.$configurationState, this.$systemBarUtilsState, this.$viewStore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationIconContainerViewBinder notificationIconContainerViewBinder = NotificationIconContainerViewBinder.INSTANCE;
                int i2 = this.$displayId;
                NotificationIconContainer notificationIconContainer = this.$view;
                NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel = this.this$0.viewModel;
                ConfigurationState configurationState = this.$configurationState;
                SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
                StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.this$0.failureTracker;
                NotificationIconContainerViewBinder.IconViewStore iconViewStore = this.$viewStore;
                this.label = 1;
                if (notificationIconContainerViewBinder.bind(i2, notificationIconContainer, notificationIconContainerStatusBarViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, iconViewStore, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1(int i, NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder, NotificationIconContainer notificationIconContainer, Continuation continuation) {
        super(3, continuation);
        this.$displayId = i;
        this.this$0 = notificationIconContainerStatusBarViewBinder;
        this.$view = notificationIconContainer;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1 notificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1 = new NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1(this.$displayId, this.this$0, this.$view, (Continuation) obj3);
        notificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1.L$0 = (LifecycleOwner) obj;
        return notificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotificationIconContainerViewBinder.IconViewStore iconViewStore;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int i = this.$displayId;
        NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder = this.this$0;
        if (i == 0) {
            iconViewStore = notificationIconContainerStatusBarViewBinder.defaultDisplayViewStore;
        } else {
            ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStoreCreate = notificationIconContainerStatusBarViewBinder.connectedDisplaysViewStoreFactory.create(this.$displayId);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1$viewStore$1$1(connectedDisplaysStatusBarNotificationIconViewStoreCreate, null), 3);
            iconViewStore = connectedDisplaysStatusBarNotificationIconViewStoreCreate;
        }
        NotificationIconContainerViewBinder.IconViewStore iconViewStore2 = iconViewStore;
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.this$0.perDisplaySubcomponentRepository.get(this.$displayId);
        if (systemUIDisplaySubcomponent == null) {
            Object obj2 = this.this$0.perDisplaySubcomponentRepository.get(0);
            obj2.getClass();
            systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) obj2;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(this.$displayId, this.$view, this.this$0, systemUIDisplaySubcomponent.getConfigurationState(), systemUIDisplaySubcomponent.getSystemBarUtilsState(), iconViewStore2, null), 3);
        return Unit.INSTANCE;
    }
}
