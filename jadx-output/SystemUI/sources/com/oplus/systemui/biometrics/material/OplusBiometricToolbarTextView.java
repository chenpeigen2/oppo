package com.oplus.systemui.biometrics.material;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate;
import com.coui.appcompat.toolbar.ToolbarMaterialHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricToolbarTextView extends COUITextView {
    private ToolbarMaterialEffectDelegate effectDelegate;
    public boolean panelMaterialFlagsApplied;

    public /* synthetic */ OplusBiometricToolbarTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        updateEffectDelegate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.effectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(getContext().getColor(R.color.oplus_biometric_toolbar_button_non_blur_bg_color));
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.effectDelegate;
        if (toolbarMaterialEffectDelegate2 != null) {
            toolbarMaterialEffectDelegate2.refreshRipple(getContext());
        }
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.effectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.detach();
        }
        this.effectDelegate = null;
        this.panelMaterialFlagsApplied = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        updateEffectDelegate();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        super.onTextChanged(charSequence, i, i2, i3);
        updateEffectDelegate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) throws Resources.NotFoundException {
        super.onVisibilityChanged(view, i);
        if (view != this) {
            return;
        }
        updateEffectDelegate();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) throws Resources.NotFoundException {
        super.setEnabled(z);
        refreshDrawableState();
        updateEffectDelegate();
    }

    public final void updateEffectDelegate() throws Resources.NotFoundException {
        CharSequence text;
        if (ToolbarMaterialHelper.isMaterialEffectOsSupported()) {
            COUIMaterialStateManager.INSTANCE.getClass();
            if (COUIMaterialStateManager.materialVersionCheck()) {
                boolean z = (getVisibility() != 0 || (text = getText()) == null || StringsKt__StringsKt.isBlank(text)) ? false : true;
                if (this.effectDelegate == null && z) {
                    this.effectDelegate = ToolbarMaterialEffectDelegate.forToolbarButton(this);
                    this.panelMaterialFlagsApplied = false;
                }
                ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.effectDelegate;
                if (toolbarMaterialEffectDelegate == null) {
                    return;
                }
                if (!this.panelMaterialFlagsApplied) {
                    toolbarMaterialEffectDelegate.setCustomNonBlurFallbackColor(getContext().getColor(R.color.oplus_biometric_toolbar_button_non_blur_bg_color));
                    ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate2 = this.effectDelegate;
                    if (toolbarMaterialEffectDelegate2 != null) {
                        toolbarMaterialEffectDelegate2.setUseMaterialEffectAttr(OplusBiometricMaterialManager.Companion.getInstance().isMaterialStrokeEnabled() ? COUIToolbar.MaterialEffectState.FOLLOW_SYSTEM.getValue() : COUIToolbar.MaterialEffectState.FORCE_DISABLE.getValue());
                    }
                    ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate3 = this.effectDelegate;
                    if (toolbarMaterialEffectDelegate3 != null) {
                        toolbarMaterialEffectDelegate3.setIsDrawableMaterialEffect(true);
                    }
                    this.panelMaterialFlagsApplied = true;
                }
                ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate4 = this.effectDelegate;
                if (toolbarMaterialEffectDelegate4 != null) {
                    toolbarMaterialEffectDelegate4.setEnabled(z);
                }
                if (!z || getWidth() <= 0 || getHeight() <= 0) {
                    return;
                }
                ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate5 = this.effectDelegate;
                if (toolbarMaterialEffectDelegate5 != null) {
                    toolbarMaterialEffectDelegate5.refreshRipple(getContext());
                }
                invalidate();
            }
        }
    }

    public OplusBiometricToolbarTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusBiometricToolbarTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusBiometricToolbarTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
