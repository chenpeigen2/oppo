package com.android.compose.animation.scene;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.gesture.NestedScrollableBound;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MovableElementScopeImpl$contentScope$1 implements MovableElementContentScope, BaseContentScope, BoxScope {
    public /* synthetic */ BaseContentScope $$delegate_0;
    public /* synthetic */ BoxScope $$delegate_1;

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(279604521);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(279604521, i, -1, "com.android.compose.animation.scene.MovableElementScopeImpl.contentScope.<no name provided>.Element (MovableElement.kt:0)");
        }
        this.$$delegate_0.Element(elementKey, modifier, function3, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(1029355857);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1029355857, i, -1, "com.android.compose.animation.scene.MovableElementScopeImpl.contentScope.<no name provided>.ElementWithValues (MovableElement.kt:0)");
        }
        this.$$delegate_0.ElementWithValues(elementKey, modifier, function3, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(-1078740607);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1078740607, i, -1, "com.android.compose.animation.scene.MovableElementScopeImpl.contentScope.<no name provided>.MovableElement (MovableElement.kt:0)");
        }
        this.$$delegate_0.MovableElement(movableElementKey, modifier, function3, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.ElementBoxScope
    public final Modifier align(Modifier modifier, Alignment alignment) {
        return this.$$delegate_1.align(modifier, alignment);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Float currentAlpha(ElementKey elementKey) {
        return this.$$delegate_0.currentAlpha(elementKey);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Scale currentScale(ElementKey elementKey) {
        return this.$$delegate_0.currentScale(elementKey);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound) {
        return this.$$delegate_0.disableSwipesWhenScrolling(modifier, nestedScrollableBound);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Modifier element(Modifier modifier, ElementKey elementKey) {
        return this.$$delegate_0.element(modifier, elementKey);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public ContentKey getContentKey() {
        return this.$$delegate_0.getContentKey();
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public SceneTransitionLayoutState getLayoutState() {
        return this.$$delegate_0.getLayoutState();
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public LookaheadScope getLookaheadScope() {
        return this.$$delegate_0.getLookaheadScope();
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.ElementBoxScope
    public final Modifier matchParentSize(Modifier modifier) {
        return this.$$delegate_1.matchParentSize(modifier);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope
    public final Modifier noResizeDuringTransitions(Modifier modifier) {
        return this.$$delegate_0.noResizeDuringTransitions(modifier);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    public final Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4860targetOffsetGcwITfU(elementKey, contentKey);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    public final IntSize mo4861targetSizeGG5KONw(ContentKey contentKey) {
        return this.$$delegate_0.mo4861targetSizeGG5KONw(contentKey);
    }

    @Override // com.android.compose.animation.scene.MovableElementContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    public final IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4862targetSizeMVAzaBE(elementKey, contentKey);
    }
}
