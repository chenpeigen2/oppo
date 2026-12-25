package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerShelfViewBinder;
import com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder;
import com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel;
import com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.oplus.systemui.notification.NotificationExtFlag;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;
import javax.inject.Provider;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationListViewBinder {
    private final CoroutineContext androidUiDispatcher;
    private final Provider bundleOnboardingBinder;
    private final OnboardingAffordanceManager bundleOnboardingMgr;
    private final ConfigurationState configuration;
    private final FalsingManager falsingManager;
    private final DisplaySwitchNotificationsHiderTracker hiderTracker;
    private final HeadsUpNotificationViewBinder hunBinder;
    private final CoroutineDispatcher inflationDispatcher;
    private final NotificationStatsLogger logger;
    private final MetricsLogger metricsLogger;
    private final NotificationIconContainerShelfViewBinder nicBinder;
    private final Provider notificationActivityStarter;
    private final Lazy oplusNotificationFooterViewEx;
    private final SectionHeaderController silentHeaderController;
    private final Provider summarizationOnboardingBinder;
    private final OnboardingAffordanceManager summarizationOnboardingMgr;
    private final SystemClock systemClock;
    private final NotificationListViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ kotlin.Lazy $emptyShadeViewModel$delegate;
        final /* synthetic */ kotlin.Lazy $footerViewModel$delegate;
        final /* synthetic */ NotificationShelf $shelf;
        final /* synthetic */ NotificationStackScrollLayout $view;
        final /* synthetic */ NotificationStackScrollLayoutController $viewController;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C04831 extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlin.Lazy $emptyShadeViewModel$delegate;
            final /* synthetic */ kotlin.Lazy $footerViewModel$delegate;
            final /* synthetic */ NotificationShelf $shelf;
            final /* synthetic */ NotificationStackScrollLayout $view;
            final /* synthetic */ NotificationStackScrollLayoutController $viewController;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ NotificationListViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C04841 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04841(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04841(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        HeadsUpNotificationViewBinder headsUpNotificationViewBinder = this.this$0.hunBinder;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        if (headsUpNotificationViewBinder.bindHeadsUpNotifications(notificationStackScrollLayout, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$10, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        if (NotificationListViewBinder.access$bindSummarizationOnboarding(notificationListViewBinder, notificationStackScrollLayout, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$11, reason: invalid class name */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        if (NotificationListViewBinder.access$bindLogger(notificationListViewBinder, notificationStackScrollLayout, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationShelf $shelf;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(NotificationListViewBinder notificationListViewBinder, NotificationShelf notificationShelf, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$shelf = notificationShelf;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, this.$shelf, continuation);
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
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationShelf notificationShelf = this.$shelf;
                        this.label = 1;
                        if (NotificationListViewBinder.access$bindShelf(notificationListViewBinder, notificationShelf, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayoutController $viewController;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C04851 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ NotificationStackScrollLayoutController $viewController;

                    public /* synthetic */ C04851(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.$viewController.setApplyHunTranslation(((Boolean) obj).booleanValue());
                                break;
                            default:
                                this.$viewController.mVisibleStatusBarNotificationChips = (Map) obj;
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$viewController = notificationStackScrollLayoutController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.this$0, this.$viewController, continuation);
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
                        Flow flowIsQsOverlayVisible = this.this$0.viewModel.isQsOverlayVisible();
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.$viewController;
                        C04851 c04851 = new C04851(0);
                        c04851.$viewController = notificationStackScrollLayoutController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsQsOverlayVisible.collect(c04851, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ kotlin.Lazy $footerViewModel$delegate;
                final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, kotlin.Lazy lazy, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                    this.$hasNonClearableSilentNotifications = stateFlow;
                    this.$footerViewModel$delegate = lazy;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.this$0, this.$view, this.$hasNonClearableSilentNotifications, this.$footerViewModel$delegate, continuation);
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
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        FooterViewModel footerViewModel = (FooterViewModel) this.$footerViewModel$delegate.getValue();
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        StateFlow stateFlow = this.$hasNonClearableSilentNotifications;
                        this.label = 1;
                        if (NotificationListViewBinder.access$reinflateAndBindFooter(footerViewModel, notificationStackScrollLayout, notificationListViewBinder, this, stateFlow) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ kotlin.Lazy $emptyShadeViewModel$delegate;
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, kotlin.Lazy lazy, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                    this.$emptyShadeViewModel$delegate = lazy;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.this$0, this.$view, this.$emptyShadeViewModel$delegate, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        EmptyShadeViewModel emptyShadeViewModel = (EmptyShadeViewModel) this.$emptyShadeViewModel$delegate.getValue();
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        if (NotificationListViewBinder.access$reinflateAndBindEmptyShade(emptyShadeViewModel, notificationStackScrollLayout, notificationListViewBinder, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                    this.$hasNonClearableSilentNotifications = stateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.this$0, this.$view, this.$hasNonClearableSilentNotifications, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        StateFlow stateFlow = this.$hasNonClearableSilentNotifications;
                        this.label = 1;
                        notificationListViewBinder.getClass();
                        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new NotificationListViewBinder$bindSilentHeaderClickListener$2(notificationListViewBinder, notificationStackScrollLayout, stateFlow, null), this);
                        if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objCoroutineScope = Unit.INSTANCE;
                        }
                        if (objCoroutineScope == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsImportantForAccessibility = this.this$0.viewModel.isImportantForAccessibility();
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        NotificationListViewBinder$bindEmptyShade$2.AnonymousClass2.AnonymousClass1 anonymousClass1 = new NotificationListViewBinder$bindEmptyShade$2.AnonymousClass2.AnonymousClass1(i2);
                        anonymousClass1.$emptyShadeView = notificationStackScrollLayout;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsImportantForAccessibility.collect(anonymousClass1, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayoutController $viewController;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$viewController = notificationStackScrollLayoutController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.this$0, this.$viewController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow visibleStatusBarNotificationChips = this.this$0.viewModel.getVisibleStatusBarNotificationChips();
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.$viewController;
                        AnonymousClass3.C04851 c04851 = new AnonymousClass3.C04851(i2);
                        c04851.$viewController = notificationStackScrollLayoutController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (visibleStatusBarNotificationChips.collect(c04851, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$9, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        if (NotificationListViewBinder.access$bindBundleOnboarding(notificationListViewBinder, notificationStackScrollLayout, this) == coroutine_suspended) {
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
            public C04831(NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, NotificationShelf notificationShelf, kotlin.Lazy lazy, kotlin.Lazy lazy2, Continuation continuation) {
                super(2, continuation);
                this.$viewController = notificationStackScrollLayoutController;
                this.this$0 = notificationListViewBinder;
                this.$view = notificationStackScrollLayout;
                this.$shelf = notificationShelf;
                this.$footerViewModel$delegate = lazy;
                this.$emptyShadeViewModel$delegate = lazy2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04831 c04831 = new C04831(this.$viewController, this.this$0, this.$view, this.$shelf, this.$footerViewModel$delegate, this.$emptyShadeViewModel$delegate, continuation);
                c04831.L$0 = obj;
                return c04831;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04831) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (NotificationExtFlag.OPLUS_HEADSUP) {
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04841(this.this$0, this.$view, null), 7);
                    }
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$shelf, null), 7);
                    HideNotificationsBinder.INSTANCE.bindHideList(coroutineScope, this.$viewController, this.this$0.viewModel, this.this$0.hiderTracker);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.this$0, this.$viewController, null), 7);
                    Flow hasNonClearableSilentNotifications = this.this$0.viewModel.getHasNonClearableSilentNotifications();
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = FlowKt.stateIn(hasNonClearableSilentNotifications, coroutineScope, this);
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
                StateFlow stateFlow = (StateFlow) obj;
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.this$0, this.$view, stateFlow, this.$footerViewModel$delegate, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.this$0, this.$view, this.$emptyShadeViewModel$delegate, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.this$0, this.$view, stateFlow, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.this$0, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.this$0, this.$viewController, null), 7);
                if (!((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic()) {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(this.this$0, this.$view, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(this.this$0, this.$view, null), 7);
                }
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(this.this$0, this.$view, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, NotificationShelf notificationShelf, kotlin.Lazy lazy, kotlin.Lazy lazy2, Continuation continuation) {
            super(3, continuation);
            this.$viewController = notificationStackScrollLayoutController;
            this.this$0 = notificationListViewBinder;
            this.$view = notificationStackScrollLayout;
            this.$shelf = notificationShelf;
            this.$footerViewModel$delegate = lazy;
            this.$emptyShadeViewModel$delegate = lazy2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewController, this.this$0, this.$view, this.$shelf, this.$footerViewModel$delegate, this.$emptyShadeViewModel$delegate, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C04831(this.$viewController, this.this$0, this.$view, this.$shelf, this.$footerViewModel$delegate, this.$emptyShadeViewModel$delegate, null), 7);
            return Unit.INSTANCE;
        }
    }

    public NotificationListViewBinder(Lazy lazy, CoroutineDispatcher coroutineDispatcher, DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker, ConfigurationState configurationState, FalsingManager falsingManager, HeadsUpNotificationViewBinder headsUpNotificationViewBinder, NotificationStatsLogger notificationStatsLogger, CoroutineContext coroutineContext, MetricsLogger metricsLogger, NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder, Provider provider, SectionHeaderController sectionHeaderController, NotificationListViewModel notificationListViewModel, SystemClock systemClock, Provider provider2, Provider provider3, OnboardingAffordanceManager onboardingAffordanceManager, OnboardingAffordanceManager onboardingAffordanceManager2) {
        this.oplusNotificationFooterViewEx = lazy;
        this.inflationDispatcher = coroutineDispatcher;
        this.hiderTracker = displaySwitchNotificationsHiderTracker;
        this.configuration = configurationState;
        this.falsingManager = falsingManager;
        this.hunBinder = headsUpNotificationViewBinder;
        this.logger = notificationStatsLogger;
        this.androidUiDispatcher = coroutineContext;
        this.metricsLogger = metricsLogger;
        this.nicBinder = notificationIconContainerShelfViewBinder;
        this.notificationActivityStarter = provider;
        this.silentHeaderController = sectionHeaderController;
        this.viewModel = notificationListViewModel;
        this.systemClock = systemClock;
        this.bundleOnboardingBinder = provider2;
        this.summarizationOnboardingBinder = provider3;
        this.bundleOnboardingMgr = onboardingAffordanceManager;
        this.summarizationOnboardingMgr = onboardingAffordanceManager2;
    }

    public static final Object access$bindBundleOnboarding(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
        BundleOnboardingViewModel bundleOnboarding = notificationListViewBinder.viewModel.getBundleOnboarding();
        Object objCollectLatest = FlowKt.collectLatest(LatestConflatedKt.flatMapLatestConflated(bundleOnboarding.getShowAffordance(), new NotificationListViewBinder$bindBundleOnboarding$2(notificationListViewBinder, notificationStackScrollLayout, null)), new NotificationListViewBinder$bindBundleOnboarding$3(notificationListViewBinder, bundleOnboarding, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$bindLogger(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
        notificationListViewBinder.getClass();
        Object objBindLogger = NotificationStatsLoggerBinder.INSTANCE.bindLogger(notificationStackScrollLayout, notificationListViewBinder.logger, notificationListViewBinder.viewModel.getLogger(), notificationListViewBinder.systemClock, continuation);
        return objBindLogger == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBindLogger : Unit.INSTANCE;
    }

    public static final Object access$bindShelf(NotificationListViewBinder notificationListViewBinder, NotificationShelf notificationShelf, Continuation continuation) {
        notificationListViewBinder.getClass();
        Object objBind = NotificationShelfViewBinder.INSTANCE.bind(notificationShelf, notificationListViewBinder.viewModel.getShelf(), notificationListViewBinder.falsingManager, notificationListViewBinder.nicBinder, continuation);
        return objBind == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBind : Unit.INSTANCE;
    }

    public static final Object access$bindSummarizationOnboarding(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
        SummarizationOnboardingViewModel summarizationOnboarding = notificationListViewBinder.viewModel.getSummarizationOnboarding();
        Object objCollectLatest = FlowKt.collectLatest(LatestConflatedKt.flatMapLatestConflated(summarizationOnboarding.getShowAffordance(), new NotificationListViewBinder$bindSummarizationOnboarding$2(notificationListViewBinder, notificationStackScrollLayout, null)), new NotificationListViewBinder$bindSummarizationOnboarding$3(notificationListViewBinder, summarizationOnboarding, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final void access$clearAllNotifications(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, boolean z) {
        notificationListViewBinder.metricsLogger.action(148);
        notificationStackScrollLayout.clearNotifications(0, true, z);
    }

    public static final Object access$reinflateAndBindEmptyShade(EmptyShadeViewModel emptyShadeViewModel, NotificationStackScrollLayout notificationStackScrollLayout, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.flowOn(notificationListViewBinder.configuration.inflateLayoutForEmptyShadeView(R.layout.status_bar_no_notifications, notificationStackScrollLayout, false), notificationListViewBinder.inflationDispatcher), new NotificationListViewBinder$reinflateAndBindEmptyShade$3(emptyShadeViewModel, notificationStackScrollLayout, notificationListViewBinder, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$reinflateAndBindFooter(FooterViewModel footerViewModel, NotificationStackScrollLayout notificationStackScrollLayout, NotificationListViewBinder notificationListViewBinder, Continuation continuation, StateFlow stateFlow) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.flowOn(notificationListViewBinder.configuration.inflateLayout(R.layout.notification_2025_footer, notificationStackScrollLayout, false), notificationListViewBinder.inflationDispatcher), new NotificationListViewBinder$reinflateAndBindFooter$2(footerViewModel, notificationStackScrollLayout, notificationListViewBinder, null, stateFlow), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public final void bindWhileAttached(NotificationStackScrollLayout notificationStackScrollLayout, NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        NotificationShelf notificationShelf = (NotificationShelf) LayoutInflater.from(notificationStackScrollLayout.getContext()).inflate(R.layout.status_bar_notification_shelf, (ViewGroup) notificationStackScrollLayout, false);
        notificationStackScrollLayout.setShelf(notificationShelf);
        NotificationListViewBinder$$ExternalSyntheticLambda0 notificationListViewBinder$$ExternalSyntheticLambda0 = new NotificationListViewBinder$$ExternalSyntheticLambda0(0);
        notificationListViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        kotlin.Lazy lazy = LazyKt__LazyJVMKt.lazy(notificationListViewBinder$$ExternalSyntheticLambda0);
        NotificationListViewBinder$$ExternalSyntheticLambda0 notificationListViewBinder$$ExternalSyntheticLambda02 = new NotificationListViewBinder$$ExternalSyntheticLambda0(1);
        notificationListViewBinder$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(notificationStackScrollLayout, EmptyCoroutineContext.INSTANCE, new AnonymousClass1(notificationStackScrollLayoutController, this, notificationStackScrollLayout, notificationShelf, lazy, LazyKt__LazyJVMKt.lazy(notificationListViewBinder$$ExternalSyntheticLambda02), null), 2);
    }
}
