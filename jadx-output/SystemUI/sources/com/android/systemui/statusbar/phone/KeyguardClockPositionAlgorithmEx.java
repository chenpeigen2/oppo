package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardClockPositionAlgorithmEx implements BaseBinder {
    private KeyguardClockPositionAlgorithm base;
    public boolean canScaleFadePanel;
    public float emptyDragAmount;
    public float finalPanelExpansion;
    public boolean isHintAnimationRunning;
    public boolean isQsVisible;
    public float originalPanelExpansion;

    public void bind(KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm) {
        setBase((Object) keyguardClockPositionAlgorithm);
    }

    public final boolean getCanScaleFadePanel() {
        return this.canScaleFadePanel;
    }

    public float getClockScale() {
        return 1.0f;
    }

    public final float getEmptyDragAmount() {
        return this.emptyDragAmount;
    }

    public final float getFinalPanelExpansion() {
        return this.finalPanelExpansion;
    }

    public final float getOriginalPanelExpansion() {
        return this.originalPanelExpansion;
    }

    public int getStatusViewBottomMargin(Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin);
    }

    public void runAddition(KeyguardClockPositionAlgorithm.Result result) {
    }

    public final void setCanScaleFadePanel(boolean z) {
        this.canScaleFadePanel = z;
    }

    public final void setEmptyDragAmount(float f) {
        this.emptyDragAmount = f;
    }

    public final void setFinalPanelExpansion(float f) {
        this.finalPanelExpansion = f;
    }

    public final void setHintAnimationRunning(boolean z) {
        this.isHintAnimationRunning = z;
    }

    public final void setOriginalPanelExpansion(float f) {
        this.originalPanelExpansion = f;
    }

    public final void setQsVisible(boolean z) {
        this.isQsVisible = z;
    }

    public void setupAfter(float f, float f2) {
        this.originalPanelExpansion = f;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public KeyguardClockPositionAlgorithm getBase() {
        return this.base;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public void setBase(KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm) {
        this.base = keyguardClockPositionAlgorithm;
    }
}
