package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.domain.interactor.StatusBarRegionSamplingInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarRegionSamplingViewModel extends HydratedActivatable {
    private final Flow _endSideBounds;
    private final Flow _startSideBounds;
    private final View attachStateView;
    private final Executor backgroundExecutor;
    public final int displayId;
    private final State endSideAppearanceRegionBounds$delegate;
    private final View endSideContainerView;
    private final View endSideIconView;
    private final Flow endSideSampledAppearanceRegion;
    private final State endSideSamplingBounds$delegate;
    private final Flow isRegionSamplingEnabled;
    private final Executor mainExecutor;
    private final RegionSamplingHelperFactory regionSamplingHelperFactory;
    private final State startSideAppearanceRegionBounds$delegate;
    private final View startSideContainerView;
    private final View startSideIconView;
    private final Flow startSideSampledAppearanceRegion;
    private final State startSideSamplingBounds$delegate;
    private final StatusBarRegionSamplingInteractor statusBarRegionSamplingInteractor;
    private final Flow topLevelSamplingRegions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Bounds {
        private final Rect appearanceRegion;
        private final Rect sampling;

        public Bounds(Rect rect, Rect rect2) {
            this.sampling = rect;
            this.appearanceRegion = rect2;
        }

        public final Rect component1() {
            return this.sampling;
        }

        public final Rect component2() {
            return this.appearanceRegion;
        }

        public final Bounds copy(Rect rect, Rect rect2) {
            return new Bounds(rect, rect2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bounds)) {
                return false;
            }
            Bounds bounds = (Bounds) obj;
            return Intrinsics.areEqual(this.sampling, bounds.sampling) && Intrinsics.areEqual(this.appearanceRegion, bounds.appearanceRegion);
        }

        public final Rect getAppearanceRegion() {
            return this.appearanceRegion;
        }

        public final Rect getSampling() {
            return this.sampling;
        }

        public final int hashCode() {
            return this.appearanceRegion.hashCode() + (this.sampling.hashCode() * 31);
        }

        public String toString() {
            return "Bounds(sampling=" + this.sampling + ", appearanceRegion=" + this.appearanceRegion + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultRegionSamplingHelperFactory implements RegionSamplingHelperFactory {
        @Override // com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.RegionSamplingHelperFactory
        public RegionSamplingHelper create(View view, RegionSamplingHelper.SamplingCallback samplingCallback, Executor executor, Executor executor2, RegionSamplingHelperFactory.Purpose purpose) {
            return new RegionSamplingHelper(view, samplingCallback, executor, executor2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StatusBarRegionSamplingViewModel create(int i, View view, View view2, View view3, View view4, View view5, RegionSamplingHelperFactory regionSamplingHelperFactory);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RegionSamplingHelperFactory {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class Purpose {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Purpose[] $VALUES;
            public static final Purpose END_SIDE;
            public static final Purpose START_SIDE;

            static {
                Purpose purpose = new Purpose("START_SIDE", 0);
                START_SIDE = purpose;
                Purpose purpose2 = new Purpose("END_SIDE", 1);
                END_SIDE = purpose2;
                Purpose[] purposeArr = {purpose, purpose2};
                $VALUES = purposeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(purposeArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static Purpose valueOf(String str) {
                return (Purpose) Enum.valueOf(Purpose.class, str);
            }

            public static Purpose[] values() {
                return (Purpose[]) $VALUES.clone();
            }
        }

        RegionSamplingHelper create(View view, RegionSamplingHelper.SamplingCallback samplingCallback, Executor executor, Executor executor2, Purpose purpose);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SamplingRegion {
        private final Function0 appearanceRegionBounds;
        private final View attachStateView;
        private final Function1 onAppearanceRegionChanged;
        private final RegionSamplingHelperFactory.Purpose purpose;
        private Boolean regionIsDark;
        private RegionSamplingHelper regionSamplingHelper;
        private final Function0 samplingBounds;

        public SamplingRegion(RegionSamplingHelperFactory.Purpose purpose, View view, Function0 function0, Function0 function02, Function1 function1) {
            this.purpose = purpose;
            this.attachStateView = view;
            this.samplingBounds = function0;
            this.appearanceRegionBounds = function02;
            this.onAppearanceRegionChanged = function1;
        }

        public final void start() {
            StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = StatusBarRegionSamplingViewModel.this;
            RegionSamplingHelperFactory regionSamplingHelperFactory = statusBarRegionSamplingViewModel.regionSamplingHelperFactory;
            View view = this.attachStateView;
            StatusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1 statusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1 = new StatusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1();
            statusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1.this$0 = this;
            VarHandle.storeStoreFence();
            RegionSamplingHelper regionSamplingHelperCreate = ((DefaultRegionSamplingHelperFactory) regionSamplingHelperFactory).create(view, statusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1, statusBarRegionSamplingViewModel.mainExecutor, statusBarRegionSamplingViewModel.backgroundExecutor, this.purpose);
            this.regionSamplingHelper = regionSamplingHelperCreate;
            if (regionSamplingHelperCreate != null) {
                regionSamplingHelperCreate.start((Rect) this.samplingBounds.invoke());
            }
            RegionSamplingHelper regionSamplingHelper = this.regionSamplingHelper;
            if (regionSamplingHelper != null) {
                regionSamplingHelper.setWindowVisible(true);
            }
        }

        public final void stop() {
            RegionSamplingHelper regionSamplingHelper = this.regionSamplingHelper;
            if (regionSamplingHelper != null) {
                regionSamplingHelper.stop();
            }
            this.regionSamplingHelper = null;
            this.regionIsDark = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarRegionSamplingViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C05811 implements FlowCollector {
                public /* synthetic */ StatusBarRegionSamplingViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
                    statusBarRegionSamplingViewModel.statusBarRegionSamplingInteractor.setSampledAppearanceRegions(statusBarRegionSamplingViewModel.displayId, (List) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarRegionSamplingViewModel;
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
                    Flow flow = this.this$0.topLevelSamplingRegions;
                    StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
                    C05811 c05811 = new C05811();
                    c05811.this$0 = statusBarRegionSamplingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c05811, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = StatusBarRegionSamplingViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(StatusBarRegionSamplingViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public StatusBarRegionSamplingViewModel(int i, View view, View view2, View view3, View view4, View view5, RegionSamplingHelperFactory regionSamplingHelperFactory, StatusBarRegionSamplingInteractor statusBarRegionSamplingInteractor, Executor executor, Executor executor2) {
        int i2 = 3;
        super(i2, null, false);
        this.displayId = i;
        this.attachStateView = view;
        this.startSideContainerView = view2;
        this.startSideIconView = view3;
        this.endSideContainerView = view4;
        this.endSideIconView = view5;
        this.regionSamplingHelperFactory = regionSamplingHelperFactory;
        this.statusBarRegionSamplingInteractor = statusBarRegionSamplingInteractor;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        Flow flowOnStart = FlowKt.onStart(statusBarRegionSamplingInteractor.isRegionSamplingEnabled(), new StatusBarRegionSamplingViewModel$isRegionSamplingEnabled$1(2, null));
        this.isRegionSamplingEnabled = flowOnStart;
        Flow flowOnStart2 = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$_startSideBounds$1(this, null)), new StatusBarRegionSamplingViewModel$_startSideBounds$2(2, null));
        this._startSideBounds = flowOnStart2;
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$1 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(0 == true ? 1 : 0);
        statusBarRegionSamplingViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart2;
        VarHandle.storeStoreFence();
        this.startSideSamplingBounds$delegate = hydratedStateOf(statusBarRegionSamplingViewModel$special$$inlined$map$1, "StatusBarRegionSamplingViewModel.startSideSamplingBounds", new Rect());
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$12 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(1);
        statusBarRegionSamplingViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowOnStart2;
        VarHandle.storeStoreFence();
        this.startSideAppearanceRegionBounds$delegate = hydratedStateOf(statusBarRegionSamplingViewModel$special$$inlined$map$12, "StatusBarRegionSamplingViewModel.startSideAppearanceRegionBounds", new Rect());
        Flow flowOnStart3 = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$_endSideBounds$1(this, null)), new StatusBarRegionSamplingViewModel$_endSideBounds$2(2, null));
        this._endSideBounds = flowOnStart3;
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$13 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(2);
        statusBarRegionSamplingViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowOnStart3;
        VarHandle.storeStoreFence();
        this.endSideSamplingBounds$delegate = hydratedStateOf(statusBarRegionSamplingViewModel$special$$inlined$map$13, "StatusBarRegionSamplingViewModel.endSideSamplingBounds", new Rect());
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$14 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(i2);
        statusBarRegionSamplingViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = flowOnStart3;
        VarHandle.storeStoreFence();
        this.endSideAppearanceRegionBounds$delegate = hydratedStateOf(statusBarRegionSamplingViewModel$special$$inlined$map$14, "StatusBarRegionSamplingViewModel.endSideAppearanceRegionBounds", new Rect());
        this.startSideSampledAppearanceRegion = FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1(this, null));
        this.endSideSampledAppearanceRegion = FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1(this, null));
        this.topLevelSamplingRegions = FlowKt.transformLatest(flowOnStart, new StatusBarRegionSamplingViewModel$special$$inlined$flatMapLatest$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getEndSideAppearanceRegionBounds() {
        return (Rect) this.endSideAppearanceRegionBounds$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getEndSideSamplingBounds() {
        return (Rect) this.endSideSamplingBounds$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getStartSideAppearanceRegionBounds() {
        return (Rect) this.startSideAppearanceRegionBounds$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getStartSideSamplingBounds() {
        return (Rect) this.startSideSamplingBounds$delegate.getValue();
    }

    private static /* synthetic */ void getTopLevelSamplingRegions$annotations() {
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
