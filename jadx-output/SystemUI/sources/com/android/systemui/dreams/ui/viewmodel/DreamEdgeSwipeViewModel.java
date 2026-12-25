package com.android.systemui.dreams.ui.viewmodel;

import android.util.Log;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.dreams.domain.interactor.DreamInteractor;
import com.android.systemui.dreams.shared.model.DreamItemModel;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import com.android.systemui.dreams.touch.DreamSwipeDelegate;
import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import com.android.systemui.dreams.ui.model.EdgeSwipeUiModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamEdgeSwipeViewModel extends HydratedActivatable implements DreamSwipeDelegate {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final long CANCEL_ANIMATION_DELAY;
    private static final Companion Companion;
    public static final long SWITCH_TIMEOUT;

    @Deprecated
    public static final String TAG = "DreamEdgeSwipeViewModel";
    private final MutableStateFlow _uiState;
    private final ConfigurationInteractor configurationInteractor;
    private DreamPlaylistModel dreamsState;
    private final DreamInteractor interactor;
    public boolean isLtr;
    public int swipeGeneration;
    private final MutableFloatState swipeProgress$delegate;
    private final ReadOnlyProperty uiState$delegate;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCANCEL_ANIMATION_DELAY-UwyO8pc, reason: not valid java name */
        public final long m5750getCANCEL_ANIMATION_DELAYUwyO8pc() {
            return DreamEdgeSwipeViewModel.CANCEL_ANIMATION_DELAY;
        }

        /* renamed from: getSWITCH_TIMEOUT-UwyO8pc, reason: not valid java name */
        public final long m5751getSWITCH_TIMEOUTUwyO8pc() {
            return DreamEdgeSwipeViewModel.SWITCH_TIMEOUT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        DreamEdgeSwipeViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel$onSwipeEnded$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ boolean $committed;
        final /* synthetic */ int $currentGeneration;
        final /* synthetic */ DreamItemUiModel $targetDream;
        int label;
        final /* synthetic */ DreamEdgeSwipeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, DreamEdgeSwipeViewModel dreamEdgeSwipeViewModel, DreamItemUiModel dreamItemUiModel, int i, Continuation continuation) {
            super(1, continuation);
            this.$committed = z;
            this.this$0 = dreamEdgeSwipeViewModel;
            this.$targetDream = dreamItemUiModel;
            this.$currentGeneration = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.$committed, this.this$0, this.$targetDream, this.$currentGeneration, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
        
            if (r7 != r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
        
            if (kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r4, r6) == r0) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1d
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                goto L19
            L13:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r2
            L19:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7e
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L47
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                boolean r7 = r6.$committed
                if (r7 == 0) goto L6d
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel r7 = r6.this$0
                com.android.systemui.dreams.domain.interactor.DreamInteractor r7 = com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.access$getInteractor$p(r7)
                com.android.systemui.dreams.ui.model.DreamItemUiModel r1 = r6.$targetDream
                android.content.ComponentName r1 = r1.getComponentName()
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel r3 = r6.this$0
                com.android.systemui.settings.UserTracker r3 = com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.access$getUserTracker$p(r3)
                android.os.UserHandle r3 = r3.getUserHandle()
                r6.label = r5
                java.lang.Object r7 = r7.setActiveDream(r1, r3, r6)
                if (r7 != r0) goto L47
                goto L7d
            L47:
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel r7 = r6.this$0
                com.android.systemui.dreams.ui.model.DreamItemUiModel r1 = r6.$targetDream
                android.content.ComponentName r1 = r1.getComponentName()
                r6.label = r4
                kotlin.reflect.KProperty[] r3 = com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.$$delegatedProperties
                r7.getClass()
                long r3 = com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.SWITCH_TIMEOUT
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel$waitForDreamSwitch$2 r5 = new com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel$waitForDreamSwitch$2
                r5.<init>(r7, r1, r2)
                java.lang.Object r7 = kotlinx.coroutines.TimeoutKt.m11128withTimeoutOrNullKLykuaI(r3, r5, r6)
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r7 != r1) goto L68
                goto L6a
            L68:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
            L6a:
                if (r7 != r0) goto L7e
                goto L7d
            L6d:
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel$Companion r7 = com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.access$getCompanion$p()
                long r4 = r7.m5750getCANCEL_ANIMATION_DELAYUwyO8pc()
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r4, r6)
                if (r7 != r0) goto L7e
            L7d:
                return r0
            L7e:
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel r7 = r6.this$0
                int r0 = r7.swipeGeneration
                int r1 = r6.$currentGeneration
                if (r0 != r1) goto L9b
                kotlinx.coroutines.flow.MutableStateFlow r7 = com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.access$get_uiState$p(r7)
                com.android.systemui.dreams.ui.model.EdgeSwipeUiModel r0 = new com.android.systemui.dreams.ui.model.EdgeSwipeUiModel
                r1 = 0
                r3 = 127(0x7f, float:1.78E-43)
                r4 = 0
                r0.<init>(r4, r1, r2, r3)
                r7.setValue(r0)
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel r6 = r6.this$0
                com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.access$setSwipeProgress(r6)
            L9b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DreamEdgeSwipeViewModel.class, LauncherMessenger.KEY_UI_STATE, "getUiState()Lcom/android/systemui/dreams/ui/model/EdgeSwipeUiModel;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        SWITCH_TIMEOUT = DurationKt.toDuration(500, durationUnit);
        CANCEL_ANIMATION_DELAY = DurationKt.toDuration(250, durationUnit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DreamEdgeSwipeViewModel(DreamInteractor dreamInteractor, ConfigurationInteractor configurationInteractor, UserTracker userTracker) {
        super(2, null, true);
        this.interactor = dreamInteractor;
        this.configurationInteractor = configurationInteractor;
        this.userTracker = userTracker;
        boolean z = false;
        float f = 0.0f;
        int i = 127;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new EdgeSwipeUiModel(z, f, 0 == true ? 1 : 0, i));
        this._uiState = MutableStateFlow;
        this.uiState$delegate = hydratedStateOf((Flow) MutableStateFlow, (MutableStateFlow) new EdgeSwipeUiModel(z, f, 0 == true ? 1 : 0, i)).provideDelegate(this, $$delegatedProperties[0]);
        this.swipeProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.isLtr = true;
        this.dreamsState = DreamPlaylistModel.Companion.getEMPTY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSwipeProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.swipeProgress$delegate).setFloatValue(f);
    }

    public final float getSwipeProgress() {
        return this.swipeProgress$delegate.getFloatValue();
    }

    public final EdgeSwipeUiModel getUiState() {
        return (EdgeSwipeUiModel) this.uiState$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new DreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1(null, "DreamEdgeSwipeViewModel#onActivated", this), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onSwipeEnded(float f, boolean z) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, -4000.0f, 4000.0f);
        MutableStateFlow mutableStateFlow = this._uiState;
        EdgeSwipeUiModel edgeSwipeUiModel = (EdgeSwipeUiModel) mutableStateFlow.getValue();
        mutableStateFlow.setValue(edgeSwipeUiModel.copy(edgeSwipeUiModel.isVisible, edgeSwipeUiModel.isFromLeft, true, z, edgeSwipeUiModel.startY, fCoerceIn, edgeSwipeUiModel.targetDream));
        DreamItemUiModel targetDream = ((EdgeSwipeUiModel) this._uiState.getValue()).getTargetDream();
        if (targetDream == null) {
            Log.w(TAG, "No target dream on swipe end");
        } else {
            m6055enqueueOnActivatedScopehmvVkQg(new AnonymousClass1(z, this, targetDream, this.swipeGeneration, null));
        }
    }

    public final void onSwipeProgress(float f, float f2) {
        if (!((EdgeSwipeUiModel) this._uiState.getValue()).isFromLeft) {
            f = -f;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        setSwipeProgress(RangesKt___RangesKt.coerceIn(f / f2, 0.0f, 1.5f));
    }

    public final boolean onSwipeStarted(float f, boolean z) {
        boolean z2 = this.isLtr;
        DreamPlaylistModel dreamPlaylistModel = this.dreamsState;
        DreamItemModel previousDream = z2 == z ? dreamPlaylistModel.getPreviousDream() : dreamPlaylistModel.getNextDream();
        if (previousDream == null) {
            return false;
        }
        this.swipeGeneration++;
        setSwipeProgress(0.0f);
        this._uiState.setValue(new EdgeSwipeUiModel(z, f, new DreamItemUiModel(previousDream.getComponentName(), previousDream.getTitle(), previousDream.getDescription(), null, null, null, false, null), 32));
        return true;
    }
}
