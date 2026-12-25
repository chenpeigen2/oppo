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
public interface ContentScope extends BaseContentScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ComposeDefaultImpls {
        /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final void NestedSceneTransitionLayout$default(com.android.compose.animation.scene.SceneTransitionLayoutState r16, java.lang.String r17, androidx.compose.ui.Modifier r18, com.android.compose.animation.scene.SwipeSourceDetector r19, com.android.compose.animation.scene.SwipeDetector r20, kotlin.jvm.functions.Function1 r21, com.android.compose.animation.scene.ContentScope r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
            /*
                Method dump skipped, instructions count: 295
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ContentScope.ComposeDefaultImpls.NestedSceneTransitionLayout$default(com.android.compose.animation.scene.SceneTransitionLayoutState, java.lang.String, androidx.compose.ui.Modifier, com.android.compose.animation.scene.SwipeSourceDetector, com.android.compose.animation.scene.SwipeDetector, kotlin.jvm.functions.Function1, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, String str, Modifier modifier, SwipeSourceDetector swipeSourceDetector, SwipeDetector swipeDetector, Function1 function1, Composer composer, int i);

    <T> AnimatedState animateContentValueAsState(T t, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Float currentAlpha(ElementKey elementKey);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Scale currentScale(ElementKey elementKey);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Modifier element(Modifier modifier, ElementKey elementKey);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ ContentKey getContentKey();

    OverscrollEffect getHorizontalOverscrollEffect();

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ SceneTransitionLayoutState getLayoutState();

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ LookaheadScope getLookaheadScope();

    OverscrollEffect getVerticalOverscrollEffect();

    boolean isAlwaysComposedContentVisible();

    @Override // com.android.compose.animation.scene.BaseContentScope
    @Deprecated
    /* bridge */ /* synthetic */ default Modifier noResizeDuringTransitions(Modifier modifier) {
        return super.noResizeDuringTransitions(modifier);
    }

    @Override // com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    /* synthetic */ Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey);

    @Override // com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    /* synthetic */ IntSize mo4861targetSizeGG5KONw(ContentKey contentKey);

    @Override // com.android.compose.animation.scene.BaseContentScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    /* synthetic */ IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey);
}
