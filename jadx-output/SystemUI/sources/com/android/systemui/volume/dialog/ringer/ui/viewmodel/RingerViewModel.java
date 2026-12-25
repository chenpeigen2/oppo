package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RingerViewModel {
    private final List<RingerButtonViewModel> availableButtons;
    public final int currentButtonIndex;
    private final RingerDrawerState drawerState;
    private final RingerButtonViewModel selectedButton;

    public RingerViewModel(List<RingerButtonViewModel> list, int i, RingerButtonViewModel ringerButtonViewModel, RingerDrawerState ringerDrawerState) {
        this.availableButtons = list;
        this.currentButtonIndex = i;
        this.selectedButton = ringerButtonViewModel;
        this.drawerState = ringerDrawerState;
    }

    public final List<RingerButtonViewModel> component1() {
        return this.availableButtons;
    }

    public final RingerButtonViewModel component3() {
        return this.selectedButton;
    }

    public final RingerDrawerState component4() {
        return this.drawerState;
    }

    public final RingerViewModel copy(List<RingerButtonViewModel> list, int i, RingerButtonViewModel ringerButtonViewModel, RingerDrawerState ringerDrawerState) {
        return new RingerViewModel(list, i, ringerButtonViewModel, ringerDrawerState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RingerViewModel)) {
            return false;
        }
        RingerViewModel ringerViewModel = (RingerViewModel) obj;
        return Intrinsics.areEqual(this.availableButtons, ringerViewModel.availableButtons) && this.currentButtonIndex == ringerViewModel.currentButtonIndex && Intrinsics.areEqual(this.selectedButton, ringerViewModel.selectedButton) && Intrinsics.areEqual(this.drawerState, ringerViewModel.drawerState);
    }

    public final List<RingerButtonViewModel> getAvailableButtons() {
        return this.availableButtons;
    }

    public final int getCurrentButtonIndex() {
        return this.currentButtonIndex;
    }

    public final RingerDrawerState getDrawerState() {
        return this.drawerState;
    }

    public final RingerButtonViewModel getSelectedButton() {
        return this.selectedButton;
    }

    public final int hashCode() {
        return this.drawerState.hashCode() + ((this.selectedButton.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.currentButtonIndex, this.availableButtons.hashCode() * 31, 31)) * 31);
    }

    public String toString() {
        return "RingerViewModel(availableButtons=" + this.availableButtons + ", currentButtonIndex=" + this.currentButtonIndex + ", selectedButton=" + this.selectedButton + ", drawerState=" + this.drawerState + ")";
    }
}
