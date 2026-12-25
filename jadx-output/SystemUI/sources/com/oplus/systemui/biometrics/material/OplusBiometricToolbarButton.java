package com.oplus.systemui.biometrics.material;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate;
import com.coui.appcompat.toolbar.ToolbarMaterialHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricToolbarButton extends COUIButton {
    public static final Companion Companion = new Companion();
    private static final Object TOOLBAR_MATERIAL_BOUND = new Object();
    public boolean panelMaterialFlagsApplied;
    private final Runnable refreshPanelMaterialRunnable;
    public boolean refreshPanelWorkPending;
    private ToolbarMaterialEffectDelegate toolbarEffectDelegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void bindToolbarMaterial(View view) throws Resources.NotFoundException {
            COUIMaterialStateManager.INSTANCE.getClass();
            if (COUIMaterialStateManager.materialVersionCheck() && ToolbarMaterialHelper.isMaterialEffectOsSupported() && view.getTag() != OplusBiometricToolbarButton.TOOLBAR_MATERIAL_BOUND) {
                if (view instanceof ImageButton) {
                    ToolbarMaterialHelper.applyIconButtonSize(view);
                }
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                OplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1 oplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1 = new OplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1();
                oplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1.$delegate = ref$ObjectRef;
                VarHandle.storeStoreFence();
                view.setTag(OplusBiometricToolbarButton.TOOLBAR_MATERIAL_BOUND);
                view.addOnAttachStateChangeListener(oplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1);
                if (view.isAttachedToWindow()) {
                    oplusBiometricToolbarButton$Companion$bindToolbarMaterial$listener$1.onViewAttachedToWindow(view);
                }
            }
        }
    }

    public OplusBiometricToolbarButton(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        OplusBiometricToolbarButton$refreshPanelMaterialRunnable$1 oplusBiometricToolbarButton$refreshPanelMaterialRunnable$1 = new OplusBiometricToolbarButton$refreshPanelMaterialRunnable$1();
        oplusBiometricToolbarButton$refreshPanelMaterialRunnable$1.this$0 = this;
        oplusBiometricToolbarButton$refreshPanelMaterialRunnable$1.$context = context;
        VarHandle.storeStoreFence();
        this.refreshPanelMaterialRunnable = oplusBiometricToolbarButton$refreshPanelMaterialRunnable$1;
        setIsDrawableMaterialEffect(false);
        setUseMaterialEffectAttr(COUIButton.MaterialEffectState.FORCE_DISABLE);
        setAnimEnable(false);
    }

    public static final void bindToolbarMaterial(View view) throws Resources.NotFoundException {
        Companion.bindToolbarMaterial(view);
    }

    public final void ensurePanelMaterialFlagsConfigured() {
        if (this.panelMaterialFlagsApplied) {
            return;
        }
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.toolbarEffectDelegate;
            if (toolbarMaterialEffectDelegate != null) {
                toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(getContext().getColor(R.color.oplus_biometric_toolbar_button_non_blur_bg_color));
            }
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.toolbarEffectDelegate;
            if (toolbarMaterialEffectDelegate2 != null) {
                toolbarMaterialEffectDelegate2.setUseMaterialEffectAttr(OplusBiometricMaterialManager.Companion.getInstance().isMaterialStrokeEnabled() ? COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
            }
            ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate3 = this.toolbarEffectDelegate;
            if (toolbarMaterialEffectDelegate3 != null) {
                toolbarMaterialEffectDelegate3.setIsDrawableMaterialEffect(true);
            }
            this.panelMaterialFlagsApplied = true;
        }
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        if (this.toolbarEffectDelegate == null) {
            this.toolbarEffectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(this);
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.toolbarEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(isEnabled());
        }
        ensurePanelMaterialFlagsConfigured();
        scheduleRefreshPanelMaterial();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.toolbarEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(getContext().getColor(R.color.oplus_biometric_toolbar_button_non_blur_bg_color));
        }
        scheduleRefreshPanelMaterial();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.refreshPanelMaterialRunnable);
        this.refreshPanelWorkPending = false;
        this.panelMaterialFlagsApplied = false;
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.toolbarEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.detach();
        }
        this.toolbarEffectDelegate = null;
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        ensurePanelMaterialFlagsConfigured();
        scheduleRefreshPanelMaterial();
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            ensurePanelMaterialFlagsConfigured();
            scheduleRefreshPanelMaterial();
        }
    }

    public final void scheduleRefreshPanelMaterial() {
        if (this.refreshPanelWorkPending) {
            return;
        }
        this.refreshPanelWorkPending = true;
        post(this.refreshPanelMaterialRunnable);
    }

    @Override // com.coui.appcompat.button.COUIButton, android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void setEnabled(boolean z) throws Resources.NotFoundException {
        super.setEnabled(z);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.toolbarEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setEnabled(z);
        }
    }

    public OplusBiometricToolbarButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusBiometricToolbarButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusBiometricToolbarButton(Context context) {
        this(context, null, 0, 6, null);
    }
}
