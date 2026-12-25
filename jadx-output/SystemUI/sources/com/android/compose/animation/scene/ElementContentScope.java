package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.gesture.NestedScrollableBound;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ElementContentScope extends ContentScope, ElementBoxScope {
    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope
    /* synthetic */ void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, String str, Modifier modifier, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function1, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ElementBoxScope
    /* synthetic */ Modifier align(Modifier modifier, Alignment alignment);

    @Override // com.android.compose.animation.scene.ContentScope
    /* synthetic */ AnimatedState animateContentValueAsState(Object obj, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Float currentAlpha(ElementKey elementKey);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Scale currentScale(ElementKey elementKey);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Modifier element(Modifier modifier, ElementKey elementKey);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ ContentKey getContentKey();

    @Override // com.android.compose.animation.scene.ContentScope
    /* synthetic */ OverscrollEffect getHorizontalOverscrollEffect();

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ SceneTransitionLayoutState getLayoutState();

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ LookaheadScope getLookaheadScope();

    @Override // com.android.compose.animation.scene.ContentScope
    /* synthetic */ OverscrollEffect getVerticalOverscrollEffect();

    @Override // com.android.compose.animation.scene.ElementBoxScope
    /* synthetic */ Modifier matchParentSize(Modifier modifier);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    @Deprecated
    /* bridge */ /* synthetic */ default Modifier noResizeDuringTransitions(Modifier modifier) {
        return super.noResizeDuringTransitions(modifier);
    }

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    /* synthetic */ Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    /* synthetic */ IntSize mo4861targetSizeGG5KONw(ContentKey contentKey);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    /* synthetic */ IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey);
}
