package com.android.systemui.keyguard.ui.view;

import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ProgressBar;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsProgressBar {
    private final LayoutInflater layoutInflater;
    private View overlayView;
    private final WindowManager.LayoutParams overlayViewParams;
    private final WindowManager windowManager;

    public SideFpsProgressBar(LayoutInflater layoutInflater, WindowManager windowManager) {
        this.layoutInflater = layoutInflater;
        this.windowManager = windowManager;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2024, 16777496, -2);
        layoutParams.setTitle("SideFpsProgressBar");
        layoutParams.setFitInsetsTypes(0);
        layoutParams.gravity = 51;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.privateFlags = 536870976;
        this.overlayViewParams = layoutParams;
    }

    private final ProgressBar getProgressBar() {
        View view = this.overlayView;
        if (view != null) {
            return (ProgressBar) view.findViewById(R.id.side_fps_progress_bar);
        }
        return null;
    }

    public final void setProgress(float f) {
        ProgressBar progressBar = getProgressBar();
        if (progressBar != null) {
            progressBar.setProgress((int) (f * 100.0f), false);
        }
    }

    public final void updateView(boolean z, Point point, int i, int i2, float f) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (!z) {
            ProgressBar progressBar = getProgressBar();
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            }
            return;
        }
        if (this.overlayView == null) {
            View viewInflate = this.layoutInflater.inflate(R.layout.sidefps_progress_bar, (ViewGroup) null, false);
            this.overlayView = viewInflate;
            this.windowManager.addView(viewInflate, this.overlayViewParams);
            ProgressBar progressBar2 = getProgressBar();
            if (progressBar2 != null) {
                progressBar2.setPivotX(0.0f);
            }
            ProgressBar progressBar3 = getProgressBar();
            if (progressBar3 != null) {
                progressBar3.setPivotY(0.0f);
            }
        }
        ProgressBar progressBar4 = getProgressBar();
        if (progressBar4 != null && (layoutParams2 = progressBar4.getLayoutParams()) != null) {
            layoutParams2.width = i;
        }
        ProgressBar progressBar5 = getProgressBar();
        if (progressBar5 != null && (layoutParams = progressBar5.getLayoutParams()) != null) {
            layoutParams.height = i2;
        }
        ProgressBar progressBar6 = getProgressBar();
        if (progressBar6 != null) {
            progressBar6.setTranslationX(point.x);
        }
        ProgressBar progressBar7 = getProgressBar();
        if (progressBar7 != null) {
            progressBar7.setTranslationY(point.y);
        }
        ProgressBar progressBar8 = getProgressBar();
        if (progressBar8 != null) {
            progressBar8.setRotation(f);
        }
        ProgressBar progressBar9 = getProgressBar();
        if (progressBar9 != null) {
            progressBar9.setVisibility(0);
        }
        View view = this.overlayView;
        if (view != null) {
            view.requestLayout();
        }
    }
}
