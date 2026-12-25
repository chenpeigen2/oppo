package com.android.compose.animation.scene;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementModifier extends ModifierNodeElement {
    private final Content content;
    private final List<List<TransitionState>> currentTransitionStates;
    private final ElementKey key;
    private final SceneTransitionLayoutImpl layoutImpl;

    /* JADX WARN: Multi-variable type inference failed */
    public ElementModifier(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, List<? extends List<? extends TransitionState>> list, Content content, ElementKey elementKey) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.currentTransitionStates = list;
        this.content = content;
        this.key = elementKey;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final SceneTransitionLayoutImpl component1$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.layoutImpl;
    }

    public final Content component3$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.content;
    }

    public final ElementKey component4$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.key;
    }

    public final ElementModifier copy(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, List<? extends List<? extends TransitionState>> list, Content content, ElementKey elementKey) {
        return new ElementModifier(sceneTransitionLayoutImpl, list, content, elementKey);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public ElementNode create() {
        return new ElementNode(this.layoutImpl, this.currentTransitionStates, this.content, this.key);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ElementModifier)) {
            return false;
        }
        ElementModifier elementModifier = (ElementModifier) obj;
        return Intrinsics.areEqual(this.layoutImpl, elementModifier.layoutImpl) && Intrinsics.areEqual(this.currentTransitionStates, elementModifier.currentTransitionStates) && Intrinsics.areEqual(this.content, elementModifier.content) && Intrinsics.areEqual(this.key, elementModifier.key);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Content getContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.content;
    }

    public final ElementKey getKey$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.key;
    }

    public final SceneTransitionLayoutImpl getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.layoutImpl;
    }

    public final int hashCode() {
        return this.key.hashCode() + ((this.content.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.layoutImpl.hashCode() * 31, 31, this.currentTransitionStates)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "ElementModifier(layoutImpl=" + this.layoutImpl + ", currentTransitionStates=" + this.currentTransitionStates + ", content=" + this.content + ", key=" + this.key + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(ElementNode elementNode) {
        elementNode.update(this.layoutImpl, this.currentTransitionStates, this.content, this.key);
    }
}
