package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterViewBinder {
    public static final FooterViewBinder INSTANCE = new FooterViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View.OnClickListener $clearAllNotifications;
        final /* synthetic */ FooterView $footer;
        final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
        final /* synthetic */ FooterViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2$1, reason: invalid class name */
        /* loaded from: classes6.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ View.OnClickListener $clearAllNotifications;
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(View.OnClickListener onClickListener, FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
                super(2, continuation);
                this.$footer = footerView;
                this.$viewModel = footerViewModel;
                this.$clearAllNotifications = onClickListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$clearAllNotifications, this.$footer, this.$viewModel, continuation);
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
                    FooterViewBinder footerViewBinder = FooterViewBinder.INSTANCE;
                    FooterView footerView = this.$footer;
                    FooterViewModel footerViewModel = this.$viewModel;
                    View.OnClickListener onClickListener = this.$clearAllNotifications;
                    this.label = 1;
                    footerViewBinder.getClass();
                    if (CoroutineScopeKt.coroutineScope(new FooterViewBinder$bindClearAllButton$2(onClickListener, footerView, footerViewModel, null), this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes6.dex */
        final class C04622 extends SuspendLambda implements Function2 {
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04622(NotificationActivityStarter notificationActivityStarter, FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
                super(2, continuation);
                this.$footer = footerView;
                this.$viewModel = footerViewModel;
                this.$notificationActivityStarter = notificationActivityStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04622(this.$notificationActivityStarter, this.$footer, this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04622) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FooterViewBinder footerViewBinder = FooterViewBinder.INSTANCE;
                    FooterView footerView = this.$footer;
                    FooterViewModel footerViewModel = this.$viewModel;
                    NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
                    this.label = 1;
                    footerViewBinder.getClass();
                    if (CoroutineScopeKt.coroutineScope(new FooterViewBinder$bindSettingsButton$2(notificationActivityStarter, footerView, footerViewModel, null), this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2$3, reason: invalid class name */
        /* loaded from: classes6.dex */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(NotificationActivityStarter notificationActivityStarter, FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
                super(2, continuation);
                this.$footer = footerView;
                this.$viewModel = footerViewModel;
                this.$notificationActivityStarter = notificationActivityStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$notificationActivityStarter, this.$footer, this.$viewModel, continuation);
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
                    FooterViewBinder footerViewBinder = FooterViewBinder.INSTANCE;
                    FooterView footerView = this.$footer;
                    FooterViewModel footerViewModel = this.$viewModel;
                    NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
                    this.label = 1;
                    footerViewBinder.getClass();
                    if (CoroutineScopeKt.coroutineScope(new FooterViewBinder$bindHistoryButton$2(notificationActivityStarter, footerView, footerViewModel, null), this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2$4, reason: invalid class name */
        /* loaded from: classes6.dex */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
                super(2, continuation);
                this.$footer = footerView;
                this.$viewModel = footerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$footer, this.$viewModel, continuation);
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
                    FooterViewBinder footerViewBinder = FooterViewBinder.INSTANCE;
                    FooterView footerView = this.$footer;
                    FooterViewModel footerViewModel = this.$viewModel;
                    this.label = 1;
                    footerViewBinder.getClass();
                    if (CoroutineScopeKt.coroutineScope(new FooterViewBinder$bindMessage$2(footerView, footerViewModel, null), this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2$5, reason: invalid class name */
        /* loaded from: classes6.dex */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2$5$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ FooterView $footer;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    switch (this.$r8$classId) {
                        case 0:
                            this.$footer.setIsBlurSupported(((Boolean) obj).booleanValue());
                            break;
                        case 1:
                            this.$footer.setClearAllButtonText(((Number) obj).intValue());
                            break;
                        case 2:
                            this.$footer.setClearAllButtonDescription(((Number) obj).intValue());
                            break;
                        case 3:
                            this.$footer.setHistoryButtonVisible(((Boolean) obj).booleanValue());
                            break;
                        case 4:
                            this.$footer.setFooterLabelVisible(((Boolean) obj).booleanValue());
                            break;
                        default:
                            this.$footer.setSettingsButtonVisible(((Boolean) obj).booleanValue());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = footerViewModel;
                this.$footer = footerView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$footer, this.$viewModel, continuation);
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
                    StateFlow stateFlowIsBlurSupported = this.$viewModel.isBlurSupported();
                    FooterView footerView = this.$footer;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$footer = footerView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (stateFlowIsBlurSupported.collect(anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
            super(2, continuation);
            this.$footer = footerView;
            this.$viewModel = footerViewModel;
            this.$clearAllNotifications = onClickListener;
            this.$notificationActivityStarter = notificationActivityStarter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$clearAllNotifications, this.$footer, this.$viewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04622(this.$notificationActivityStarter, this.$footer, this.$viewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$notificationActivityStarter, this.$footer, this.$viewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$footer, this.$viewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$footer, this.$viewModel, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bindWhileAttached$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ View.OnClickListener $clearAllNotifications;
        final /* synthetic */ FooterView $footer;
        final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
        final /* synthetic */ FooterViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        final class C04641 extends SuspendLambda implements Function2 {
            final /* synthetic */ View.OnClickListener $clearAllNotifications;
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04641(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
                super(2, continuation);
                this.$footer = footerView;
                this.$viewModel = footerViewModel;
                this.$clearAllNotifications = onClickListener;
                this.$notificationActivityStarter = notificationActivityStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04641(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04641) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FooterViewBinder footerViewBinder = FooterViewBinder.INSTANCE;
                    FooterView footerView = this.$footer;
                    FooterViewModel footerViewModel = this.$viewModel;
                    View.OnClickListener onClickListener = this.$clearAllNotifications;
                    NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
                    this.label = 1;
                    if (footerViewBinder.bind(footerView, footerViewModel, onClickListener, notificationActivityStarter, this) == coroutine_suspended) {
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
        public AnonymousClass1(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
            super(3, continuation);
            this.$footer = footerView;
            this.$viewModel = footerViewModel;
            this.$clearAllNotifications = onClickListener;
            this.$notificationActivityStarter = notificationActivityStarter;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, (Continuation) obj3);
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
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C04641(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, null), 7);
            return Unit.INSTANCE;
        }
    }

    public final Object bind(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(footerView, footerViewModel, onClickListener, notificationActivityStarter, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final DisposableHandle bindWhileAttached(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(footerView, null, new AnonymousClass1(footerView, footerViewModel, onClickListener, notificationActivityStarter, null), 3);
    }
}
