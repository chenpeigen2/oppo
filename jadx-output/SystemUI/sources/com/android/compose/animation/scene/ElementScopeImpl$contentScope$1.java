package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.gesture.NestedScrollableBound;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementScopeImpl$contentScope$1 implements ElementContentScope, ContentScope, BoxScope {
    public /* synthetic */ ContentScope $$delegate_0;
    public /* synthetic */ BoxScope $$delegate_1;

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(-1364958317);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1364958317, i, -1, "com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.Element (MovableElement.kt:0)");
        }
        this.$$delegate_0.Element(elementKey, modifier, function3, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(-623905685);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-623905685, i, -1, "com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.ElementWithValues (MovableElement.kt:0)");
        }
        this.$$delegate_0.ElementWithValues(elementKey, modifier, function3, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(-1667118533);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1667118533, i, -1, "com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.MovableElement (MovableElement.kt:0)");
        }
        this.$$delegate_0.MovableElement(movableElementKey, modifier, function3, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope
    public final void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, String str, Modifier modifier, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function1, Composer composer, int i) {
        composer.startReplaceGroup(1489927515);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1489927515, i, -1, "com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.NestedSceneTransitionLayout (MovableElement.kt:0)");
        }
        ContentScope.ComposeDefaultImpls.NestedSceneTransitionLayout$default(sceneTransitionLayoutState, str, modifier, swipeSourceDetector, swipeDetector, function1, this.$$delegate_0, composer, i & 524286, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ElementBoxScope
    public final Modifier align(Modifier modifier, Alignment alignment) {
        return this.$$delegate_1.align(modifier, alignment);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope
    public final AnimatedState animateContentValueAsState(Object obj, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i) {
        composer.startReplaceGroup(-1918405247);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1918405247, i, -1, "com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.animateContentValueAsState (MovableElement.kt:0)");
        }
        AnimatedState animatedStateAnimateContentValueAsState = this.$$delegate_0.animateContentValueAsState(obj, valueKey, sharedValueType, z, composer, i & 8190);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return animatedStateAnimateContentValueAsState;
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Float currentAlpha(ElementKey elementKey) {
        return this.$$delegate_0.currentAlpha(elementKey);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Scale currentScale(ElementKey elementKey) {
        return this.$$delegate_0.currentScale(elementKey);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound) {
        return this.$$delegate_0.disableSwipesWhenScrolling(modifier, nestedScrollableBound);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Modifier element(Modifier modifier, ElementKey elementKey) {
        return this.$$delegate_0.element(modifier, elementKey);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public ContentKey getContentKey() {
        return this.$$delegate_0.getContentKey();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope
    public OverscrollEffect getHorizontalOverscrollEffect() {
        return this.$$delegate_0.getHorizontalOverscrollEffect();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public SceneTransitionLayoutState getLayoutState() {
        return this.$$delegate_0.getLayoutState();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public LookaheadScope getLookaheadScope() {
        return this.$$delegate_0.getLookaheadScope();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope
    public OverscrollEffect getVerticalOverscrollEffect() {
        return this.$$delegate_0.getVerticalOverscrollEffect();
    }

    @Override // com.android.compose.animation.scene.ContentScope
    public final boolean isAlwaysComposedContentVisible() {
        return this.$$delegate_0.isAlwaysComposedContentVisible();
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ElementBoxScope
    public final Modifier matchParentSize(Modifier modifier) {
        return this.$$delegate_1.matchParentSize(modifier);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Modifier noResizeDuringTransitions(Modifier modifier) {
        return this.$$delegate_0.noResizeDuringTransitions(modifier);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    public final Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4860targetOffsetGcwITfU(elementKey, contentKey);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    public final IntSize mo4861targetSizeGG5KONw(ContentKey contentKey) {
        return this.$$delegate_0.mo4861targetSizeGG5KONw(contentKey);
    }

    @Override // com.android.compose.animation.scene.ElementContentScope, com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    public final IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4862targetSizeMVAzaBE(elementKey, contentKey);
    }
}
