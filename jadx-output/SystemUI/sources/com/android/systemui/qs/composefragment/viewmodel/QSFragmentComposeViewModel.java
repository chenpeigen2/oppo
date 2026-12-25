package com.android.systemui.qs.composefragment.viewmodel;

import android.content.res.Resources;
import android.util.IndentingPrintWriter;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.ShadeInterpolation;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.panels.domain.interactor.TileSquishinessInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.InFirstPageViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.LargeScreenHeaderHelper;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentComposeViewModel extends ExclusiveActivatable implements Dumpable {
    public static final Companion Companion = new Companion();
    private final State alphaProgress$delegate;
    private Runnable collapseExpandAccessibilityAction;
    private final State collapsedLandscapeMedia$delegate;
    private final QuickSettingsContainerViewModel containerViewModel;
    private final State expansionState$delegate;
    private final FalsingInteractor falsingInteractor;
    private final FooterActionsController footerActionsController;
    private final FooterActionsViewModel footerActionsViewModel;
    private final State forceQs$delegate;
    private final MutableIntState heightOverride$delegate;
    private final Hydrator hydrator;
    private final InFirstPageViewModel inFirstPageViewModel;
    private final State isBypassEnabled$delegate;
    private final State isEditing$delegate;
    private final State isInBouncerTransit$delegate;
    private final MutableState isInSplitShade$delegate;
    private final State isNotTransitioning$delegate;
    private final MutableState isPanelExpanded$delegate;
    private final State isQsEnabled$delegate;
    private final MutableState isQsExpanded$delegate;
    private final State isQsFullyCollapsed$delegate;
    private final State isQsFullyExpanded$delegate;
    private final MutableState isQsVisible$delegate;
    private final MutableState isSmallScreen$delegate;
    private final MutableState isStackScrollerOverscrolling$delegate;
    private final MutableState isTransitioningToFullShade$delegate;
    private final LargeScreenHeaderHelper largeScreenHeaderHelper;
    private final LargeScreenShadeInterpolator largeScreenShadeInterpolator;
    private final LifecycleCoroutineScope lifecycleScope;
    private final MutableFloatState lockscreenToShadeProgress$delegate;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final State mediaSquishiness$delegate;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final MutableIntState overScrollAmount$delegate;
    private final MutableFloatState panelExpansionFraction$delegate;
    private final MutableFloatState proposedTranslation$delegate;
    private final State qqsBottomPadding$delegate;
    private final State qqsHeaderHeight$delegate;
    private final MutableIntState qqsHeight$delegate;
    private final MediaHost qqsMediaHost;
    private final MediaInRowInLandscapeViewModel qqsMediaInRowViewModel;
    private final MediaUiBehavior qqsMediaUiBehavior;
    private final State qqsMediaVisible$delegate;
    private final MutableFloatState qsExpansion$delegate;
    private final MediaHost qsMediaHost;
    private final MediaInRowInLandscapeViewModel qsMediaInRowViewModel;
    private final MediaUiBehavior qsMediaUiBehavior;
    private final State qsMediaVisible$delegate;
    private final MutableIntState qsScrollHeight$delegate;
    private final QuickQuickSettingsViewModel quickQuickSettingsViewModel;
    private final Resources resources;
    private final State shouldApplySquishinessToMedia$delegate;
    private final MutableState shouldUpdateSquishinessOnMedia$delegate;
    private final State showCollapsedOnKeyguard$delegate;
    private final MutableFloatState squishinessFraction$delegate;
    private final TileSquishinessInteractor squishinessInteractor;
    private final State statusBarState$delegate;
    private final SysuiStatusBarStateController sysuiStatusBarStateController;
    private final TableLogBuffer tableLogBuffer;
    private final UiEventLogger uiEventLogger;
    public final boolean usingMedia;
    private final State viewAlpha$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        QSFragmentComposeViewModel create(LifecycleCoroutineScope lifecycleCoroutineScope);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QSExpansionState {
        public final float progress;

        public QSExpansionState(float f) {
            this.progress = f;
        }

        public final QSExpansionState copy(float f) {
            return new QSExpansionState(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QSExpansionState) && Float.compare(this.progress, ((QSExpansionState) obj).progress) == 0;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final int hashCode() {
            return Float.hashCode(this.progress);
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.progress, "QSExpansionState(progress=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                    this.label = 1;
                    qSFragmentComposeViewModel.getClass();
                    QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(2);
                    qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                    QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(4);
                    qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this);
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03392 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03392(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03392(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03392) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                    this.label = 1;
                    qSFragmentComposeViewModel.getClass();
                    QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(0);
                    qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                    QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(3);
                    qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this);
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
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
                    QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                    this.label = 1;
                    qSFragmentComposeViewModel.getClass();
                    QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(3);
                    qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                    QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(0);
                    qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this);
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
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
                    QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                    this.label = 1;
                    qSFragmentComposeViewModel.getClass();
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2(qSFragmentComposeViewModel, null), this);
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
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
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
                    Hydrator hydrator = this.this$0.hydrator;
                    this.label = 1;
                    if (hydrator.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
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
                    QuickSettingsContainerViewModel containerViewModel = this.this$0.getContainerViewModel();
                    this.label = 1;
                    if (containerViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.this$0, continuation);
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
                    QuickQuickSettingsViewModel quickQuickSettingsViewModel = this.this$0.getQuickQuickSettingsViewModel();
                    this.label = 1;
                    if (quickQuickSettingsViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$8, reason: invalid class name */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.qqsMediaInRowViewModel;
                    this.label = 1;
                    if (mediaInRowInLandscapeViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$9, reason: invalid class name */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass9(this.this$0, continuation);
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
                    MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.qsMediaInRowViewModel;
                    this.label = 1;
                    if (mediaInRowInLandscapeViewModel.activate(this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = QSFragmentComposeViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(QSFragmentComposeViewModel.this, null), 7);
            QSFragmentComposeViewModel qSFragmentComposeViewModel = QSFragmentComposeViewModel.this;
            if (qSFragmentComposeViewModel.usingMedia) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03392(qSFragmentComposeViewModel, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(QSFragmentComposeViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(QSFragmentComposeViewModel.this, null), 7);
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(QSFragmentComposeViewModel.this, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(QSFragmentComposeViewModel.this, null), 7);
        }
    }

    /* renamed from: $r8$lambda$A3b5Pbihr1218tUBXV0A-XefM44, reason: not valid java name */
    public static boolean m6405$r8$lambda$A3b5Pbihr1218tUBXV0AXefM44(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        return (qSFragmentComposeViewModel.isQsExpanded() || qSFragmentComposeViewModel.isStackScrollerOverscrolling()) && qSFragmentComposeViewModel.getStatusBarState() == 1 && !qSFragmentComposeViewModel.getShowCollapsedOnKeyguard();
    }

    public static boolean $r8$lambda$R1jP8q8SW_r0NrGC8CNwI7L8ob4(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        if (((Boolean) qSFragmentComposeViewModel.isBypassEnabled$delegate.getValue()).booleanValue()) {
            return true;
        }
        return qSFragmentComposeViewModel.isTransitioningToFullShade$1() && !qSFragmentComposeViewModel.isInSplitShade();
    }

    /* renamed from: $r8$lambda$WFC_DX4AgjDdznpe-r1kawrkRgw, reason: not valid java name */
    public static float m6406$r8$lambda$WFC_DX4AgjDdznper1kawrkRgw(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        return ((Boolean) qSFragmentComposeViewModel.isInBouncerTransit$delegate.getValue()).booleanValue() ? BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(qSFragmentComposeViewModel.getAlphaProgress()) : qSFragmentComposeViewModel.getStatusBarState() == 1 ? qSFragmentComposeViewModel.getAlphaProgress() : qSFragmentComposeViewModel.isSmallScreen$1() ? ShadeInterpolation.getContentAlpha(qSFragmentComposeViewModel.getAlphaProgress()) : qSFragmentComposeViewModel.largeScreenShadeInterpolator.getQsAlpha(qSFragmentComposeViewModel.getAlphaProgress());
    }

    public static float $r8$lambda$YZ8jJMGqCoDthv0apiIbRdumOSw(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        if (qSFragmentComposeViewModel.getShouldApplySquishinessToMedia()) {
            return qSFragmentComposeViewModel.getSquishinessFraction();
        }
        return 1.0f;
    }

    public static boolean $r8$lambda$iSU54mBMqGkTtmlId61wlSw0dHw(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        return qSFragmentComposeViewModel.getViewTranslationY() == 0.0f && qSFragmentComposeViewModel.getViewAlpha() == 1.0f && qSFragmentComposeViewModel.getConstrainedSquishinessFraction() == 1.0f;
    }

    public static QSExpansionState $r8$lambda$oQgsJgh7xcR5a64potqhAi9kKwM(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        if (qSFragmentComposeViewModel.getForceQs()) {
            return new QSExpansionState(1.0f);
        }
        float fCoerceIn = 0.0f;
        if (!qSFragmentComposeViewModel.isStackScrollerOverscrolling()) {
            float qsExpansion = qSFragmentComposeViewModel.getQsExpansion();
            if (qSFragmentComposeViewModel.isQsExpanded() && qSFragmentComposeViewModel.getPanelExpansionFraction() >= 1.0f && qSFragmentComposeViewModel.getSquishinessFraction() >= 1.0f) {
                fCoerceIn = 1.0E-6f;
            }
            fCoerceIn = RangesKt___RangesKt.coerceIn(qsExpansion, fCoerceIn, 1.0f);
        }
        return new QSExpansionState(fCoerceIn);
    }

    public static boolean $r8$lambda$t_Na7XuJF3e4HViPsbGkprYGMF0(QSFragmentComposeViewModel qSFragmentComposeViewModel) {
        return qSFragmentComposeViewModel.getQsExpansion() <= 0.0f;
    }

    public QSFragmentComposeViewModel(QuickSettingsContainerViewModel.Factory factory, Resources resources, QuickQuickSettingsViewModel.Factory factory2, FooterActionsViewModel.Factory factory3, FooterActionsController footerActionsController, SysuiStatusBarStateController sysuiStatusBarStateController, DeviceEntryBypassInteractor deviceEntryBypassInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, LargeScreenShadeInterpolator largeScreenShadeInterpolator, ConfigurationInteractor configurationInteractor, LargeScreenHeaderHelper largeScreenHeaderHelper, TileSquishinessInteractor tileSquishinessInteractor, FalsingInteractor falsingInteractor, InFirstPageViewModel inFirstPageViewModel, TableLogBuffer tableLogBuffer, MediaInRowInLandscapeViewModel.Factory factory4, MediaHost mediaHost, MediaHost mediaHost2, boolean z, UiEventLogger uiEventLogger, LifecycleCoroutineScope lifecycleCoroutineScope, MediaCarouselInteractor mediaCarouselInteractor, MediaViewModel.Factory factory5, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        this.resources = resources;
        this.footerActionsController = footerActionsController;
        this.sysuiStatusBarStateController = sysuiStatusBarStateController;
        this.largeScreenShadeInterpolator = largeScreenShadeInterpolator;
        this.largeScreenHeaderHelper = largeScreenHeaderHelper;
        this.squishinessInteractor = tileSquishinessInteractor;
        this.falsingInteractor = falsingInteractor;
        this.inFirstPageViewModel = inFirstPageViewModel;
        this.tableLogBuffer = tableLogBuffer;
        this.qqsMediaHost = mediaHost;
        this.qsMediaHost = mediaHost2;
        this.usingMedia = z;
        this.uiEventLogger = uiEventLogger;
        this.lifecycleScope = lifecycleCoroutineScope;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.mediaViewModelFactory = factory5;
        int i = 1;
        QuickSettingsContainerViewModel quickSettingsContainerViewModelCreate = factory.create(true);
        this.containerViewModel = quickSettingsContainerViewModelCreate;
        this.quickQuickSettingsViewModel = factory2.create();
        MediaUiBehavior mediaUiBehavior = new MediaUiBehavior(false, false, MediaCarouselVisibility.WhenNotEmpty, null, 10);
        this.qsMediaUiBehavior = mediaUiBehavior;
        MediaUiBehavior mediaUiBehavior2 = new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
        this.qqsMediaUiBehavior = mediaUiBehavior2;
        this.qqsMediaInRowViewModel = factory4.create(1, mediaUiBehavior2);
        this.qsMediaInRowViewModel = factory4.create(0, mediaUiBehavior);
        Hydrator hydrator = new Hydrator("QSFragmentComposeViewModel.hydrator", tableLogBuffer);
        this.hydrator = hydrator;
        FooterActionsViewModel footerActionsViewModelCreate = factory3.create(lifecycleCoroutineScope);
        CoroutineTracingKt.launchTraced$default(lifecycleCoroutineScope, null, null, null, new QSFragmentComposeViewModel$footerActionsViewModel$1$1(this, null), 7);
        this.footerActionsViewModel = footerActionsViewModelCreate;
        Boolean bool = Boolean.FALSE;
        this.isQsExpanded$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isQsVisible$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.qsExpansion$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(-1.0f);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(4);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isQsFullyCollapsed$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
        this.panelExpansionFraction$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.squishinessFraction$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
        Flow onAnyConfigurationChange = configurationInteractor.getOnAnyConfigurationChange();
        QSFragmentComposeViewModel$special$$inlined$map$1 qSFragmentComposeViewModel$special$$inlined$map$1 = new QSFragmentComposeViewModel$special$$inlined$map$1(0);
        qSFragmentComposeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
        qSFragmentComposeViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.qqsHeaderHeight$delegate = hydrator.hydratedStateOf("qqsHeaderHeight", 0, qSFragmentComposeViewModel$special$$inlined$map$1);
        this.qqsBottomPadding$delegate = hydrator.hydratedStateOf("qqsBottomPadding", Integer.valueOf(resources.getDimensionPixelSize(R.dimen.qqs_layout_padding_bottom)), configurationInteractor.dimensionPixelSize(R.dimen.qqs_layout_padding_bottom));
        this.qqsHeight$delegate = SnapshotIntStateKt.mutableIntStateOf(1);
        this.qsScrollHeight$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.isStackScrollerOverscrolling$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.proposedTranslation$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        Boolean boolValueOf = Boolean.valueOf(((DisableFlagsModel) shadeStatusBarComponentsInteractor.getDisableFlags().getValue()).isQuickSettingsEnabled());
        StateFlow disableFlags = shadeStatusBarComponentsInteractor.getDisableFlags();
        QSFragmentComposeViewModel$special$$inlined$map$2 qSFragmentComposeViewModel$special$$inlined$map$2 = new QSFragmentComposeViewModel$special$$inlined$map$2();
        qSFragmentComposeViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = disableFlags;
        VarHandle.storeStoreFence();
        this.isQsEnabled$delegate = hydrator.hydratedStateOf("isQsEnabled", boolValueOf, qSFragmentComposeViewModel$special$$inlined$map$2);
        this.isInSplitShade$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isTransitioningToFullShade$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.lockscreenToShadeProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.isSmallScreen$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.heightOverride$delegate = SnapshotIntStateKt.mutableIntStateOf(-1);
        this.isPanelExpanded$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda02 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(5);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.expansionState$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda02);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda03 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(6);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.isQsFullyExpanded$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda03);
        this.overScrollAmount$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda04 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(7);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewAlpha$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda04);
        this.qqsMediaVisible$delegate = hydrator.hydratedStateOf("qqsMediaVisible", Boolean.valueOf(z), z ? FlowKt.onStart(FlowKt.callbackFlow(new QSFragmentComposeViewModelKt$mediaHostVisible$2(mediaHost, null)), new QSFragmentComposeViewModelKt$mediaHostVisible$3(mediaHost, null)) : FlowKt.flowOf(bool));
        this.qsMediaVisible$delegate = hydrator.hydratedStateOf("qsMediaVisible", Boolean.valueOf(z), z ? FlowKt.onStart(FlowKt.callbackFlow(new QSFragmentComposeViewModelKt$mediaHostVisible$2(mediaHost2, null)), new QSFragmentComposeViewModelKt$mediaHostVisible$3(mediaHost2, null)) : FlowKt.flowOf(bool));
        this.shouldUpdateSquishinessOnMedia$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isEditing$delegate = hydrator.hydratedStateOf("isEditing", quickSettingsContainerViewModelCreate.getEditModeViewModel().isEditing());
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda05 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(8);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.isNotTransitioning$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda05);
        Boolean boolValueOf2 = Boolean.valueOf(resources.getBoolean(R.bool.config_quickSettingsMediaLandscapeCollapsed));
        Flow flowOnStart = FlowKt.onStart(configurationInteractor.getOnAnyConfigurationChange(), new QSFragmentComposeViewModel$special$$inlined$emitOnStart$1(2, null));
        QSFragmentComposeViewModel$special$$inlined$map$1 qSFragmentComposeViewModel$special$$inlined$map$12 = new QSFragmentComposeViewModel$special$$inlined$map$1(i);
        qSFragmentComposeViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowOnStart;
        qSFragmentComposeViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.collapsedLandscapeMedia$delegate = hydrator.hydratedStateOf("collapsedLandscapeMedia", boolValueOf2, qSFragmentComposeViewModel$special$$inlined$map$12);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda06 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(9);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldApplySquishinessToMedia$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda06);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda07 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(10);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.mediaSquishiness$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda07);
        this.statusBarState$delegate = hydrator.hydratedStateOf(OplusNotificationCommercializeControl.KEY_STATUS_BAR_STATE, Integer.valueOf(sysuiStatusBarStateController.getState()), FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new QSFragmentComposeViewModel$statusBarState$2(this, null)), new QSFragmentComposeViewModel$statusBarState$3(this, null)));
        this.isBypassEnabled$delegate = hydrator.hydratedStateOf("isBypassEnabled", deviceEntryBypassInteractor.isBypassEnabled());
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda08 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(11);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        this.showCollapsedOnKeyguard$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda08);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda09 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(12);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        this.forceQs$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda09);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda010 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(i);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        this.alphaProgress$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda010);
        Edge.Companion companion = Edge.Companion;
        this.isInBouncerTransit$delegate = hydrator.hydratedStateOf("isInBouncerTransit", bool, keyguardTransitionInteractor.isInTransition(companion.create((KeyguardState) null, Overlays.Bouncer), Edge.Companion.create$default(companion, null, KeyguardState.PRIMARY_BOUNCER, 1)));
    }

    private final float getAlphaProgress() {
        return ((Number) this.alphaProgress$delegate.getValue()).floatValue();
    }

    private final boolean getCollapsedLandscapeMedia() {
        return ((Boolean) this.collapsedLandscapeMedia$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getConstrainedSquishinessFraction() {
        return RangesKt___RangesKt.coerceIn((getSquishinessFraction() * 0.9f) + 0.1f, 0.0f, 1.0f);
    }

    private final boolean getForceQs() {
        return ((Boolean) this.forceQs$delegate.getValue()).booleanValue();
    }

    private final float getHeaderTranslation() {
        if (isTransitioningToFullShade$1()) {
            return 0.0f;
        }
        return getProposedTranslation();
    }

    private final boolean getInFirstPage() {
        return this.inFirstPageViewModel.getInFirstPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getMediaSquishiness() {
        return ((Number) this.mediaSquishiness$delegate.getValue()).floatValue();
    }

    private final boolean getMediaSuddenlyAppearingInLandscape() {
        return !getQqsMediaInRow() && getQsMediaInRow();
    }

    private final boolean getOnKeyguardAndExpanded() {
        return getStatusBarState() == 1 && !getShowCollapsedOnKeyguard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getQqsMediaExpansion() {
        return (getQqsMediaInRow() && getCollapsedLandscapeMedia()) ? 0.0f : 1.0f;
    }

    private final float getQsExpansion() {
        return this.qsExpansion$delegate.getFloatValue();
    }

    private final boolean getShouldApplySquishinessToMedia() {
        return ((Boolean) this.shouldApplySquishinessToMedia$delegate.getValue()).booleanValue();
    }

    private final boolean getShowCollapsedOnKeyguard() {
        return ((Boolean) this.showCollapsedOnKeyguard$delegate.getValue()).booleanValue();
    }

    private final float getTranslationScaleY() {
        return (getQsExpansion() - 1.0f) * (isInSplitShade() ? 1.0f : 0.1f);
    }

    private final void setQsExpansion(float f) {
        ((SnapshotMutableFloatStateImpl) this.qsExpansion$delegate).setFloatValue(f);
    }

    public final void applyNewQsScrollerBounds(float f, float f2, float f3, float f4) {
        if (this.usingMedia) {
            this.qsMediaHost.getCurrentClipping().set((int) f, (int) f2, (int) f3, (int) f4);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append("Quick Settings state").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSExpanded", Boolean.valueOf(isQsExpanded()));
            Boolean bool = (Boolean) this.isQsVisible$delegate.getValue();
            bool.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSVisible", bool);
            Boolean bool2 = (Boolean) this.isPanelExpanded$delegate.getValue();
            bool2.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isPanelExpanded", bool2);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSVisibleAndAnyShadeExpanded", Boolean.valueOf(isQsVisibleAndAnyShadeExpanded()));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSEnabled", Boolean.valueOf(isQsEnabled()));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isCustomizing", this.containerViewModel.getEditModeViewModel().isEditing().getValue());
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "inFirstPage", Boolean.valueOf(getInFirstPage()));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isBrightnessSliderVisible", Boolean.valueOf(this.containerViewModel.isBrightnessSliderVisible()));
            indentingPrintWriterAsIndenting.decreaseIndent();
            indentingPrintWriterAsIndenting.append("Expansion state").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsExpansion", Float.valueOf(getQsExpansion()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "panelExpansionFraction", Float.valueOf(getPanelExpansionFraction()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "squishinessFraction", Float.valueOf(getSquishinessFraction()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "proposedTranslation", Float.valueOf(getProposedTranslation()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "expansionState", getExpansionState());
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "forceQS", Boolean.valueOf(getForceQs()));
                indentingPrintWriterAsIndenting.append("Derived values").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                indentingPrintWriterAsIndenting.increaseIndent();
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "headerTranslation", Float.valueOf(getHeaderTranslation()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "translationScaleY", Float.valueOf(getTranslationScaleY()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "viewTranslationY", Float.valueOf(getViewTranslationY()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsScrollTranslationY", Float.valueOf(getQsScrollTranslationY()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "viewAlpha", Float.valueOf(getViewAlpha()));
                indentingPrintWriterAsIndenting.decreaseIndent();
                indentingPrintWriterAsIndenting.decreaseIndent();
                indentingPrintWriterAsIndenting.append("Shade state").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                indentingPrintWriterAsIndenting.increaseIndent();
                try {
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "stackOverscrolling", Boolean.valueOf(isStackScrollerOverscrolling()));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "overscrollAmount", Integer.valueOf(getOverScrollAmount()));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, OplusNotificationCommercializeControl.KEY_STATUS_BAR_STATE, StatusBarState.toString(getStatusBarState()));
                    boolean z = true;
                    if (getStatusBarState() != 1) {
                        z = false;
                    }
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isKeyguardState", Boolean.valueOf(z));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isSmallScreen", Boolean.valueOf(isSmallScreen$1()));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "heightOverride", getHeightOverride() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsHeaderHeight", getQqsHeaderHeight() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsBottomPadding", getQqsBottomPadding() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isSplitShade", Boolean.valueOf(isInSplitShade()));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "showCollapsedOnKeyguard", Boolean.valueOf(getShowCollapsedOnKeyguard()));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsHeight", getQqsHeight() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsScrollHeight", getQsScrollHeight() + "px");
                    indentingPrintWriterAsIndenting.decreaseIndent();
                    indentingPrintWriterAsIndenting.append("Media").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                    indentingPrintWriterAsIndenting.increaseIndent();
                    try {
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsMediaVisible", Boolean.valueOf(getQqsMediaVisible()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsMediaInRow", Boolean.valueOf(getQqsMediaInRow()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsMediaVisible", Boolean.valueOf(getQsMediaVisible()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsMediaInRow", Boolean.valueOf(getQsMediaInRow()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "collapsedLandscapeMedia", Boolean.valueOf(getCollapsedLandscapeMedia()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsMediaExpansion", Float.valueOf(getQqsMediaExpansion()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "shouldUpdateSquishinessOnMedia", Boolean.valueOf(getShouldUpdateSquishinessOnMedia()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "mediaSquishiness", Float.valueOf(getMediaSquishiness()));
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        } finally {
        }
    }

    public final void emitMotionEventForFalsingSwipeNested() {
        this.falsingInteractor.isFalseTouch(17);
    }

    public final boolean getAnimateTilesExpansion() {
        return getInFirstPage() && !getMediaSuddenlyAppearingInLandscape();
    }

    public final Runnable getCollapseExpandAccessibilityAction() {
        return this.collapseExpandAccessibilityAction;
    }

    public final QuickSettingsContainerViewModel getContainerViewModel() {
        return this.containerViewModel;
    }

    public final QSExpansionState getExpansionState() {
        return (QSExpansionState) this.expansionState$delegate.getValue();
    }

    public final FooterActionsViewModel getFooterActionsViewModel() {
        return this.footerActionsViewModel;
    }

    public final int getHeightDiff() {
        return getQqsBottomPadding() + (getQsScrollHeight() - getQqsHeight());
    }

    public final int getHeightOverride() {
        return ((SnapshotMutableIntStateImpl) this.heightOverride$delegate).getIntValue();
    }

    public final float getLockscreenToShadeProgress() {
        return this.lockscreenToShadeProgress$delegate.getFloatValue();
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }

    public final int getOverScrollAmount() {
        return ((SnapshotMutableIntStateImpl) this.overScrollAmount$delegate).getIntValue();
    }

    public final float getPanelExpansionFraction() {
        return this.panelExpansionFraction$delegate.getFloatValue();
    }

    public final float getProposedTranslation() {
        return this.proposedTranslation$delegate.getFloatValue();
    }

    public final int getQqsBottomPadding() {
        return ((Number) this.qqsBottomPadding$delegate.getValue()).intValue();
    }

    public final int getQqsHeaderHeight() {
        return ((Number) this.qqsHeaderHeight$delegate.getValue()).intValue();
    }

    public final int getQqsHeight() {
        return ((SnapshotMutableIntStateImpl) this.qqsHeight$delegate).getIntValue();
    }

    public final MediaHost getQqsMediaHost() {
        return this.qqsMediaHost;
    }

    public final boolean getQqsMediaInRow() {
        return this.qqsMediaInRowViewModel.getShouldMediaShowInRow();
    }

    public final MediaUiBehavior getQqsMediaUiBehavior() {
        return this.qqsMediaUiBehavior;
    }

    public final boolean getQqsMediaVisible() {
        return ((Boolean) this.qqsMediaVisible$delegate.getValue()).booleanValue();
    }

    public final MediaHost getQsMediaHost() {
        return this.qsMediaHost;
    }

    public final boolean getQsMediaInRow() {
        return this.qsMediaInRowViewModel.getShouldMediaShowInRow();
    }

    public final MediaUiBehavior getQsMediaUiBehavior() {
        return this.qsMediaUiBehavior;
    }

    public final boolean getQsMediaVisible() {
        return ((Boolean) this.qsMediaVisible$delegate.getValue()).booleanValue();
    }

    public final int getQsScrollHeight() {
        return ((SnapshotMutableIntStateImpl) this.qsScrollHeight$delegate).getIntValue();
    }

    public final float getQsScrollTranslationY() {
        float translationScaleY = getTranslationScaleY() * getHeightDiff();
        if (getOnKeyguardAndExpanded()) {
            return translationScaleY;
        }
        return 0.0f;
    }

    public final QuickQuickSettingsViewModel getQuickQuickSettingsViewModel() {
        return this.quickQuickSettingsViewModel;
    }

    public final boolean getShouldUpdateSquishinessOnMedia() {
        return ((Boolean) this.shouldUpdateSquishinessOnMedia$delegate.getValue()).booleanValue();
    }

    public final boolean getShowingMirror() {
        return this.containerViewModel.getBrightnessSliderViewModel().getShowMirror();
    }

    public final float getSquishinessFraction() {
        return this.squishinessFraction$delegate.getFloatValue();
    }

    public final int getStatusBarState() {
        return ((Number) this.statusBarState$delegate.getValue()).intValue();
    }

    public final float getViewAlpha() {
        return ((Number) this.viewAlpha$delegate.getValue()).floatValue();
    }

    public final float getViewTranslationY() {
        return getOverScrollAmount() != 0 ? getOverScrollAmount() : getOnKeyguardAndExpanded() ? getTranslationScaleY() * getQqsHeight() : getHeaderTranslation();
    }

    public final boolean isBrightnessSliderVisible() {
        return this.containerViewModel.isBrightnessSliderVisible();
    }

    public final boolean isEditing() {
        return ((Boolean) this.isEditing$delegate.getValue()).booleanValue();
    }

    public final boolean isInSplitShade() {
        return ((Boolean) this.isInSplitShade$delegate.getValue()).booleanValue();
    }

    public final boolean isNotTransitioning() {
        return ((Boolean) this.isNotTransitioning$delegate.getValue()).booleanValue();
    }

    public final boolean isQsEnabled() {
        return ((Boolean) this.isQsEnabled$delegate.getValue()).booleanValue();
    }

    public final boolean isQsExpanded() {
        return ((Boolean) this.isQsExpanded$delegate.getValue()).booleanValue();
    }

    public final boolean isQsFullyCollapsed() {
        return ((Boolean) this.isQsFullyCollapsed$delegate.getValue()).booleanValue();
    }

    public final boolean isQsFullyExpanded() {
        return ((Boolean) this.isQsFullyExpanded$delegate.getValue()).booleanValue();
    }

    public final boolean isQsVisibleAndAnyShadeExpanded() {
        return ((Boolean) this.isPanelExpanded$delegate.getValue()).booleanValue() && ((Boolean) this.isQsVisible$delegate.getValue()).booleanValue();
    }

    public final boolean isSmallScreen$1() {
        return ((Boolean) this.isSmallScreen$delegate.getValue()).booleanValue();
    }

    public final boolean isStackScrollerOverscrolling() {
        return ((Boolean) this.isStackScrollerOverscrolling$delegate.getValue()).booleanValue();
    }

    public final boolean isTransitioningToFullShade$1() {
        return ((Boolean) this.isTransitioningToFullShade$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        MediaHost mediaHost = this.qqsMediaHost;
        mediaHost.setExpansion(getQqsMediaExpansion());
        mediaHost.setShowsOnlyActiveMedia(true);
        mediaHost.init(1);
        MediaHost mediaHost2 = this.qsMediaHost;
        mediaHost2.setExpansion(1.0f);
        mediaHost2.setShowsOnlyActiveMedia(false);
        mediaHost2.init(0);
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onMediaSwipeToDismiss() {
        this.mediaCarouselInteractor.onSwipeToDismiss();
    }

    public final void onQQSOpen() {
        this.uiEventLogger.log(QSEvent.QQS_PANEL_EXPANDED);
    }

    public final void onQSOpen() {
        this.uiEventLogger.log(QSEvent.QS_PANEL_EXPANDED);
    }

    public final void setCollapseExpandAccessibilityAction(Runnable runnable) {
        this.collapseExpandAccessibilityAction = runnable;
    }

    public final void setHeightOverride(int i) {
        ((SnapshotMutableIntStateImpl) this.heightOverride$delegate).setIntValue(i);
    }

    public final void setInSplitShade(boolean z) {
        this.isInSplitShade$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setLockscreenToShadeProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.lockscreenToShadeProgress$delegate).setFloatValue(f);
    }

    public final void setOverScrollAmount(int i) {
        ((SnapshotMutableIntStateImpl) this.overScrollAmount$delegate).setIntValue(i);
    }

    public final void setPanelExpanded(boolean z) {
        this.isPanelExpanded$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setPanelExpansionFraction(float f) {
        ((SnapshotMutableFloatStateImpl) this.panelExpansionFraction$delegate).setFloatValue(f);
    }

    public final void setProposedTranslation(float f) {
        ((SnapshotMutableFloatStateImpl) this.proposedTranslation$delegate).setFloatValue(f);
    }

    public final void setQqsHeight(int i) {
        ((SnapshotMutableIntStateImpl) this.qqsHeight$delegate).setIntValue(i);
    }

    public final void setQsExpanded(boolean z) {
        this.isQsExpanded$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setQsExpansionValue(float f) {
        if (f < 0.0f) {
            setQsExpansion(-1.0f);
        } else {
            setQsExpansion(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
        }
    }

    public final void setQsScrollHeight(int i) {
        ((SnapshotMutableIntStateImpl) this.qsScrollHeight$delegate).setIntValue(i);
    }

    public final void setQsVisible(boolean z) {
        this.isQsVisible$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setShouldUpdateSquishinessOnMedia(boolean z) {
        this.shouldUpdateSquishinessOnMedia$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setSmallScreen(boolean z) {
        this.isSmallScreen$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setSquishinessFraction(float f) {
        ((SnapshotMutableFloatStateImpl) this.squishinessFraction$delegate).setFloatValue(f);
    }

    public final void setStackScrollerOverscrolling(boolean z) {
        this.isStackScrollerOverscrolling$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setTransitioningToFullShade(boolean z) {
        this.isTransitioningToFullShade$delegate.setValue(Boolean.valueOf(z));
    }
}
