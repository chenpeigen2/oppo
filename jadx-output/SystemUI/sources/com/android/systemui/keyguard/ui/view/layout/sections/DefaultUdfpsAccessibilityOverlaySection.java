package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.DeviceEntryUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.util.ConvenienceExtensionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultUdfpsAccessibilityOverlaySection extends KeyguardSection {
    private ConstraintLayout cachedConstraintLayout;
    private final Context context;
    private final KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor;
    private final DeviceEntryUdfpsAccessibilityOverlayViewModel viewModel;

    public DefaultUdfpsAccessibilityOverlaySection(Context context, DeviceEntryUdfpsAccessibilityOverlayViewModel deviceEntryUdfpsAccessibilityOverlayViewModel, KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor) {
        this.context = context;
        this.viewModel = deviceEntryUdfpsAccessibilityOverlayViewModel;
        this.keyguardTouchHandlingInteractor = keyguardTouchHandlingInteractor;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        this.cachedConstraintLayout = constraintLayout;
        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = new UdfpsAccessibilityOverlay(this.context, null);
        udfpsAccessibilityOverlay.setId(R.id.udfps_accessibility_overlay);
        constraintLayout.addView(udfpsAccessibilityOverlay);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.connect(R.id.udfps_accessibility_overlay, 6, 0, 6);
        constraintSet.connect(R.id.udfps_accessibility_overlay, 7, 0, 7);
        constraintSet.create(R.id.udfps_accessibility_overlay_top_guideline, 0);
        constraintSet.setGuidelinePercent(R.id.udfps_accessibility_overlay_top_guideline, 0.5f);
        constraintSet.connect(R.id.udfps_accessibility_overlay, 3, R.id.udfps_accessibility_overlay_top_guideline, 4);
        constraintSet.connect(R.id.udfps_accessibility_overlay, 4, R.id.keyguard_indication_area, 3);
        ConstraintLayout constraintLayout = this.cachedConstraintLayout;
        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = constraintLayout != null ? (UdfpsAccessibilityOverlay) constraintLayout.findViewById(R.id.udfps_accessibility_overlay) : null;
        Rect boundsOnScreen = udfpsAccessibilityOverlay != null ? ConvenienceExtensionsKt.getBoundsOnScreen(udfpsAccessibilityOverlay) : null;
        if (boundsOnScreen != null) {
            this.keyguardTouchHandlingInteractor.setUdfpsAccessibilityOverlayBounds(boundsOnScreen);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(R.id.udfps_accessibility_overlay);
        viewFindViewById.getClass();
        UdfpsAccessibilityOverlayBinder.bind((UdfpsAccessibilityOverlay) viewFindViewById, this.viewModel);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.udfps_accessibility_overlay);
    }
}
