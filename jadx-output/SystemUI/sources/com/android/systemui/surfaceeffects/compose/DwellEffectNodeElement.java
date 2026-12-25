package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.DwellEffectConfig;
import com.oplus.compatui.FantasyWindowDBConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DwellEffectNodeElement extends ModifierNodeElement {
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(DwellEffectNode.class).getSimpleName();
    public final boolean isExpanding;
    public DwellEffectNode node;
    private final Function0 onAnimationFinished;
    private final DwellEffectConfig shaderConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DwellEffectNodeElement(DwellEffectConfig dwellEffectConfig, boolean z, Function0 function0) {
        this.shaderConfig = dwellEffectConfig;
        this.isExpanding = z;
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

    public final DwellEffectConfig component1() {
        return this.shaderConfig;
    }

    public final Function0 component3() {
        return this.onAnimationFinished;
    }

    public final DwellEffectNodeElement copy(DwellEffectConfig dwellEffectConfig, boolean z, Function0 function0) {
        return new DwellEffectNodeElement(dwellEffectConfig, z, function0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public DwellEffectNode create() {
        DwellEffectNode dwellEffectNode = new DwellEffectNode(this.shaderConfig, this.isExpanding, this.onAnimationFinished);
        setNode(dwellEffectNode);
        return dwellEffectNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DwellEffectNodeElement)) {
            return false;
        }
        DwellEffectNodeElement dwellEffectNodeElement = (DwellEffectNodeElement) obj;
        return Intrinsics.areEqual(this.shaderConfig, dwellEffectNodeElement.shaderConfig) && this.isExpanding == dwellEffectNodeElement.isExpanding && Intrinsics.areEqual(this.onAnimationFinished, dwellEffectNodeElement.onAnimationFinished);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final DwellEffectNode getNode() {
        DwellEffectNode dwellEffectNode = this.node;
        if (dwellEffectNode != null) {
            return dwellEffectNode;
        }
        return null;
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final DwellEffectConfig getShaderConfig() {
        return this.shaderConfig;
    }

    public final int hashCode() {
        return this.onAnimationFinished.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.shaderConfig.hashCode() * 31, 31, this.isExpanding);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("DwellEffect");
        inspectorInfo.getProperties().set(FantasyWindowDBConstants.ClientField.CONFIG, this.shaderConfig);
        inspectorInfo.getProperties().set("isExpanding", Boolean.valueOf(this.isExpanding));
    }

    public final void setNode(DwellEffectNode dwellEffectNode) {
        this.node = dwellEffectNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "DwellEffectNodeElement(shaderConfig=" + this.shaderConfig + ", isExpanding=" + this.isExpanding + ", onAnimationFinished=" + this.onAnimationFinished + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(DwellEffectNode dwellEffectNode) {
        boolean zAreEqual = Intrinsics.areEqual(dwellEffectNode.getShaderConfig(), this.shaderConfig);
        boolean z = dwellEffectNode.isExpanding;
        boolean z2 = this.isExpanding;
        boolean z3 = z != z2;
        dwellEffectNode.setShaderConfig(this.shaderConfig);
        dwellEffectNode.setExpanding(z2);
        if (!zAreEqual) {
            dwellEffectNode.getRuntimeShader().applyConfig(this.shaderConfig);
        }
        if (z3) {
            dwellEffectNode.startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
    }
}
