package com.android.compose.animation.scene.transformation;

import android.util.Log;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredSize implements InterpolatedPropertyTransformation {
    private final ElementKey anchor;
    public final boolean anchorHeight;
    public final boolean anchorWidth;
    private final PropertyTransformation.Property.Size property = PropertyTransformation.Property.Size.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        private final ElementKey anchor;
        public final boolean anchorHeight;
        public final boolean anchorWidth;

        public Factory(ElementKey elementKey, boolean z, boolean z2) {
            this.anchor = elementKey;
            this.anchorWidth = z;
            this.anchorHeight = z2;
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new AnchoredSize(this.anchor, this.anchorWidth, this.anchorHeight);
        }
    }

    public AnchoredSize(ElementKey elementKey, boolean z, boolean z2) {
        this.anchor = elementKey;
        this.anchorWidth = z;
        this.anchorHeight = z2;
    }

    public static final long transform_wcYXsJU$anchorSizeIn(PropertyTransformationScope propertyTransformationScope, AnchoredSize anchoredSize, long j, ContentKey contentKey) {
        IntSize intSizeMo4862targetSizeMVAzaBE = propertyTransformationScope.mo4862targetSizeMVAzaBE(anchoredSize.anchor, contentKey);
        if (intSizeMo4862targetSizeMVAzaBE == null) {
            Log.w("AnchoredSize", AnchoredTranslateKt.missingAnchorMessage("AnchoredSize", anchoredSize.anchor, contentKey));
            return j;
        }
        return (((int) (anchoredSize.anchorHeight ? r0 & 4294967295L : j & 4294967295L)) & 4294967295L) | (((int) (anchoredSize.anchorWidth ? intSizeMo4862targetSizeMVAzaBE.packedValue >> 32 : j >> 32)) << 32);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final /* synthetic */ Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        return IntSize.m4573boximpl(m4928transformwcYXsJU(propertyTransformationScope, contentKey, elementKey, transition, ((IntSize) obj).packedValue));
    }

    /* renamed from: transform-wcYXsJU, reason: not valid java name */
    public long m4928transformwcYXsJU(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, long j) {
        return Intrinsics.areEqual(contentKey, transition.getFromContent()) ? transform_wcYXsJU$anchorSizeIn(propertyTransformationScope, this, j, transition.getToContent()) : transform_wcYXsJU$anchorSizeIn(propertyTransformationScope, this, j, transition.getFromContent());
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Size getProperty() {
        return this.property;
    }
}
