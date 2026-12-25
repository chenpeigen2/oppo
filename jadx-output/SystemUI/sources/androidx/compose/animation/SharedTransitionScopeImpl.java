package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedTransitionScopeImpl implements SharedTransitionScope, LookaheadScope {
    public final /* synthetic */ LookaheadScope $$delegate_0;
    private LayoutCoordinates _nullableLookaheadRoot;
    private final CoroutineScope coroutineScope;
    private Function0 invalidateOverlay;
    private LookaheadAnimationVisualDebugHelper lookaheadAnimationVisualDebugHelper;
    private LayoutCoordinates nullableRoot;
    private Function0 testBlockToRun;
    private final MutableState isTransitionActive$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final Function0 observeAnimatingBlock = new Function0() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$observeAnimatingBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Collection<Object> collectionValues = this.this$0.sharedElements.toMap().values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext() && !((SharedElement) it.next()).isAnimating()) {
                }
            }
            return Unit.INSTANCE;
        }
    };
    private final SnapshotStateList renderers = SnapshotStateKt.mutableStateListOf();
    private final SnapshotStateMap sharedElements = SnapshotStateKt.mutableStateMapOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShapeBasedClip implements SharedTransitionScope.OverlayClip {
        private final Shape clipShape;
        private final Path path = AndroidPath_androidKt.Path();

        public ShapeBasedClip(Shape shape) {
            this.clipShape = shape;
        }

        @Override // androidx.compose.animation.SharedTransitionScope.OverlayClip
        public Path getClipPath(SharedTransitionScope.SharedContentState sharedContentState, Rect rect, LayoutDirection layoutDirection, Density density) {
            ((AndroidPath) this.path).reset();
            OutlineKt.addOutline(this.path, this.clipShape.mo170createOutlinePq9zytI(rect.m2854getSizeNHjbRc(), layoutDirection, density));
            ((AndroidPath) this.path).m2928translatek4lQ0M(rect.m2856getTopLeftF1C5BW0());
            return this.path;
        }

        public final Shape getClipShape() {
            return this.clipShape;
        }
    }

    public SharedTransitionScopeImpl(LookaheadScope lookaheadScope, CoroutineScope coroutineScope) {
        this.$$delegate_0 = lookaheadScope;
        this.coroutineScope = coroutineScope;
    }

    public static final SharedElement access$sharedElementsFor(Object obj, SharedTransitionScopeImpl sharedTransitionScopeImpl) {
        SharedElement sharedElement = (SharedElement) sharedTransitionScopeImpl.sharedElements.get(obj);
        if (sharedElement != null) {
            return sharedElement;
        }
        SharedElement sharedElement2 = new SharedElement(obj, sharedTransitionScopeImpl);
        sharedTransitionScopeImpl.sharedElements.put(obj, sharedElement2);
        return sharedElement2;
    }

    private final Collection<SharedElement> getSharedElementsIterator() {
        return this.sharedElements.toMap().values();
    }

    public static /* synthetic */ void getTestBlockToRun$annotations() {
    }

    private void setTransitionActive(boolean z) {
        this.isTransitionActive$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public SharedTransitionScope.OverlayClip OverlayClip(Shape shape) {
        return new ShapeBasedClip(shape);
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public /* bridge */ /* synthetic */ SharedTransitionScope.SharedContentConfig SharedContentConfig() {
        return super.SharedContentConfig();
    }

    public final void drawInOverlay$animation(ContentDrawScope contentDrawScope) {
        SnapshotStateList snapshotStateList = this.renderers;
        if (snapshotStateList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(snapshotStateList, new SharedTransitionScopeImpl$drawInOverlay$$inlined$sortBy$1());
        }
        SnapshotStateList snapshotStateList2 = this.renderers;
        int size = snapshotStateList2.size();
        for (int i = 0; i < size; i++) {
            ((LayerRenderer) snapshotStateList2.get(i)).drawInOverlay(contentDrawScope);
        }
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final Function0 getInvalidateOverlay() {
        return this.invalidateOverlay;
    }

    public final LookaheadAnimationVisualDebugHelper getLookaheadAnimationVisualDebugHelper$animation() {
        return this.lookaheadAnimationVisualDebugHelper;
    }

    public final LayoutCoordinates getLookaheadRoot$animation() {
        LayoutCoordinates layoutCoordinates = this._nullableLookaheadRoot;
        if (layoutCoordinates != null) {
            return layoutCoordinates;
        }
        Path$$ExternalSyntheticBUOutline0.m("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
        return null;
    }

    @Override // androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.LookaheadScope
    public LayoutCoordinates getLookaheadScopeCoordinates(Placeable.PlacementScope placementScope) {
        return this.$$delegate_0.getLookaheadScopeCoordinates(placementScope);
    }

    public final LayoutCoordinates getNullableRoot$animation() {
        return this.nullableRoot;
    }

    public final Function0 getObserveAnimatingBlock$animation() {
        return this.observeAnimatingBlock;
    }

    public final LayoutCoordinates getRoot$animation() {
        LayoutCoordinates layoutCoordinates = this.nullableRoot;
        if (layoutCoordinates != null) {
            return layoutCoordinates;
        }
        Path$$ExternalSyntheticBUOutline0.m("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
        return null;
    }

    public final Function0 getTestBlockToRun() {
        return this.testBlockToRun;
    }

    public final boolean isTransitionActive() {
        return ((Boolean) this.isTransitionActive$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.LookaheadScope
    /* renamed from: localLookaheadPositionOf-au-aQtc */
    public long mo69localLookaheadPositionOfauaQtc(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2, long j, boolean z) {
        return this.$$delegate_0.mo69localLookaheadPositionOfauaQtc(layoutCoordinates, layoutCoordinates2, j, z);
    }

    public final void onEntryAdded$animation(SharedElementEntry sharedElementEntry) {
        sharedElementEntry.getSharedElement().addEntry(sharedElementEntry);
        updateTransitionActiveness$animation();
        Iterator it = this.renderers.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            LayerRenderer layerRenderer = (LayerRenderer) it.next();
            SharedElementEntry sharedElementEntry2 = layerRenderer instanceof SharedElementEntry ? (SharedElementEntry) layerRenderer : null;
            if (Intrinsics.areEqual(sharedElementEntry2 != null ? sharedElementEntry2.getSharedElement() : null, sharedElementEntry.getSharedElement())) {
                break;
            } else {
                i++;
            }
        }
        if (i == this.renderers.getSize() - 1 || i == -1) {
            this.renderers.add(sharedElementEntry);
        } else {
            this.renderers.add(i + 1, sharedElementEntry);
        }
    }

    public final void onEntryRemoved$animation(SharedElementEntry sharedElementEntry) {
        SharedElement sharedElement = sharedElementEntry.getSharedElement();
        sharedElement.removeEntry(sharedElementEntry);
        updateTransitionActiveness$animation();
        this.renderers.remove(sharedElementEntry);
        if (sharedElement.getAllEntries().isEmpty()) {
            BuildersKt.launch$default(sharedElement.getScope().coroutineScope, null, null, new SharedTransitionScopeImpl$onEntryRemoved$2$1(sharedElement, sharedElementEntry, null), 3);
        }
    }

    public final void onLayerRendererCreated$animation(LayerRenderer layerRenderer) {
        this.renderers.add(layerRenderer);
    }

    public final void onLayerRendererRemoved$animation(LayerRenderer layerRenderer) {
        this.renderers.remove(layerRenderer);
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public /* bridge */ /* synthetic */ SharedTransitionScope.SharedContentState rememberSharedContentState(Object obj, SharedTransitionScope.SharedContentConfig sharedContentConfig, Composer composer, int i) {
        return super.rememberSharedContentState(obj, sharedContentConfig, composer, i);
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public Modifier renderInSharedTransitionScopeOverlay(Modifier modifier, float f, Function0 function0) {
        return modifier.then(new RenderInTransitionOverlayNodeElement(this, function0, f));
    }

    public final void setInvalidateOverlay(Function0 function0) {
        this.invalidateOverlay = function0;
    }

    public final void setLookaheadAnimationVisualDebugHelper$animation(LookaheadAnimationVisualDebugHelper lookaheadAnimationVisualDebugHelper) {
        this.lookaheadAnimationVisualDebugHelper = lookaheadAnimationVisualDebugHelper;
    }

    public final void setLookaheadRoot$animation(LayoutCoordinates layoutCoordinates) {
        this._nullableLookaheadRoot = layoutCoordinates;
    }

    public final void setRoot$animation(LayoutCoordinates layoutCoordinates) {
        this.nullableRoot = layoutCoordinates;
    }

    public final void setTestBlockToRun(Function0 function0) {
        this.testBlockToRun = function0;
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public Modifier sharedBounds(Modifier modifier, final SharedTransitionScope.SharedContentState sharedContentState, final AnimatedVisibilityScope animatedVisibilityScope, final EnterTransition enterTransition, final ExitTransition exitTransition, BoundsTransform boundsTransform, final SharedTransitionScope.ResizeMode resizeMode, SharedTransitionScope.PlaceholderSize placeholderSize, boolean z, float f, SharedTransitionScope.OverlayClip overlayClip) {
        return ComposedModifierKt.composed(ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), new SharedTransitionScopeImpl$sharedBoundsImpl$1(sharedContentState, animatedVisibilityScope.getTransition(), new Function1() { // from class: androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((EnterExitState) obj) == EnterExitState.Visible);
            }
        }, this, placeholderSize, false, overlayClip, f, z, boundsTransform)), InspectableValueKt.getNoInspectorInfo(), new Function3() { // from class: androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier modifierCreateContentScaleModifier;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Number) obj3).intValue();
                composer.startReplaceGroup(-233734437);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-233734437, iIntValue, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.<anonymous> (SharedTransitionScope.kt:1087)");
                }
                Transition transition = animatedVisibilityScope.getTransition();
                EnterTransition enterTransition2 = enterTransition;
                ExitTransition exitTransition2 = exitTransition;
                boolean zChangedInstance = composer.changedInstance(sharedContentState);
                final SharedTransitionScope.SharedContentState sharedContentState2 = sharedContentState;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            SharedElement sharedElement;
                            SharedElementEntry internalState$animation = sharedContentState2.getInternalState$animation();
                            return Boolean.valueOf((internalState$animation == null || (sharedElement = internalState$animation.getSharedElement()) == null) ? false : sharedElement.getFoundMatch());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierCreateModifier = EnterExitTransitionKt.createModifier(transition, enterTransition2, exitTransition2, false, (Function0) objRememberedValue, "enter/exit for " + sharedContentState.getKey(), composer, 0, 4);
                if (resizeMode instanceof ScaleToBoundsImpl) {
                    composer.startReplaceGroup(-1039792755);
                    Modifier.Companion companion = Modifier.Companion;
                    ScaleToBoundsImpl scaleToBoundsImpl = (ScaleToBoundsImpl) resizeMode;
                    boolean zChangedInstance2 = composer.changedInstance(sharedContentState);
                    final SharedTransitionScope.SharedContentState sharedContentState3 = sharedContentState;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                SharedElement sharedElement;
                                SharedElementEntry internalState$animation = sharedContentState3.getInternalState$animation();
                                return Boolean.valueOf((internalState$animation == null || (sharedElement = internalState$animation.getSharedElement()) == null) ? false : sharedElement.getFoundMatch());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    modifierCreateContentScaleModifier = SkipToLookaheadSizeNodeKt.createContentScaleModifier(companion, scaleToBoundsImpl, (Function0) objRememberedValue2);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1039175545);
                    composer.endReplaceGroup();
                    modifierCreateContentScaleModifier = Modifier.Companion;
                }
                Modifier modifierThen = modifierCreateModifier.then(modifierCreateContentScaleModifier);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return modifierThen;
            }
        });
    }

    public final Modifier sharedBoundsWithCallerManagedVisibility$animation(Modifier modifier, SharedTransitionScope.SharedContentState sharedContentState, final boolean z, BoundsTransform boundsTransform, SharedTransitionScope.PlaceholderSize placeholderSize, boolean z2, float f, SharedTransitionScope.OverlayClip overlayClip) {
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), new SharedTransitionScopeImpl$sharedBoundsImpl$1(sharedContentState, null, new Function1() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBoundsWithCallerManagedVisibility$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z);
            }
        }, this, placeholderSize, false, overlayClip, f, z2, boundsTransform));
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public Modifier sharedElement(Modifier modifier, SharedTransitionScope.SharedContentState sharedContentState, AnimatedVisibilityScope animatedVisibilityScope, BoundsTransform boundsTransform, SharedTransitionScope.PlaceholderSize placeholderSize, boolean z, float f, SharedTransitionScope.OverlayClip overlayClip) {
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), new SharedTransitionScopeImpl$sharedBoundsImpl$1(sharedContentState, animatedVisibilityScope.getTransition(), new Function1() { // from class: androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((EnterExitState) obj) == EnterExitState.Visible);
            }
        }, this, placeholderSize, true, overlayClip, f, z, boundsTransform));
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public Modifier sharedElementWithCallerManagedVisibility(Modifier modifier, SharedTransitionScope.SharedContentState sharedContentState, final boolean z, BoundsTransform boundsTransform, SharedTransitionScope.PlaceholderSize placeholderSize, boolean z2, float f, SharedTransitionScope.OverlayClip overlayClip) {
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), new SharedTransitionScopeImpl$sharedBoundsImpl$1(sharedContentState, null, new Function1() { // from class: androidx.compose.animation.SharedTransitionScopeImpl.sharedElementWithCallerManagedVisibility.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z);
            }
        }, this, placeholderSize, true, overlayClip, f, z2, boundsTransform));
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public /* bridge */ /* synthetic */ Modifier skipToLookaheadPosition(Modifier modifier, Function0 function0) {
        return super.skipToLookaheadPosition(modifier, function0);
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public Modifier skipToLookaheadSize(Modifier modifier, Function0 function0) {
        return modifier.then(new SkipToLookaheadSizeElement(null, function0));
    }

    @Override // androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.LookaheadScope
    public LayoutCoordinates toLookaheadCoordinates(LayoutCoordinates layoutCoordinates) {
        return this.$$delegate_0.toLookaheadCoordinates(layoutCoordinates);
    }

    public final void updateTransitionActiveness$animation() {
        Collection<Object> collectionValues = this.sharedElements.toMap().values();
        Iterator<T> it = collectionValues.iterator();
        boolean z = false;
        while (it.hasNext()) {
            SharedElement sharedElement = (SharedElement) it.next();
            z = z || (sharedElement.getFoundMatch() && sharedElement.isAnimating());
            sharedElement.updateMatch$animation();
        }
        if (z != isTransitionActive()) {
            setTransitionActive(z);
            if (z) {
                return;
            }
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                ((SharedElement) it2.next()).onSharedTransitionFinished();
            }
        }
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public /* bridge */ /* synthetic */ SharedTransitionScope.SharedContentState rememberSharedContentState(Object obj, Composer composer, int i) {
        return super.rememberSharedContentState(obj, composer, i);
    }
}
