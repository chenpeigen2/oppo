package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionStateMachine;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedElement {
    public boolean animationSpecFinalized;
    private final Object key;
    private final Animatable momentumAnimation;
    private final Function0 momentumAnimationOffset;
    private final Function0 observingVisibilityChange;
    private final SharedTransitionScopeImpl scope;
    private final SharedTransitionStateMachine stateMachine = new SharedTransitionStateMachine(this);
    private final MutableState _allEntries$delegate = SnapshotStateKt.mutableStateOf(CollectionsKt__CollectionsKt.emptyList(), SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState _enabledEntries$delegate = SnapshotStateKt.mutableStateOf(CollectionsKt__CollectionsKt.emptyList(), SnapshotStateKt.structuralEqualityPolicy());

    public SharedElement(Object obj, SharedTransitionScopeImpl sharedTransitionScopeImpl) {
        this.key = obj;
        this.scope = sharedTransitionScopeImpl;
        Offset.Companion companion = Offset.Companion;
        this.momentumAnimation = new Animatable(Offset.m2828boximpl(companion.m2843getZeroF1C5BW0()), VectorConvertersKt.getVectorConverter(companion), null, null, 12);
        this.momentumAnimationOffset = new Function0() { // from class: androidx.compose.animation.SharedElement$momentumAnimationOffset$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SharedElementEntry sharedElementEntry;
                SharedElement sharedElement = this.this$0;
                if (!sharedElement.animationSpecFinalized && sharedElement.getScope().isTransitionActive() && this.this$0.momentumAnimation.isRunning()) {
                    List<SharedElementEntry> enabledEntries = this.this$0.getEnabledEntries();
                    int size = enabledEntries.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            sharedElementEntry = null;
                            break;
                        }
                        sharedElementEntry = enabledEntries.get(i);
                        if (sharedElementEntry.getTarget()) {
                            break;
                        }
                        i++;
                    }
                    SharedElementEntry sharedElementEntry2 = sharedElementEntry;
                    if (sharedElementEntry2 != null) {
                        SharedElement sharedElement2 = this.this$0;
                        FiniteAnimationSpec animationSpec = sharedElementEntry2.getBoundsAnimation().getAnimationSpec();
                        if (animationSpec instanceof SpringSpec) {
                            SpringSpec springSpec = (SpringSpec) animationSpec;
                            BuildersKt.launch$default(sharedElement2.getScope().getCoroutineScope(), null, null, new SharedElement$momentumAnimationOffset$1$2$1(sharedElement2, AnimationSpecKt.spring(springSpec.getDampingRatio(), springSpec.getStiffness(), Offset.m2828boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Offset.Companion))), null), 3);
                        }
                        sharedElement2.animationSpecFinalized = true;
                    }
                }
                return Offset.m2828boximpl(((Offset) this.this$0.momentumAnimation.getValue()).packedValue);
            }
        };
        this.observingVisibilityChange = new Function0() { // from class: androidx.compose.animation.SharedElement$observingVisibilityChange$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<SharedElementEntry> allEntries = this.this$0.getAllEntries();
                int size = allEntries.size();
                for (int i = 0; i < size; i++) {
                    SharedElementEntry sharedElementEntry = allEntries.get(i);
                    if (sharedElementEntry.getTarget() && sharedElementEntry.isEnabled()) {
                        break;
                    }
                }
                return Unit.INSTANCE;
            }
        };
    }

    private final List<SharedElementEntry> get_allEntries() {
        return (List) this._allEntries$delegate.getValue();
    }

    private final List<SharedElementEntry> get_enabledEntries() {
        return (List) this._enabledEntries$delegate.getValue();
    }

    private final void set_allEntries(List<SharedElementEntry> list) {
        this._allEntries$delegate.setValue(list);
    }

    private final void set_enabledEntries(List<SharedElementEntry> list) {
        this._enabledEntries$delegate.setValue(list);
    }

    public final void addEntry(SharedElementEntry sharedElementEntry) {
        set_allEntries(CollectionsKt___CollectionsKt.plus((Collection<? extends SharedElementEntry>) get_allEntries(), sharedElementEntry));
        updateMatch$animation();
    }

    public final List<SharedElementEntry> getAllEntries() {
        return get_allEntries();
    }

    public final boolean getBoundsTransformIsActive() {
        return getState$animation().getMatchIsOrHasBeenConfigured();
    }

    public final List<SharedElementEntry> getEnabledEntries() {
        return get_enabledEntries();
    }

    public final boolean getFoundMatch() {
        return getState$animation().getActiveMatchFound() || getState$animation().getMatchIsOrHasBeenConfigured() || this.stateMachine.getActiveMatchDeferred();
    }

    public final Object getKey() {
        return this.key;
    }

    public final Function0 getMomentumAnimationOffset() {
        return this.momentumAnimationOffset;
    }

    public final Function0 getObservingVisibilityChange$animation() {
        return this.observingVisibilityChange;
    }

    public final SharedTransitionScopeImpl getScope() {
        return this.scope;
    }

    public final SharedTransitionStateMachine.State getState$animation() {
        return this.stateMachine.getState();
    }

    public final void invalidateTargetBoundsProvider() {
        this.stateMachine.invalidateTargetBoundsProvider();
    }

    public final boolean isAnimating() {
        List<SharedElementEntry> enabledEntries = getEnabledEntries();
        int size = enabledEntries.size();
        for (int i = 0; i < size; i++) {
            if (enabledEntries.get(i).getBoundsAnimation().isRunning()) {
                return true;
            }
        }
        return false;
    }

    public final void onLookaheadPlaced(Placeable.PlacementScope placementScope, SharedElementEntry sharedElementEntry) {
        LayoutCoordinates coordinates;
        this.stateMachine.processPendingRequest();
        if (Intrinsics.areEqual(getState$animation(), NoMatchFound.INSTANCE) || !sharedElementEntry.isEnabled()) {
            return;
        }
        SharedTransitionStateMachine.State state$animation = getState$animation();
        if (sharedElementEntry.getBoundsAnimation().getTarget() && state$animation.getActiveMatchFound() && (coordinates = placementScope.getCoordinates()) != null) {
            long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(coordinates.mo3828getSizeYbymL2g());
            long jMo69localLookaheadPositionOfauaQtc = sharedElementEntry.getSharedElement().scope.mo69localLookaheadPositionOfauaQtc(sharedElementEntry.getSharedElement().scope.getLookaheadRoot$animation(), coordinates, Offset.Companion.m2843getZeroF1C5BW0(), true);
            SharedTransitionScopeImpl sharedTransitionScopeImpl = sharedElementEntry.getSharedElement().scope;
            this.stateMachine.m71configureActiveMatchL7TYDSY(jM4581toSizeozmzZPI, jMo69localLookaheadPositionOfauaQtc, sharedElementEntry.getSharedElement().scope.getLookaheadRoot$animation().mo3830localPositionOfS_NoaFU(coordinates, Offset.Companion.m2843getZeroF1C5BW0(), (6 & 4) != 0));
        }
    }

    public final void onSharedTransitionFinished() {
        if (getEnabledEntries().size() > 1) {
            List<SharedElementEntry> enabledEntries = getEnabledEntries();
            int i = SharedElementKt.$r8$clinit;
            int size = enabledEntries.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (enabledEntries.get(i2).getBoundsAnimation().getTarget()) {
                    return;
                }
            }
        }
        this.stateMachine.resetState();
    }

    public final void removeEntry(SharedElementEntry sharedElementEntry) {
        set_allEntries(CollectionsKt___CollectionsKt.minus(get_allEntries(), sharedElementEntry));
        set_enabledEntries(CollectionsKt___CollectionsKt.minus(get_enabledEntries(), sharedElementEntry));
        updateMatch$animation();
    }

    public final Rect tryInitializingCurrentBounds() {
        return this.stateMachine.tryInitializingCurrentBounds();
    }

    public final void updateMatch$animation() {
        Function0 testBlockToRun = this.scope.getTestBlockToRun();
        if (testBlockToRun != null) {
            testBlockToRun.invoke();
        }
        List<SharedElementEntry> list = get_allEntries();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            SharedElementEntry sharedElementEntry = list.get(i);
            if (sharedElementEntry.isEnabled()) {
                arrayList.add(sharedElementEntry);
                if (sharedElementEntry.getBoundsAnimation().getTarget()) {
                    z = true;
                }
            }
        }
        set_enabledEntries(arrayList);
        this.stateMachine.checkForAndDeferStateUpdates(z);
    }
}
