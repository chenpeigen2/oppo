package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.shade.LargeScreenHeaderHelper;
import com.android.systemui.util.ui.AnimatedValue;
import dagger.Lazy;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockSection extends KeyguardSection {
    private final AodBurnInViewModel aodBurnInViewModel;
    private final Lazy blueprintInteractor;
    private final KeyguardClockInteractor clockInteractor;
    private final Context context;
    private DisposableHandle disposableHandle;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final Lazy largeScreenHeaderHelperLazy;
    private final KeyguardRootViewModel rootViewModel;

    public ClockSection(KeyguardClockInteractor keyguardClockInteractor, KeyguardClockViewModel keyguardClockViewModel, Context context, Lazy lazy, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, Lazy lazy2) {
        this.clockInteractor = keyguardClockInteractor;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.context = context;
        this.blueprintInteractor = lazy;
        this.rootViewModel = keyguardRootViewModel;
        this.aodBurnInViewModel = aodBurnInViewModel;
        this.largeScreenHeaderHelperLazy = lazy2;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        ClockController clockController = (ClockController) this.keyguardClockViewModel.getCurrentClock().getValue();
        if (clockController != null) {
            applyDefaultConstraints(constraintSet);
            getNonTargetClockFace(clockController).applyConstraints(constraintSet);
            getTargetClockFace(clockController).applyConstraints(constraintSet);
            ClockSectionKt.setVisibility(constraintSet, getTargetClockFace(clockController).getViews(), 0);
            ClockSectionKt.setVisibility(constraintSet, getNonTargetClockFace(clockController).getViews(), 8);
            Iterator<T> it = getTargetClockFace(clockController).getViews().iterator();
            while (it.hasNext()) {
                constraintSet.setAlpha(((View) it.next()).getId(), 1.0f);
            }
            Iterator<T> it2 = getNonTargetClockFace(clockController).getViews().iterator();
            while (it2.hasNext()) {
                constraintSet.setAlpha(((View) it2.next()).getId(), 0.0f);
            }
            if (((Boolean) this.keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue()) {
                if (((BurnInModel) this.aodBurnInViewModel.getMovement().getValue()).getScaleClockOnly()) {
                    List<View> views = getTargetClockFace(clockController).getViews();
                    float scale = ((BurnInModel) this.aodBurnInViewModel.getMovement().getValue()).getScale();
                    Iterator<T> it3 = views.iterator();
                    while (it3.hasNext()) {
                        constraintSet.setScaleX(((View) it3.next()).getId(), scale);
                    }
                    List<View> views2 = getTargetClockFace(clockController).getViews();
                    float scale2 = ((BurnInModel) this.aodBurnInViewModel.getMovement().getValue()).getScale();
                    Iterator<T> it4 = views2.iterator();
                    while (it4.hasNext()) {
                        constraintSet.setScaleY(((View) it4.next()).getId(), scale2);
                    }
                }
            } else if (((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowSmallClock().getValue()).booleanValue()) {
                constraintSet.connect(R.id.bc_smartspace_view, 3, R.id.date_smartspace_view, 4);
            } else {
                constraintSet.connect(R.id.bc_smartspace_view, 3, ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
            }
            constraintSet.applyDeltaFrom(constraintSet);
        }
    }

    public final void applyDefaultConstraints(ConstraintSet constraintSet) {
        Object value;
        int i = ((Boolean) this.keyguardClockViewModel.getClockShouldBeCentered().getValue()).booleanValue() ? 0 : R.id.split_shade_guideline;
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6, 0, 6);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7, i, 7);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, R.id.device_entry_icon_view, 3);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 3, 0, 3, this.context.getResources().getDimensionPixelSize(R$dimen.enhanced_smartspace_height) + this.keyguardClockViewModel.getLargeClockTopMargin());
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainMaxHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 0);
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), this.context.getResources().getDimensionPixelSize(R$dimen.small_clock_height));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 6, 0, 6, this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + this.context.getResources().getDimensionPixelSize(R$dimen.clock_padding_start));
        int smallClockTopMargin = this.keyguardClockViewModel.getSmallClockTopMargin();
        constraintSet.create(R.id.small_clock_guideline_top, 0);
        constraintSet.setGuidelineBegin(R.id.small_clock_guideline_top, smallClockTopMargin);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 3, R.id.small_clock_guideline_top, 4);
        constraintSet.setTransformPivot(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), Float.NaN, Float.NaN);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.small_clock_height) + this.keyguardClockViewModel.getSmallClockTopMargin();
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin) + (this.context.getResources().getBoolean(R.bool.config_use_large_screen_shade_header) ? ((LargeScreenHeaderHelper) this.largeScreenHeaderHelperLazy.get()).getLargeScreenHeaderHeight() : 0);
        if (((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowSmallClock().getValue()).booleanValue()) {
            this.clockInteractor.setNotificationStackDefaultTop(dimensionPixelSize + this.context.getResources().getDimensionPixelSize(R$dimen.date_weather_view_height) + dimensionPixelSize2);
        } else {
            this.clockInteractor.setNotificationStackDefaultTop(dimensionPixelSize + dimensionPixelSize2);
        }
        constraintSet.createBarrier(R.id.weather_clock_bc_smartspace_bottom, 3, this.context.getResources().getDimensionPixelSize(R$dimen.enhanced_smartspace_height), clockViewIds.getWEATHER_CLOCK_TIME());
        AnimatedValue animatedValue = (AnimatedValue) this.rootViewModel.isNotifIconContainerVisible().getValue();
        if (animatedValue instanceof AnimatedValue.Animating) {
            value = ((AnimatedValue.Animating) animatedValue).getValue();
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        if (((Boolean) value).booleanValue() && ((Boolean) this.keyguardClockViewModel.getHasAodIcons().getValue()).booleanValue()) {
            constraintSet.createBarrier(clockViewIds.getWEATHER_CLOCK_DATE_BARRIER_BOTTOM(), 3, 0, R.id.aod_notification_icon_container, R.id.weather_clock_bc_smartspace_bottom);
        } else {
            constraintSet.createBarrier(clockViewIds.getWEATHER_CLOCK_DATE_BARRIER_BOTTOM(), 3, 0, R.id.weather_clock_bc_smartspace_bottom);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.disposableHandle = KeyguardClockViewBinder.bind(this, constraintLayout, this.keyguardClockViewModel, this.clockInteractor, (KeyguardBlueprintInteractor) this.blueprintInteractor.get(), this.rootViewModel, this.aodBurnInViewModel);
    }

    public final Lazy getBlueprintInteractor() {
        return this.blueprintInteractor;
    }

    public final KeyguardClockViewModel getKeyguardClockViewModel() {
        return this.keyguardClockViewModel;
    }

    public final ClockFaceLayout getNonTargetClockFace(ClockController clockController) {
        return ((Boolean) this.keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue() ? clockController.getSmallClock().getLayout() : clockController.getLargeClock().getLayout();
    }

    public final ClockFaceLayout getTargetClockFace(ClockController clockController) {
        return ((Boolean) this.keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue() ? clockController.getLargeClock().getLayout() : clockController.getSmallClock().getLayout();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
    }
}
