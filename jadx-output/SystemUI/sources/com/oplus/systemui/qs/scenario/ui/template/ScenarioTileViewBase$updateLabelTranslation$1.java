package com.oplus.systemui.qs.scenario.ui.template;

import android.animation.AnimatorSet;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileViewBase$updateLabelTranslation$1 implements Runnable {
    public /* synthetic */ View $labelHost;
    public /* synthetic */ View $secondLabelHost;
    public /* synthetic */ boolean $shouldShowSecondLabel;
    public /* synthetic */ CharSequence $targetLabel;
    public /* synthetic */ CharSequence $targetSecondLabel;
    public /* synthetic */ ScenarioTileViewBase this$0;

    @Override // java.lang.Runnable
    public final void run() {
        float measuredHeight = (this.$secondLabelHost.getMeasuredHeight() + (ScenarioTileViewBase.getSwitcherTextView(this.this$0.getLabelSwitcher()) != null ? r0.getPaddingBottom() : 0.0f)) / 2.0f;
        Boolean bool = this.this$0.lastSecondLabelVisible;
        boolean z = (bool == null || bool.equals(Boolean.valueOf(this.$shouldShowSecondLabel)) || !this.this$0.isAttachedToWindow()) ? false : true;
        if (this.$shouldShowSecondLabel) {
            this.$secondLabelHost.setVisibility(0);
        }
        ScenarioTileViewBase scenarioTileViewBase = this.this$0;
        if (z) {
            ScenarioTileViewBase.access$startLabelAnim(scenarioTileViewBase, this.$labelHost, this.$secondLabelHost, measuredHeight, this.$shouldShowSecondLabel, this.$targetLabel, this.$targetSecondLabel);
        } else {
            AnimatorSet animatorSet = scenarioTileViewBase.labelAnimatorSet;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.$labelHost.setTranslationY(this.$shouldShowSecondLabel ? 0.0f : measuredHeight);
            View view = this.$secondLabelHost;
            if (this.$shouldShowSecondLabel) {
                measuredHeight = 0.0f;
            }
            view.setTranslationY(measuredHeight);
            this.$secondLabelHost.setAlpha(this.$shouldShowSecondLabel ? 1.0f : 0.0f);
            this.$secondLabelHost.setVisibility(this.$shouldShowSecondLabel ? 0 : this.this$0.getSecondLabelHiddenVisibility());
        }
        this.this$0.lastSecondLabelVisible = Boolean.valueOf(this.$shouldShowSecondLabel);
    }
}
