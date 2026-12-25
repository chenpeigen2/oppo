package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.ArrayMap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerViewBinder {
    public static final NotificationIconContainerViewBinder INSTANCE = new NotificationIconContainerViewBinder();
    private static final String TAG = "NotifIconContainerViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IconViewStore {
        StatusBarIconView iconView(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ int $displayId;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ int $displayId;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ String $logTag;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
            final /* synthetic */ IconViewStore $viewStore;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C04652 extends SuspendLambda implements Function3 {
                final /* synthetic */ ContrastColorUtil $contrastColorUtil;
                final /* synthetic */ StateFlow $iconColors;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04652(StateFlow stateFlow, ContrastColorUtil contrastColorUtil, Continuation continuation) {
                    super(3, continuation);
                    this.$iconColors = stateFlow;
                    this.$contrastColorUtil = contrastColorUtil;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    C04652 c04652 = new C04652(this.$iconColors, this.$contrastColorUtil, (Continuation) obj3);
                    c04652.L$0 = (StatusBarIconView) obj2;
                    return c04652.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StatusBarIconViewBinder statusBarIconViewBinder = StatusBarIconViewBinder.INSTANCE;
                        StateFlow stateFlow = this.$iconColors;
                        ContrastColorUtil contrastColorUtil = this.$contrastColorUtil;
                        contrastColorUtil.getClass();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(statusBarIconView);
                        this.label = 1;
                        if (statusBarIconViewBinder.bindIconColors(statusBarIconView, stateFlow, contrastColorUtil, this) == coroutine_suspended) {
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
            public AnonymousClass1(NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, int i, String str, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, Continuation continuation) {
                super(2, continuation);
                this.$view = notificationIconContainer;
                this.$viewModel = notificationIconContainerStatusBarViewModel;
                this.$displayId = i;
                this.$logTag = str;
                this.$configuration = configurationState;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$viewStore = iconViewStore;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.$displayId, this.$logTag, this.$configuration, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x009f, code lost:
            
                if (r0.bindIcons(r6, r7, r8, r11, r5, r6, r7, r8, r16) == r10) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                /*
                    r16 = this;
                    r9 = r16
                    java.lang.Object r0 = r9.L$0
                    kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                    java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r9.label
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L32
                    if (r1 == r4) goto L28
                    if (r1 != r3) goto L22
                    java.lang.Object r0 = r9.L$2
                    kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
                    java.lang.Object r0 = r9.L$1
                    com.android.internal.util.ContrastColorUtil r0 = (com.android.internal.util.ContrastColorUtil) r0
                    kotlin.ResultKt.throwOnFailure(r17)
                    goto La2
                L22:
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                    return r2
                L28:
                    java.lang.Object r1 = r9.L$1
                    com.android.internal.util.ContrastColorUtil r1 = (com.android.internal.util.ContrastColorUtil) r1
                    kotlin.ResultKt.throwOnFailure(r17)
                    r4 = r17
                    goto L58
                L32:
                    kotlin.ResultKt.throwOnFailure(r17)
                    com.android.systemui.statusbar.phone.NotificationIconContainer r1 = r9.$view
                    android.content.Context r1 = r1.getContext()
                    com.android.internal.util.ContrastColorUtil r1 = com.android.internal.util.ContrastColorUtil.getInstance(r1)
                    com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel r5 = r9.$viewModel
                    int r6 = r9.$displayId
                    kotlinx.coroutines.flow.Flow r5 = r5.iconColors(r6)
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                    r9.L$0 = r6
                    r9.L$1 = r1
                    r9.label = r4
                    java.lang.Object r4 = kotlinx.coroutines.flow.FlowKt.stateIn(r5, r0, r9)
                    if (r4 != r10) goto L58
                    goto La1
                L58:
                    kotlinx.coroutines.flow.StateFlow r4 = (kotlinx.coroutines.flow.StateFlow) r4
                    r5 = r0
                    com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder r0 = com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.INSTANCE
                    com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel r6 = r9.$viewModel
                    kotlinx.coroutines.flow.Flow r6 = r6.getIcons()
                    java.lang.String r7 = r9.$logTag
                    com.android.systemui.statusbar.phone.NotificationIconContainer r8 = r9.$view
                    com.android.systemui.common.ui.ConfigurationState r11 = r9.$configuration
                    r12 = r5
                    com.android.systemui.statusbar.ui.SystemBarUtilsState r5 = r9.$systemBarUtilsState
                    com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker r13 = r9.$failureTracker
                    r14 = r6
                    com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0 r6 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0
                    r15 = 0
                    r6.<init>(r15)
                    r6.f$0 = r13
                    java.lang.invoke.VarHandle.storeStoreFence()
                    r13 = r7
                    com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore r7 = r9.$viewStore
                    r15 = r8
                    com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1$2 r8 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1$2
                    r8.<init>(r4, r1, r2)
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                    r9.L$0 = r2
                    java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                    r9.L$1 = r1
                    java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                    r9.L$2 = r1
                    r9.label = r3
                    r4 = r11
                    r2 = r13
                    r1 = r14
                    r3 = r15
                    java.lang.Object r0 = r0.bindIcons(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                    if (r0 != r10) goto La2
                La1:
                    return r10
                La2:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C04662 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04662(NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, NotificationIconContainer notificationIconContainer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = notificationIconContainerStatusBarViewModel;
                this.$view = notificationIconContainer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04662(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04662) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NotificationIconContainerViewBinder notificationIconContainerViewBinder = NotificationIconContainerViewBinder.INSTANCE;
                    Flow animationsEnabled = this.$viewModel.getAnimationsEnabled();
                    NotificationIconContainer notificationIconContainer = this.$view;
                    this.label = 1;
                    if (NotificationIconContainerViewBinder.access$bindAnimationsEnabled(notificationIconContainerViewBinder, animationsEnabled, notificationIconContainer, this) == coroutine_suspended) {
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
        public AnonymousClass2(int i, NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
            this.$view = notificationIconContainer;
            this.$viewModel = notificationIconContainerStatusBarViewModel;
            this.$configuration = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$viewStore = iconViewStore;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$displayId, this.$view, this.$viewModel, this.$configuration, this.$systemBarUtilsState, this.$failureTracker, this.$viewStore, continuation);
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
            String strM = ActionsConstraints$$ExternalSyntheticOutline0.m(this.$displayId, "statusbar[", "]");
            this.$view.setLogTag(strM);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$view, this.$viewModel, this.$displayId, strM, this.$configuration, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04662(this.$viewModel, this.$view, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ String $logTag;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
            final /* synthetic */ IconViewStore $viewStore;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function3 {
                final /* synthetic */ StateFlow $animsEnabled;
                final /* synthetic */ StateFlow $color;
                final /* synthetic */ StateFlow $tintAlpha;
                /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1, reason: invalid class name and collision with other inner class name */
                final class C04671 extends SuspendLambda implements Function2 {
                    final /* synthetic */ StateFlow $animsEnabled;
                    final /* synthetic */ StateFlow $color;
                    final /* synthetic */ StatusBarIconView $sbiv;
                    final /* synthetic */ StateFlow $tintAlpha;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    final class C04681 extends SuspendLambda implements Function2 {
                        final /* synthetic */ StateFlow $color;
                        final /* synthetic */ StatusBarIconView $sbiv;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C04681(StatusBarIconView statusBarIconView, StateFlow stateFlow, Continuation continuation) {
                            super(2, continuation);
                            this.$sbiv = statusBarIconView;
                            this.$color = stateFlow;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C04681(this.$sbiv, this.$color, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C04681) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                StatusBarIconViewBinder statusBarIconViewBinder = StatusBarIconViewBinder.INSTANCE;
                                StatusBarIconView statusBarIconView = this.$sbiv;
                                StateFlow stateFlow = this.$color;
                                this.label = 1;
                                if (statusBarIconViewBinder.bindColor(statusBarIconView, stateFlow, this) == coroutine_suspended) {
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
                    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1$2, reason: invalid class name and collision with other inner class name */
                    final class C04692 extends SuspendLambda implements Function2 {
                        final /* synthetic */ StatusBarIconView $sbiv;
                        final /* synthetic */ StateFlow $tintAlpha;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C04692(StatusBarIconView statusBarIconView, StateFlow stateFlow, Continuation continuation) {
                            super(2, continuation);
                            this.$sbiv = statusBarIconView;
                            this.$tintAlpha = stateFlow;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C04692(this.$sbiv, this.$tintAlpha, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C04692) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                StatusBarIconViewBinder statusBarIconViewBinder = StatusBarIconViewBinder.INSTANCE;
                                StatusBarIconView statusBarIconView = this.$sbiv;
                                StateFlow stateFlow = this.$tintAlpha;
                                this.label = 1;
                                if (statusBarIconViewBinder.bindTintAlpha(statusBarIconView, stateFlow, this) == coroutine_suspended) {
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
                    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1$3, reason: invalid class name */
                    final class AnonymousClass3 extends SuspendLambda implements Function2 {
                        final /* synthetic */ StateFlow $animsEnabled;
                        final /* synthetic */ StatusBarIconView $sbiv;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(StatusBarIconView statusBarIconView, StateFlow stateFlow, Continuation continuation) {
                            super(2, continuation);
                            this.$sbiv = statusBarIconView;
                            this.$animsEnabled = stateFlow;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass3(this.$sbiv, this.$animsEnabled, continuation);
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
                                StatusBarIconViewBinder statusBarIconViewBinder = StatusBarIconViewBinder.INSTANCE;
                                StatusBarIconView statusBarIconView = this.$sbiv;
                                StateFlow stateFlow = this.$animsEnabled;
                                this.label = 1;
                                if (statusBarIconViewBinder.bindAnimationsEnabled(statusBarIconView, stateFlow, this) == coroutine_suspended) {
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
                    public C04671(StatusBarIconView statusBarIconView, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, Continuation continuation) {
                        super(2, continuation);
                        this.$sbiv = statusBarIconView;
                        this.$color = stateFlow;
                        this.$tintAlpha = stateFlow2;
                        this.$animsEnabled = stateFlow3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C04671 c04671 = new C04671(this.$sbiv, this.$color, this.$tintAlpha, this.$animsEnabled, continuation);
                        c04671.L$0 = obj;
                        return c04671;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04671) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04681(this.$sbiv, this.$color, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04692(this.$sbiv, this.$tintAlpha, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$sbiv, this.$animsEnabled, null), 7);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, Continuation continuation) {
                    super(3, continuation);
                    this.$color = stateFlow;
                    this.$tintAlpha = stateFlow2;
                    this.$animsEnabled = stateFlow3;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$color, this.$tintAlpha, this.$animsEnabled, (Continuation) obj3);
                    anonymousClass2.L$0 = (StatusBarIconView) obj2;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        C04671 c04671 = new C04671(statusBarIconView, this.$color, this.$tintAlpha, this.$animsEnabled, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(statusBarIconView);
                        this.label = 1;
                        if (CoroutineScopeKt.coroutineScope(c04671, this) == coroutine_suspended) {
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
            public AnonymousClass1(ConfigurationState configurationState, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, String str, NotificationIconContainer notificationIconContainer, SystemBarUtilsState systemBarUtilsState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, Continuation continuation) {
                super(2, continuation);
                this.$configuration = configurationState;
                this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
                this.$logTag = str;
                this.$view = notificationIconContainer;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$viewStore = iconViewStore;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$configuration, this.$viewModel, this.$logTag, this.$view, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x00ed, code lost:
            
                if (r0.bindIcons(r8, r11, r12, r13, r14, r3, r7, r8, r17) != r10) goto L27;
             */
            /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instructions count: 243
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.AnonymousClass4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
                this.$view = notificationIconContainer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$view, continuation);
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
                    NotificationIconContainerViewBinder notificationIconContainerViewBinder = NotificationIconContainerViewBinder.INSTANCE;
                    Flow areContainerChangesAnimated = this.$viewModel.getAreContainerChangesAnimated();
                    NotificationIconContainer notificationIconContainer = this.$view;
                    this.label = 1;
                    if (NotificationIconContainerViewBinder.access$bindAnimationsEnabled(notificationIconContainerViewBinder, areContainerChangesAnimated, notificationIconContainer, this) == coroutine_suspended) {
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
        public AnonymousClass4(NotificationIconContainer notificationIconContainer, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore, Continuation continuation) {
            super(2, continuation);
            this.$view = notificationIconContainer;
            this.$configuration = configurationState;
            this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$viewStore = iconViewStore;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            NotificationIconContainer notificationIconContainer = this.$view;
            ConfigurationState configurationState = this.$configuration;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(notificationIconContainer, this.$viewModel, configurationState, this.$systemBarUtilsState, this.$failureTracker, this.$viewStore, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            this.$view.setLogTag("aod");
            this.$view.setUseIncreasedIconScale(true);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$configuration, this.$viewModel, "aod", this.$view, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$view, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C16432 extends SuspendLambda implements Function3 {
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new C16432(3, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3 $bindIcon;
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ String $logTag;
        final /* synthetic */ Function1 $notifyBindingFailures;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ Flow $this_bindIcons;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Flow flow, String str, NotificationIconContainer notificationIconContainer, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, Function1 function1, IconViewStore iconViewStore, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$configuration = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$this_bindIcons = flow;
            this.$logTag = str;
            this.$view = notificationIconContainer;
            this.$notifyBindingFailures = function1;
            this.$viewStore = iconViewStore;
            this.$bindIcon = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_bindIcons, this.$logTag, this.$view, this.$configuration, this.$systemBarUtilsState, this.$notifyBindingFailures, this.$viewStore, this.$bindIcon, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b4, code lost:
        
            if (r0.bindIcons(r1, r2, r10, r2, r5, r6, r7, r14) == r9) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = r14.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L3b
                if (r1 == r4) goto L2d
                if (r1 != r3) goto L27
                java.lang.Object r0 = r14.L$3
                kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
                java.lang.Object r0 = r14.L$2
                kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
                java.lang.Object r0 = r14.L$1
                kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L24
                goto Lb7
            L24:
                r0 = move-exception
                goto Lbf
            L27:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                return r2
            L2d:
                java.lang.Object r1 = r14.L$2
                kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
                java.lang.Object r2 = r14.L$1
                kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
                kotlin.ResultKt.throwOnFailure(r15)
                r4 = r2
                r2 = r15
                goto L7d
            L3b:
                kotlin.ResultKt.throwOnFailure(r15)
                com.android.systemui.common.ui.ConfigurationState r1 = r14.$configuration
                r5 = 17105803(0x105038b, float:2.4430784E-38)
                kotlinx.coroutines.flow.Flow r1 = r1.getDimensionPixelSize(r5)
                com.android.systemui.common.ui.ConfigurationState r5 = r14.$configuration
                r6 = 2131173077(0x7f071ed5, float:1.7960587E38)
                kotlinx.coroutines.flow.Flow r5 = r5.getDimensionPixelSize(r6)
                com.android.systemui.statusbar.ui.SystemBarUtilsState r6 = r14.$systemBarUtilsState
                kotlinx.coroutines.flow.Flow r6 = r6.getStatusBarHeight()
                com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1 r7 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1
                r10 = 4
                r7.<init>(r10, r2)
                kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.combine(r1, r5, r6, r7)
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r14.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r14.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r14.L$2 = r6
                r14.label = r4
                java.lang.Object r2 = kotlinx.coroutines.flow.FlowKt.stateIn(r2, r0, r14)
                if (r2 != r9) goto L7b
                goto Lb6
            L7b:
                r4 = r1
                r1 = r5
            L7d:
                kotlinx.coroutines.flow.StateFlow r2 = (kotlinx.coroutines.flow.StateFlow) r2
                r5 = r0
                com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder r0 = com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.INSTANCE     // Catch: java.lang.Throwable -> L24
                r6 = r1
                kotlinx.coroutines.flow.Flow r1 = r14.$this_bindIcons     // Catch: java.lang.Throwable -> L24
                r7 = r4
                r4 = r2
                java.lang.String r2 = r14.$logTag     // Catch: java.lang.Throwable -> L24
                com.android.systemui.statusbar.phone.NotificationIconContainer r10 = r14.$view     // Catch: java.lang.Throwable -> L24
                r11 = r5
                kotlin.jvm.functions.Function1 r5 = r14.$notifyBindingFailures     // Catch: java.lang.Throwable -> L24
                r12 = r6
                com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore r6 = r14.$viewStore     // Catch: java.lang.Throwable -> L24
                r13 = r7
                kotlin.jvm.functions.Function3 r7 = r14.$bindIcon     // Catch: java.lang.Throwable -> L24
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Throwable -> L24
                r14.L$0 = r11     // Catch: java.lang.Throwable -> L24
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)     // Catch: java.lang.Throwable -> L24
                r14.L$1 = r11     // Catch: java.lang.Throwable -> L24
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Throwable -> L24
                r14.L$2 = r11     // Catch: java.lang.Throwable -> L24
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Throwable -> L24
                r14.L$3 = r11     // Catch: java.lang.Throwable -> L24
                r14.label = r3     // Catch: java.lang.Throwable -> L24
                r8 = r14
                r3 = r10
                java.lang.Object r0 = r0.bindIcons(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L24
                if (r0 != r9) goto Lb7
            Lb6:
                return r9
            Lb7:
                com.android.systemui.statusbar.phone.NotificationIconContainer r0 = r14.$view
                r0.detachAllIcons()
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lbf:
                com.android.systemui.statusbar.phone.NotificationIconContainer r1 = r14.$view
                r1.detachAllIcons()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3 $bindIcon;
        final /* synthetic */ StateFlow $layoutParams;
        final /* synthetic */ String $logTag;
        final /* synthetic */ Function1 $notifyBindingFailures;
        final /* synthetic */ Flow $this_bindIcons;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ IconViewStore $viewStore;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Flow flow, String str, NotificationIconContainer notificationIconContainer, StateFlow stateFlow, Function1 function1, IconViewStore iconViewStore, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_bindIcons = flow;
            this.$logTag = str;
            this.$view = notificationIconContainer;
            this.$layoutParams = stateFlow;
            this.$viewStore = iconViewStore;
            this.$notifyBindingFailures = function1;
            this.$bindIcon = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$this_bindIcons, this.$logTag, this.$view, this.$layoutParams, this.$notifyBindingFailures, this.$viewStore, this.$bindIcon, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r9v0, types: [T, com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            List list = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayMap arrayMap = new ArrayMap(0);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = new NotificationIconsViewData(list, 0, 7);
                Flow flow = this.$this_bindIcons;
                String str = this.$logTag;
                NotificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0 notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0 = new NotificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0();
                notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0.f$0 = str;
                VarHandle.storeStoreFence();
                NotificationIconContainer notificationIconContainer = this.$view;
                StateFlow stateFlow = this.$layoutParams;
                IconViewStore iconViewStore = this.$viewStore;
                Function1 function1 = this.$notifyBindingFailures;
                Function3 function3 = this.$bindIcon;
                Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0);
                NotificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1 notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1 = new NotificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1();
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$lazyTag = lazy;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$prevIcons$inlined = ref$ObjectRef;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$view$inlined = notificationIconContainer;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$layoutParams$inlined = stateFlow;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$boundViewsByNotifKey$inlined = arrayMap;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$failedBindings$inlined = linkedHashSet;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$viewStore$inlined = iconViewStore;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$notifyBindingFailures$inlined = function1;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$$this$coroutineScope$inlined = coroutineScope;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$logTag$inlined = str;
                notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$bindIcon$inlined = function3;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(linkedHashSet);
                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayMap);
                this.L$3 = SpillingKt.nullOutSpilledVariable(ref$ObjectRef);
                this.L$4 = SpillingKt.nullOutSpilledVariable(flow);
                this.L$5 = SpillingKt.nullOutSpilledVariable(notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0);
                this.L$6 = SpillingKt.nullOutSpilledVariable(lazy);
                this.I$0 = 0;
                this.label = 1;
                if (flow.collect(notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindWhileAttached$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C04711 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
            final /* synthetic */ IconViewStore $viewStore;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04711(NotificationIconContainer notificationIconContainer, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore, Continuation continuation) {
                super(2, continuation);
                this.$view = notificationIconContainer;
                this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
                this.$configuration = configurationState;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
                this.$viewStore = iconViewStore;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04711(this.$view, this.$viewModel, this.$configuration, this.$systemBarUtilsState, this.$failureTracker, this.$viewStore, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NotificationIconContainerViewBinder notificationIconContainerViewBinder = NotificationIconContainerViewBinder.INSTANCE;
                    NotificationIconContainer notificationIconContainer = this.$view;
                    NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = this.$viewModel;
                    ConfigurationState configurationState = this.$configuration;
                    SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
                    StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.$failureTracker;
                    IconViewStore iconViewStore = this.$viewStore;
                    this.label = 1;
                    if (notificationIconContainerViewBinder.bind(notificationIconContainer, notificationIconContainerAlwaysOnDisplayViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, iconViewStore, this) == coroutine_suspended) {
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
        public AnonymousClass1(NotificationIconContainer notificationIconContainer, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore, Continuation continuation) {
            super(3, continuation);
            this.$view = notificationIconContainer;
            this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
            this.$configuration = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
            this.$viewStore = iconViewStore;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.$configuration, this.$systemBarUtilsState, this.$failureTracker, this.$viewStore, (Continuation) obj3);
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
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C04711(this.$view, this.$viewModel, this.$configuration, this.$systemBarUtilsState, this.$failureTracker, this.$viewStore, null), 7);
            return Unit.INSTANCE;
        }
    }

    public static final Object access$bindAnimationsEnabled(NotificationIconContainerViewBinder notificationIconContainerViewBinder, Flow flow, NotificationIconContainer notificationIconContainer, SuspendLambda suspendLambda) {
        notificationIconContainerViewBinder.getClass();
        NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 = new NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1();
        notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1.$receiver$inlined = notificationIconContainer;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1, suspendLambda);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final DisposableHandle bindWhileAttached(NotificationIconContainer notificationIconContainer, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(notificationIconContainer, null, new AnonymousClass1(notificationIconContainer, notificationIconContainerAlwaysOnDisplayViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, iconViewStore, null), 3);
    }

    public final Object bind(int i, NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(i, notificationIconContainer, notificationIconContainerStatusBarViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, iconViewStore, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Object bindIcons(Flow flow, String str, NotificationIconContainer notificationIconContainer, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, Function1 function1, IconViewStore iconViewStore, Function3 function3, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass3(flow, str, notificationIconContainer, configurationState, systemBarUtilsState, function1, iconViewStore, function3, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Object bind(NotificationIconContainer notificationIconContainer, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass4(notificationIconContainer, notificationIconContainerAlwaysOnDisplayViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, iconViewStore, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Object bindIcons(Flow flow, String str, NotificationIconContainer notificationIconContainer, StateFlow stateFlow, Function1 function1, IconViewStore iconViewStore, Function3 function3, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass5(flow, str, notificationIconContainer, stateFlow, function1, iconViewStore, function3, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
