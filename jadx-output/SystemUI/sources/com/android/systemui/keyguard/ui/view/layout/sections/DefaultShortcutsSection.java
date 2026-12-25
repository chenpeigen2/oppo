package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.res.Resources;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.statusbar.KeyguardIndicationController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultShortcutsSection extends BaseShortcutSection {
    private final KeyguardIndicationController indicationController;
    private final Lazy keyguardBlueprintInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder;
    private final KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel;
    private final Resources resources;
    public int safeInsetBottom;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection$addViews$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements View.OnApplyWindowInsetsListener {
        public /* synthetic */ DefaultShortcutsSection this$0;

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DisplayCutout displayCutout = windowInsets.getDisplayCutout();
            int safeInsetBottom = displayCutout != null ? displayCutout.getSafeInsetBottom() : 0;
            DefaultShortcutsSection defaultShortcutsSection = this.this$0;
            if (defaultShortcutsSection.safeInsetBottom != safeInsetBottom) {
                defaultShortcutsSection.safeInsetBottom = safeInsetBottom;
                ((KeyguardBlueprintInteractor) defaultShortcutsSection.keyguardBlueprintInteractor.get()).refreshBlueprint(IntraBlueprintTransition.Type.DefaultTransition);
            }
            return WindowInsets.CONSUMED;
        }
    }

    /* renamed from: $r8$lambda$pL8pUAmlZ4O8-VtT1e44gleyRRs, reason: not valid java name */
    public static Unit m6038$r8$lambda$pL8pUAmlZ4O8VtT1e44gleyRRs(DefaultShortcutsSection defaultShortcutsSection, int i) throws Resources.NotFoundException {
        defaultShortcutsSection.indicationController.showTransientIndication(i);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$uObhCViFyLfvoWMmcuLn6t1lgXY(DefaultShortcutsSection defaultShortcutsSection, int i) throws Resources.NotFoundException {
        defaultShortcutsSection.indicationController.showTransientIndication(i);
        return Unit.INSTANCE;
    }

    public DefaultShortcutsSection(Resources resources, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, KeyguardIndicationController keyguardIndicationController, Lazy lazy, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, KeyguardInteractor keyguardInteractor) {
        this.resources = resources;
        this.keyguardQuickAffordancesCombinedViewModel = keyguardQuickAffordancesCombinedViewModel;
        this.indicationController = keyguardIndicationController;
        this.keyguardBlueprintInteractor = lazy;
        this.keyguardQuickAffordanceViewBinder = keyguardQuickAffordanceViewBinder;
        this.keyguardInteractor = keyguardInteractor;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        addLeftShortcut(constraintLayout);
        addRightShortcut(constraintLayout);
        LaunchableImageView launchableImageView = (LaunchableImageView) constraintLayout.requireViewById(R.id.start_button);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        launchableImageView.setOnApplyWindowInsetsListener(anonymousClass1);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        int dimensionPixelSize = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_width);
        int dimensionPixelSize2 = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_height);
        int dimensionPixelSize3 = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_horizontal_offset);
        int dimensionPixelSize4 = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_vertical_offset);
        constraintSet.constrainWidth(R.id.start_button, dimensionPixelSize);
        constraintSet.constrainHeight(R.id.start_button, dimensionPixelSize2);
        constraintSet.connect(R.id.start_button, 1, 0, 1, dimensionPixelSize3);
        constraintSet.connect(R.id.start_button, 4, 0, 4, dimensionPixelSize4 + this.safeInsetBottom);
        constraintSet.constrainWidth(R.id.end_button, dimensionPixelSize);
        constraintSet.constrainHeight(R.id.end_button, dimensionPixelSize2);
        constraintSet.connect(R.id.end_button, 2, 0, 2, dimensionPixelSize3);
        constraintSet.connect(R.id.end_button, 4, 0, 4, dimensionPixelSize4 + this.safeInsetBottom);
        constraintSet.setVisibilityMode(R.id.start_button, 1);
        constraintSet.setVisibilityMode(R.id.end_button, 1);
        this.keyguardInteractor.setShortcutAbsoluteTop((this.resources.getDisplayMetrics().heightPixels - (dimensionPixelSize4 + this.safeInsetBottom)) - dimensionPixelSize2);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        KeyguardQuickAffordanceViewBinder.Binding leftShortcutHandle = getLeftShortcutHandle();
        if (leftShortcutHandle != null) {
            ((KeyguardQuickAffordanceViewBinder.AnonymousClass1) leftShortcutHandle).destroy();
        }
        KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.keyguardQuickAffordanceViewBinder;
        LaunchableImageView launchableImageView = (LaunchableImageView) constraintLayout.requireViewById(R.id.start_button);
        Flow startButton = this.keyguardQuickAffordancesCombinedViewModel.getStartButton();
        Flow transitionAlpha = this.keyguardQuickAffordancesCombinedViewModel.getTransitionAlpha();
        DefaultShortcutsSection$$ExternalSyntheticLambda0 defaultShortcutsSection$$ExternalSyntheticLambda0 = new DefaultShortcutsSection$$ExternalSyntheticLambda0(0);
        defaultShortcutsSection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setLeftShortcutHandle(keyguardQuickAffordanceViewBinder.bind(launchableImageView, startButton, transitionAlpha, defaultShortcutsSection$$ExternalSyntheticLambda0));
        KeyguardQuickAffordanceViewBinder.Binding rightShortcutHandle = getRightShortcutHandle();
        if (rightShortcutHandle != null) {
            ((KeyguardQuickAffordanceViewBinder.AnonymousClass1) rightShortcutHandle).destroy();
        }
        KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder2 = this.keyguardQuickAffordanceViewBinder;
        LaunchableImageView launchableImageView2 = (LaunchableImageView) constraintLayout.requireViewById(R.id.end_button);
        Flow endButton = this.keyguardQuickAffordancesCombinedViewModel.getEndButton();
        Flow transitionAlpha2 = this.keyguardQuickAffordancesCombinedViewModel.getTransitionAlpha();
        DefaultShortcutsSection$$ExternalSyntheticLambda0 defaultShortcutsSection$$ExternalSyntheticLambda02 = new DefaultShortcutsSection$$ExternalSyntheticLambda0(1);
        defaultShortcutsSection$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        setRightShortcutHandle(keyguardQuickAffordanceViewBinder2.bind(launchableImageView2, endButton, transitionAlpha2, defaultShortcutsSection$$ExternalSyntheticLambda02));
    }
}
