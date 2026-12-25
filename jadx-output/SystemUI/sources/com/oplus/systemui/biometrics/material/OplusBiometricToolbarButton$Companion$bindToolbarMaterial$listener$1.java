package com.oplus.systemui.biometrics.material;

import android.content.res.Resources;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate;
import com.oplus.systemui.biometrics.material.OplusBiometricToolbarButton;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ Ref$ObjectRef $delegate;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
        Ref$ObjectRef ref$ObjectRef = this.$delegate;
        if (ref$ObjectRef.element == 0) {
            ref$ObjectRef.element = ToolbarMaterialEffectDelegate.forToolbarButton(view);
        }
        OplusBiometricToolbarButton.Companion companion = OplusBiometricToolbarButton.Companion;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = (ToolbarMaterialEffectDelegate) this.$delegate.element;
        companion.getClass();
        if (toolbarMaterialEffectDelegate == null) {
            return;
        }
        toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(view.getContext().getColor(R.color.oplus_biometric_toolbar_button_non_blur_bg_color));
        toolbarMaterialEffectDelegate.setUseMaterialEffectAttr(OplusBiometricMaterialManager.Companion.getInstance().isMaterialStrokeEnabled() ? COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
        toolbarMaterialEffectDelegate.setIsDrawableMaterialEffect(true);
        toolbarMaterialEffectDelegate.setEnabled(view.isEnabled());
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        toolbarMaterialEffectDelegate.refreshRipple(view.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = (ToolbarMaterialEffectDelegate) this.$delegate.element;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.detach();
        }
        this.$delegate.element = null;
    }
}
