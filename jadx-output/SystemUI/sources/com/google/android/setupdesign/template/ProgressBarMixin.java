package com.google.android.setupdesign.template;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.android.systemui.R;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.GlifLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProgressBarMixin implements Mixin {
    public ColorStateList color;
    public Context context;
    public GlifLayout templateLayout;
    public boolean useAnimatedProgressBar;
    public boolean useBottomProgressBar;

    public ColorStateList getColor() {
        return this.color;
    }

    public View getProgressBar() {
        GlifLayout glifLayout = this.templateLayout;
        if (peekProgressBar() == null) {
            if (this.useAnimatedProgressBar) {
                ViewStub viewStub = (ViewStub) glifLayout.findManagedViewById(R.id.sud_glif_progress_indicator_stub);
                if (viewStub != null) {
                    viewStub.inflate();
                }
            } else if (!this.useBottomProgressBar) {
                ViewStub viewStub2 = (ViewStub) glifLayout.findManagedViewById(R.id.sud_layout_progress_stub);
                if (viewStub2 != null) {
                    viewStub2.inflate();
                }
                setColor(this.color);
            }
        }
        return peekProgressBar();
    }

    public final ProgressBar peekProgressBar() {
        boolean z = this.useAnimatedProgressBar;
        GlifLayout glifLayout = this.templateLayout;
        if (z) {
            return (LinearProgressIndicator) glifLayout.findManagedViewById(R.id.sud_layout_progress_indicator);
        }
        return (ProgressBar) glifLayout.findManagedViewById(this.useBottomProgressBar ? R.id.sud_glif_progress_bar : R.id.sud_layout_progress);
    }

    @Deprecated
    public void setColor(ColorStateList colorStateList) {
        this.color = colorStateList;
        ProgressBar progressBarPeekProgressBar = peekProgressBar();
        if (progressBarPeekProgressBar != null) {
            if (progressBarPeekProgressBar instanceof LinearProgressIndicator) {
                ((LinearProgressIndicator) progressBarPeekProgressBar).setIndicatorColor(colorStateList.getDefaultColor());
            } else {
                progressBarPeekProgressBar.setIndeterminateTintList(colorStateList);
                progressBarPeekProgressBar.setProgressBackgroundTintList(colorStateList);
            }
        }
    }

    public void setShown(boolean z) {
        if (z) {
            View progressBar = getProgressBar();
            if (progressBar != null) {
                progressBar.setVisibility(0);
                return;
            }
            return;
        }
        ProgressBar progressBarPeekProgressBar = peekProgressBar();
        if (progressBarPeekProgressBar != null) {
            if (this.useAnimatedProgressBar) {
                progressBarPeekProgressBar.setVisibility(8);
            } else {
                progressBarPeekProgressBar.setVisibility(this.useBottomProgressBar ? 4 : 8);
            }
        }
    }
}
