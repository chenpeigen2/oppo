package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.android.systemui.surfaceeffects.core.ripple.RippleAnimationConfig;
import com.oplus.compatui.FantasyWindowDBConstants;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RippleEffectNodeElement extends ModifierNodeElement {
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(RippleEffectNodeElement.class).getSimpleName();
    public boolean isEnabled;
    public RippleEffectNode node;
    private final Function0 onAnimationFinished;
    private final RippleAnimationConfig shaderConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RippleEffectNodeElement(RippleAnimationConfig rippleAnimationConfig, boolean z, Function0 function0) {
        this.shaderConfig = rippleAnimationConfig;
        this.isEnabled = z;
        this.onAnimationFinished = function0;
    }

    public static /* synthetic */ void getNode$annotations() {
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final RippleAnimationConfig component1() {
        return this.shaderConfig;
    }

    public final Function0 component3() {
        return this.onAnimationFinished;
    }

    public final RippleEffectNodeElement copy(RippleAnimationConfig rippleAnimationConfig, boolean z, Function0 function0) {
        return new RippleEffectNodeElement(rippleAnimationConfig, z, function0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public RippleEffectNode create() {
        RippleEffectNode rippleEffectNode = new RippleEffectNode(this.shaderConfig, this.isEnabled, this.onAnimationFinished);
        setNode(rippleEffectNode);
        return rippleEffectNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleEffectNodeElement)) {
            return false;
        }
        RippleEffectNodeElement rippleEffectNodeElement = (RippleEffectNodeElement) obj;
        return Intrinsics.areEqual(this.shaderConfig, rippleEffectNodeElement.shaderConfig) && this.isEnabled == rippleEffectNodeElement.isEnabled && Intrinsics.areEqual(this.onAnimationFinished, rippleEffectNodeElement.onAnimationFinished);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final RippleEffectNode getNode() {
        RippleEffectNode rippleEffectNode = this.node;
        if (rippleEffectNode != null) {
            return rippleEffectNode;
        }
        return null;
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final RippleAnimationConfig getShaderConfig() {
        return this.shaderConfig;
    }

    public final int hashCode() {
        return this.onAnimationFinished.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.shaderConfig.hashCode() * 31, 31, this.isEnabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("RippleEffect");
        inspectorInfo.getProperties().set(FantasyWindowDBConstants.ClientField.CONFIG, this.shaderConfig);
        inspectorInfo.getProperties().set("isEnabled", Boolean.valueOf(this.isEnabled));
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final void setNode(RippleEffectNode rippleEffectNode) {
        this.node = rippleEffectNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "RippleEffectNodeElement(shaderConfig=" + this.shaderConfig + ", isEnabled=" + this.isEnabled + ", onAnimationFinished=" + this.onAnimationFinished + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(RippleEffectNode rippleEffectNode) {
        if (rippleEffectNode.getShaderType() != this.shaderConfig.getRippleShape()) {
            Status$$ExternalSyntheticBUOutline0.m("Changing shaderType on an existing RippleEffect is not supported. This requires the surrounding Composable to to force detaching/re-attaching the effect. Old: ", rippleEffectNode.getShaderType(), ", New: ", this.shaderConfig.getRippleShape());
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(rippleEffectNode.getShaderConfig(), this.shaderConfig);
        boolean z = rippleEffectNode.isEnabled != this.isEnabled;
        rippleEffectNode.setShaderConfig(this.shaderConfig);
        rippleEffectNode.setEnabled(this.isEnabled);
        if (!zAreEqual) {
            rippleEffectNode.getRuntimeShader().applyConfig(this.shaderConfig);
        }
        if (z && this.isEnabled) {
            rippleEffectNode.startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
    }
}
