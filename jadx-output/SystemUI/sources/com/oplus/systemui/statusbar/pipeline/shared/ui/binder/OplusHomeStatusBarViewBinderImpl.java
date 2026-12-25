package com.oplus.systemui.statusbar.pipeline.shared.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.core.animation.Animator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.phone.fragment.StatusBarSystemEventDefaultAnimator;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarVisibilityChangeListener;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import com.oplus.systemui.dagger.OplusHomeStatusBarComponent;
import com.oplus.systemui.seamless.FakeType;
import com.oplus.systemui.seamless.OplusFakeViewProvider;
import com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel;
import com.oplus.systemui.statusbar.seeding.CapsulePluginContainerController;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.statusbar.widget.StatClock;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHomeStatusBarViewBinderImpl implements OplusHomeStatusBarViewBinder, HomeStatusBarViewBinder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusHomeStatusBarViewBinder";
    private final Context context;
    private final HomeStatusBarComponentsRepository homeStatusBarComponentRepository;
    private final HomeStatusBarViewBinderImpl homeStatusBarViewBinder;
    private final Lazy oplusFakeViewProvider;
    private final Lazy seedlingPluginManager;
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final StatusBarWindowStatePerDisplayRepository statusBarWindowStateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Ref$ObjectRef<View> $animateStatusBarView;
        final /* synthetic */ StatClock $clockView;
        final /* synthetic */ int $displayId;
        final /* synthetic */ View $dynamicIconContent;
        final /* synthetic */ View $endSideView;
        final /* synthetic */ StatusBarSystemEventDefaultAnimator $eventAnimator;
        final /* synthetic */ View $seedlingContainer;
        final /* synthetic */ View $statusBarContent;
        final /* synthetic */ View $systemPromptView;
        final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C09651 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef<View> $animateStatusBarView;
            final /* synthetic */ StatClock $clockView;
            final /* synthetic */ int $displayId;
            final /* synthetic */ View $dynamicIconContent;
            final /* synthetic */ View $endSideView;
            final /* synthetic */ StatusBarSystemEventDefaultAnimator $eventAnimator;
            final /* synthetic */ View $seedlingContainer;
            final /* synthetic */ View $statusBarContent;
            final /* synthetic */ View $systemPromptView;
            final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09661 extends SuspendLambda implements Function2 {
                final /* synthetic */ StatClock $clockView;
                final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09661(OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, StatClock statClock, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusHomeStatusBarViewBinderImpl;
                    this.$clockView = statClock;
                    this.$viewModel = oplusHomeStatusBarViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09661(this.this$0, this.$viewModel, this.$clockView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09661) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                        StatClock statClock = this.$clockView;
                        OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel = this.$viewModel;
                        this.label = 1;
                        if (OplusHomeStatusBarViewBinderImpl.access$bindClock(oplusHomeStatusBarViewBinderImpl, oplusHomeStatusBarViewModel, statClock, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $systemPromptView;
                final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09671 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $systemPromptView;
                    public /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                    public /* synthetic */ C09671(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.this$0.homeStatusBarViewBinder.animate((View) this.$systemPromptView, (VisibilityModel) obj);
                                break;
                            default:
                                this.this$0.homeStatusBarViewBinder.animate((StatClock) this.$systemPromptView, (VisibilityModel) obj);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = oplusHomeStatusBarViewModel;
                    this.this$0 = oplusHomeStatusBarViewBinderImpl;
                    this.$systemPromptView = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.this$0, this.$systemPromptView, continuation);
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
                        Flow flowIsPromptViewVisible = this.$viewModel.isPromptViewVisible();
                        OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$systemPromptView;
                        C09671 c09671 = new C09671(0);
                        c09671.this$0 = oplusHomeStatusBarViewBinderImpl;
                        c09671.$systemPromptView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsPromptViewVisible.collect(c09671, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ int $displayId;
                final /* synthetic */ View $seedlingContainer;
                final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09681 implements FlowCollector {
                    public /* synthetic */ int $displayId;
                    public /* synthetic */ View $seedlingContainer;
                    public /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        CapsulePluginContainerController statusBarCapsuleContainerController;
                        VisibilityModel visibilityModel = (VisibilityModel) obj;
                        OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                        Object obj2 = ((Map) oplusHomeStatusBarViewBinderImpl.homeStatusBarComponentRepository.getComponentsByDisplayId().getValue()).get(Boxing.boxInt(this.$displayId));
                        OplusHomeStatusBarComponent oplusHomeStatusBarComponent = obj2 instanceof OplusHomeStatusBarComponent ? (OplusHomeStatusBarComponent) obj2 : null;
                        if (oplusHomeStatusBarComponent != null && (statusBarCapsuleContainerController = oplusHomeStatusBarComponent.getStatusBarCapsuleContainerController()) != null) {
                            statusBarCapsuleContainerController.setCapsuleFakeContainerVisibility(visibilityModel.getVisibility() == 0);
                        }
                        oplusHomeStatusBarViewBinderImpl.homeStatusBarViewBinder.animate(this.$seedlingContainer, visibilityModel);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, int i, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = oplusHomeStatusBarViewModel;
                    this.this$0 = oplusHomeStatusBarViewBinderImpl;
                    this.$displayId = i;
                    this.$seedlingContainer = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.this$0, this.$displayId, this.$seedlingContainer, continuation);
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
                        Flow flowIsSeedlingContainerVisible = this.$viewModel.isSeedlingContainerVisible();
                        OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                        int i2 = this.$displayId;
                        View view = this.$seedlingContainer;
                        C09681 c09681 = new C09681();
                        c09681.this$0 = oplusHomeStatusBarViewBinderImpl;
                        c09681.$displayId = i2;
                        c09681.$seedlingContainer = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsSeedlingContainerVisible.collect(c09681, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$4$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09691 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object this$0;

                    public /* synthetic */ C09691(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((SeedlingPluginManager) ((OplusHomeStatusBarViewBinderImpl) this.this$0).seedlingPluginManager.get()).onNotificationIconsAllowedChanged(((Boolean) obj).booleanValue());
                                break;
                            default:
                                ((View) this.this$0).setVisibility(((Boolean) obj).booleanValue() ? 0 : 4);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = oplusHomeStatusBarViewModel;
                    this.this$0 = oplusHomeStatusBarViewBinderImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.this$0, continuation);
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
                        Flow areNotificationIconsAllowed = this.$viewModel.getAreNotificationIconsAllowed();
                        OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                        C09691 c09691 = new C09691(0);
                        c09691.this$0 = oplusHomeStatusBarViewBinderImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (areNotificationIconsAllowed.collect(c09691, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $dynamicIconContent;
                final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = oplusHomeStatusBarViewModel;
                    this.$dynamicIconContent = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$dynamicIconContent, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsDynamicIconVisible = this.$viewModel.isDynamicIconVisible();
                        View view = this.$dynamicIconContent;
                        AnonymousClass4.C09691 c09691 = new AnonymousClass4.C09691(i2);
                        c09691.this$0 = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsDynamicIconVisible.collect(c09691, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$6, reason: invalid class name */
            /* loaded from: classes8.dex */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ Ref$ObjectRef<View> $animateStatusBarView;
                final /* synthetic */ View $endSideView;
                final /* synthetic */ StatusBarSystemEventDefaultAnimator $eventAnimator;
                final /* synthetic */ View $statusBarContent;
                final /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinderImpl$bind$1$1$6$1, reason: invalid class name and collision with other inner class name */
                public final class C09701 implements FlowCollector {
                    public /* synthetic */ Ref$ObjectRef $animateStatusBarView;
                    public /* synthetic */ View $endSideView;
                    public /* synthetic */ StatusBarSystemEventDefaultAnimator $eventAnimator;
                    public /* synthetic */ View $statusBarContent;
                    public /* synthetic */ OplusHomeStatusBarViewModel $viewModel;
                    public /* synthetic */ OplusHomeStatusBarViewBinderImpl this$0;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) obj;
                        Ref$ObjectRef ref$ObjectRef = this.$animateStatusBarView;
                        StatusBarWindowState statusBarWindowState = (StatusBarWindowState) this.this$0.statusBarWindowStateRepository.getWindowState().getValue();
                        StatusBarSystemEventDefaultAnimator statusBarSystemEventDefaultAnimator = this.$eventAnimator;
                        if (!statusBarSystemEventDefaultAnimator.isAnimationRunning) {
                            ref$ObjectRef.element = (statusBarWindowState == StatusBarWindowState.Hidden || statusBarWindowState == StatusBarWindowState.Hiding) ? this.$statusBarContent : this.$endSideView;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(ref$ObjectRef.element, this.$statusBarContent);
                        View view = (View) ref$ObjectRef.element;
                        OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel = this.$viewModel;
                        View view2 = this.$statusBarContent;
                        int iOrdinal = systemEventAnimationState.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 2) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                                    Log.d("SystemUi--Statusbar", "OplusHomeStatusBarViewBinder-->Start AnimatingIn to hide status bar");
                                }
                                statusBarSystemEventDefaultAnimator.onSystemEventAnimationBegin().start();
                                oplusHomeStatusBarViewModel.getHasFullscreenPrivacyIcon().setValue(Boolean.valueOf(Intrinsics.areEqual(ref$ObjectRef.element, view2)));
                            } else if (iOrdinal == 4) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                                    Log.d("SystemUi--Statusbar", "OplusHomeStatusBarViewBinder-->Start AnimatingOut to resume status bar");
                                }
                                Animator animatorOnSystemEventAnimationFinish = statusBarSystemEventDefaultAnimator.onSystemEventAnimationFinish(false);
                                if (zAreEqual) {
                                    animatorOnSystemEventAnimationFinish.setStartDelay(700L);
                                }
                                animatorOnSystemEventAnimationFinish.start();
                                if (((Boolean) oplusHomeStatusBarViewModel.getHasFullscreenPrivacyIcon().getValue()).booleanValue()) {
                                    oplusHomeStatusBarViewModel.getHasFullscreenPrivacyIcon().setValue(Boolean.FALSE);
                                }
                            }
                        } else if (view.getAlpha() == 0.0f) {
                            LogUtil.w$default(LogUtil.TAG_STATUSBAR, OplusHomeStatusBarViewBinderImpl.TAG, "animateStatusBarView.alpha == 0fAnimatingOut is uncollected or interrupted", null, 8);
                            view.setAlpha(1.0f);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, StatusBarSystemEventDefaultAnimator statusBarSystemEventDefaultAnimator, Ref$ObjectRef ref$ObjectRef, View view, View view2, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = oplusHomeStatusBarViewModel;
                    this.this$0 = oplusHomeStatusBarViewBinderImpl;
                    this.$eventAnimator = statusBarSystemEventDefaultAnimator;
                    this.$animateStatusBarView = ref$ObjectRef;
                    this.$statusBarContent = view;
                    this.$endSideView = view2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.this$0, this.$eventAnimator, this.$animateStatusBarView, this.$statusBarContent, this.$endSideView, continuation);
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
                        StateFlow animationState = this.$viewModel.getAnimationState();
                        OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl = this.this$0;
                        StatusBarSystemEventDefaultAnimator statusBarSystemEventDefaultAnimator = this.$eventAnimator;
                        Ref$ObjectRef<View> ref$ObjectRef = this.$animateStatusBarView;
                        View view = this.$statusBarContent;
                        View view2 = this.$endSideView;
                        OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel = this.$viewModel;
                        C09701 c09701 = new C09701();
                        c09701.this$0 = oplusHomeStatusBarViewBinderImpl;
                        c09701.$eventAnimator = statusBarSystemEventDefaultAnimator;
                        c09701.$animateStatusBarView = ref$ObjectRef;
                        c09701.$statusBarContent = view;
                        c09701.$endSideView = view2;
                        c09701.$viewModel = oplusHomeStatusBarViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (animationState.collect(c09701, this) == coroutine_suspended) {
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
            public C09651(int i, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, StatClock statClock, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, View view, View view2, View view3, StatusBarSystemEventDefaultAnimator statusBarSystemEventDefaultAnimator, Ref$ObjectRef ref$ObjectRef, View view4, View view5, Continuation continuation) {
                super(2, continuation);
                this.$displayId = i;
                this.this$0 = oplusHomeStatusBarViewBinderImpl;
                this.$clockView = statClock;
                this.$viewModel = oplusHomeStatusBarViewModel;
                this.$systemPromptView = view;
                this.$seedlingContainer = view2;
                this.$dynamicIconContent = view3;
                this.$eventAnimator = statusBarSystemEventDefaultAnimator;
                this.$animateStatusBarView = ref$ObjectRef;
                this.$statusBarContent = view4;
                this.$endSideView = view5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C09651 c09651 = new C09651(this.$displayId, this.this$0, this.$clockView, this.$viewModel, this.$systemPromptView, this.$seedlingContainer, this.$dynamicIconContent, this.$eventAnimator, this.$animateStatusBarView, this.$statusBarContent, this.$endSideView, continuation);
                c09651.L$0 = obj;
                return c09651;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09651) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09661(this.this$0, this.$viewModel, this.$clockView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.this$0, this.$systemPromptView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.this$0, this.$displayId, this.$seedlingContainer, null), 3);
                if (this.$displayId == 0) {
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.this$0, null), 3);
                }
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$dynamicIconContent, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, this.this$0, this.$eventAnimator, this.$animateStatusBarView, this.$statusBarContent, this.$endSideView, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, StatClock statClock, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, View view, View view2, View view3, StatusBarSystemEventDefaultAnimator statusBarSystemEventDefaultAnimator, Ref$ObjectRef ref$ObjectRef, View view4, View view5, Continuation continuation) {
            super(3, continuation);
            this.$displayId = i;
            this.this$0 = oplusHomeStatusBarViewBinderImpl;
            this.$clockView = statClock;
            this.$viewModel = oplusHomeStatusBarViewModel;
            this.$systemPromptView = view;
            this.$seedlingContainer = view2;
            this.$dynamicIconContent = view3;
            this.$eventAnimator = statusBarSystemEventDefaultAnimator;
            this.$animateStatusBarView = ref$ObjectRef;
            this.$statusBarContent = view4;
            this.$endSideView = view5;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$displayId, this.this$0, this.$clockView, this.$viewModel, this.$systemPromptView, this.$seedlingContainer, this.$dynamicIconContent, this.$eventAnimator, this.$animateStatusBarView, this.$statusBarContent, this.$endSideView, (Continuation) obj3);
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
                C09651 c09651 = new C09651(this.$displayId, this.this$0, this.$clockView, this.$viewModel, this.$systemPromptView, this.$seedlingContainer, this.$dynamicIconContent, this.$eventAnimator, this.$animateStatusBarView, this.$statusBarContent, this.$endSideView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09651, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit $r8$lambda$o2XYSmXpyMoPrvpLkuGC5y_NW4M(Ref$ObjectRef ref$ObjectRef, View view, OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, float f) {
        ((View) ref$ObjectRef.element).setAlpha(f);
        boolean zAreEqual = Intrinsics.areEqual(ref$ObjectRef.element, view);
        Lazy lazy = oplusHomeStatusBarViewBinderImpl.oplusFakeViewProvider;
        if (zAreEqual) {
            ArrayList<FakeType> fakeAlphaAnimateArray = ((OplusFakeViewProvider) lazy.get()).getFakeAlphaAnimateArray();
            int size = fakeAlphaAnimateArray.size();
            int i = 0;
            while (i < size) {
                FakeType fakeType = fakeAlphaAnimateArray.get(i);
                i++;
                FakeType fakeType2 = fakeType;
                ((OplusFakeViewProvider) oplusHomeStatusBarViewBinderImpl.oplusFakeViewProvider.get()).getSimpleFakeView(fakeType2).setAlpha(f);
                ((OplusFakeViewProvider) oplusHomeStatusBarViewBinderImpl.oplusFakeViewProvider.get()).getQsFakeView(fakeType2).setAlpha(f);
            }
        } else {
            OplusFakeViewProvider oplusFakeViewProvider = (OplusFakeViewProvider) lazy.get();
            FakeType fakeType3 = FakeType.FAKE_SYSTEM_ICON;
            oplusFakeViewProvider.getQsFakeView(fakeType3).setAlpha(f);
            ((OplusFakeViewProvider) oplusHomeStatusBarViewBinderImpl.oplusFakeViewProvider.get()).getSimpleFakeView(fakeType3).setAlpha(f);
        }
        return Unit.INSTANCE;
    }

    public OplusHomeStatusBarViewBinderImpl(int i, Context context, StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepository, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, Lazy lazy, HomeStatusBarComponentsRepository homeStatusBarComponentsRepository, ShouldShowForDisplay shouldShowForDisplay, Lazy lazy2) {
        this.context = context;
        this.statusBarWindowStateRepository = statusBarWindowStatePerDisplayRepository;
        this.homeStatusBarViewBinder = homeStatusBarViewBinderImpl;
        this.oplusFakeViewProvider = lazy;
        this.homeStatusBarComponentRepository = homeStatusBarComponentsRepository;
        this.shouldShowForDisplay = shouldShowForDisplay;
        this.seedlingPluginManager = lazy2;
    }

    public static final Object access$bindClock(OplusHomeStatusBarViewBinderImpl oplusHomeStatusBarViewBinderImpl, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, StatClock statClock, Continuation continuation) {
        statClock.setBinding(oplusHomeStatusBarViewBinderImpl.shouldShowForDisplay.getShowSeedling() ? new StatClockViewBindingImpl(oplusHomeStatusBarViewModel) : null);
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new OplusHomeStatusBarViewBinderImpl$bindClock$2(oplusHomeStatusBarViewBinderImpl, oplusHomeStatusBarViewModel, statClock, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [T, android.view.View] */
    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.binder.OplusHomeStatusBarViewBinder
    public void bind(int i, View view, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, Function1 function1, Function1 function12, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener) {
        View viewRequireViewById = view.requireViewById(R.id.prompt_view_group);
        View viewRequireViewById2 = view.requireViewById(R.id.seeding_card_container);
        View viewRequireViewById3 = view.requireViewById(R.id.dynamic_icon_content);
        View viewRequireViewById4 = view.requireViewById(R.id.status_bar_contents);
        ?? RequireViewById = view.requireViewById(R.id.status_bar_end_side_container);
        StatClock statClock = (StatClock) view.requireViewById(R.id.clock);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = RequireViewById;
        Resources resources = this.context.getResources();
        OplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0 oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0 = new OplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0();
        oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
        oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0.f$1 = viewRequireViewById4;
        oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0.f$2 = this;
        VarHandle.storeStoreFence();
        OplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda1 oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda1 = new OplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda1();
        oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(i, this, statClock, oplusHomeStatusBarViewModel, viewRequireViewById, viewRequireViewById2, viewRequireViewById3, new StatusBarSystemEventDefaultAnimator(resources, oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda0, oplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda1, false), ref$ObjectRef, viewRequireViewById4, RequireViewById, null), 3);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder
    public void bind(int i, View view, HomeStatusBarViewModel homeStatusBarViewModel, Function1 function1, Function1 function12, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener) {
        this.homeStatusBarViewBinder.bind(i, view, homeStatusBarViewModel, function1, function12, statusBarVisibilityChangeListener);
        if (homeStatusBarViewModel instanceof OplusHomeStatusBarViewModel) {
            bind(i, view, (OplusHomeStatusBarViewModel) homeStatusBarViewModel, function1, function12, statusBarVisibilityChangeListener);
        }
    }
}
