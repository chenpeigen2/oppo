package com.android.compose.animation.scene;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.LookaheadScopeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.Overlay;
import com.android.compose.animation.scene.content.Scene;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.debug.StlDebugConfig;
import com.android.compose.animation.scene.mechanics.UserActionGestureScope;
import com.android.systemui.compose.ComposeInitializer$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SceneTransitionLayoutImpl {
    private LookaheadScope _lookaheadScope;
    private SnapshotStateMap _movableContents;
    private Map<OverlayKey, Overlay> _overlays;
    private Map<ValueKey, Map<ElementKey, SharedValue>> _sharedValues;
    private UserActionGestureScope _userActionGestureScope;
    private final List<Ancestor> ancestors;
    private final CoroutineScope animationScope;
    private final String debugName;
    private DecayAnimationSpec decayAnimationSpec;
    private Density density;
    public final float directionChangeSlop;
    private final Map<ElementKey, Element> elements;
    private final DraggableHandler horizontalDraggableHandler;
    public final boolean implicitTestTags;
    private LayoutDirection layoutDirection;
    private List<Overlay> overlaysToAlwaysCompose;
    private List<Scene> scenesToAlwaysCompose;
    private final MutableSceneTransitionLayoutStateImpl state;
    private SwipeDetector swipeDetector;
    private SwipeSourceDetector swipeSourceDetector;
    public float transitionInterceptionThreshold;
    private final DraggableHandler verticalDraggableHandler;
    private final SnapshotStateMap scenes = new SnapshotStateMap();
    private final ElementStateScopeImpl elementStateScope = new ElementStateScopeImpl(this);
    private final PropertyTransformationScopeImpl propertyTransformationScope = new PropertyTransformationScopeImpl(this);
    public long lastSize = IntSize.Companion.m4577getZeroYbymL2g();
    private final NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
    private final SceneTransitionLayoutImpl$nestedScrollConnection$1 nestedScrollConnection = new SceneTransitionLayoutImpl$nestedScrollConnection$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverlayToCompose {
        public final boolean isInvisible;
        private final Overlay overlay;

        public OverlayToCompose(Overlay overlay, boolean z) {
            this.overlay = overlay;
            this.isInvisible = z;
        }

        public final Overlay component1() {
            return this.overlay;
        }

        public final OverlayToCompose copy(Overlay overlay, boolean z) {
            return new OverlayToCompose(overlay, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OverlayToCompose)) {
                return false;
            }
            OverlayToCompose overlayToCompose = (OverlayToCompose) obj;
            return Intrinsics.areEqual(this.overlay, overlayToCompose.overlay) && this.isInvisible == overlayToCompose.isInvisible;
        }

        public final Overlay getOverlay() {
            return this.overlay;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isInvisible) + (this.overlay.hashCode() * 31);
        }

        public String toString() {
            return "OverlayToCompose(overlay=" + this.overlay + ", isInvisible=" + this.isInvisible + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SceneToCompose {
        public final boolean isInvisible;
        private final Scene scene;

        public SceneToCompose(Scene scene, boolean z) {
            this.scene = scene;
            this.isInvisible = z;
        }

        public final Scene component1() {
            return this.scene;
        }

        public final SceneToCompose copy(Scene scene, boolean z) {
            return new SceneToCompose(scene, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SceneToCompose)) {
                return false;
            }
            SceneToCompose sceneToCompose = (SceneToCompose) obj;
            return Intrinsics.areEqual(this.scene, sceneToCompose.scene) && this.isInvisible == sceneToCompose.isInvisible;
        }

        public final Scene getScene() {
            return this.scene;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isInvisible) + (this.scene.hashCode() * 31);
        }

        public String toString() {
            return "SceneToCompose(scene=" + this.scene + ", isInvisible=" + this.isInvisible + ")";
        }
    }

    public static Unit $r8$lambda$AgKzjbNh2baCx3mQfMCCxK7FaDc(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, BoxScopeInstance boxScopeInstance, LookaheadScope lookaheadScope, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1261608669, i, -1, "com.android.compose.animation.scene.SceneTransitionLayoutImpl.Content.<anonymous>.<anonymous> (SceneTransitionLayoutImpl.kt:530)");
        }
        if (sceneTransitionLayoutImpl._lookaheadScope == null) {
            sceneTransitionLayoutImpl._lookaheadScope = lookaheadScope;
        }
        sceneTransitionLayoutImpl.BackHandler(composer, 0);
        sceneTransitionLayoutImpl.Scenes(composer, 0);
        sceneTransitionLayoutImpl.Overlays(boxScopeInstance, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$bPeuYQ3ylR4LN67npR7up8ivvNQ(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, OverlayKey overlayKey) {
        if (((Boolean) sceneTransitionLayoutImpl.state.getCanHideOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().invoke(overlayKey)).booleanValue()) {
            sceneTransitionLayoutImpl.state.hideOverlay(overlayKey, sceneTransitionLayoutImpl.animationScope, null);
        }
        return Unit.INSTANCE;
    }

    public SceneTransitionLayoutImpl(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, Density density, LayoutDirection layoutDirection, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, float f, DecayAnimationSpec decayAnimationSpec, Function1 function1, CoroutineScope coroutineScope, float f2, Map<ElementKey, Element> map, List<Ancestor> list, boolean z, String str, LookaheadScope lookaheadScope, OverscrollFactory overscrollFactory) {
        this.state = mutableSceneTransitionLayoutStateImpl;
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.swipeSourceDetector = swipeSourceDetector;
        this.swipeDetector = swipeDetector;
        this.transitionInterceptionThreshold = f;
        this.decayAnimationSpec = decayAnimationSpec;
        this.animationScope = coroutineScope;
        this.directionChangeSlop = f2;
        this.elements = map;
        this.ancestors = list;
        this.implicitTestTags = z;
        this.debugName = str;
        this._lookaheadScope = lookaheadScope;
        updateContents$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(function1, this.layoutDirection, overscrollFactory);
        Orientation orientation = Orientation.Horizontal;
        SceneTransitionLayoutImpl$$ExternalSyntheticLambda1 sceneTransitionLayoutImpl$$ExternalSyntheticLambda1 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda1(0);
        sceneTransitionLayoutImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.horizontalDraggableHandler = new DraggableHandler(this, orientation, sceneTransitionLayoutImpl$$ExternalSyntheticLambda1);
        Orientation orientation2 = Orientation.Vertical;
        SceneTransitionLayoutImpl$$ExternalSyntheticLambda1 sceneTransitionLayoutImpl$$ExternalSyntheticLambda12 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda1(1);
        sceneTransitionLayoutImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.verticalDraggableHandler = new DraggableHandler(this, orientation2, sceneTransitionLayoutImpl$$ExternalSyntheticLambda12);
        mutableSceneTransitionLayoutStateImpl.checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
    }

    public static final Map access$resolveUserActions(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey, Map map, LayoutDirection layoutDirection) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(((UserAction) entry.getKey()).resolve$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(layoutDirection), entry.getValue());
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            UserAction.Resolved resolved = (UserAction.Resolved) entry2.getKey();
            UserActionResult userActionResult = (UserActionResult) entry2.getValue();
            if (userActionResult instanceof UserActionResult.ChangeScene) {
                if (Intrinsics.areEqual(contentKey, ((UserActionResult.ChangeScene) userActionResult).getToScene())) {
                    throw new IllegalStateException("Transition to the same scene is not supported. ".concat(checkUserActions$lambda$17$details(contentKey, resolved, userActionResult)).toString());
                }
            } else if (userActionResult instanceof UserActionResult.ReplaceByOverlay) {
                if (!(contentKey instanceof OverlayKey)) {
                    Path$$ExternalSyntheticBUOutline0.m((Object) "ReplaceByOverlay() can only be used for overlays, not scenes. ".concat(checkUserActions$lambda$17$details(contentKey, resolved, userActionResult)));
                    return null;
                }
                if (contentKey.equals(((UserActionResult.ReplaceByOverlay) userActionResult).getOverlay())) {
                    Path$$ExternalSyntheticBUOutline0.m((Object) "Transition to the same overlay is not supported. ".concat(checkUserActions$lambda$17$details(contentKey, resolved, userActionResult)));
                    return null;
                }
            } else if (!(userActionResult instanceof UserActionResult.ShowOverlay) && !(userActionResult instanceof UserActionResult.HideOverlay)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return linkedHashMap;
    }

    public static final String checkUserActions$lambda$17$details(ContentKey contentKey, UserAction.Resolved resolved, UserActionResult userActionResult) {
        return "Content " + contentKey + ", action " + resolved + ", result " + userActionResult + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<OverlayKey, Overlay> getOverlays() {
        Map<OverlayKey, Overlay> map = this._overlays;
        if (map != null) {
            return map;
        }
        SnapshotStateMap snapshotStateMap = new SnapshotStateMap();
        this._overlays = snapshotStateMap;
        return snapshotStateMap;
    }

    public static void overlaysToComposeOrderedByZIndex$lambda$48$maybeAdd$43$default(Set set, List list, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, OverlayKey overlayKey) {
        if (set.add(overlayKey)) {
            list.add(new OverlayToCompose(sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey), false));
        }
    }

    public static void scenesToCompose$lambda$31$maybeAdd$default(Set set, List list, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, SceneKey sceneKey) {
        if (set.add(sceneKey)) {
            list.add(new SceneToCompose(sceneTransitionLayoutImpl.scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneKey), false));
        }
    }

    public final void BackHandler(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-770610215);
        int i2 = i | (composerStartRestartGroup.changed(this) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-770610215, i2, -1, "com.android.compose.animation.scene.SceneTransitionLayoutImpl.BackHandler (SceneTransitionLayoutImpl.kt:545)");
            }
            PredictiveBackHandlerKt.PredictiveBackHandler(this, contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getUserActions().get(Back.Resolved.INSTANCE), composerStartRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda5 sceneTransitionLayoutImpl$$ExternalSyntheticLambda5 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda5(1);
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneTransitionLayoutImpl$$ExternalSyntheticLambda5);
        }
    }

    public final void Content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1154610664);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1154610664, i2, -1, "com.android.compose.animation.scene.SceneTransitionLayoutImpl.Content (SceneTransitionLayoutImpl.kt:496)");
            }
            StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1386976998);
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierThen = SwipeToSceneKt.swipeToScene(SwipeToSceneKt.swipeToScene(NestedScrollModifierKt.nestedScroll(modifier, this.nestedScrollConnection, this.nestedScrollDispatcher), this.horizontalDraggableHandler), this.verticalDraggableHandler).then(new LayoutElement(this, this.state.getTransitionState()));
            if (this.implicitTestTags) {
                modifierThen = modifierThen.then(TestTagKt.testTag(Modifier.Companion, "SceneTransitionLayoutRootContent"));
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda3 sceneTransitionLayoutImpl$$ExternalSyntheticLambda3 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda3();
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda3.f$0 = this;
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda3.f$1 = boxScopeInstance;
            VarHandle.storeStoreFence();
            LookaheadScopeKt.LookaheadScope(ComposableLambdaKt.rememberComposableLambda(1261608669, true, sceneTransitionLayoutImpl$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda4 sceneTransitionLayoutImpl$$ExternalSyntheticLambda4 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda4();
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda4.f$0 = this;
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda4.f$1 = modifier;
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda4.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneTransitionLayoutImpl$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0258  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Overlays(androidx.compose.foundation.layout.BoxScope r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SceneTransitionLayoutImpl.Overlays(androidx.compose.foundation.layout.BoxScope, androidx.compose.runtime.Composer, int):void");
    }

    public final void Scenes(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(407513209);
        int i2 = (composerStartRestartGroup.changed(this) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(407513209, i2, -1, "com.android.compose.animation.scene.SceneTransitionLayoutImpl.Scenes (SceneTransitionLayoutImpl.kt:551)");
            }
            List<TransitionState.Transition> currentTransitions = this.state.getCurrentTransitions();
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (currentTransitions.isEmpty()) {
                scenesToCompose$lambda$31$maybeAdd$default(linkedHashSet, listCreateListBuilder, this, this.state.getTransitionState().getCurrentScene());
            } else {
                int size = currentTransitions.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i3 = size - 1;
                        TransitionState.Transition transition = currentTransitions.get(size);
                        if (transition instanceof TransitionState.Transition.ChangeScene) {
                            TransitionState.Transition.ChangeScene changeScene = (TransitionState.Transition.ChangeScene) transition;
                            scenesToCompose$lambda$31$maybeAdd$default(linkedHashSet, listCreateListBuilder, this, changeScene.getToScene());
                            scenesToCompose$lambda$31$maybeAdd$default(linkedHashSet, listCreateListBuilder, this, changeScene.getFromScene());
                        } else if (transition instanceof TransitionState.Transition.ShowOrHideOverlay) {
                            scenesToCompose$lambda$31$maybeAdd$default(linkedHashSet, listCreateListBuilder, this, ((TransitionState.Transition.ShowOrHideOverlay) transition).getFromOrToScene());
                        } else if (!(transition instanceof TransitionState.Transition.ReplaceOverlay)) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                        if (i3 < 0) {
                            break;
                        } else {
                            size = i3;
                        }
                    }
                }
                scenesToCompose$lambda$31$maybeAdd$default(linkedHashSet, listCreateListBuilder, this, ((TransitionState.Transition) CollectionsKt___CollectionsKt.last((List) currentTransitions)).getCurrentScene());
            }
            List<Scene> list = this.scenesToAlwaysCompose;
            if (list != null) {
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    SceneKey key = list.get(i4).getKey();
                    if (linkedHashSet.add(key)) {
                        listCreateListBuilder.add(new SceneToCompose(scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(key), true));
                    }
                }
            }
            List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
            int size3 = listBuild.size();
            for (int i5 = 0; i5 < size3; i5++) {
                SceneToCompose sceneToCompose = (SceneToCompose) listBuild.get(i5);
                Scene sceneComponent1 = sceneToCompose.component1();
                boolean z = sceneToCompose.isInvisible;
                composerStartRestartGroup.startMovableGroup(1449736245, sceneComponent1.getKey());
                Modifier modifierThen = Modifier.Companion.then(new ContentElement(sceneComponent1.getZIndex(), z));
                StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
                sceneComponent1.Content(modifierThen, z, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endMovableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda5 sceneTransitionLayoutImpl$$ExternalSyntheticLambda5 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda5(0);
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneTransitionLayoutImpl$$ExternalSyntheticLambda5);
        }
    }

    public final Content content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ContentKey contentKey) {
        if (contentKey instanceof SceneKey) {
            return scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout((SceneKey) contentKey);
        }
        if (contentKey instanceof OverlayKey) {
            return overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout((OverlayKey) contentKey);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final Content contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        Set<OverlayKey> currentOverlays = this.state.getTransitionState().getCurrentOverlays();
        Overlay overlay = null;
        if (!currentOverlays.isEmpty()) {
            Overlay overlay2 = null;
            for (OverlayKey overlayKey : currentOverlays) {
                Float fValueOf = overlay2 != null ? Float.valueOf(overlay2.getZIndex()) : null;
                Overlay overlayOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey);
                if (fValueOf == null || overlayOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.getZIndex() > fValueOf.floatValue()) {
                    overlay2 = overlayOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
                }
            }
            overlay = overlay2;
        }
        return overlay != null ? overlay : scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(this.state.getTransitionState().getCurrentScene());
    }

    public final List<Ancestor> getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.ancestors;
    }

    public final CoroutineScope getAnimationScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.animationScope;
    }

    public final String getDebugName$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.debugName;
    }

    public final DecayAnimationSpec getDecayAnimationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.decayAnimationSpec;
    }

    public final Density getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.density;
    }

    public final float getDirectionChangeSlop$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.directionChangeSlop;
    }

    public final ElementStateScopeImpl getElementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.elementStateScope;
    }

    public final Map<ElementKey, Element> getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.elements;
    }

    public final DraggableHandler getHorizontalDraggableHandler$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.horizontalDraggableHandler;
    }

    public final boolean getImplicitTestTags$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.implicitTestTags;
    }

    /* renamed from: getLastSize-YbymL2g$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, reason: not valid java name */
    public final long m4903x150c1984() {
        return this.lastSize;
    }

    public final LayoutDirection getLayoutDirection$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.layoutDirection;
    }

    public final LookaheadScope getLookaheadScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        LookaheadScope lookaheadScope = this._lookaheadScope;
        lookaheadScope.getClass();
        return lookaheadScope;
    }

    public final SnapshotStateMap getMovableContents() {
        SnapshotStateMap snapshotStateMap = this._movableContents;
        if (snapshotStateMap != null) {
            return snapshotStateMap;
        }
        SnapshotStateMap snapshotStateMap2 = new SnapshotStateMap();
        this._movableContents = snapshotStateMap2;
        return snapshotStateMap2;
    }

    public final PropertyTransformationScopeImpl getPropertyTransformationScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.propertyTransformationScope;
    }

    public final Map<ValueKey, Map<ElementKey, SharedValue>> getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        if (!this.ancestors.isEmpty()) {
            return this.ancestors.get(0).getLayoutImpl().getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        Map<ValueKey, Map<ElementKey, SharedValue>> map = this._sharedValues;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this._sharedValues = linkedHashMap;
        return linkedHashMap;
    }

    public final MutableSceneTransitionLayoutStateImpl getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.state;
    }

    public final SwipeDetector getSwipeDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.swipeDetector;
    }

    public final SwipeSourceDetector getSwipeSourceDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.swipeSourceDetector;
    }

    public final float getTransitionInterceptionThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.transitionInterceptionThreshold;
    }

    public final UserActionGestureScope getUserActionGestureScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        UserActionGestureScope userActionGestureScope = this._userActionGestureScope;
        if (userActionGestureScope != null) {
            return userActionGestureScope;
        }
        UserActionGestureScopeImpl userActionGestureScopeImpl = new UserActionGestureScopeImpl(this);
        this._userActionGestureScope = userActionGestureScopeImpl;
        return userActionGestureScopeImpl;
    }

    public final DraggableHandler getVerticalDraggableHandler$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.verticalDraggableHandler;
    }

    public final void hideOverlays$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(UserActionResult.ShowOverlay.HideCurrentOverlays hideCurrentOverlays) {
        if (Intrinsics.areEqual(hideCurrentOverlays, UserActionResult.ShowOverlay.HideCurrentOverlays.None.INSTANCE)) {
            return;
        }
        if (Intrinsics.areEqual(hideCurrentOverlays, UserActionResult.ShowOverlay.HideCurrentOverlays.All.INSTANCE)) {
            Iterator it = new HashSet(this.state.getCurrentOverlays()).iterator();
            while (it.hasNext()) {
                OverlayKey overlayKey = (OverlayKey) it.next();
                overlayKey.getClass();
                if (((Boolean) this.state.getCanHideOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().invoke(overlayKey)).booleanValue()) {
                    this.state.hideOverlay(overlayKey, this.animationScope, null);
                }
            }
            return;
        }
        if (!(hideCurrentOverlays instanceof UserActionResult.ShowOverlay.HideCurrentOverlays.Some)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        for (OverlayKey overlayKey2 : ((UserActionResult.ShowOverlay.HideCurrentOverlays.Some) hideCurrentOverlays).getOverlays()) {
            if (((Boolean) this.state.getCanHideOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().invoke(overlayKey2)).booleanValue()) {
                this.state.hideOverlay(overlayKey2, this.animationScope, null);
            }
        }
    }

    public final boolean isAncestorContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ContentKey contentKey) {
        List<Ancestor> list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(list.get(i).getInContent(), contentKey)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isLocalContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ContentKey contentKey) {
        if (contentKey instanceof SceneKey) {
            return this.scenes.containsKey(contentKey);
        }
        if (contentKey instanceof OverlayKey) {
            return getOverlays().containsKey(contentKey);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public final Overlay overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(OverlayKey overlayKey) {
        Ancestor ancestor;
        SceneTransitionLayoutImpl layoutImpl;
        Map<OverlayKey, Overlay> overlays;
        Overlay overlay = getOverlays().get(overlayKey);
        if (overlay == null) {
            List<Ancestor> list = this.ancestors;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    ancestor = null;
                    break;
                }
                ancestor = list.get(i);
                if (ancestor.getLayoutImpl().getOverlays().get(overlayKey) != null) {
                    break;
                }
                i++;
            }
            Ancestor ancestor2 = ancestor;
            overlay = (ancestor2 == null || (layoutImpl = ancestor2.getLayoutImpl()) == null || (overlays = layoutImpl.getOverlays()) == null) ? null : overlays.get(overlayKey);
        }
        if (overlay != null) {
            return overlay;
        }
        ComposeInitializer$$ExternalSyntheticBUOutline0.m("Overlay ", overlayKey, " is not configured");
        return null;
    }

    public final Map<OverlayKey, Overlay> overlaysOrNullForTest$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this._overlays;
    }

    public final Scene scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey) {
        Ancestor ancestor;
        SceneTransitionLayoutImpl layoutImpl;
        SnapshotStateMap snapshotStateMap;
        Scene scene = (Scene) this.scenes.get(sceneKey);
        if (scene == null) {
            List<Ancestor> list = this.ancestors;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    ancestor = null;
                    break;
                }
                ancestor = list.get(i);
                if (ancestor.getLayoutImpl().scenes.get(sceneKey) != null) {
                    break;
                }
                i++;
            }
            Ancestor ancestor2 = ancestor;
            scene = (ancestor2 == null || (layoutImpl = ancestor2.getLayoutImpl()) == null || (snapshotStateMap = layoutImpl.scenes) == null) ? null : (Scene) snapshotStateMap.get(sceneKey);
        }
        if (scene != null) {
            return scene;
        }
        ComposeInitializer$$ExternalSyntheticBUOutline0.m("Scene ", sceneKey, " is not configured");
        return null;
    }

    /* renamed from: setContentsAndLayoutTargetSizeForTest-ozmzZPI$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, reason: not valid java name */
    public final void m4904x4bde3a72(long j) {
        this.lastSize = j;
        Iterator it = CollectionsKt___CollectionsKt.plus((Collection) this.scenes.getValues(), (Iterable) getOverlays().values()).iterator();
        while (it.hasNext()) {
            ((Content) it.next()).m4927setTargetSizeozmzZPI(j);
        }
    }

    public final void setDecayAnimationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(DecayAnimationSpec decayAnimationSpec) {
        this.decayAnimationSpec = decayAnimationSpec;
    }

    public final void setDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Density density) {
        this.density = density;
    }

    /* renamed from: setLastSize-ozmzZPI$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, reason: not valid java name */
    public final void m4905x77b1cea7(long j) {
        this.lastSize = j;
    }

    public final void setLayoutDirection$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
    }

    public final void setSwipeDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SwipeDetector swipeDetector) {
        this.swipeDetector = swipeDetector;
    }

    public final void setSwipeSourceDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SwipeSourceDetector swipeSourceDetector) {
        this.swipeSourceDetector = swipeSourceDetector;
    }

    public final void setTransitionInterceptionThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(float f) {
        this.transitionInterceptionThreshold = f;
    }

    public final void updateContents$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1, LayoutDirection layoutDirection, OverscrollFactory overscrollFactory) {
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(this.scenes.getKeys());
        Set linkedHashSet = this._overlays == null ? new LinkedHashSet() : CollectionsKt___CollectionsKt.toMutableSet(getOverlays().keySet());
        long globalZIndex = this.ancestors.isEmpty() ? 0L : content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(((Ancestor) CollectionsKt___CollectionsKt.last((List) this.ancestors)).getInContent()).getGlobalZIndex();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        SceneTransitionLayoutImpl$updateContents$1 sceneTransitionLayoutImpl$updateContents$1 = new SceneTransitionLayoutImpl$updateContents$1();
        sceneTransitionLayoutImpl$updateContents$1.$overlaysDefined = ref$BooleanRef;
        sceneTransitionLayoutImpl$updateContents$1.$scenesToRemove = mutableSet;
        sceneTransitionLayoutImpl$updateContents$1.this$0 = this;
        sceneTransitionLayoutImpl$updateContents$1.$layoutDirection = layoutDirection;
        sceneTransitionLayoutImpl$updateContents$1.$parentZIndex = globalZIndex;
        sceneTransitionLayoutImpl$updateContents$1.$zIndex = ref$IntRef;
        sceneTransitionLayoutImpl$updateContents$1.$defaultEffectFactory = overscrollFactory;
        sceneTransitionLayoutImpl$updateContents$1.$overlaysToRemove = linkedHashSet;
        VarHandle.storeStoreFence();
        function1.invoke(sceneTransitionLayoutImpl$updateContents$1);
        Iterator it = mutableSet.iterator();
        while (it.hasNext()) {
            this.scenes.remove((SceneKey) it.next());
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            getOverlays().remove((OverlayKey) it2.next());
        }
    }
}
