package com.oplus.systemui.statusbar.seeding;

import android.content.Context;
import android.view.View;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.seedling.OplusSeedingCardControllerEx;
import com.oplus.systemui.capsule.FlavorOneCapsuleController;
import com.oplus.systemui.capsule.StateMonitor;
import com.oplus.systemui.statusbar.phone.signal.widget.OplusModernStatusBarWifiView;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSeedlingCardController extends OplusSeedingCardControllerEx {
    private final Context context;
    private final HiddenIconDispatcher hiddenIconDispatcher;
    private final SeedlingPluginManager seedlingPluginManager;

    public OplusSeedlingCardController(Context context, SeedlingPluginManager seedlingPluginManager, HiddenIconDispatcher hiddenIconDispatcher) {
        super(context);
        this.context = context;
        this.seedlingPluginManager = seedlingPluginManager;
        this.hiddenIconDispatcher = hiddenIconDispatcher;
    }

    @Override // com.android.systemui.statusbar.seedling.OplusSeedingCardControllerEx
    public final void addSeedlingPluginListener() {
        this.seedlingPluginManager.init();
    }

    @Override // com.android.systemui.statusbar.seedling.OplusSeedingCardControllerEx
    public void calculateIconTranslations(StatusBarLocation statusBarLocation, StatusIconContainer statusIconContainer, boolean z) {
        Pair<Integer, Integer> locationByDefault;
        float scaleFraction;
        IScaledAncestorView scaledAncestorViewOrNull = ILocationCalculatorKt.getScaledAncestorViewOrNull(statusIconContainer);
        if (scaledAncestorViewOrNull != null) {
            scaleFraction = scaledAncestorViewOrNull.getScaleFraction(this.hiddenIconDispatcher.getLastShouldScale(statusBarLocation));
            locationByDefault = ILocationCalculatorKt.getLocationByScaledAncestorView(statusIconContainer, scaledAncestorViewOrNull.getScaledAncestorView(), scaleFraction, scaledAncestorViewOrNull.getPivotXDirection());
        } else {
            locationByDefault = ILocationCalculatorKt.getLocationByDefault(statusIconContainer);
            scaleFraction = 1.0f;
        }
        int childCount = statusIconContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = statusIconContainer.getChildAt(i);
            int i2 = StatusIconContainer.mSetUXCount;
            StatusIconContainer.StatusIconState statusIconState = (StatusIconContainer.StatusIconState) childAt.getTag(R.id.status_bar_view_state_tag);
            if (statusIconState != null) {
                statusIconState.allowIndependentAlphaAnimation = false;
                if (statusIconState.visibleState == 0) {
                    int xTranslation = (int) ((statusIconState.getXTranslation() * scaleFraction) + locationByDefault.getFirst().floatValue());
                    if (childAt instanceof OplusModernStatusBarWifiView) {
                        int dimension = (int) (((OplusModernStatusBarWifiView) childAt).getResources().getDimension(R.dimen.status_bar_wifi_access_capsule_distance) * scaleFraction);
                        if (statusIconContainer.isLayoutRtl()) {
                            dimension = -dimension;
                        }
                        xTranslation += dimension;
                    }
                    if (HiddenIconDispatcher.Companion.isInAreas(this.hiddenIconDispatcher.getHiddenAreas(statusBarLocation), new Pair<>(Integer.valueOf(xTranslation), Integer.valueOf((int) ((childAt.getWidth() * scaleFraction) + xTranslation))))) {
                        statusIconState.visibleState = 2;
                        if (z) {
                            statusIconState.allowIndependentAlphaAnimation = true;
                            statusIconState.setAlpha(0.0f, "seedling");
                        }
                    }
                }
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.seedling.OplusSeedingCardControllerEx
    public final boolean isShowActivityOverLockscreen() {
        return this.seedlingPluginManager.isShowActivityOverLockscreen;
    }

    public final boolean isSystemCapsuleShow() {
        return this.seedlingPluginManager.hasSystemCapsule;
    }

    public final void setShowActivityOverLockscreen(boolean z) {
        this.seedlingPluginManager.setLaunchActivityOverLockscreen(z);
    }

    public final boolean shouldShowSystemPromptView() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isSupportMiniCapsule() && ((FlavorOneCapsuleController) DependencyEx.sDependency.getDependency(FlavorOneCapsuleController.class)) != null && StateMonitor.Companion.getInstance().mMiniCapsuleSwitchEnable) {
            return true;
        }
        return !this.seedlingPluginManager.isPluginAvailable;
    }
}
