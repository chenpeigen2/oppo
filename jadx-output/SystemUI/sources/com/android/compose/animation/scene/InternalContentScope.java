package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.runtime.Composer;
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
public interface InternalContentScope extends ContentScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ComposeDefaultImpls {
        /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final void NestedSceneTransitionLayoutForTesting$default(com.android.compose.animation.scene.SceneTransitionLayoutState r17, androidx.compose.ui.Modifier r18, kotlin.jvm.functions.Function1 r19, java.lang.String r20, com.android.compose.animation.scene.SwipeSourceDetector r21, com.android.compose.animation.scene.SwipeDetector r22, kotlin.jvm.functions.Function1 r23, com.android.compose.animation.scene.InternalContentScope r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            /*
                Method dump skipped, instructions count: 327
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.InternalContentScope.ComposeDefaultImpls.NestedSceneTransitionLayoutForTesting$default(com.android.compose.animation.scene.SceneTransitionLayoutState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, java.lang.String, com.android.compose.animation.scene.SwipeSourceDetector, com.android.compose.animation.scene.SwipeDetector, kotlin.jvm.functions.Function1, com.android.compose.animation.scene.InternalContentScope, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.ContentScope
    /* synthetic */ void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, String str, Modifier modifier, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function1, Composer composer, int i);

    void NestedSceneTransitionLayoutForTesting(SceneTransitionLayoutState sceneTransitionLayoutState, Modifier modifier, Function1 function1, String str, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function12, Composer composer, int i);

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
