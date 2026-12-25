package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.os.Handler;
import android.os.SystemProperties;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.KeyguardSliceView;
import com.android.keyguard.KeyguardSliceViewController;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSliceViewSection extends KeyguardSection {
    private final ActivityStarter activityStarter;
    private final AodBurnInViewModel aodBurnInViewModel;
    private final Handler bgHandler;
    private final ConfigurationController configurationController;
    private final Context context;
    private final DisplayTracker displayTracker;
    private DisposableHandle disposableHandle;
    private final DumpManager dumpManager;
    private final Handler handler;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardSmartspaceViewModel keyguardSmartspaceViewModel;
    private final LayoutInflater layoutInflater;
    public KeyguardSliceView sliceView;
    private final LockscreenSmartspaceController smartspaceController;

    public KeyguardSliceViewSection(Context context, LockscreenSmartspaceController lockscreenSmartspaceController, LayoutInflater layoutInflater, Handler handler, Handler handler2, ActivityStarter activityStarter, ConfigurationController configurationController, DumpManager dumpManager, DisplayTracker displayTracker, KeyguardInteractor keyguardInteractor, AodBurnInViewModel aodBurnInViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel) {
        this.context = context;
        this.smartspaceController = lockscreenSmartspaceController;
        this.layoutInflater = layoutInflater;
        this.handler = handler;
        this.bgHandler = handler2;
        this.activityStarter = activityStarter;
        this.configurationController = configurationController;
        this.dumpManager = dumpManager;
        this.displayTracker = displayTracker;
        this.keyguardInteractor = keyguardInteractor;
        this.aodBurnInViewModel = aodBurnInViewModel;
        this.keyguardSmartspaceViewModel = keyguardSmartspaceViewModel;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        if (this.smartspaceController.isEnabled) {
            return;
        }
        KeyguardSliceView keyguardSliceView = (KeyguardSliceView) this.layoutInflater.inflate(R.layout.keyguard_slice_view, (ViewGroup) null, false);
        this.sliceView = keyguardSliceView;
        constraintLayout.addView(keyguardSliceView != null ? keyguardSliceView : null);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        if (this.smartspaceController.isEnabled) {
            return;
        }
        constraintSet.connect(R.id.keyguard_slice_view, 6, 0, 6, KeyguardSmartspaceViewModel.Companion.getDateWeatherStartMargin(this.context));
        constraintSet.connect(R.id.keyguard_slice_view, 7, ((Boolean) this.keyguardSmartspaceViewModel.isFullWidthShade().getValue()).booleanValue() ? 0 : R.id.split_shade_guideline, 7);
        constraintSet.constrainHeight(R.id.keyguard_slice_view, -2);
        constraintSet.connect(R.id.keyguard_slice_view, 3, ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
        constraintSet.createBarrier(R.id.smart_space_barrier_bottom, 3, 0, R.id.keyguard_slice_view);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        if (this.smartspaceController.isEnabled) {
            return;
        }
        Handler handler = this.handler;
        Handler handler2 = this.bgHandler;
        KeyguardSliceView keyguardSliceView = this.sliceView;
        KeyguardSliceViewController keyguardSliceViewController = new KeyguardSliceViewController(handler, handler2, keyguardSliceView == null ? null : keyguardSliceView, this.activityStarter, this.configurationController, this.dumpManager, this.displayTracker);
        boolean z = SystemProperties.getBoolean("persist.debug.keyguard.sliceview.enabled", false);
        if (z) {
            keyguardSliceViewController.setupUri(null);
        }
        keyguardSliceViewController.init();
        if (z) {
            DisposableHandle disposableHandle = this.disposableHandle;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
            KeyguardSliceView keyguardSliceView2 = this.sliceView;
            this.disposableHandle = KeyguardSliceViewBinder.bind(keyguardSliceView2 != null ? keyguardSliceView2 : null, this.keyguardInteractor, keyguardSliceViewController, this.aodBurnInViewModel);
        }
    }

    public final ActivityStarter getActivityStarter() {
        return this.activityStarter;
    }

    public final AodBurnInViewModel getAodBurnInViewModel() {
        return this.aodBurnInViewModel;
    }

    public final Handler getBgHandler() {
        return this.bgHandler;
    }

    public final ConfigurationController getConfigurationController() {
        return this.configurationController;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DisplayTracker getDisplayTracker() {
        return this.displayTracker;
    }

    public final DumpManager getDumpManager() {
        return this.dumpManager;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final KeyguardInteractor getKeyguardInteractor() {
        return this.keyguardInteractor;
    }

    public final KeyguardSmartspaceViewModel getKeyguardSmartspaceViewModel() {
        return this.keyguardSmartspaceViewModel;
    }

    public final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }

    public final LockscreenSmartspaceController getSmartspaceController() {
        return this.smartspaceController;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        if (this.smartspaceController.isEnabled) {
            return;
        }
        ExtensionsKt.removeView(constraintLayout, R.id.keyguard_slice_view);
    }
}
