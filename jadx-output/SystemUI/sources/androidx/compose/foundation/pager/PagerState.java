package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.ScrollIndicatorState;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PagerState implements ScrollableState {
    private final PagerState$_scrollIndicatorState$1 _scrollIndicatorState;
    public float accumulator;
    private PagerMeasureResult approachLayoutInfo;
    private final AwaitFirstLayoutModifier awaitLayoutModifier;
    private final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private final PagerCacheWindowLogic cacheWindowLogic;
    private final MutableState canScrollBackward$delegate;
    private final MutableState canScrollForward$delegate;
    private LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;
    private Density density;
    public int firstVisiblePage;
    public int firstVisiblePageOffset;
    public boolean hasLookaheadOccurred;
    public int indexToPrefetch;
    private final MutableInteractionSource internalInteractionSource;
    private final MutableState isLastScrollBackwardState;
    private final MutableState isLastScrollForwardState;
    public int latestPageSizeWithSpacing;
    public int layoutWithMeasurement;
    public int layoutWithoutMeasurement;
    public long maxScrollOffset;
    private final MutableState measurementScopeInvalidator;
    public long minScrollOffset;
    private final PagerState$pagerCacheWindow$1 pagerCacheWindow;
    private MutableState pagerLayoutInfoState;
    private final LazyLayoutPinnedItemList pinnedPages;
    private final MutableState placementScopeInvalidator;
    private final LazyLayoutPrefetchState prefetchState;
    public boolean prefetchingEnabled;
    public long premeasureConstraints;
    public float previousPassDelta;
    private final MutableIntState programmaticScrollTargetPage$delegate;
    private final MutableState remeasurement$delegate;
    private final RemeasurementModifier remeasurementModifier;
    private final PagerScrollPosition scrollPosition;
    private final ScrollableState scrollableState;
    private final State settledPage$delegate;
    private final MutableIntState settledPageState$delegate;
    private final State targetPage$delegate;
    private final MutableState upDownDifference$delegate;
    public boolean wasPrefetchingForward;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.pager.PagerState$animateScrollToPage$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PagerState.this.animateScrollToPage(0, 0.0f, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.pager.PagerState$animateScrollToPage$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ AnimationSpec $animationSpec;
        final /* synthetic */ int $targetPage;
        final /* synthetic */ float $targetPageOffsetToSnappedPosition;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, float f, AnimationSpec animationSpec, Continuation continuation) {
            super(2, continuation);
            this.$targetPage = i;
            this.$targetPageOffsetToSnappedPosition = f;
            this.$animationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = PagerState.this.new AnonymousClass3(this.$targetPage, this.$targetPageOffsetToSnappedPosition, this.$animationSpec, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int firstVisibleItemIndex;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyLayoutScrollScope LazyLayoutScrollScope = PagerScrollScopeKt.LazyLayoutScrollScope(PagerState.this, (ScrollScope) this.L$0);
                int i2 = this.$targetPage;
                float f = this.$targetPageOffsetToSnappedPosition;
                AnimationSpec animationSpec = this.$animationSpec;
                PagerState pagerState = PagerState.this;
                this.label = 1;
                float f2 = PagerStateKt.DefaultPositionThreshold;
                pagerState.updateTargetPage(LazyLayoutScrollScope, Boxing.boxInt(i2).intValue());
                boolean z = i2 > LazyLayoutScrollScope.getFirstVisibleItemIndex();
                int lastVisibleItemIndex = (LazyLayoutScrollScope.getLastVisibleItemIndex() - LazyLayoutScrollScope.getFirstVisibleItemIndex()) + 1;
                if (((z && i2 > LazyLayoutScrollScope.getLastVisibleItemIndex()) || (!z && i2 < LazyLayoutScrollScope.getFirstVisibleItemIndex())) && Math.abs(i2 - LazyLayoutScrollScope.getFirstVisibleItemIndex()) >= 3) {
                    if (z) {
                        firstVisibleItemIndex = i2 - lastVisibleItemIndex;
                        int firstVisibleItemIndex2 = LazyLayoutScrollScope.getFirstVisibleItemIndex();
                        if (firstVisibleItemIndex < firstVisibleItemIndex2) {
                            firstVisibleItemIndex = firstVisibleItemIndex2;
                        }
                    } else {
                        int i3 = lastVisibleItemIndex + i2;
                        firstVisibleItemIndex = LazyLayoutScrollScope.getFirstVisibleItemIndex();
                        if (i3 <= firstVisibleItemIndex) {
                            firstVisibleItemIndex = i3;
                        }
                    }
                    LazyLayoutScrollScope.snapToItem(firstVisibleItemIndex, 0);
                }
                float fCalculateDistanceTo = LazyLayoutScrollScope.calculateDistanceTo(i2) + f;
                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                PagerStateKt$$ExternalSyntheticLambda1 pagerStateKt$$ExternalSyntheticLambda1 = new PagerStateKt$$ExternalSyntheticLambda1();
                pagerStateKt$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
                pagerStateKt$$ExternalSyntheticLambda1.f$1 = LazyLayoutScrollScope;
                VarHandle.storeStoreFence();
                Object objAnimate$default = SuspendAnimationKt.animate$default(fCalculateDistanceTo, animationSpec, pagerStateKt$$ExternalSyntheticLambda1, this, 4);
                if (objAnimate$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objAnimate$default = Unit.INSTANCE;
                }
                if (objAnimate$default == coroutine_suspended) {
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
    /* renamed from: androidx.compose.foundation.pager.PagerState$scroll$1, reason: invalid class name and case insensitive filesystem */
    final class C10741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C10741(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PagerState.scroll$suspendImpl(PagerState.this, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.pager.PagerState$scrollToPage$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $page;
        final /* synthetic */ float $pageOffsetFraction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, int i, Continuation continuation) {
            super(2, continuation);
            this.$pageOffsetFraction = f;
            this.$page = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PagerState.this.new AnonymousClass2(this.$pageOffsetFraction, this.$page, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PagerState pagerState = PagerState.this;
                this.label = 1;
                if (pagerState.awaitScrollDependencies(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            float f = this.$pageOffsetFraction;
            double d = f;
            if (-0.5d > d || d > 0.5d) {
                InlineClassHelperKt.throwIllegalArgumentException("pageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
            }
            PagerState.this.snapToItem$foundation(this.$pageOffsetFraction, true, PagerState.this.coerceInPageRange(this.$page));
            return Unit.INSTANCE;
        }
    }

    public static float $r8$lambda$ZEj436IecCJDkYFUNP11h_ZRwA4(PagerState pagerState, float f) {
        PagerMeasureResult pagerMeasureResult;
        long jCurrentAbsoluteScrollOffset = PagerScrollPositionKt.currentAbsoluteScrollOffset(pagerState);
        float f2 = pagerState.accumulator + f;
        long jRoundToLong = MathKt.roundToLong(f2);
        pagerState.accumulator = f2 - jRoundToLong;
        if (Math.abs(f) < 1.0E-4f) {
            return f;
        }
        long j = jCurrentAbsoluteScrollOffset + jRoundToLong;
        long jCoerceIn = RangesKt___RangesKt.coerceIn(j, pagerState.minScrollOffset, pagerState.maxScrollOffset);
        boolean z = j != jCoerceIn;
        long j2 = jCoerceIn - jCurrentAbsoluteScrollOffset;
        float f3 = j2;
        pagerState.previousPassDelta = f3;
        if (Math.abs(j2) != 0) {
            pagerState.isLastScrollForwardState.setValue(Boolean.valueOf(f3 > 0.0f));
            pagerState.isLastScrollBackwardState.setValue(Boolean.valueOf(f3 < 0.0f));
        }
        int i = (int) j2;
        int i2 = -i;
        PagerMeasureResult pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure = ((PagerMeasureResult) pagerState.pagerLayoutInfoState.getValue()).copyWithScrollDeltaWithoutRemeasure(i2);
        if (pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure != null && (pagerMeasureResult = pagerState.approachLayoutInfo) != null) {
            PagerMeasureResult pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure2 = pagerMeasureResult.copyWithScrollDeltaWithoutRemeasure(i2);
            if (pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure2 != null) {
                pagerState.approachLayoutInfo = pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure2;
            } else {
                pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure = null;
            }
        }
        if (pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure != null) {
            pagerState.applyMeasureResult$foundation(pagerMeasureResultCopyWithScrollDeltaWithoutRemeasure, pagerState.hasLookaheadOccurred, true);
            ObservableScopeInvalidator.m599invalidateScopeimpl(pagerState.placementScopeInvalidator);
            pagerState.layoutWithoutMeasurement++;
        } else {
            pagerState.scrollPosition.applyScrollDelta(i);
            Remeasurement remeasurement$foundation = pagerState.getRemeasurement$foundation();
            if (remeasurement$foundation != null) {
                ((LayoutNode) remeasurement$foundation).forceRemeasure();
            }
            pagerState.layoutWithMeasurement++;
        }
        return (z ? Long.valueOf(j2) : Float.valueOf(f)).floatValue();
    }

    public static int $r8$lambda$iYVODT2LRFvRnKeTgJ2rwlIR9FM(PagerState pagerState) {
        int currentPage;
        if (!pagerState.scrollableState.isScrollInProgress()) {
            currentPage = pagerState.getCurrentPage();
        } else if (pagerState.getProgrammaticScrollTargetPage() != -1) {
            currentPage = pagerState.getProgrammaticScrollTargetPage();
        } else if (Math.abs(pagerState.getCurrentPageOffsetFraction()) >= Math.abs(pagerState.getPositionThresholdFraction$foundation())) {
            boolean lastScrolledForward = pagerState.getLastScrolledForward();
            int i = pagerState.firstVisiblePage;
            currentPage = lastScrolledForward ? i + 1 : i;
        } else {
            currentPage = pagerState.getCurrentPage();
        }
        return pagerState.coerceInPageRange(currentPage);
    }

    public PagerState(int i, float f, PrefetchScheduler prefetchScheduler) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            InlineClassHelperKt.throwIllegalArgumentException("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.upDownDifference$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        PagerScrollPosition pagerScrollPosition = new PagerScrollPosition(i, f, this);
        this.scrollPosition = pagerScrollPosition;
        this.firstVisiblePage = i;
        this.maxScrollOffset = Long.MAX_VALUE;
        int i2 = 0;
        PagerState$$ExternalSyntheticLambda0 pagerState$$ExternalSyntheticLambda0 = new PagerState$$ExternalSyntheticLambda0(i2);
        pagerState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollableState = ScrollableStateKt.ScrollableState(pagerState$$ExternalSyntheticLambda0);
        int i3 = 1;
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = SnapshotStateKt.mutableStateOf(PagerStateKt.getEmptyLayoutInfo(), SnapshotStateKt.neverEqualPolicy());
        this.density = PagerStateKt.UnitDensity;
        this.internalInteractionSource = InteractionSourceKt.MutableInteractionSource();
        this.programmaticScrollTargetPage$delegate = SnapshotIntStateKt.mutableIntStateOf(-1);
        this.settledPageState$delegate = SnapshotIntStateKt.mutableIntStateOf(i);
        SnapshotMutationPolicy snapshotMutationPolicyStructuralEqualityPolicy = SnapshotStateKt.structuralEqualityPolicy();
        PagerState$$ExternalSyntheticLambda1 pagerState$$ExternalSyntheticLambda1 = new PagerState$$ExternalSyntheticLambda1(i2);
        pagerState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.settledPage$delegate = SnapshotStateKt.derivedStateOf(snapshotMutationPolicyStructuralEqualityPolicy, pagerState$$ExternalSyntheticLambda1);
        SnapshotMutationPolicy snapshotMutationPolicyStructuralEqualityPolicy2 = SnapshotStateKt.structuralEqualityPolicy();
        PagerState$$ExternalSyntheticLambda1 pagerState$$ExternalSyntheticLambda12 = new PagerState$$ExternalSyntheticLambda1(i3);
        pagerState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.targetPage$delegate = SnapshotStateKt.derivedStateOf(snapshotMutationPolicyStructuralEqualityPolicy2, pagerState$$ExternalSyntheticLambda12);
        PagerState$$ExternalSyntheticLambda0 pagerState$$ExternalSyntheticLambda02 = new PagerState$$ExternalSyntheticLambda0(i3);
        pagerState$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        LazyLayoutPrefetchState lazyLayoutPrefetchState = new LazyLayoutPrefetchState(prefetchScheduler, pagerState$$ExternalSyntheticLambda02);
        this.prefetchState = lazyLayoutPrefetchState;
        PagerState$pagerCacheWindow$1 pagerState$pagerCacheWindow$1 = new PagerState$pagerCacheWindow$1();
        pagerState$pagerCacheWindow$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pagerCacheWindow = pagerState$pagerCacheWindow$1;
        PagerState$_scrollIndicatorState$1 pagerState$_scrollIndicatorState$1 = new PagerState$_scrollIndicatorState$1();
        pagerState$_scrollIndicatorState$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._scrollIndicatorState = pagerState$_scrollIndicatorState$1;
        PagerState$$ExternalSyntheticLambda1 pagerState$$ExternalSyntheticLambda13 = new PagerState$$ExternalSyntheticLambda1(2);
        pagerState$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.cacheWindowLogic = new PagerCacheWindowLogic(pagerState$pagerCacheWindow$1, lazyLayoutPrefetchState, pagerState$$ExternalSyntheticLambda13);
        this.beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo();
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.remeasurement$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        PagerState$remeasurementModifier$1 pagerState$remeasurementModifier$1 = new PagerState$remeasurementModifier$1();
        pagerState$remeasurementModifier$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.remeasurementModifier = pagerState$remeasurementModifier$1;
        this.premeasureConstraints = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        this.pinnedPages = new LazyLayoutPinnedItemList();
        pagerScrollPosition.getNearestRangeState();
        this.placementScopeInvalidator = ObservableScopeInvalidator.m597constructorimpl(SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy()));
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m597constructorimpl(SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy()));
        Boolean bool = Boolean.FALSE;
        this.canScrollForward$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.canScrollBackward$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isLastScrollForwardState = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isLastScrollBackwardState = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
    }

    public static /* synthetic */ Object animateScrollToPage$default(PagerState pagerState, int i, Continuation continuation) {
        return pagerState.animateScrollToPage(i, 0.0f, AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7), continuation);
    }

    public static int calculatePrefetchIndex(boolean z, PagerMeasureResult pagerMeasureResult) {
        if (!z) {
            return (((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.first((List) pagerMeasureResult.getVisiblePagesInfo()))).getIndex() - pagerMeasureResult.getBeyondViewportPageCount()) - 1;
        }
        int beyondViewportPageCount = pagerMeasureResult.getBeyondViewportPageCount() + 1;
        if (beyondViewportPageCount < 0) {
            return Integer.MAX_VALUE;
        }
        return ((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.last((List) pagerMeasureResult.getVisiblePagesInfo()))).getIndex() + beyondViewportPageCount;
    }

    private final int getProgrammaticScrollTargetPage() {
        return ((SnapshotMutableIntStateImpl) this.programmaticScrollTargetPage$delegate).getIntValue();
    }

    private final int getSettledPageState() {
        return ((SnapshotMutableIntStateImpl) this.settledPageState$delegate).getIntValue();
    }

    public static void requestScrollToPage$default(PagerState pagerState, int i) {
        if (pagerState.scrollableState.isScrollInProgress()) {
            BuildersKt.launch$default(((PagerMeasureResult) pagerState.pagerLayoutInfoState.getValue()).getCoroutineScope(), null, null, new PagerState$requestScrollToPage$1(pagerState, null), 3);
        }
        pagerState.snapToItem$foundation(0.0f, false, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r9.scroll(r7, r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object scroll$suspendImpl(androidx.compose.foundation.pager.PagerState r6, androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.pager.PagerState.C10741
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = (androidx.compose.foundation.pager.PagerState.C10741) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = new androidx.compose.foundation.pager.PagerState$scroll$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.pager.PagerState r6 = (androidx.compose.foundation.pager.PagerState) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7b
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            androidx.compose.foundation.MutatePriority r7 = (androidx.compose.foundation.MutatePriority) r7
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.pager.PagerState r6 = (androidx.compose.foundation.pager.PagerState) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5b
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r5
            java.lang.Object r9 = r6.awaitScrollDependencies(r0)
            if (r9 != r1) goto L5b
            goto L7a
        L5b:
            androidx.compose.foundation.gestures.ScrollableState r9 = r6.scrollableState
            boolean r9 = r9.isScrollInProgress()
            if (r9 != 0) goto L6a
            int r9 = r6.getCurrentPage()
            r6.setSettledPageState(r9)
        L6a:
            androidx.compose.foundation.gestures.ScrollableState r9 = r6.scrollableState
            r0.L$0 = r6
            r0.L$1 = r3
            r0.L$2 = r3
            r0.label = r4
            java.lang.Object r7 = r9.scroll(r7, r8, r0)
            if (r7 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r7 = -1
            r6.setProgrammaticScrollTargetPage(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.scroll$suspendImpl(androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void setCanScrollBackward(boolean z) {
        this.canScrollBackward$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setCanScrollForward(boolean z) {
        this.canScrollForward$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setProgrammaticScrollTargetPage(int i) {
        ((SnapshotMutableIntStateImpl) this.programmaticScrollTargetPage$delegate).setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRemeasurement(Remeasurement remeasurement) {
        this.remeasurement$delegate.setValue(remeasurement);
    }

    private final void setSettledPageState(int i) {
        ((SnapshotMutableIntStateImpl) this.settledPageState$delegate).setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int settledPage_delegate$lambda$0(PagerState pagerState) {
        return pagerState.scrollableState.isScrollInProgress() ? pagerState.getSettledPageState() : pagerState.getCurrentPage();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        if (scroll(androidx.compose.foundation.MutatePriority.Default, r5, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateScrollToPage(int r12, float r13, androidx.compose.animation.core.AnimationSpec r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof androidx.compose.foundation.pager.PagerState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$1 r0 = (androidx.compose.foundation.pager.PagerState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$1 r0 = new androidx.compose.foundation.pager.PagerState$animateScrollToPage$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lae
        L2e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        L34:
            float r13 = r0.F$0
            int r12 = r0.I$0
            java.lang.Object r14 = r0.L$0
            androidx.compose.animation.core.AnimationSpec r14 = (androidx.compose.animation.core.AnimationSpec) r14
            kotlin.ResultKt.throwOnFailure(r15)
        L3f:
            r9 = r14
            goto L6b
        L41:
            kotlin.ResultKt.throwOnFailure(r15)
            int r15 = r11.getCurrentPage()
            if (r12 != r15) goto L53
            float r15 = r11.getCurrentPageOffsetFraction()
            int r15 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r15 != 0) goto L53
            goto L59
        L53:
            int r15 = r11.getPageCount()
            if (r15 != 0) goto L5c
        L59:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L5c:
            r0.L$0 = r14
            r0.I$0 = r12
            r0.F$0 = r13
            r0.label = r5
            java.lang.Object r15 = r11.awaitScrollDependencies(r0)
            if (r15 != r1) goto L3f
            goto Lad
        L6b:
            double r14 = (double) r13
            r5 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r2 > 0) goto L79
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 > 0) goto L79
            goto L8f
        L79:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "pageOffsetFraction "
            r14.<init>(r15)
            r14.append(r13)
            java.lang.String r15 = " is not within the range -0.5 to 0.5"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            androidx.compose.foundation.internal.InlineClassHelperKt.throwIllegalArgumentException(r14)
        L8f:
            int r7 = r11.coerceInPageRange(r12)
            int r12 = r11.getPageSizeWithSpacing$foundation()
            float r12 = (float) r12
            float r8 = r13 * r12
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$3 r5 = new androidx.compose.foundation.pager.PagerState$animateScrollToPage$3
            r10 = 0
            r6 = r11
            r5.<init>(r7, r8, r9, r10)
            r0.L$0 = r3
            r0.label = r4
            androidx.compose.foundation.MutatePriority r11 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r11 = r6.scroll(r11, r5, r0)
            if (r11 != r1) goto Lae
        Lad:
            return r1
        Lae:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.animateScrollToPage(int, float, androidx.compose.animation.core.AnimationSpec, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x010b A[Catch: all -> 0x011d, TryCatch #0 {all -> 0x011d, blocks: (B:35:0x00a3, B:39:0x00b3, B:42:0x00be, B:45:0x00cb, B:47:0x00db, B:55:0x0111, B:57:0x0115, B:60:0x011f, B:53:0x010b, B:50:0x00f3), top: B:74:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0115 A[Catch: all -> 0x011d, TryCatch #0 {all -> 0x011d, blocks: (B:35:0x00a3, B:39:0x00b3, B:42:0x00be, B:45:0x00cb, B:47:0x00db, B:55:0x0111, B:57:0x0115, B:60:0x011f, B:53:0x010b, B:50:0x00f3), top: B:74:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011f A[Catch: all -> 0x011d, TRY_LEAVE, TryCatch #0 {all -> 0x011d, blocks: (B:35:0x00a3, B:39:0x00b3, B:42:0x00be, B:45:0x00cb, B:47:0x00db, B:55:0x0111, B:57:0x0115, B:60:0x011f, B:53:0x010b, B:50:0x00f3), top: B:74:0x00a3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyMeasureResult$foundation(androidx.compose.foundation.pager.PagerMeasureResult r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.applyMeasureResult$foundation(androidx.compose.foundation.pager.PagerMeasureResult, boolean, boolean):void");
    }

    public final Object awaitScrollDependencies(ContinuationImpl continuationImpl) {
        Object objWaitForFirstLayout;
        return (this.pagerLayoutInfoState.getValue() == PagerStateKt.getEmptyLayoutInfo() && (objWaitForFirstLayout = this.awaitLayoutModifier.waitForFirstLayout(continuationImpl)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWaitForFirstLayout : Unit.INSTANCE;
    }

    public final int coerceInPageRange(int i) {
        if (getPageCount() > 0) {
            return RangesKt___RangesKt.coerceIn(i, 0, getPageCount() - 1);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.scrollableState.dispatchRawDelta(f);
    }

    public final PagerMeasureResult getApproachLayoutInfo$foundation() {
        return this.approachLayoutInfo;
    }

    public final AwaitFirstLayoutModifier getAwaitLayoutModifier$foundation() {
        return this.awaitLayoutModifier;
    }

    public final LazyLayoutBeyondBoundsInfo getBeyondBoundsInfo$foundation() {
        return this.beyondBoundsInfo;
    }

    public final PagerCacheWindowLogic getCacheWindowLogic$foundation() {
        return this.cacheWindowLogic;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
    }

    public final int getCurrentPage() {
        return this.scrollPosition.getCurrentPage();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.scrollPosition.getCurrentPageOffsetFraction();
    }

    public final Density getDensity$foundation() {
        return this.density;
    }

    public final int getFirstVisiblePage$foundation() {
        return this.firstVisiblePage;
    }

    public final int getFirstVisiblePageOffset$foundation() {
        return this.firstVisiblePageOffset;
    }

    public final boolean getHasLookaheadOccurred$foundation() {
        return this.hasLookaheadOccurred;
    }

    public final InteractionSource getInteractionSource() {
        return this.internalInteractionSource;
    }

    public final MutableInteractionSource getInternalInteractionSource$foundation() {
        return this.internalInteractionSource;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledBackward() {
        return ((Boolean) this.isLastScrollBackwardState.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledForward() {
        return ((Boolean) this.isLastScrollForwardState.getValue()).booleanValue();
    }

    public final int getLatestPageSizeWithSpacing$foundation() {
        return this.latestPageSizeWithSpacing;
    }

    public final PagerLayoutInfo getLayoutInfo() {
        return (PagerLayoutInfo) this.pagerLayoutInfoState.getValue();
    }

    public final int getLayoutWithMeasurement$foundation() {
        return this.layoutWithMeasurement;
    }

    public final long getMaxScrollOffset$foundation() {
        return this.maxScrollOffset;
    }

    /* renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation, reason: not valid java name */
    public final MutableState m614getMeasurementScopeInvalidatorzYiylxw$foundation() {
        return this.measurementScopeInvalidator;
    }

    public final long getMinScrollOffset$foundation() {
        return this.minScrollOffset;
    }

    public final IntRange getNearestRange$foundation() {
        return (IntRange) this.scrollPosition.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation() {
        return this.layoutWithMeasurement + this.layoutWithoutMeasurement;
    }

    public abstract int getPageCount();

    public final int getPageSize$foundation() {
        return ((PagerMeasureResult) this.pagerLayoutInfoState.getValue()).getPageSize();
    }

    public final int getPageSizeWithSpacing$foundation() {
        return getPageSpacing$foundation() + getPageSize$foundation();
    }

    public final int getPageSpacing$foundation() {
        return ((PagerMeasureResult) this.pagerLayoutInfoState.getValue()).getPageSpacing();
    }

    public final LazyLayoutPinnedItemList getPinnedPages$foundation() {
        return this.pinnedPages;
    }

    /* renamed from: getPlacementScopeInvalidator-zYiylxw$foundation, reason: not valid java name */
    public final MutableState m615getPlacementScopeInvalidatorzYiylxw$foundation() {
        return this.placementScopeInvalidator;
    }

    public final float getPositionThresholdFraction$foundation() {
        return Math.min(this.density.mo239toPx0680j_4(PagerStateKt.getDefaultPositionThreshold()), getPageSize$foundation() / 2.0f) / getPageSize$foundation();
    }

    public final LazyLayoutPrefetchState getPrefetchState$foundation() {
        return this.prefetchState;
    }

    public final boolean getPrefetchingEnabled$foundation() {
        return this.prefetchingEnabled;
    }

    /* renamed from: getPremeasureConstraints-msEJaDk$foundation, reason: not valid java name */
    public final long m616getPremeasureConstraintsmsEJaDk$foundation() {
        return this.premeasureConstraints;
    }

    public final Remeasurement getRemeasurement$foundation() {
        return (Remeasurement) this.remeasurement$delegate.getValue();
    }

    public final RemeasurementModifier getRemeasurementModifier$foundation() {
        return this.remeasurementModifier;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public ScrollIndicatorState getScrollIndicatorState() {
        return this._scrollIndicatorState;
    }

    public final int getSettledPage() {
        return ((Number) this.settledPage$delegate.getValue()).intValue();
    }

    public final int getTargetPage() {
        return ((Number) this.targetPage$delegate.getValue()).intValue();
    }

    /* renamed from: getUpDownDifference-F1C5BW0$foundation, reason: not valid java name */
    public final long m617getUpDownDifferenceF1C5BW0$foundation() {
        return ((Offset) this.upDownDifference$delegate.getValue()).packedValue;
    }

    public final boolean isNotGestureAction$foundation() {
        return ((int) Float.intBitsToFloat((int) (m617getUpDownDifferenceF1C5BW0$foundation() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (m617getUpDownDifferenceF1C5BW0$foundation() & 4294967295L))) == 0;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final int matchScrollPositionWithKey$foundation(PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, int i) {
        return this.scrollPosition.matchPageWithKey(pagerLazyLayoutItemProvider, i);
    }

    public final void notifyPrefetch(float f, PagerMeasureResult pagerMeasureResult) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle2;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle3;
        if (this.prefetchingEnabled && !pagerMeasureResult.getVisiblePagesInfo().isEmpty()) {
            boolean z = f > 0.0f;
            int iCalculatePrefetchIndex = calculatePrefetchIndex(z, pagerMeasureResult);
            if (iCalculatePrefetchIndex < 0 || iCalculatePrefetchIndex >= getPageCount()) {
                return;
            }
            if (iCalculatePrefetchIndex != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z && (prefetchHandle3 = this.currentPrefetchHandle) != null) {
                    prefetchHandle3.cancel();
                }
                this.wasPrefetchingForward = z;
                this.indexToPrefetch = iCalculatePrefetchIndex;
                this.currentPrefetchHandle = this.prefetchState.m592schedulePrecompositionAndPremeasureVKLhPVY(iCalculatePrefetchIndex, this.premeasureConstraints, null);
            }
            if (z) {
                if ((((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.last((List) pagerMeasureResult.getVisiblePagesInfo()))).getOffset() + (pagerMeasureResult.getPageSpacing() + pagerMeasureResult.getPageSize())) - pagerMeasureResult.getViewportEndOffset() >= f || (prefetchHandle2 = this.currentPrefetchHandle) == null) {
                    return;
                }
                prefetchHandle2.markAsUrgent();
                return;
            }
            if (pagerMeasureResult.getViewportStartOffset() - ((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.first((List) pagerMeasureResult.getVisiblePagesInfo()))).getOffset() >= (-f) || (prefetchHandle = this.currentPrefetchHandle) == null) {
                return;
            }
            prefetchHandle.markAsUrgent();
        }
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return scroll$suspendImpl(this, mutatePriority, function2, continuation);
    }

    public final Object scrollToPage(int i, float f, Continuation continuation) {
        Object objScroll = scroll(MutatePriority.Default, new AnonymousClass2(f, i, null), continuation);
        return objScroll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public final void setDensity$foundation(Density density) {
        this.density = density;
    }

    public final void setLatestPageSizeWithSpacing$foundation(int i) {
        this.latestPageSizeWithSpacing = i;
    }

    public final void setMaxScrollOffset$foundation(long j) {
        this.maxScrollOffset = j;
    }

    public final void setMinScrollOffset$foundation(long j) {
        this.minScrollOffset = j;
    }

    public final void setPrefetchingEnabled$foundation(boolean z) {
        this.prefetchingEnabled = z;
    }

    /* renamed from: setPremeasureConstraints-BRTryo0$foundation, reason: not valid java name */
    public final void m618setPremeasureConstraintsBRTryo0$foundation(long j) {
        this.premeasureConstraints = j;
    }

    /* renamed from: setUpDownDifference-k-4lQ0M$foundation, reason: not valid java name */
    public final void m619setUpDownDifferencek4lQ0M$foundation(long j) {
        this.upDownDifference$delegate.setValue(Offset.m2828boximpl(j));
    }

    public final void snapToItem$foundation(float f, boolean z, int i) {
        if (this.scrollPosition.getCurrentPage() != i || this.scrollPosition.getCurrentPageOffsetFraction() != f) {
            this.cacheWindowLogic.resetStrategy();
        }
        this.scrollPosition.requestPositionAndForgetLastKnownKey(f, i);
        if (!z) {
            ObservableScopeInvalidator.m599invalidateScopeimpl(this.measurementScopeInvalidator);
            return;
        }
        Remeasurement remeasurement$foundation = getRemeasurement$foundation();
        if (remeasurement$foundation != null) {
            ((LayoutNode) remeasurement$foundation).forceRemeasure();
        }
    }

    public final void updateCurrentPage(ScrollScope scrollScope, int i, float f) {
        snapToItem$foundation(f, true, i);
    }

    public final void updateTargetPage(ScrollScope scrollScope, int i) {
        setProgrammaticScrollTargetPage(coerceInPageRange(i));
    }
}
