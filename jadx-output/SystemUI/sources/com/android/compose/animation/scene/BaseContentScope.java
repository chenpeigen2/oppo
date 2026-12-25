package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.gesture.NestedScrollableBound;
import com.android.compose.modifiers.SkipToLookaheadSizeModifierKt;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BaseContentScope extends ElementStateScope {
    void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    Float currentAlpha(ElementKey elementKey);

    Scale currentScale(ElementKey elementKey);

    Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound);

    Modifier element(Modifier modifier, ElementKey elementKey);

    ContentKey getContentKey();

    SceneTransitionLayoutState getLayoutState();

    LookaheadScope getLookaheadScope();

    @Deprecated
    default Modifier noResizeDuringTransitions(Modifier modifier) {
        return SkipToLookaheadSizeModifierKt.skipToLookaheadSize(modifier);
    }

    @Override // com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU, reason: not valid java name */
    /* synthetic */ Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey);

    @Override // com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw, reason: not valid java name */
    /* synthetic */ IntSize mo4861targetSizeGG5KONw(ContentKey contentKey);

    @Override // com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE, reason: not valid java name */
    /* synthetic */ IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey);
}
