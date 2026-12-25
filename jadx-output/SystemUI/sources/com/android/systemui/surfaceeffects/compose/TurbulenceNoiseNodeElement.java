package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader;
import com.oplus.compatui.FantasyWindowDBConstants;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TurbulenceNoiseNodeElement extends ModifierNodeElement {
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(TurbulenceNoiseNode.class).getSimpleName();
    public final boolean isEnabled;
    public TurbulenceNoiseNode node;
    private final Function0 onAnimationFinished;
    private final TurbulenceNoiseAnimationConfig shaderConfig;
    private final TurbulenceNoiseShader.Companion.Type shaderType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TurbulenceNoiseNodeElement(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, boolean z, Function0 function0) {
        this.shaderType = type;
        this.shaderConfig = turbulenceNoiseAnimationConfig;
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

    public final TurbulenceNoiseShader.Companion.Type component1() {
        return this.shaderType;
    }

    public final TurbulenceNoiseAnimationConfig component2() {
        return this.shaderConfig;
    }

    public final Function0 component4() {
        return this.onAnimationFinished;
    }

    public final TurbulenceNoiseNodeElement copy(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, boolean z, Function0 function0) {
        return new TurbulenceNoiseNodeElement(type, turbulenceNoiseAnimationConfig, z, function0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public TurbulenceNoiseNode create() {
        TurbulenceNoiseNode turbulenceNoiseNode = new TurbulenceNoiseNode(this.shaderType, this.shaderConfig, this.isEnabled, this.onAnimationFinished);
        setNode(turbulenceNoiseNode);
        return turbulenceNoiseNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TurbulenceNoiseNodeElement)) {
            return false;
        }
        TurbulenceNoiseNodeElement turbulenceNoiseNodeElement = (TurbulenceNoiseNodeElement) obj;
        return this.shaderType == turbulenceNoiseNodeElement.shaderType && Intrinsics.areEqual(this.shaderConfig, turbulenceNoiseNodeElement.shaderConfig) && this.isEnabled == turbulenceNoiseNodeElement.isEnabled && Intrinsics.areEqual(this.onAnimationFinished, turbulenceNoiseNodeElement.onAnimationFinished);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final TurbulenceNoiseNode getNode() {
        TurbulenceNoiseNode turbulenceNoiseNode = this.node;
        if (turbulenceNoiseNode != null) {
            return turbulenceNoiseNode;
        }
        return null;
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final TurbulenceNoiseAnimationConfig getShaderConfig() {
        return this.shaderConfig;
    }

    public final TurbulenceNoiseShader.Companion.Type getShaderType() {
        return this.shaderType;
    }

    public final int hashCode() {
        return this.onAnimationFinished.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.shaderConfig.hashCode() + (this.shaderType.hashCode() * 31)) * 31, 31, this.isEnabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("TurbulenceNoise");
        inspectorInfo.getProperties().set("shaderType", this.shaderType);
        inspectorInfo.getProperties().set(FantasyWindowDBConstants.ClientField.CONFIG, this.shaderConfig);
        inspectorInfo.getProperties().set("isEnabled", Boolean.valueOf(this.isEnabled));
    }

    public final void setNode(TurbulenceNoiseNode turbulenceNoiseNode) {
        this.node = turbulenceNoiseNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "TurbulenceNoiseNodeElement(shaderType=" + this.shaderType + ", shaderConfig=" + this.shaderConfig + ", isEnabled=" + this.isEnabled + ", onAnimationFinished=" + this.onAnimationFinished + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(TurbulenceNoiseNode turbulenceNoiseNode) {
        if (turbulenceNoiseNode.getShaderType() != this.shaderType) {
            Status$$ExternalSyntheticBUOutline0.m("Changing shaderType on an existing TurbulenceNoiseEffect is not supported. This requires the surrounding Composable to to force detaching/re-attaching the effect. Old: ", turbulenceNoiseNode.getShaderType(), ", New: ", this.shaderType);
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(turbulenceNoiseNode.getShaderConfig(), this.shaderConfig);
        boolean z = turbulenceNoiseNode.isEnabled;
        boolean z2 = this.isEnabled;
        boolean z3 = z != z2;
        turbulenceNoiseNode.setShaderConfig(this.shaderConfig);
        turbulenceNoiseNode.setEnabled(z2);
        if (!zAreEqual) {
            turbulenceNoiseNode.getRuntimeShader$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib().applyConfig(this.shaderConfig);
        }
        if (z3 && z2) {
            turbulenceNoiseNode.startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
        if (z3) {
            turbulenceNoiseNode.startFadingAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
    }
}
