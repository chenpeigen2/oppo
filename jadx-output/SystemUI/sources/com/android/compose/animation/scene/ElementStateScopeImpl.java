package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementStateScopeImpl implements ElementStateScope {
    private final SceneTransitionLayoutImpl layoutImpl;

    public ElementStateScopeImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
        this.layoutImpl = sceneTransitionLayoutImpl;
    }

    @Override // com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    public Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        SnapshotStateMap stateByContent;
        Element.State state;
        Element element = this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(elementKey);
        Offset offsetM2828boximpl = (element == null || (stateByContent = element.getStateByContent()) == null || (state = (Element.State) stateByContent.get(contentKey)) == null) ? null : Offset.m2828boximpl(state.m4882getTargetOffsetF1C5BW0());
        if (offsetM2828boximpl == null ? false : Offset.m2831equalsimpl0(offsetM2828boximpl.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0())) {
            return null;
        }
        return offsetM2828boximpl;
    }

    @Override // com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    public IntSize mo4861targetSizeGG5KONw(ContentKey contentKey) {
        IntSize intSizeM4573boximpl = IntSize.m4573boximpl(this.layoutImpl.content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKey).m4926getTargetSizeYbymL2g());
        if (IntSize.m4575equalsimpl0(intSizeM4573boximpl.packedValue, Element.Companion.m4875getSizeUnspecifiedYbymL2g())) {
            return null;
        }
        return intSizeM4573boximpl;
    }

    @Override // com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    public IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey) {
        SnapshotStateMap stateByContent;
        Element.State state;
        Element element = this.layoutImpl.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(elementKey);
        IntSize intSizeM4573boximpl = (element == null || (stateByContent = element.getStateByContent()) == null || (state = (Element.State) stateByContent.get(contentKey)) == null) ? null : IntSize.m4573boximpl(state.m4883getTargetSizeYbymL2g());
        if (intSizeM4573boximpl == null ? false : IntSize.m4575equalsimpl0(intSizeM4573boximpl.packedValue, Element.Companion.m4875getSizeUnspecifiedYbymL2g())) {
            return null;
        }
        return intSizeM4573boximpl;
    }
}
