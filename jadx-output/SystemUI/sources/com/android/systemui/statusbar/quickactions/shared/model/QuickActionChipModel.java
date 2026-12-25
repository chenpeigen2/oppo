package com.android.systemui.statusbar.quickactions.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;
import com.android.systemui.statusbar.quickactions.ui.compose.ChipColors;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class QuickActionChipModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hidden extends QuickActionChipModel {
        private final QuickActionChipId chipId;
        private final String logName;
        public final boolean shouldAnimate;

        public Hidden(QuickActionChipId quickActionChipId, boolean z) {
            this.chipId = quickActionChipId;
            this.shouldAnimate = z;
            this.logName = "Hidden(id=" + getChipId() + ", anim=" + z + ")";
        }

        public final QuickActionChipId component1() {
            return this.chipId;
        }

        public final Hidden copy(QuickActionChipId quickActionChipId, boolean z) {
            return new Hidden(quickActionChipId, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Hidden)) {
                return false;
            }
            Hidden hidden = (Hidden) obj;
            return Intrinsics.areEqual(this.chipId, hidden.chipId) && this.shouldAnimate == hidden.shouldAnimate;
        }

        @Override // com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel
        public QuickActionChipId getChipId() {
            return this.chipId;
        }

        @Override // com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel
        public String getLogName() {
            return this.logName;
        }

        public final boolean getShouldAnimate() {
            return this.shouldAnimate;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldAnimate) + (this.chipId.hashCode() * 31);
        }

        public String toString() {
            return "Hidden(chipId=" + this.chipId + ", shouldAnimate=" + this.shouldAnimate + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LaunchChip extends QuickActionChipModel {
        private final ChipContent chipContent;
        private final QuickActionChipId chipId;
        private final ContentDescription contentDescription;
        public final boolean isSelected;
        private final String logName;
        private final Function1 onClick;

        public LaunchChip(QuickActionChipId quickActionChipId, ChipContent chipContent, Function1 function1, boolean z, ContentDescription contentDescription) {
            this.chipId = quickActionChipId;
            this.chipContent = chipContent;
            this.onClick = function1;
            this.isSelected = z;
            this.contentDescription = contentDescription;
            this.logName = "Launch(id=" + getChipId() + ", selected=" + z + ")";
        }

        public final QuickActionChipId component1() {
            return this.chipId;
        }

        public final ChipContent component2() {
            return this.chipContent;
        }

        public final Function1 component3() {
            return this.onClick;
        }

        public final ContentDescription component5() {
            return this.contentDescription;
        }

        public final LaunchChip copy(QuickActionChipId quickActionChipId, ChipContent chipContent, Function1 function1, boolean z, ContentDescription contentDescription) {
            return new LaunchChip(quickActionChipId, chipContent, function1, z, contentDescription);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LaunchChip)) {
                return false;
            }
            LaunchChip launchChip = (LaunchChip) obj;
            return Intrinsics.areEqual(this.chipId, launchChip.chipId) && Intrinsics.areEqual(this.chipContent, launchChip.chipContent) && Intrinsics.areEqual(this.onClick, launchChip.onClick) && this.isSelected == launchChip.isSelected && Intrinsics.areEqual(this.contentDescription, launchChip.contentDescription);
        }

        public final ChipContent getChipContent() {
            return this.chipContent;
        }

        @Override // com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel
        public QuickActionChipId getChipId() {
            return this.chipId;
        }

        public final ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel
        public String getLogName() {
            return this.logName;
        }

        public final Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.chipContent.hashCode() + (this.chipId.hashCode() * 31)) * 31, 31, this.onClick), 31, this.isSelected);
            ContentDescription contentDescription = this.contentDescription;
            return iM + (contentDescription == null ? 0 : contentDescription.hashCode());
        }

        public String toString() {
            return "LaunchChip(chipId=" + this.chipId + ", chipContent=" + this.chipContent + ", onClick=" + this.onClick + ", isSelected=" + this.isSelected + ", contentDescription=" + this.contentDescription + ")";
        }
    }

    public abstract QuickActionChipId getChipId();

    public abstract String getLogName();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupChip extends QuickActionChipModel {
        private final ChipContent chipContent;
        private final QuickActionChipId chipId;
        private final ChipColors colors;
        private final ContentDescription contentDescription;
        private final List<ChipIcon> icons;
        public final boolean isPopupShown;
        private final String logName;
        private final StatusBarPopupViewModel.Factory popupViewModelFactory;
        private final Function2 togglePopup;

        public PopupChip(QuickActionChipId quickActionChipId, List<ChipIcon> list, ChipContent chipContent, ChipColors chipColors, boolean z, Function2 function2, ContentDescription contentDescription, StatusBarPopupViewModel.Factory factory) {
            this.chipId = quickActionChipId;
            this.icons = list;
            this.chipContent = chipContent;
            this.colors = chipColors;
            this.isPopupShown = z;
            this.togglePopup = function2;
            this.contentDescription = contentDescription;
            this.popupViewModelFactory = factory;
            this.logName = "Shown(id=" + getChipId() + ", toggled=" + z + ")";
        }

        public final QuickActionChipId component1() {
            return this.chipId;
        }

        public final List<ChipIcon> component2() {
            return this.icons;
        }

        public final ChipContent component3() {
            return this.chipContent;
        }

        public final ChipColors component4() {
            return this.colors;
        }

        public final Function2 component6() {
            return this.togglePopup;
        }

        public final ContentDescription component7() {
            return this.contentDescription;
        }

        public final StatusBarPopupViewModel.Factory component8() {
            return this.popupViewModelFactory;
        }

        public final PopupChip copy(QuickActionChipId quickActionChipId, List<ChipIcon> list, ChipContent chipContent, ChipColors chipColors, boolean z, Function2 function2, ContentDescription contentDescription, StatusBarPopupViewModel.Factory factory) {
            return new PopupChip(quickActionChipId, list, chipContent, chipColors, z, function2, contentDescription, factory);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PopupChip)) {
                return false;
            }
            PopupChip popupChip = (PopupChip) obj;
            return Intrinsics.areEqual(this.chipId, popupChip.chipId) && Intrinsics.areEqual(this.icons, popupChip.icons) && Intrinsics.areEqual(this.chipContent, popupChip.chipContent) && Intrinsics.areEqual(this.colors, popupChip.colors) && this.isPopupShown == popupChip.isPopupShown && Intrinsics.areEqual(this.togglePopup, popupChip.togglePopup) && Intrinsics.areEqual(this.contentDescription, popupChip.contentDescription) && Intrinsics.areEqual(this.popupViewModelFactory, popupChip.popupViewModelFactory);
        }

        public final ChipContent getChipContent() {
            return this.chipContent;
        }

        @Override // com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel
        public QuickActionChipId getChipId() {
            return this.chipId;
        }

        public final ChipColors getColors() {
            return this.colors;
        }

        public final ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        public final List<ChipIcon> getIcons() {
            return this.icons;
        }

        @Override // com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel
        public String getLogName() {
            return this.logName;
        }

        public final StatusBarPopupViewModel.Factory getPopupViewModelFactory() {
            return this.popupViewModelFactory;
        }

        public final Function2 getTogglePopup() {
            return this.togglePopup;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.chipId.hashCode() * 31, 31, this.icons);
            ChipContent chipContent = this.chipContent;
            int iHashCode = (this.togglePopup.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.colors.hashCode() + ((iM + (chipContent == null ? 0 : chipContent.hashCode())) * 31)) * 31, 31, this.isPopupShown)) * 31;
            ContentDescription contentDescription = this.contentDescription;
            int iHashCode2 = (iHashCode + (contentDescription == null ? 0 : contentDescription.hashCode())) * 31;
            StatusBarPopupViewModel.Factory factory = this.popupViewModelFactory;
            return iHashCode2 + (factory != null ? factory.hashCode() : 0);
        }

        public String toString() {
            return "PopupChip(chipId=" + this.chipId + ", icons=" + this.icons + ", chipContent=" + this.chipContent + ", colors=" + this.colors + ", isPopupShown=" + this.isPopupShown + ", togglePopup=" + this.togglePopup + ", contentDescription=" + this.contentDescription + ", popupViewModelFactory=" + this.popupViewModelFactory + ")";
        }

        public /* synthetic */ PopupChip(QuickActionChipId quickActionChipId, List list, ChipContent chipContent, ChipColors.AvControlsTheme avControlsTheme, ContentDescription.Resource resource, StatusBarPopupViewModel.Factory factory, int i) {
            this(quickActionChipId, list, chipContent, (i & 8) != 0 ? ChipColors.SystemTheme.INSTANCE : avControlsTheme, false, new QuickActionChipModel$PopupChip$$ExternalSyntheticLambda0(), (i & 64) != 0 ? null : resource, factory);
        }
    }
}
