package com.android.systemui.navigationbar.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.oplusos.systemui.navigationbar.OplusBarBackgroundDrawable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavigationBarTransitions extends BarTransitions implements LightBarTransitionsController.DarkIntensityApplier {
    public final boolean mAllowAutoDimWallpaperNotVisible;
    public boolean mAutoDim;
    public final List mDarkIntensityListeners;
    public final DisplayTracker mDisplayTracker;
    public final LightBarTransitionsController mLightTransitionsController;
    public boolean mLightsOut;
    public final List mListeners;
    public int mNavBarMode;
    public View mNavButtons;
    public final NavigationBarView mView;
    public boolean mWallpaperVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface DarkIntensityListener {
        void onDarkIntensity(float f);
    }

    public NavigationBarTransitions(NavigationBarView navigationBarView, LightBarTransitionsController.Factory factory, DisplayTracker displayTracker) {
        super(navigationBarView, R.drawable.nav_background);
        this.mListeners = new ArrayList();
        this.mNavBarMode = 0;
        this.mView = navigationBarView;
        this.mLightTransitionsController = factory.create(this);
        this.mDisplayTracker = displayTracker;
        this.mAllowAutoDimWallpaperNotVisible = navigationBarView.getContext().getResources().getBoolean(R.bool.config_navigation_bar_enable_auto_dim_no_visible_wallpaper);
        this.mDarkIntensityListeners = new ArrayList();
        NavigationBarTransitions$$ExternalSyntheticLambda0 navigationBarTransitions$$ExternalSyntheticLambda0 = new NavigationBarTransitions$$ExternalSyntheticLambda0();
        navigationBarTransitions$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView.addOnLayoutChangeListener(navigationBarTransitions$$ExternalSyntheticLambda0);
        View currentView = navigationBarView.getCurrentView();
        if (currentView != null) {
            this.mNavButtons = currentView.findViewById(R.id.nav_buttons);
        }
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public final void applyDarkIntensity(float f) {
        NavigationBarView navigationBarView = this.mView;
        SparseArray<ButtonDispatcher> buttonDispatchers = navigationBarView.getButtonDispatchers();
        for (int size = buttonDispatchers.size() - 1; size >= 0; size--) {
            buttonDispatchers.valueAt(size).setDarkIntensity(f);
        }
        navigationBarView.getRotationButtonController().setDarkIntensity(f);
        Iterator it = this.mDarkIntensityListeners.iterator();
        while (it.hasNext()) {
            ((DarkIntensityListener) it.next()).onDarkIntensity(f);
        }
        if (this.mAutoDim) {
            applyLightsOut(false, true);
        }
    }

    public final void applyLightsOut(boolean z, boolean z2) {
        int mode = getMode();
        boolean z3 = mode == 3 || mode == 6 || (this.mAllowAutoDimWallpaperNotVisible && this.mAutoDim && !this.mWallpaperVisible && mode != 5);
        if (z2 || z3 != this.mLightsOut) {
            this.mLightsOut = z3;
            View view = this.mNavButtons;
            if (view == null) {
                return;
            }
            view.animate().cancel();
            float currentDarkIntensity = z3 ? (this.mLightTransitionsController.getCurrentDarkIntensity() / 10.0f) + 0.6f : 1.0f;
            if (z) {
                this.mNavButtons.animate().alpha(currentDarkIntensity).setDuration(z3 ? 500 : 250).start();
            } else {
                this.mNavButtons.setAlpha(currentDarkIntensity);
            }
        }
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public final OplusBarBackgroundDrawable getBarBackground(Context context, int i, View view) {
        return new OplusBarBackgroundDrawable(context, i, view);
    }

    public LightBarTransitionsController getLightTransitionsController() {
        return this.mLightTransitionsController;
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public int getTintAnimationDuration() {
        return 100;
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public final void onTransition(int i, int i2, boolean z) {
        applyModeBackground(i, i2, z);
        applyLightsOut(z, false);
        Iterator it = this.mListeners.iterator();
        while (it.hasNext()) {
            ((NavigationBar$$ExternalSyntheticLambda2) it.next()).f$0.onBarTransition(i2);
        }
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public void setAutoDim(boolean z) {
        if (z) {
            Context context = this.mView.getContext();
            int i = this.mNavBarMode;
            if (context.getDisplayId() == this.mDisplayTracker.getDefaultDisplayId() && QuickStepContract.isGesturalMode(i)) {
                return;
            }
        }
        if (this.mAutoDim == z) {
            return;
        }
        this.mAutoDim = z;
        applyLightsOut(true, false);
    }

    public void setBackgroundFrame(Rect rect) {
        this.mBarBackground.setFrame(rect);
    }

    public void setBackgroundOverrideAlpha(float f) {
        this.mBarBackground.setOverrideAlpha(f);
    }

    public void setWallpaperVisibility(boolean z) {
        this.mWallpaperVisible = z;
    }
}
