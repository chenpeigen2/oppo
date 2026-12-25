package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordanceViewModel {
    public final boolean animateReveal;
    private final String configKey;
    private final ExtendAction extendAction;
    private final Icon icon;
    public final boolean isActivated;
    public final boolean isClickable;
    public final boolean isDimmed;
    public final boolean isSelected;
    public final boolean isVisible;
    private final Function1 onClicked;
    private final String pickerName;
    private final Function2 setPreview;
    private final String slotId;
    public final boolean useLongPress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class OnClickedParameters {
        private final ExtendAction action;
        private final String configKey;
        private final Expandable expandable;
        private final String slotId;

        public OnClickedParameters(String str, Expandable expandable, String str2, ExtendAction extendAction) {
            this.configKey = str;
            this.expandable = expandable;
            this.slotId = str2;
            this.action = extendAction;
        }

        public final String component1() {
            return this.configKey;
        }

        public final Expandable component2() {
            return this.expandable;
        }

        public final String component3() {
            return this.slotId;
        }

        public final ExtendAction component4() {
            return this.action;
        }

        public final OnClickedParameters copy(String str, Expandable expandable, String str2, ExtendAction extendAction) {
            return new OnClickedParameters(str, expandable, str2, extendAction);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OnClickedParameters)) {
                return false;
            }
            OnClickedParameters onClickedParameters = (OnClickedParameters) obj;
            return Intrinsics.areEqual(this.configKey, onClickedParameters.configKey) && Intrinsics.areEqual(this.expandable, onClickedParameters.expandable) && Intrinsics.areEqual(this.slotId, onClickedParameters.slotId) && Intrinsics.areEqual(this.action, onClickedParameters.action);
        }

        public final ExtendAction getAction() {
            return this.action;
        }

        public final String getConfigKey() {
            return this.configKey;
        }

        public final Expandable getExpandable() {
            return this.expandable;
        }

        public final String getSlotId() {
            return this.slotId;
        }

        public final int hashCode() {
            int iHashCode = this.configKey.hashCode() * 31;
            Expandable expandable = this.expandable;
            return this.action.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (expandable == null ? 0 : expandable.hashCode())) * 31, 31, this.slotId);
        }

        public String toString() {
            return "OnClickedParameters(configKey=" + this.configKey + ", expandable=" + this.expandable + ", slotId=" + this.slotId + ", action=" + this.action + ")";
        }
    }

    public /* synthetic */ KeyguardQuickAffordanceViewModel(String str, boolean z, Icon icon, KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1 keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) == 0, (i & 4) != 0 ? false : z, (i & 8) != 0 ? new Icon.Resource(0, null) : icon, (i & 16) != 0 ? new KeyguardQuickAffordanceViewModel$$ExternalSyntheticLambda0() : keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? false : z4, (i & 256) != 0 ? false : z5, (i & 512) != 0 ? false : z6, "", str2, ExtendAction.Invalid.INSTANCE, new KeyguardQuickAffordanceViewModel$$ExternalSyntheticLambda1());
    }

    public final String component1() {
        return this.configKey;
    }

    public final String component11() {
        return this.pickerName;
    }

    public final String component12() {
        return this.slotId;
    }

    public final ExtendAction component13() {
        return this.extendAction;
    }

    public final Function2 component14() {
        return this.setPreview;
    }

    public final Icon component4() {
        return this.icon;
    }

    public final Function1 component5() {
        return this.onClicked;
    }

    public final KeyguardQuickAffordanceViewModel copy(String str, boolean z, boolean z2, Icon icon, Function1 function1, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, ExtendAction extendAction, Function2 function2) {
        return new KeyguardQuickAffordanceViewModel(str, z, z2, icon, function1, z3, z4, z5, z6, z7, str2, str3, extendAction, function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardQuickAffordanceViewModel)) {
            return false;
        }
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) obj;
        return Intrinsics.areEqual(this.configKey, keyguardQuickAffordanceViewModel.configKey) && this.isVisible == keyguardQuickAffordanceViewModel.isVisible && this.animateReveal == keyguardQuickAffordanceViewModel.animateReveal && Intrinsics.areEqual(this.icon, keyguardQuickAffordanceViewModel.icon) && Intrinsics.areEqual(this.onClicked, keyguardQuickAffordanceViewModel.onClicked) && this.isClickable == keyguardQuickAffordanceViewModel.isClickable && this.isActivated == keyguardQuickAffordanceViewModel.isActivated && this.isSelected == keyguardQuickAffordanceViewModel.isSelected && this.useLongPress == keyguardQuickAffordanceViewModel.useLongPress && this.isDimmed == keyguardQuickAffordanceViewModel.isDimmed && Intrinsics.areEqual(this.pickerName, keyguardQuickAffordanceViewModel.pickerName) && Intrinsics.areEqual(this.slotId, keyguardQuickAffordanceViewModel.slotId) && Intrinsics.areEqual(this.extendAction, keyguardQuickAffordanceViewModel.extendAction) && Intrinsics.areEqual(this.setPreview, keyguardQuickAffordanceViewModel.setPreview);
    }

    public final boolean getAnimateReveal() {
        return this.animateReveal;
    }

    public final String getConfigKey() {
        return this.configKey;
    }

    public final ExtendAction getExtendAction() {
        return this.extendAction;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function1 getOnClicked() {
        return this.onClicked;
    }

    public final String getPickerName() {
        return this.pickerName;
    }

    public final Function2 getSetPreview() {
        return this.setPreview;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public final boolean getUseLongPress() {
        return this.useLongPress;
    }

    public final int hashCode() {
        String str = this.configKey;
        return this.setPreview.hashCode() + ((this.extendAction.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.icon.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.isVisible), 31, this.animateReveal)) * 31, 31, this.onClicked), 31, this.isClickable), 31, this.isActivated), 31, this.isSelected), 31, this.useLongPress), 31, this.isDimmed), 31, this.pickerName), 31, this.slotId)) * 31);
    }

    public String toString() {
        String str = this.configKey;
        Icon icon = this.icon;
        Function1 function1 = this.onClicked;
        String str2 = this.pickerName;
        String str3 = this.slotId;
        ExtendAction extendAction = this.extendAction;
        Function2 function2 = this.setPreview;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("KeyguardQuickAffordanceViewModel(configKey=", str, ", isVisible=", this.isVisible, ", animateReveal=");
        sbM.append(this.animateReveal);
        sbM.append(", icon=");
        sbM.append(icon);
        sbM.append(", onClicked=");
        sbM.append(function1);
        sbM.append(", isClickable=");
        sbM.append(this.isClickable);
        sbM.append(", isActivated=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isSelected=", ", useLongPress=", sbM, this.isActivated, this.isSelected);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isDimmed=", ", pickerName=", sbM, this.useLongPress, this.isDimmed);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str2, ", slotId=", str3, ", extendAction=");
        sbM.append(extendAction);
        sbM.append(", setPreview=");
        sbM.append(function2);
        sbM.append(")");
        return sbM.toString();
    }

    public KeyguardQuickAffordanceViewModel(String str, boolean z, boolean z2, Icon icon, Function1 function1, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, ExtendAction extendAction, Function2 function2) {
        this.configKey = str;
        this.isVisible = z;
        this.animateReveal = z2;
        this.icon = icon;
        this.onClicked = function1;
        this.isClickable = z3;
        this.isActivated = z4;
        this.isSelected = z5;
        this.useLongPress = z6;
        this.isDimmed = z7;
        this.pickerName = str2;
        this.slotId = str3;
        this.extendAction = extendAction;
        this.setPreview = function2;
    }
}
