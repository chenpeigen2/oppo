package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.LookaheadScopeKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SharedTransitionScope extends LookaheadScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OverlayClip {
        Path getClipPath(SharedContentState sharedContentState, Rect rect, LayoutDirection layoutDirection, Density density);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PlaceholderSize {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final PlaceholderSize AnimatedSize = SharedTransitionScope$PlaceholderSize$Companion$ContentSize$1.INSTANCE$1;
            private static final PlaceholderSize ContentSize = SharedTransitionScope$PlaceholderSize$Companion$ContentSize$1.INSTANCE;

            public final PlaceholderSize getAnimatedSize() {
                return AnimatedSize;
            }

            public final PlaceholderSize getContentSize() {
                return ContentSize;
            }
        }

        /* renamed from: calculateSize-JyjRU_E, reason: not valid java name */
        long mo70calculateSizeJyjRU_E(long j, long j2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ResizeMode {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final ResizeMode RemeasureToBounds = RemeasureImpl.INSTANCE;

            public final ResizeMode getRemeasureToBounds() {
                return RemeasureToBounds;
            }

            public final ResizeMode scaleToBounds(ContentScale contentScale, Alignment alignment) {
                return SharedTransitionScopeKt.access$ScaleToBoundsCached(contentScale, alignment);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SharedContentConfig {
        /* renamed from: alternativeTargetBoundsInTransitionScopeAfterRemoval-cSwnlzA */
        default Rect mo52alternativeTargetBoundsInTransitionScopeAfterRemovalcSwnlzA(SharedContentState sharedContentState, Rect rect, long j) {
            return null;
        }

        default boolean getShouldKeepEnabledForOngoingAnimation() {
            return true;
        }

        default boolean isEnabled(SharedContentState sharedContentState) {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SharedContentState {
        private final MutableState config$delegate;
        private final MutableState internalState$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        private final Object key;

        public SharedContentState(Object obj, SharedContentConfig sharedContentConfig) {
            this.key = obj;
            this.config$delegate = SnapshotStateKt.mutableStateOf(sharedContentConfig, SnapshotStateKt.structuralEqualityPolicy());
        }

        private final SharedElementEntry getNonNullInternalState() {
            SharedElementEntry internalState$animation = getInternalState$animation();
            if (internalState$animation != null) {
                return internalState$animation;
            }
            Path$$ExternalSyntheticBUOutline0.m("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not been initialized.");
            return null;
        }

        public final Path getClipPathInOverlay() {
            return getNonNullInternalState().getClipPathInOverlay$animation();
        }

        public final SharedContentConfig getConfig$animation() {
            return (SharedContentConfig) this.config$delegate.getValue();
        }

        public final SharedElementEntry getInternalState$animation() {
            return (SharedElementEntry) this.internalState$delegate.getValue();
        }

        public final Object getKey() {
            return this.key;
        }

        public final SharedContentState getParentSharedContentState() {
            SharedElementEntry parentState = getNonNullInternalState().getParentState();
            if (parentState != null) {
                return parentState.getUserState();
            }
            return null;
        }

        public final void setConfig$animation(SharedContentConfig sharedContentConfig) {
            this.config$delegate.setValue(sharedContentConfig);
        }

        public final void setInternalState$animation(SharedElementEntry sharedElementEntry) {
            this.internalState$delegate.setValue(sharedElementEntry);
        }
    }

    OverlayClip OverlayClip(Shape shape);

    default SharedContentConfig SharedContentConfig() {
        return CachedSharedContentConfig.INSTANCE;
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    /* synthetic */ LayoutCoordinates getLookaheadScopeCoordinates(Placeable.PlacementScope placementScope);

    @Override // androidx.compose.ui.layout.LookaheadScope
    /* renamed from: localLookaheadPositionOf-au-aQtc, reason: not valid java name */
    /* bridge */ /* synthetic */ default long mo69localLookaheadPositionOfauaQtc(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2, long j, boolean z) {
        return super.mo69localLookaheadPositionOfauaQtc(layoutCoordinates, layoutCoordinates2, j, z);
    }

    default SharedContentState rememberSharedContentState(Object obj, SharedContentConfig sharedContentConfig, Composer composer, int i) {
        composer.startReplaceGroup(-148945892);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-148945892, i, -1, "androidx.compose.animation.SharedTransitionScope.rememberSharedContentState (SharedTransitionScope.kt:850)");
        }
        boolean zChanged = composer.changed(obj);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new SharedContentState(obj, sharedContentConfig);
            composer.updateRememberedValue(objRememberedValue);
        }
        SharedContentState sharedContentState = (SharedContentState) objRememberedValue;
        sharedContentState.setConfig$animation(sharedContentConfig);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return sharedContentState;
    }

    Modifier renderInSharedTransitionScopeOverlay(Modifier modifier, float f, Function0 function0);

    Modifier sharedBounds(Modifier modifier, SharedContentState sharedContentState, AnimatedVisibilityScope animatedVisibilityScope, EnterTransition enterTransition, ExitTransition exitTransition, BoundsTransform boundsTransform, ResizeMode resizeMode, PlaceholderSize placeholderSize, boolean z, float f, OverlayClip overlayClip);

    Modifier sharedElement(Modifier modifier, SharedContentState sharedContentState, AnimatedVisibilityScope animatedVisibilityScope, BoundsTransform boundsTransform, PlaceholderSize placeholderSize, boolean z, float f, OverlayClip overlayClip);

    Modifier sharedElementWithCallerManagedVisibility(Modifier modifier, SharedContentState sharedContentState, boolean z, BoundsTransform boundsTransform, PlaceholderSize placeholderSize, boolean z2, float f, OverlayClip overlayClip);

    default Modifier skipToLookaheadPosition(Modifier modifier, final Function0 function0) {
        return LookaheadScopeKt.approachLayout(modifier, new Function1() { // from class: androidx.compose.animation.SharedTransitionScope.skipToLookaheadPosition.2
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((IntSize) obj).getClass();
                return Boolean.FALSE;
            }
        }, new Function2() { // from class: androidx.compose.animation.SharedTransitionScope.skipToLookaheadPosition.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return (Boolean) function0.invoke();
            }
        }, new Function3() { // from class: androidx.compose.animation.SharedTransitionScope.skipToLookaheadPosition.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ApproachMeasureScope approachMeasureScope = (ApproachMeasureScope) obj;
                final Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
                final Function0 function02 = function0;
                final SharedTransitionScope sharedTransitionScope = this;
                return MeasureScope.layout$default(approachMeasureScope, placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), null, new Function1() { // from class: androidx.compose.animation.SharedTransitionScope$skipToLookaheadPosition$4$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        LayoutCoordinates coordinates;
                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj4;
                        if (!((Boolean) function02.invoke()).booleanValue() || (coordinates = placementScope.getCoordinates()) == null) {
                            placementScope.place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                        } else {
                            SharedTransitionScope sharedTransitionScope2 = sharedTransitionScope;
                            placementScope.m3854place70tqf50(placeableMo3825measureBRTryo0, IntOffsetKt.m4556roundk4lQ0M(Offset.m2834minusMKHz9U(coordinates.mo3829localPositionOfR5De75A(sharedTransitionScope2.getLookaheadScopeCoordinates(placementScope), Offset.m2834minusMKHz9U(sharedTransitionScope2.mo69localLookaheadPositionOfauaQtc(sharedTransitionScope2.getLookaheadScopeCoordinates(placementScope), coordinates, Offset.Companion.m2843getZeroF1C5BW0(), true), sharedTransitionScope2.getLookaheadScopeCoordinates(placementScope).mo3830localPositionOfS_NoaFU(coordinates, Offset.Companion.m2843getZeroF1C5BW0(), (6 & 4) != 0))), coordinates.mo3830localPositionOfS_NoaFU(sharedTransitionScope2.getLookaheadScopeCoordinates(placementScope), Offset.Companion.m2843getZeroF1C5BW0(), (6 & 4) != 0))), 0.0f);
                        }
                        return Unit.INSTANCE;
                    }
                }, 4, null);
            }
        });
    }

    Modifier skipToLookaheadSize(Modifier modifier, Function0 function0);

    @Override // androidx.compose.ui.layout.LookaheadScope
    /* synthetic */ LayoutCoordinates toLookaheadCoordinates(LayoutCoordinates layoutCoordinates);

    default SharedContentState rememberSharedContentState(Object obj, Composer composer, int i) {
        composer.startReplaceGroup(800730162);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(800730162, i, -1, "androidx.compose.animation.SharedTransitionScope.rememberSharedContentState (SharedTransitionScope.kt:828)");
        }
        SharedContentState sharedContentStateRememberSharedContentState = rememberSharedContentState(obj, SharedTransitionDefaults.SharedContentConfig.INSTANCE, composer, ((i << 3) & 896) | (i & 14) | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return sharedContentStateRememberSharedContentState;
    }
}
