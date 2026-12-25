package com.android.systemui.statusbar.quickactions.shared.model;

import android.graphics.RectF;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActionPanelModel {
    private final RectF anchorBounds;
    private final QuickActionChipId chipId;
    private final StatusBarPopupViewModel.Factory panelContentViewModelFactory;

    public QuickActionPanelModel(QuickActionChipId quickActionChipId, RectF rectF, StatusBarPopupViewModel.Factory factory) {
        this.chipId = quickActionChipId;
        this.anchorBounds = rectF;
        this.panelContentViewModelFactory = factory;
    }

    public final QuickActionChipId component1() {
        return this.chipId;
    }

    public final RectF component2() {
        return this.anchorBounds;
    }

    public final StatusBarPopupViewModel.Factory component3() {
        return this.panelContentViewModelFactory;
    }

    public final QuickActionPanelModel copy(QuickActionChipId quickActionChipId, RectF rectF, StatusBarPopupViewModel.Factory factory) {
        return new QuickActionPanelModel(quickActionChipId, rectF, factory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuickActionPanelModel)) {
            return false;
        }
        QuickActionPanelModel quickActionPanelModel = (QuickActionPanelModel) obj;
        return Intrinsics.areEqual(this.chipId, quickActionPanelModel.chipId) && Intrinsics.areEqual(this.anchorBounds, quickActionPanelModel.anchorBounds) && Intrinsics.areEqual(this.panelContentViewModelFactory, quickActionPanelModel.panelContentViewModelFactory);
    }

    public final RectF getAnchorBounds() {
        return this.anchorBounds;
    }

    public final QuickActionChipId getChipId() {
        return this.chipId;
    }

    public final StatusBarPopupViewModel.Factory getPanelContentViewModelFactory() {
        return this.panelContentViewModelFactory;
    }

    public final int hashCode() {
        return this.panelContentViewModelFactory.hashCode() + ((this.anchorBounds.hashCode() + (this.chipId.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "QuickActionPanelModel(chipId=" + this.chipId + ", anchorBounds=" + this.anchorBounds + ", panelContentViewModelFactory=" + this.panelContentViewModelFactory + ")";
    }
}
