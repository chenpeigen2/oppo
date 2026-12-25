package com.android.compose.animation.scene.reveal;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.mechanics.TransitionScopedMechanicsAdapter;
import com.android.compose.animation.scene.transformation.CustomPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContainerRevealKt$verticalContainerReveal$3$1 implements CustomPropertyTransformation {
    public TransitionScopedMechanicsAdapter alphaValue;
    public PropertyTransformation.Property.Alpha property;

    public final TransitionScopedMechanicsAdapter getAlphaValue() {
        return this.alphaValue;
    }

    @Override // com.android.compose.animation.scene.transformation.CustomPropertyTransformation
    public final Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope) {
        return Float.valueOf(this.alphaValue.update(propertyTransformationScope, contentKey, elementKey, transition, coroutineScope));
    }

    @Override // com.android.compose.animation.scene.transformation.CustomPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Alpha getProperty() {
        return this.property;
    }
}
