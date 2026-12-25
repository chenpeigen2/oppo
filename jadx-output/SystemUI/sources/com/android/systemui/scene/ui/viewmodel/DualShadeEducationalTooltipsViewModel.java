package com.android.systemui.scene.ui.viewmodel;

import android.app.ActivityManager;
import android.content.Context;
import androidx.compose.ui.unit.IntRect;
import com.android.systemui.R;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor;
import com.android.systemui.scene.shared.model.DualShadeEducationElement;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DualShadeEducationalTooltipsViewModel extends ExclusiveActivatable {
    private final Context context;
    public final boolean disableEducationTooltips;
    private final DualShadeEducationInteractor interactor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DualShadeEducationalTooltipsViewModel create(Context context, boolean z);
    }

    public DualShadeEducationalTooltipsViewModel(DualShadeEducationInteractor dualShadeEducationInteractor, Context context, boolean z) {
        this.interactor = dualShadeEducationInteractor;
        this.context = context;
        this.disableEducationTooltips = (!z && ActivityManager.isRunningInUserTestHarness()) || context.getResources().getBoolean(R.bool.config_disableDualShadeEducationalTooltips);
    }

    public final DualShadeEducationalTooltipViewModel getVisibleTooltip() {
        IntRect intRect;
        if (this.disableEducationTooltips) {
            return null;
        }
        int iOrdinal = this.interactor.getEducation().ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2 || (intRect = this.interactor.getElementBounds().get(DualShadeEducationElement.QuickSettings)) == null) {
                return null;
            }
            DualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1 dualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1 = new DualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1();
            dualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1.text = this.context.getString(R.string.dual_shade_educational_tooltip_qs);
            dualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1.anchorBounds = intRect;
            dualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1.onShown = new DualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1$onShown$1(0, this.interactor, DualShadeEducationInteractor.class, "recordQuickSettingsShadeTooltipImpression", "recordQuickSettingsShadeTooltipImpression()V", 0);
            dualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1.onDismissed = new DualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1$onDismissed$1(0, this.interactor, DualShadeEducationInteractor.class, "dismissQuickSettingsShadeTooltip", "dismissQuickSettingsShadeTooltip()V", 0);
            VarHandle.storeStoreFence();
            return dualShadeEducationalTooltipsViewModel$quickSettingsTooltip$1;
        }
        IntRect intRect2 = this.interactor.getElementBounds().get(DualShadeEducationElement.Notifications);
        if (intRect2 == null) {
            return null;
        }
        DualShadeEducationalTooltipsViewModel$notificationsTooltip$1 dualShadeEducationalTooltipsViewModel$notificationsTooltip$1 = new DualShadeEducationalTooltipsViewModel$notificationsTooltip$1();
        dualShadeEducationalTooltipsViewModel$notificationsTooltip$1.text = this.context.getString(R.string.dual_shade_educational_tooltip_notifs);
        dualShadeEducationalTooltipsViewModel$notificationsTooltip$1.anchorBounds = intRect2;
        dualShadeEducationalTooltipsViewModel$notificationsTooltip$1.onShown = new DualShadeEducationalTooltipsViewModel$notificationsTooltip$1$onShown$1(0, this.interactor, DualShadeEducationInteractor.class, "recordNotificationsShadeTooltipImpression", "recordNotificationsShadeTooltipImpression()V", 0);
        dualShadeEducationalTooltipsViewModel$notificationsTooltip$1.onDismissed = new DualShadeEducationalTooltipsViewModel$notificationsTooltip$1$onDismissed$1(0, this.interactor, DualShadeEducationInteractor.class, "dismissNotificationsShadeTooltip", "dismissNotificationsShadeTooltip()V", 0);
        VarHandle.storeStoreFence();
        return dualShadeEducationalTooltipsViewModel$notificationsTooltip$1;
    }
}
