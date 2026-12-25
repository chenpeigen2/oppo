package com.android.systemui.shade;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.systemui.R;
import com.android.systemui.shade.ShadeHeaderController;
import com.android.systemui.statusbar.phone.OplusSplitShadeHeaderControllerEx;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeHeaderController$configurationControllerListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        ShadeHeaderController shadeHeaderController = this.this$0;
        if (shadeHeaderController.header instanceof MotionLayout) {
            shadeHeaderController.header.setPadding(((MotionLayout) shadeHeaderController.header).getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_left_padding), ((MotionLayout) shadeHeaderController.header).getPaddingTop(), ((MotionLayout) shadeHeaderController.header).getPaddingRight(), ((MotionLayout) shadeHeaderController.header).getPaddingBottom());
        }
        OplusSplitShadeHeaderControllerEx oplusSplitShadeHeaderControllerEx = shadeHeaderController.splitShadeHeaderControllerEx;
        TintedIconManager tintedIconManager = shadeHeaderController.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        oplusSplitShadeHeaderControllerEx.applyDarkness(tintedIconManager, shadeHeaderController.header.getContext());
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        View childAt;
        ShadeHeaderController shadeHeaderController = this.this$0;
        shadeHeaderController.splitShadeHeaderControllerEx.onDensityOrFontScaleChanged();
        StatusBarIconController statusBarIconController = shadeHeaderController.statusBarIconController;
        TintedIconManager tintedIconManager = shadeHeaderController.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        StatusBarIconList statusBarIconList = ((StatusBarIconControllerImpl) statusBarIconController).mStatusBarIconList;
        List<StatusBarIconList.Slot> slots = statusBarIconList.getSlots();
        for (int i = 0; i < slots.size(); i++) {
            StatusBarIconList.Slot slot = slots.get(i);
            for (StatusBarIconHolder statusBarIconHolder : slot.getHolderListInViewOrder()) {
                int viewIndex = statusBarIconList.getViewIndex(statusBarIconHolder.getTag(), slot.getName());
                tintedIconManager.mIconSize = tintedIconManager.mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_icon_size_sp);
                if (statusBarIconHolder.getIcon() != null && (childAt = tintedIconManager.mGroup.getChildAt(viewIndex)) != null) {
                    childAt.setLayoutParams(tintedIconManager.onCreateLayoutParams(statusBarIconHolder.getIcon().shape));
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        ShadeHeaderController.Companion companion = ShadeHeaderController.Companion;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        ShadeHeaderController.Companion companion = ShadeHeaderController.Companion;
    }
}
