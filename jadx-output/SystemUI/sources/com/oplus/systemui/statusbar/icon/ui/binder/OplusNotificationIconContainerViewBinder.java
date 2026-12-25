package com.oplus.systemui.statusbar.icon.ui.binder;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.oplus.systemui.statusbar.icon.ui.viewmodel.OplusNotificationIconAreaViewModel;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationIconContainerViewBinder {
    public static final OplusNotificationIconContainerViewBinder INSTANCE = new OplusNotificationIconContainerViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.icon.ui.binder.OplusNotificationIconContainerViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ int $displayId;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ OplusNotificationIconAreaViewModel $oplusViewModel;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
        final /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.icon.ui.binder.OplusNotificationIconContainerViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ int $displayId;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ OplusNotificationIconAreaViewModel $oplusViewModel;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
            final /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $viewStore;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.icon.ui.binder.OplusNotificationIconContainerViewBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            final class C09022 extends SuspendLambda implements Function3 {
                final /* synthetic */ StateFlow $iconColors;
                final /* synthetic */ OplusContrastColorUtil $oplusContrastColorUtil;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09022(StateFlow stateFlow, OplusContrastColorUtil oplusContrastColorUtil, Continuation continuation) {
                    super(3, continuation);
                    this.$iconColors = stateFlow;
                    this.$oplusContrastColorUtil = oplusContrastColorUtil;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    C09022 c09022 = new C09022(this.$iconColors, this.$oplusContrastColorUtil, (Continuation) obj3);
                    c09022.L$0 = (StatusBarIconView) obj2;
                    return c09022.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        OplusNotificationIconContainerViewBinder oplusNotificationIconContainerViewBinder = OplusNotificationIconContainerViewBinder.INSTANCE;
                        StateFlow stateFlow = this.$iconColors;
                        OplusContrastColorUtil oplusContrastColorUtil = this.$oplusContrastColorUtil;
                        oplusContrastColorUtil.getClass();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(statusBarIconView);
                        this.label = 1;
                        oplusNotificationIconContainerViewBinder.getClass();
                        OplusNotificationIconContainerViewBinder$bindIconColors$$inlined$collectTracingEach$1 oplusNotificationIconContainerViewBinder$bindIconColors$$inlined$collectTracingEach$1 = new OplusNotificationIconContainerViewBinder$bindIconColors$$inlined$collectTracingEach$1();
                        oplusNotificationIconContainerViewBinder$bindIconColors$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
                        oplusNotificationIconContainerViewBinder$bindIconColors$$inlined$collectTracingEach$1.$oplusContrastColorUtil$inlined = oplusContrastColorUtil;
                        VarHandle.storeStoreFence();
                        Object objCollect = stateFlow.collect(oplusNotificationIconContainerViewBinder$bindIconColors$$inlined$collectTracingEach$1, this);
                        if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objCollect = Unit.INSTANCE;
                        }
                        if (objCollect == coroutine_suspended) {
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
            public AnonymousClass1(int i, NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, OplusNotificationIconAreaViewModel oplusNotificationIconAreaViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerViewBinder.IconViewStore iconViewStore, Continuation continuation) {
                super(2, continuation);
                this.$view = notificationIconContainer;
                this.$viewModel = notificationIconContainerStatusBarViewModel;
                this.$displayId = i;
                this.$configuration = configurationState;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$oplusViewModel = oplusNotificationIconAreaViewModel;
                this.$viewStore = iconViewStore;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                NotificationIconContainer notificationIconContainer = this.$view;
                NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel = this.$viewModel;
                int i = this.$displayId;
                ConfigurationState configurationState = this.$configuration;
                SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i, notificationIconContainer, notificationIconContainerStatusBarViewModel, this.$oplusViewModel, configurationState, systemBarUtilsState, this.$failureTracker, this.$viewStore, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0120, code lost:
            
                if (r0.bindIcons(r11, com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil.SOURCE_STATUSBAR, r13, r4, r5, r14, r3, r17) != r9) goto L28;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.icon.ui.binder.OplusNotificationIconContainerViewBinder.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.icon.ui.binder.OplusNotificationIconContainerViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C09032 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C09032(NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, NotificationIconContainer notificationIconContainer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = notificationIconContainerStatusBarViewModel;
                this.$view = notificationIconContainer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C09032(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09032) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OplusNotificationIconContainerViewBinder oplusNotificationIconContainerViewBinder = OplusNotificationIconContainerViewBinder.INSTANCE;
                    Flow animationsEnabled = this.$viewModel.getAnimationsEnabled();
                    NotificationIconContainer notificationIconContainer = this.$view;
                    this.label = 1;
                    oplusNotificationIconContainerViewBinder.getClass();
                    OplusNotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 oplusNotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 = new OplusNotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1();
                    oplusNotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1.$receiver$inlined = notificationIconContainer;
                    VarHandle.storeStoreFence();
                    Object objCollect = animationsEnabled.collect(oplusNotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1, this);
                    if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutine_suspended) {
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
        public AnonymousClass2(int i, NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, OplusNotificationIconAreaViewModel oplusNotificationIconAreaViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerViewBinder.IconViewStore iconViewStore, Continuation continuation) {
            super(2, continuation);
            this.$view = notificationIconContainer;
            this.$viewModel = notificationIconContainerStatusBarViewModel;
            this.$displayId = i;
            this.$configuration = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$oplusViewModel = oplusNotificationIconAreaViewModel;
            this.$viewStore = iconViewStore;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            NotificationIconContainer notificationIconContainer = this.$view;
            NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel = this.$viewModel;
            int i = this.$displayId;
            ConfigurationState configurationState = this.$configuration;
            SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i, notificationIconContainer, notificationIconContainerStatusBarViewModel, this.$oplusViewModel, configurationState, systemBarUtilsState, this.$failureTracker, this.$viewStore, continuation);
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
            NotificationIconContainer notificationIconContainer = this.$view;
            NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel = this.$viewModel;
            int i = this.$displayId;
            ConfigurationState configurationState = this.$configuration;
            SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(i, notificationIconContainer, notificationIconContainerStatusBarViewModel, this.$oplusViewModel, configurationState, systemBarUtilsState, this.$failureTracker, this.$viewStore, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C09032(this.$viewModel, this.$view, null), 3);
            return Unit.INSTANCE;
        }
    }

    public final Object bind(int i, NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, OplusNotificationIconAreaViewModel oplusNotificationIconAreaViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerViewBinder.IconViewStore iconViewStore, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(i, notificationIconContainer, notificationIconContainerStatusBarViewModel, oplusNotificationIconAreaViewModel, configurationState, systemBarUtilsState, statusBarIconViewBindingFailureTracker, iconViewStore, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
