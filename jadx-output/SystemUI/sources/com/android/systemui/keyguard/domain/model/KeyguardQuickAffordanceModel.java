package com.android.systemui.keyguard.domain.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardQuickAffordanceModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hidden extends KeyguardQuickAffordanceModel {
        public static final Hidden INSTANCE = new Hidden();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Visible extends KeyguardQuickAffordanceModel {
        private final ActivationState activationState;
        private final String configKey;
        private final ExtendAction extendAction;
        private final Icon icon;
        private final String pickerName;

        public Visible(String str, Icon icon, ActivationState activationState, ExtendAction extendAction, String str2) {
            this.configKey = str;
            this.icon = icon;
            this.activationState = activationState;
            this.extendAction = extendAction;
            this.pickerName = str2;
        }

        public final String component1() {
            return this.configKey;
        }

        public final Icon component2() {
            return this.icon;
        }

        public final ActivationState component3() {
            return this.activationState;
        }

        public final ExtendAction component4() {
            return this.extendAction;
        }

        public final String component5() {
            return this.pickerName;
        }

        public final Visible copy(String str, Icon icon, ActivationState activationState, ExtendAction extendAction, String str2) {
            return new Visible(str, icon, activationState, extendAction, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            return Intrinsics.areEqual(this.configKey, visible.configKey) && Intrinsics.areEqual(this.icon, visible.icon) && Intrinsics.areEqual(this.activationState, visible.activationState) && Intrinsics.areEqual(this.extendAction, visible.extendAction) && Intrinsics.areEqual(this.pickerName, visible.pickerName);
        }

        public final ActivationState getActivationState() {
            return this.activationState;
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

        public final String getPickerName() {
            return this.pickerName;
        }

        public final int hashCode() {
            return this.pickerName.hashCode() + ((this.extendAction.hashCode() + ((this.activationState.hashCode() + ((this.icon.hashCode() + (this.configKey.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            String str = this.configKey;
            Icon icon = this.icon;
            ActivationState activationState = this.activationState;
            ExtendAction extendAction = this.extendAction;
            String str2 = this.pickerName;
            StringBuilder sb = new StringBuilder("Visible(configKey=");
            sb.append(str);
            sb.append(", icon=");
            sb.append(icon);
            sb.append(", activationState=");
            sb.append(activationState);
            sb.append(", extendAction=");
            sb.append(extendAction);
            sb.append(", pickerName=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
        }

        public /* synthetic */ Visible(String str, Icon icon, ActivationState activationState, String str2) {
            this(str, icon, activationState, ExtendAction.Invalid.INSTANCE, str2);
        }
    }
}
