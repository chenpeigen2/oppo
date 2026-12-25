package com.android.systemui.bouncer.ui.binder;

import android.content.res.Resources;
import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardBouncerContainerController;
import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityContainerController$$ExternalSyntheticLambda1;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.keyguard.dagger.KeyguardBouncerComponent;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractorKt;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.BouncerShowMessageModel;
import com.android.systemui.bouncer.ui.BouncerMessageView;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardBouncerViewBinder {
    public static final KeyguardBouncerViewBinder INSTANCE = new KeyguardBouncerViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ PrimaryBouncerToDreamingTransitionViewModel $primaryBouncerToDreamingTransitionViewModel;
        final /* synthetic */ PrimaryBouncerToGoneTransitionViewModel $primaryBouncerToGoneTransitionViewModel;
        final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
        final /* synthetic */ KeyguardBouncerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C01361 extends SuspendLambda implements Function2 {
            final /* synthetic */ PrimaryBouncerToDreamingTransitionViewModel $primaryBouncerToDreamingTransitionViewModel;
            final /* synthetic */ PrimaryBouncerToGoneTransitionViewModel $primaryBouncerToGoneTransitionViewModel;
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C01371 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C01381 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

                    public /* synthetic */ C01381(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                                keyguardSecurityContainerController.setExpansion(fFloatValue);
                                if (fFloatValue == 0.0f) {
                                    keyguardSecurityContainerController.onResume(1);
                                }
                                break;
                            case 1:
                                this.$securityContainerController.setAlpha(((Number) obj).floatValue());
                                break;
                            case 2:
                                ((KeyguardSecurityContainer) this.$securityContainerController.mView).mViewMode.updatePositionByTouchX(((Number) obj).floatValue());
                                break;
                            case 3:
                                this.$securityContainerController.onStartingToHide();
                                break;
                            default:
                                this.$securityContainerController.setInteractable(((Boolean) obj).booleanValue());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01371(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01371(this.$viewModel, this.$securityContainerController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01371) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow bouncerExpansionAmount = this.$viewModel.getBouncerExpansionAmount();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        C01381 c01381 = new C01381(0);
                        c01381.$securityContainerController = keyguardSecurityContainerController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (bouncerExpansionAmount.collect(c01381, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ PrimaryBouncerToDreamingTransitionViewModel $primaryBouncerToDreamingTransitionViewModel;
                final /* synthetic */ PrimaryBouncerToGoneTransitionViewModel $primaryBouncerToGoneTransitionViewModel;
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$primaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
                    this.$primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$primaryBouncerToDreamingTransitionViewModel, this.$primaryBouncerToGoneTransitionViewModel, this.$securityContainerController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowMerge = FlowKt.merge(this.$primaryBouncerToDreamingTransitionViewModel.getBouncerAlpha(), this.$primaryBouncerToGoneTransitionViewModel.getBouncerAlpha());
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        C01371.C01381 c01381 = new C01371.C01381(i2);
                        c01381.$securityContainerController = keyguardSecurityContainerController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowMerge.collect(c01381, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$securityContainerController, continuation);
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
                        Flow keyguardPosition = this.$viewModel.getKeyguardPosition();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        C01371.C01381 c01381 = new C01371.C01381(2);
                        c01381.$securityContainerController = keyguardSecurityContainerController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (keyguardPosition.collect(c01381, this) == coroutine_suspended) {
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
            public C01361(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
                this.$primaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
                this.$primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01361 c01361 = new C01361(this.$viewModel, this.$securityContainerController, this.$primaryBouncerToDreamingTransitionViewModel, this.$primaryBouncerToGoneTransitionViewModel, continuation);
                c01361.L$0 = obj;
                return c01361;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01361) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C01371(this.$viewModel, this.$securityContainerController, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$primaryBouncerToDreamingTransitionViewModel, this.$primaryBouncerToGoneTransitionViewModel, this.$securityContainerController, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$securityContainerController, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardBouncerViewModel;
            this.$securityContainerController = keyguardSecurityContainerController;
            this.$primaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
            this.$primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$securityContainerController, this.$primaryBouncerToDreamingTransitionViewModel, this.$primaryBouncerToGoneTransitionViewModel, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C01361 c01361 = new C01361(this.$viewModel, this.$securityContainerController, this.$primaryBouncerToDreamingTransitionViewModel, this.$primaryBouncerToGoneTransitionViewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01361, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardBouncerContainerController $bouncerContainerController;
        final /* synthetic */ BouncerLogger $bouncerLogger;
        final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
        final /* synthetic */ KeyguardBouncerViewBinder$bind$delegate$1 $delegate;
        final /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
        final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
        final /* synthetic */ AuthContextPlugins $plugins;
        final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
        final /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardBouncerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardBouncerContainerController $bouncerContainerController;
            final /* synthetic */ BouncerLogger $bouncerLogger;
            final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
            final /* synthetic */ KeyguardBouncerViewBinder$bind$delegate$1 $delegate;
            final /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
            final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
            final /* synthetic */ AuthContextPlugins $plugins;
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C01391 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBouncerContainerController $bouncerContainerController;
                final /* synthetic */ BouncerLogger $bouncerLogger;
                final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                final /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
                final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                final /* synthetic */ AuthContextPlugins $plugins;
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1$3, reason: invalid class name */
                /* loaded from: classes.dex */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1$4, reason: invalid class name */
                /* loaded from: classes.dex */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ KeyguardBouncerContainerController $bouncerContainerController;
                    public /* synthetic */ BouncerLogger $bouncerLogger;
                    public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                    public /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
                    public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                    public /* synthetic */ ViewGroup $view;
                    public /* synthetic */ KeyguardBouncerViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1$4$1, reason: invalid class name and collision with other inner class name */
                    public final class C01401 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
                        public /* synthetic */ KeyguardBouncerContainerController $bouncerContainerController;
                        public /* synthetic */ BouncerLogger $bouncerLogger;
                        public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                        public /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
                        public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                        public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

                        @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
                        public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
                            BouncerLogger bouncerLogger = this.$bouncerLogger;
                            KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                            keyguardSecurityContainerController.getClass();
                            keyguardSecurityContainerController.showPrimarySecurityScreen(false);
                            this.$bouncerContainerController.handleAbnormalAlphaWithSimMode(keyguardSecurityContainerController);
                            keyguardSecurityContainerController.setInitialMessage();
                            if (this.$glanceableHubToPrimaryBouncerTransitionViewModel.willDelayAppearAnimation(keyguardSecurityContainerController.mLastOrientation == 2)) {
                                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
                                keyguardSecurityContainer.setTranslationY(0.0f);
                                keyguardSecurityContainer.setAlpha(0.0f);
                                keyguardSecurityContainer.setIsAppearAnimationDelayed(true);
                            } else {
                                keyguardSecurityContainerController.appear();
                            }
                            keyguardSecurityContainerController.onResume(1);
                            bouncerLogger.bindingBouncerMessageView();
                            BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                            KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                            BouncerMessageView bouncerMessageView = (BouncerMessageView) ((KeyguardInputView) keyguardInputViewController.mView).getBouncerMessageView();
                            if (bouncerMessageView != null) {
                                BouncerMessageViewBinder.bind(bouncerMessageView, bouncerMessageInteractor, factory, bouncerLogger);
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(kotlin.Pair r9, kotlin.coroutines.Continuation r10) {
                        /*
                            Method dump skipped, instructions count: 289
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder.AnonymousClass2.AnonymousClass1.C01391.AnonymousClass4.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01391(KeyguardBouncerViewModel keyguardBouncerViewModel, ViewGroup viewGroup, KeyguardBouncerContainerController keyguardBouncerContainerController, KeyguardSecurityContainerController keyguardSecurityContainerController, BouncerMessageInteractor bouncerMessageInteractor, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, BouncerLogger bouncerLogger, KeyguardMessageAreaController.Factory factory, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$view = viewGroup;
                    this.$bouncerContainerController = keyguardBouncerContainerController;
                    this.$securityContainerController = keyguardSecurityContainerController;
                    this.$bouncerMessageInteractor = bouncerMessageInteractor;
                    this.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
                    this.$bouncerLogger = bouncerLogger;
                    this.$messageAreaControllerFactory = factory;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01391(this.$viewModel, this.$view, this.$bouncerContainerController, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsTransitionToGoneFinished = this.$viewModel.isTransitionToGoneFinished();
                        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(this.$viewModel.isShowing(), flowIsTransitionToGoneFinished, AnonymousClass3.INSTANCE);
                        ViewGroup viewGroup = this.$view;
                        KeyguardBouncerContainerController keyguardBouncerContainerController = this.$bouncerContainerController;
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                        GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel = this.$glanceableHubToPrimaryBouncerTransitionViewModel;
                        BouncerLogger bouncerLogger = this.$bouncerLogger;
                        KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$view = viewGroup;
                        anonymousClass4.$bouncerContainerController = keyguardBouncerContainerController;
                        anonymousClass4.$securityContainerController = keyguardSecurityContainerController;
                        anonymousClass4.$viewModel = keyguardBouncerViewModel;
                        anonymousClass4.$bouncerMessageInteractor = bouncerMessageInteractor;
                        anonymousClass4.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
                        anonymousClass4.$bouncerLogger = bouncerLogger;
                        anonymousClass4.$messageAreaControllerFactory = factory;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowIsTransitionToGoneFinished);
                        this.label = 1;
                        if (flowSample.collect(anonymousClass4, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$10, reason: invalid class name */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(KeyguardBouncerViewModel keyguardBouncerViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.$viewModel, this.$view, continuation);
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
                        KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                        ViewGroup viewGroup = this.$view;
                        KeyguardBouncerViewBinder$bind$2$1$10$$ExternalSyntheticLambda0 keyguardBouncerViewBinder$bind$2$1$10$$ExternalSyntheticLambda0 = new KeyguardBouncerViewBinder$bind$2$1$10$$ExternalSyntheticLambda0();
                        keyguardBouncerViewBinder$bind$2$1$10$$ExternalSyntheticLambda0.f$0 = viewGroup;
                        VarHandle.storeStoreFence();
                        Flow flowObserveOnIsBackButtonEnabled = keyguardBouncerViewModel.observeOnIsBackButtonEnabled(keyguardBouncerViewBinder$bind$2$1$10$$ExternalSyntheticLambda0);
                        ViewGroup viewGroup2 = this.$view;
                        AnonymousClass3.C01431 c01431 = new AnonymousClass3.C01431(2);
                        c01431.$bouncerMessageInteractor = viewGroup2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowObserveOnIsBackButtonEnabled.collect(c01431, this) == coroutine_suspended) {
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

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            public final class C01412 extends SuspendLambda implements Function2 {
                final /* synthetic */ BouncerLogger $bouncerLogger;
                final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                final /* synthetic */ AuthContextPlugins $plugins;
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), Boxing.boxBoolean(((Boolean) obj3).booleanValue()));
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2$4, reason: invalid class name */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ BouncerLogger $bouncerLogger;
                    public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                    public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                    public /* synthetic */ ViewGroup $view;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2$4$1, reason: invalid class name and collision with other inner class name */
                    /* loaded from: classes6.dex */
                    public final class C01421 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
                        public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

                        @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
                        public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
                            KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                            ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).resetScale();
                            Runnable runnable = keyguardSecurityContainerController.mCancelAction;
                            if (runnable != null) {
                                runnable.run();
                            }
                            keyguardSecurityContainerController.mDismissAction = null;
                            keyguardSecurityContainerController.mCancelAction = null;
                            keyguardSecurityContainerController.reset();
                            keyguardSecurityContainerController.onPause();
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Triple triple = (Triple) obj;
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                        if (!((Boolean) triple.component3()).booleanValue()) {
                            int i = 0;
                            if (zBooleanValue && !zBooleanValue2) {
                                C01421 c01421 = new C01421();
                                c01421.$securityContainerController = keyguardSecurityContainerController;
                                VarHandle.storeStoreFence();
                                KeyguardSecurityModel.SecurityMode securityMode = keyguardSecurityContainerController.mSecurityModel.getSecurityMode(keyguardSecurityContainerController.mSelectedUserInteractor.getSelectedUserId());
                                KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController = keyguardSecurityContainerController.mSecurityViewFlipperController;
                                keyguardSecurityViewFlipperController.clearViews();
                                KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3 = keyguardSecurityContainerController.mKeyguardSecurityCallback;
                                KeyguardSecurityContainerController$$ExternalSyntheticLambda1 keyguardSecurityContainerController$$ExternalSyntheticLambda1 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(i);
                                keyguardSecurityContainerController$$ExternalSyntheticLambda1.f$0 = keyguardSecurityContainerController;
                                keyguardSecurityContainerController$$ExternalSyntheticLambda1.f$1 = c01421;
                                VarHandle.storeStoreFence();
                                keyguardSecurityViewFlipperController.getSecurityView(securityMode, anonymousClass3, keyguardSecurityContainerController$$ExternalSyntheticLambda1);
                                ((KeyguardViewMediator.AnonymousClass5) keyguardSecurityContainerController.mViewMediatorCallback).this$0.resetStateLocked();
                            } else if (!zBooleanValue && zBooleanValue2) {
                                this.$view.setVisibility(0);
                                KeyguardBouncerViewBinder keyguardBouncerViewBinder = KeyguardBouncerViewBinder.INSTANCE;
                                keyguardSecurityContainerController.getClass();
                                BouncerLogger bouncerLogger = this.$bouncerLogger;
                                BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                                KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                                keyguardBouncerViewBinder.getClass();
                                keyguardSecurityContainerController.prepareToShow();
                                KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 = new KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1();
                                keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$securityContainerController = keyguardSecurityContainerController;
                                keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$bouncerLogger = bouncerLogger;
                                keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$bouncerMessageInteractor = bouncerMessageInteractor;
                                keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$messageAreaControllerFactory = factory;
                                VarHandle.storeStoreFence();
                                KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController2 = keyguardSecurityContainerController.mSecurityViewFlipperController;
                                keyguardSecurityViewFlipperController2.clearViews();
                                KeyguardSecurityModel.SecurityMode securityMode2 = KeyguardSecurityModel.SecurityMode.SecureLockDeviceBiometricAuth;
                                keyguardSecurityContainerController.mCurrentSecurityMode = securityMode2;
                                KeyguardSecurityContainerController.AnonymousClass3 anonymousClass32 = keyguardSecurityContainerController.mKeyguardSecurityCallback;
                                KeyguardSecurityContainerController$$ExternalSyntheticLambda1 keyguardSecurityContainerController$$ExternalSyntheticLambda12 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(1);
                                keyguardSecurityContainerController$$ExternalSyntheticLambda12.f$0 = keyguardSecurityContainerController;
                                keyguardSecurityContainerController$$ExternalSyntheticLambda12.f$1 = keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1;
                                VarHandle.storeStoreFence();
                                keyguardSecurityViewFlipperController2.getSecurityView(securityMode2, anonymousClass32, keyguardSecurityContainerController$$ExternalSyntheticLambda12);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01412(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, ViewGroup viewGroup, BouncerLogger bouncerLogger, BouncerMessageInteractor bouncerMessageInteractor, KeyguardMessageAreaController.Factory factory, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                    this.$view = viewGroup;
                    this.$bouncerLogger = bouncerLogger;
                    this.$bouncerMessageInteractor = bouncerMessageInteractor;
                    this.$messageAreaControllerFactory = factory;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01412(this.$viewModel, this.$securityContainerController, this.$view, this.$bouncerLogger, this.$bouncerMessageInteractor, this.$messageAreaControllerFactory, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01412) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.$viewModel.getRequiresPrimaryAuthForSecureLockDevice(), this.$viewModel.getRequiresStrongBiometricAuthForSecureLockDevice(), this.$viewModel.isReadyToDismissSecureLockDeviceOnUnlock(), AnonymousClass3.INSTANCE);
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        ViewGroup viewGroup = this.$view;
                        BouncerLogger bouncerLogger = this.$bouncerLogger;
                        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                        KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$securityContainerController = keyguardSecurityContainerController;
                        anonymousClass4.$view = viewGroup;
                        anonymousClass4.$bouncerLogger = bouncerLogger;
                        anonymousClass4.$bouncerMessageInteractor = bouncerMessageInteractor;
                        anonymousClass4.$messageAreaControllerFactory = factory;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(anonymousClass4, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C01431 implements FlowCollector {
                    public /* synthetic */ Object $bouncerMessageInteractor;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C01431(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                if (((Boolean) obj).booleanValue()) {
                                    BouncerMessageInteractor bouncerMessageInteractor = (BouncerMessageInteractor) this.$bouncerMessageInteractor;
                                    if (bouncerMessageInteractor.isSecureLockDeviceEnabled()) {
                                        bouncerMessageInteractor.setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.pendingFaceAuthConfirmationForSecureLockDevice()), null);
                                    }
                                }
                                break;
                            case 1:
                                Pair pair = (Pair) obj;
                                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                                if (zBooleanValue) {
                                    ((BouncerMessageInteractor) this.$bouncerMessageInteractor).onSecureLockDeviceRetryAuthentication(zBooleanValue2);
                                }
                                break;
                            default:
                                ((ViewGroup) this.$bouncerMessageInteractor).setSystemUiVisibility(((Number) obj).intValue());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardBouncerViewModel keyguardBouncerViewModel, BouncerMessageInteractor bouncerMessageInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$bouncerMessageInteractor = bouncerMessageInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$bouncerMessageInteractor, continuation);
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
                        Flow showConfirmBiometricAuthButton = this.$viewModel.getShowConfirmBiometricAuthButton();
                        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                        C01431 c01431 = new C01431(0);
                        c01431.$bouncerMessageInteractor = bouncerMessageInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (showConfirmBiometricAuthButton.collect(c01431, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$4$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardBouncerViewModel keyguardBouncerViewModel, BouncerMessageInteractor bouncerMessageInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$bouncerMessageInteractor = bouncerMessageInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$bouncerMessageInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.$viewModel.getShowTryAgainButton(), this.$viewModel.getShowingError(), AnonymousClass3.INSTANCE);
                        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                        AnonymousClass3.C01431 c01431 = new AnonymousClass3.C01431(i2);
                        c01431.$bouncerMessageInteractor = bouncerMessageInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c01431, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$securityContainerController, continuation);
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
                        Flow startingToHide = this.$viewModel.getStartingToHide();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        AnonymousClass1.C01361.C01371.C01381 c01381 = new AnonymousClass1.C01361.C01371.C01381(3);
                        c01381.$securityContainerController = keyguardSecurityContainerController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (startingToHide.collect(c01381, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$securityContainerController, continuation);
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
                        Flow flowIsInteractable = this.$viewModel.isInteractable();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        AnonymousClass1.C01361.C01371.C01381 c01381 = new AnonymousClass1.C01361.C01371.C01381(4);
                        c01381.$securityContainerController = keyguardSecurityContainerController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsInteractable.collect(c01381, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$7$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C01441 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                    public /* synthetic */ KeyguardBouncerViewModel $viewModel;

                    public /* synthetic */ C01441(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).getClass();
                                this.$securityContainerController.updateResources();
                                this.$viewModel.notifyUpdateResources();
                                break;
                            default:
                                BouncerShowMessageModel bouncerShowMessageModel = (BouncerShowMessageModel) obj;
                                this.$securityContainerController.showMessage(bouncerShowMessageModel.getMessage(), bouncerShowMessageModel.getColorStateList(), true);
                                this.$viewModel.onMessageShown();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$securityContainerController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow updateResources = this.$viewModel.getUpdateResources();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                        C01441 c01441 = new C01441(0);
                        c01441.$securityContainerController = keyguardSecurityContainerController;
                        c01441.$viewModel = keyguardBouncerViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (updateResources.collect(c01441, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$securityContainerController, continuation);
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
                        Flow bouncerShowMessage = this.$viewModel.getBouncerShowMessage();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                        AnonymousClass7.C01441 c01441 = new AnonymousClass7.C01441(i2);
                        c01441.$securityContainerController = keyguardSecurityContainerController;
                        c01441.$viewModel = keyguardBouncerViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (bouncerShowMessage.collect(c01441, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$9, reason: invalid class name */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                final /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
                final /* synthetic */ KeyguardBouncerViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$9$1, reason: invalid class name and collision with other inner class name */
                public final class C01451 implements FlowCollector {
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                    public /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
                    public /* synthetic */ KeyguardBouncerViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ((Boolean) obj).getClass();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        keyguardSecurityContainerController.mKeyguardSecurityCallback.finish(this.$selectedUserInteractor.getSelectedUserId());
                        this.$viewModel.notifyKeyguardAuthenticated();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardBouncerViewModel;
                    this.$securityContainerController = keyguardSecurityContainerController;
                    this.$selectedUserInteractor = selectedUserInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.$viewModel, this.$securityContainerController, this.$selectedUserInteractor, continuation);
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
                        Flow keyguardAuthenticated = this.$viewModel.getKeyguardAuthenticated();
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        SelectedUserInteractor selectedUserInteractor = this.$selectedUserInteractor;
                        KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                        C01451 c01451 = new C01451();
                        c01451.$securityContainerController = keyguardSecurityContainerController;
                        c01451.$selectedUserInteractor = selectedUserInteractor;
                        c01451.$viewModel = keyguardBouncerViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (keyguardAuthenticated.collect(c01451, this) == coroutine_suspended) {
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
            public AnonymousClass1(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1, ViewGroup viewGroup, KeyguardBouncerContainerController keyguardBouncerContainerController, KeyguardSecurityContainerController keyguardSecurityContainerController, BouncerMessageInteractor bouncerMessageInteractor, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, BouncerLogger bouncerLogger, KeyguardMessageAreaController.Factory factory, SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$delegate = keyguardBouncerViewBinder$bind$delegate$1;
                this.$view = viewGroup;
                this.$bouncerContainerController = keyguardBouncerContainerController;
                this.$securityContainerController = keyguardSecurityContainerController;
                this.$bouncerMessageInteractor = bouncerMessageInteractor;
                this.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
                this.$bouncerLogger = bouncerLogger;
                this.$messageAreaControllerFactory = factory;
                this.$selectedUserInteractor = selectedUserInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$delegate, this.$view, this.$bouncerContainerController, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, this.$selectedUserInteractor, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$viewModel.setBouncerViewDelegate(this.$delegate);
                        Log.i("KeyguardBouncerViewBinder", "primaryBouncerShow Lifecycle CREATED");
                        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C01391(this.$viewModel, this.$view, this.$bouncerContainerController, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, null), 2);
                        BuildersKt.launch$default(coroutineScope, null, null, new C01412(this.$viewModel, this.$securityContainerController, this.$view, this.$bouncerLogger, this.$bouncerMessageInteractor, this.$messageAreaControllerFactory, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$bouncerMessageInteractor, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$bouncerMessageInteractor, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$securityContainerController, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, this.$securityContainerController, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$viewModel, this.$securityContainerController, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(this.$viewModel, this.$securityContainerController, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass9(this.$viewModel, this.$securityContainerController, this.$selectedUserInteractor, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass10(this.$viewModel, this.$view, null), 3);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    this.$viewModel.setBouncerViewDelegate(null);
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1, ViewGroup viewGroup, KeyguardBouncerContainerController keyguardBouncerContainerController, KeyguardSecurityContainerController keyguardSecurityContainerController, BouncerMessageInteractor bouncerMessageInteractor, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, BouncerLogger bouncerLogger, KeyguardMessageAreaController.Factory factory, SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardBouncerViewModel;
            this.$delegate = keyguardBouncerViewBinder$bind$delegate$1;
            this.$view = viewGroup;
            this.$bouncerContainerController = keyguardBouncerContainerController;
            this.$securityContainerController = keyguardSecurityContainerController;
            this.$bouncerMessageInteractor = bouncerMessageInteractor;
            this.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
            this.$bouncerLogger = bouncerLogger;
            this.$messageAreaControllerFactory = factory;
            this.$selectedUserInteractor = selectedUserInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$delegate, this.$view, this.$bouncerContainerController, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, this.$selectedUserInteractor, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$delegate, this.$view, this.$bouncerContainerController, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, this.$selectedUserInteractor, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

    public static final void bind(CoroutineDispatcher coroutineDispatcher, ViewGroup viewGroup, KeyguardBouncerViewModel keyguardBouncerViewModel, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, KeyguardBouncerComponent.Factory factory, KeyguardMessageAreaController.Factory factory2, BouncerMessageInteractor bouncerMessageInteractor, BouncerLogger bouncerLogger, SelectedUserInteractor selectedUserInteractor, AuthContextPlugins authContextPlugins) {
        KeyguardBouncerComponent keyguardBouncerComponentCreate = factory.create(viewGroup);
        KeyguardBouncerContainerController keyguardBouncerContainerController = keyguardBouncerComponentCreate.getKeyguardBouncerContainerController();
        keyguardBouncerContainerController.init();
        KeyguardSecurityContainerController securityContainerController = keyguardBouncerComponentCreate.getSecurityContainerController();
        securityContainerController.init();
        KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1 = new KeyguardBouncerViewBinder$bind$delegate$1();
        keyguardBouncerViewBinder$bind$delegate$1.$securityContainerController = securityContainerController;
        keyguardBouncerViewBinder$bind$delegate$1.$selectedUserInteractor = selectedUserInteractor;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new AnonymousClass1(keyguardBouncerViewModel, securityContainerController, primaryBouncerToDreamingTransitionViewModel, primaryBouncerToGoneTransitionViewModel, null), 2);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new AnonymousClass2(keyguardBouncerViewModel, keyguardBouncerViewBinder$bind$delegate$1, viewGroup, keyguardBouncerContainerController, securityContainerController, bouncerMessageInteractor, glanceableHubToPrimaryBouncerTransitionViewModel, bouncerLogger, factory2, selectedUserInteractor, null), 2);
    }
}
