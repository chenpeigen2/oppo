package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.view.OneShotPreDrawListener;
import com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HideNotificationsBinder {
    public static final HideNotificationsBinder INSTANCE = new HideNotificationsBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.HideNotificationsBinder$bindHideList$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ SharedFlow $hideListFlow;
        final /* synthetic */ NotificationStackScrollLayoutController $viewController;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.HideNotificationsBinder$bindHideList$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ NotificationStackScrollLayoutController $viewController;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                HideNotificationsBinder.access$bindHideState(HideNotificationsBinder.INSTANCE, this.$viewController, ((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SharedFlow sharedFlow, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Continuation continuation) {
            super(2, continuation);
            this.$hideListFlow = sharedFlow;
            this.$viewController = notificationStackScrollLayoutController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$hideListFlow, this.$viewController, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow sharedFlow = this.$hideListFlow;
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.$viewController;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$viewController = notificationStackScrollLayoutController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (sharedFlow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.HideNotificationsBinder$bindHideList$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ SharedFlow $hideListFlow;
        final /* synthetic */ DisplaySwitchNotificationsHiderTracker $hiderTracker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker, SharedFlow sharedFlow, Continuation continuation) {
            super(2, continuation);
            this.$hiderTracker = displaySwitchNotificationsHiderTracker;
            this.$hideListFlow = sharedFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$hiderTracker, this.$hideListFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker = this.$hiderTracker;
                SharedFlow sharedFlow = this.$hideListFlow;
                this.label = 1;
                if (displaySwitchNotificationsHiderTracker.trackNotificationHideTime(sharedFlow, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.HideNotificationsBinder$bindHideList$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ SharedFlow $hideListFlow;
        final /* synthetic */ DisplaySwitchNotificationsHiderTracker $hiderTracker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker, SharedFlow sharedFlow, Continuation continuation) {
            super(2, continuation);
            this.$hiderTracker = displaySwitchNotificationsHiderTracker;
            this.$hideListFlow = sharedFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$hiderTracker, this.$hideListFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker = this.$hiderTracker;
                SharedFlow sharedFlow = this.$hideListFlow;
                this.label = 1;
                if (displaySwitchNotificationsHiderTracker.trackNotificationHideTimeWhenVisible(sharedFlow, this) == coroutine_suspended) {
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

    public static final void access$bindHideState(HideNotificationsBinder hideNotificationsBinder, NotificationStackScrollLayoutController notificationStackScrollLayoutController, boolean z) {
        hideNotificationsBinder.getClass();
        if (z) {
            notificationStackScrollLayoutController.updateNotificationsContainerVisibility(false, false);
            notificationStackScrollLayoutController.setSuppressChildrenMeasureAndLayout(true);
            return;
        }
        notificationStackScrollLayoutController.setSuppressChildrenMeasureAndLayout(false);
        HideNotificationsBinder$bindHideState$1 hideNotificationsBinder$bindHideState$1 = new HideNotificationsBinder$bindHideState$1();
        hideNotificationsBinder$bindHideState$1.$this_bindHideState = notificationStackScrollLayoutController;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(notificationStackScrollLayoutController.mView, hideNotificationsBinder$bindHideState$1);
    }

    public final void bindHideList(CoroutineScope coroutineScope, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationListViewModel notificationListViewModel, DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker) {
        NotificationStackScrollLayout view = notificationStackScrollLayoutController.getView();
        if (view.isAttachedToWindow()) {
            HideNotificationsBinder$bindHideList$$inlined$doOnDetach$1 hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1 = new HideNotificationsBinder$bindHideList$$inlined$doOnDetach$1();
            hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1.$this_doOnDetach = view;
            hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1.$viewController$inlined = notificationStackScrollLayoutController;
            VarHandle.storeStoreFence();
            view.addOnAttachStateChangeListener(hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1);
        } else {
            access$bindHideState(INSTANCE, notificationStackScrollLayoutController, false);
        }
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(notificationListViewModel.getHideListViewModel().getShouldHideListForPerformance(), coroutineScope, SharingStarted.Companion.getLazily(), 0);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(sharedFlowShareIn, notificationStackScrollLayoutController, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(displaySwitchNotificationsHiderTracker, sharedFlowShareIn, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(displaySwitchNotificationsHiderTracker, sharedFlowShareIn, null), 7);
    }
}
