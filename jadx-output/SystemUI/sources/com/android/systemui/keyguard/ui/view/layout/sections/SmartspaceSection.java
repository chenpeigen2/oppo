package com.android.systemui.keyguard.ui.view.layout.sections;

import android.app.smartspace.SmartspaceSession;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardSmartspaceInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SmartspaceSection extends KeyguardSection {
    private final Lazy blueprintInteractor;
    private final Context context;
    private LinearLayout dateView;
    private ViewGroup dateViewLargeClock;
    private DisposableHandle disposableHandle;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardSmartspaceInteractor keyguardSmartspaceInteractor;
    private final KeyguardSmartspaceViewModel keyguardSmartspaceViewModel;
    private final KeyguardUnlockAnimationController keyguardUnlockAnimationController;
    public int pastVisibility;
    private final LockscreenSmartspaceController smartspaceController;
    private View smartspaceView;
    private final ViewTreeObserver.OnGlobalLayoutListener smartspaceVisibilityListener;

    public SmartspaceSection(Context context, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardSmartspaceInteractor keyguardSmartspaceInteractor, LockscreenSmartspaceController lockscreenSmartspaceController, KeyguardUnlockAnimationController keyguardUnlockAnimationController, Lazy lazy) {
        this.context = context;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.keyguardSmartspaceViewModel = keyguardSmartspaceViewModel;
        this.keyguardSmartspaceInteractor = keyguardSmartspaceInteractor;
        this.smartspaceController = lockscreenSmartspaceController;
        this.keyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.blueprintInteractor = lazy;
        SmartspaceSection$smartspaceVisibilityListener$1 smartspaceSection$smartspaceVisibilityListener$1 = new SmartspaceSection$smartspaceVisibilityListener$1();
        smartspaceSection$smartspaceVisibilityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.smartspaceVisibilityListener = smartspaceSection$smartspaceVisibilityListener$1;
        this.pastVisibility = -1;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        if (this.keyguardSmartspaceViewModel.isSmartspaceEnabled) {
            View viewBuildAndConnectView = this.smartspaceController.buildAndConnectView(this.context);
            if (viewBuildAndConnectView != null) {
                this.pastVisibility = viewBuildAndConnectView.getVisibility();
                constraintLayout.addView(viewBuildAndConnectView);
                this.keyguardUnlockAnimationController.setLockscreenSmartspace(viewBuildAndConnectView);
                viewBuildAndConnectView.getViewTreeObserver().addOnGlobalLayoutListener(this.smartspaceVisibilityListener);
            } else {
                viewBuildAndConnectView = null;
            }
            this.smartspaceView = viewBuildAndConnectView;
            this.dateViewLargeClock = setupDateWeather(constraintLayout, true);
            this.dateView = (LinearLayout) setupDateWeather(constraintLayout, false);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) throws Resources.NotFoundException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.keyguardSmartspaceViewModel.isSmartspaceEnabled) {
            KeyguardSmartspaceViewModel.Companion companion = KeyguardSmartspaceViewModel.Companion;
            int dateWeatherStartMargin = companion.getDateWeatherStartMargin(this.context);
            int smartspaceHorizontalMargin = companion.getSmartspaceHorizontalMargin(this.context);
            boolean zBooleanValue = ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowSmallClock().getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) this.keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue();
            LinearLayout linearLayout = this.dateView;
            if (zBooleanValue) {
                if (linearLayout != null) {
                    linearLayout.setOrientation(0);
                }
            } else if (linearLayout != null) {
                linearLayout.setOrientation(1);
            }
            constraintSet.constrainHeight(R.id.date_smartspace_view, -2);
            constraintSet.constrainWidth(R.id.date_smartspace_view, -2);
            if (zBooleanValue || !zBooleanValue2) {
                constraintSet.connect(R.id.date_smartspace_view, 6, 0, 6, dateWeatherStartMargin);
            }
            constraintSet.constrainHeight(R.id.bc_smartspace_view, -2);
            constraintSet.constrainWidth(R.id.bc_smartspace_view, 0);
            constraintSet.connect(R.id.bc_smartspace_view, 6, 0, 6, smartspaceHorizontalMargin);
            constraintSet.connect(R.id.bc_smartspace_view, 7, ((Boolean) this.keyguardSmartspaceViewModel.isFullWidthShade().getValue()).booleanValue() ? 0 : R.id.split_shade_guideline, 7, smartspaceHorizontalMargin);
            if (((Boolean) this.keyguardClockViewModel.getHasCustomWeatherDataDisplay().getValue()).booleanValue() && zBooleanValue3) {
                constraintSet.clear(R.id.date_smartspace_view, 3);
                constraintSet.connect(R.id.date_smartspace_view, 4, R.id.bc_smartspace_view, 3);
            } else {
                constraintSet.clear(R.id.date_smartspace_view, 4);
                if (zBooleanValue || !zBooleanValue2) {
                    constraintSet.connect(R.id.date_smartspace_view, 3, ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
                    constraintSet.connect(R.id.bc_smartspace_view, 3, R.id.date_smartspace_view, 4);
                } else {
                    constraintSet.connect(R.id.bc_smartspace_view, 3, ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
                }
            }
            if (zBooleanValue3 && ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue()) {
                constraintSet.setVisibility(R.id.date_smartspace_view, 8);
                constraintSet.constrainHeight(R.id.date_smartspace_view_large, -2);
                constraintSet.constrainWidth(R.id.date_smartspace_view_large, -2);
                constraintSet.constrainHeight(R.id.weather_smartspace_view_large, -2);
                constraintSet.constrainWidth(R.id.weather_smartspace_view_large, -2);
                ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
                int lockscreen_clock_view_large = clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE();
                int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.smartspace_padding_vertical);
                i = R.id.weather_smartspace_view_large;
                i2 = R.id.bc_smartspace_view;
                i3 = 3;
                constraintSet.connect(R.id.date_smartspace_view_large, 3, lockscreen_clock_view_large, 4, dimensionPixelSize);
                constraintSet.connect(R.id.date_smartspace_view_large, 6, clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6);
                constraintSet.connect(R.id.date_smartspace_view_large, 7, clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7);
                constraintSet.setHorizontalChainStyle(R.id.date_smartspace_view_large, 2);
                i4 = 2;
                i5 = 8;
            } else {
                i = R.id.weather_smartspace_view_large;
                i2 = R.id.bc_smartspace_view;
                i3 = 3;
                if (zBooleanValue || !zBooleanValue2) {
                    i4 = 2;
                    i5 = 8;
                    constraintSet.connect(R.id.date_smartspace_view, 6, 0, 6, dateWeatherStartMargin);
                } else {
                    constraintSet.setVisibility(R.id.date_smartspace_view_large, 8);
                    constraintSet.constrainHeight(R.id.date_smartspace_view, -2);
                    constraintSet.constrainWidth(R.id.date_smartspace_view, -2);
                    ClockViewIds clockViewIds2 = ClockViewIds.INSTANCE;
                    i5 = 8;
                    constraintSet.connect(R.id.date_smartspace_view, 6, clockViewIds2.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 7, this.context.getResources().getDimensionPixelSize(R.dimen.smartspace_padding_horizontal));
                    constraintSet.connect(R.id.date_smartspace_view, 3, clockViewIds2.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 3);
                    constraintSet.connect(R.id.date_smartspace_view, 4, clockViewIds2.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
                    i4 = 2;
                }
            }
            if (zBooleanValue || !zBooleanValue2) {
                int i8 = i2;
                constraintSet.createBarrier(R.id.smart_space_barrier_bottom, i3, 0, i8, R.id.date_smartspace_view);
                constraintSet.createBarrier(R.id.smart_space_barrier_top, i4, 0, i8, R.id.date_smartspace_view);
            } else {
                constraintSet.createBarrier(R.id.smart_space_barrier_bottom, i3, 0, i2);
                constraintSet.createBarrier(R.id.smart_space_barrier_top, i4, 0, i2);
            }
            SmartspaceSession session = this.smartspaceController.getSession();
            if (session != null) {
                session.requestSmartspaceUpdate();
            }
            if (zBooleanValue3 && ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue()) {
                i6 = i;
                i7 = R.id.date_smartspace_view_large;
            } else {
                i6 = R.id.weather_smartspace_view;
                i7 = R.id.date_smartspace_view;
            }
            boolean zBooleanValue4 = ((Boolean) this.keyguardSmartspaceViewModel.isWeatherVisible().getValue()).booleanValue();
            constraintSet.setVisibility(i6, zBooleanValue4 ? 0 : i5);
            constraintSet.setAlpha(i6, zBooleanValue4 ? 1.0f : 0.0f);
            boolean z = (((Boolean) this.keyguardClockViewModel.getHasCustomWeatherDataDisplay().getValue()).booleanValue() && zBooleanValue3) ? false : true;
            constraintSet.setVisibility(i7, z ? 0 : i5);
            constraintSet.setAlpha(i7, z ? 1.0f : 0.0f);
            if (zBooleanValue3 && ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue()) {
                constraintSet.setVisibility(R.id.date_smartspace_view, i5);
            } else {
                constraintSet.setVisibility(R.id.date_smartspace_view_large, i5);
            }
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        if (this.keyguardSmartspaceViewModel.isSmartspaceEnabled) {
            DisposableHandle disposableHandle = this.disposableHandle;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
            this.disposableHandle = KeyguardSmartspaceViewBinder.bind(constraintLayout, this.keyguardClockViewModel, this.keyguardSmartspaceViewModel, (KeyguardBlueprintInteractor) this.blueprintInteractor.get());
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final KeyguardClockViewModel getKeyguardClockViewModel() {
        return this.keyguardClockViewModel;
    }

    public final KeyguardSmartspaceViewModel getKeyguardSmartspaceViewModel() {
        return this.keyguardSmartspaceViewModel;
    }

    public final KeyguardUnlockAnimationController getKeyguardUnlockAnimationController() {
        return this.keyguardUnlockAnimationController;
    }

    public final LockscreenSmartspaceController getSmartspaceController() {
        return this.smartspaceController;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void onRebuildBegin() {
        this.smartspaceController.setSuppressDisconnects(true);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void onRebuildEnd() {
        this.smartspaceController.setSuppressDisconnects(false);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ViewTreeObserver viewTreeObserver;
        if (this.keyguardSmartspaceViewModel.isSmartspaceEnabled) {
            View view = this.smartspaceView;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.smartspaceVisibilityListener);
            }
            for (View view2 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.smartspaceView, this.dateView, this.dateViewLargeClock})) {
                if (view2 != null && Intrinsics.areEqual(view2.getParent(), constraintLayout)) {
                    constraintLayout.removeView(view2);
                }
            }
            this.keyguardUnlockAnimationController.setLockscreenSmartspace(null);
            DisposableHandle disposableHandle = this.disposableHandle;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
        }
    }

    public final ViewGroup setupDateWeather(ConstraintLayout constraintLayout, boolean z) {
        View viewBuildAndConnectDateView = this.smartspaceController.buildAndConnectDateView(this.context, z);
        ViewGroup viewGroup = viewBuildAndConnectDateView instanceof ViewGroup ? (ViewGroup) viewBuildAndConnectDateView : null;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.setVisibility(8);
        constraintLayout.addView(viewGroup);
        viewGroup.addView(this.smartspaceController.buildAndConnectWeatherView(this.context, z), viewGroup.getChildCount() == 0 ? 0 : 1);
        return viewGroup;
    }
}
