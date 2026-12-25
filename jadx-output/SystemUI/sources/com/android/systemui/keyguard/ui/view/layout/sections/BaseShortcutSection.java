package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.res.Resources;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import com.android.systemui.R;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseShortcutSection extends KeyguardSection {
    public static final Companion Companion = new Companion();
    private static final String KEY = "shortcuts";
    private KeyguardQuickAffordanceViewBinder.Binding leftShortcutHandle;
    private KeyguardQuickAffordanceViewBinder.Binding rightShortcutHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void addLeftShortcut(ConstraintLayout constraintLayout) throws Resources.NotFoundException {
        int dimensionPixelSize = constraintLayout.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_padding);
        LaunchableImageView launchableImageView = new LaunchableImageView(constraintLayout.getContext(), null);
        launchableImageView.setId(R.id.start_button);
        launchableImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Resources resources = launchableImageView.getContext().getResources();
        Resources.Theme theme = launchableImageView.getContext().getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        launchableImageView.setBackground(resources.getDrawable(R.drawable.keyguard_bottom_affordance_bg, theme));
        launchableImageView.setForeground(launchableImageView.getContext().getResources().getDrawable(R.drawable.keyguard_bottom_affordance_selected_border, launchableImageView.getContext().getTheme()));
        launchableImageView.setVisibility(4);
        launchableImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        constraintLayout.addView(launchableImageView);
    }

    public final void addRightShortcut(ConstraintLayout constraintLayout) throws Resources.NotFoundException {
        if (constraintLayout.findViewById(R.id.end_button) != null) {
            return;
        }
        int dimensionPixelSize = constraintLayout.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_padding);
        LaunchableImageView launchableImageView = new LaunchableImageView(constraintLayout.getContext(), null);
        launchableImageView.setId(R.id.end_button);
        launchableImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Resources resources = launchableImageView.getContext().getResources();
        Resources.Theme theme = launchableImageView.getContext().getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        launchableImageView.setBackground(resources.getDrawable(R.drawable.keyguard_bottom_affordance_bg, theme));
        launchableImageView.setForeground(launchableImageView.getContext().getResources().getDrawable(R.drawable.keyguard_bottom_affordance_selected_border, launchableImageView.getContext().getTheme()));
        launchableImageView.setVisibility(4);
        launchableImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        constraintLayout.addView(launchableImageView);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public boolean equals(Object obj) {
        return obj instanceof BaseShortcutSection;
    }

    public final KeyguardQuickAffordanceViewBinder.Binding getLeftShortcutHandle() {
        return this.leftShortcutHandle;
    }

    public final KeyguardQuickAffordanceViewBinder.Binding getRightShortcutHandle() {
        return this.rightShortcutHandle;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final int hashCode() {
        return KEY.hashCode();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        KeyguardQuickAffordanceViewBinder.Binding binding = this.leftShortcutHandle;
        if (binding != null) {
            ((KeyguardQuickAffordanceViewBinder.AnonymousClass1) binding).destroy();
        }
        this.leftShortcutHandle = null;
        KeyguardQuickAffordanceViewBinder.Binding binding2 = this.rightShortcutHandle;
        if (binding2 != null) {
            ((KeyguardQuickAffordanceViewBinder.AnonymousClass1) binding2).destroy();
        }
        this.rightShortcutHandle = null;
        ExtensionsKt.removeView(constraintLayout, R.id.start_button);
        ExtensionsKt.removeView(constraintLayout, R.id.end_button);
    }

    public final void setLeftShortcutHandle(KeyguardQuickAffordanceViewBinder.Binding binding) {
        this.leftShortcutHandle = binding;
    }

    public final void setRightShortcutHandle(KeyguardQuickAffordanceViewBinder.Binding binding) {
        this.rightShortcutHandle = binding;
    }
}
