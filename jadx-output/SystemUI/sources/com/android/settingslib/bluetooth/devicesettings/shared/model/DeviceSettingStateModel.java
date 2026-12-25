package com.android.settingslib.bluetooth.devicesettings.shared.model;

import android.os.Bundle;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.ActionSwitchPreferenceState;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreferenceState;
import com.android.settingslib.bluetooth.devicesettings.MultiTogglePreferenceState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DeviceSettingStateModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActionSwitchPreferenceState implements DeviceSettingStateModel {
        public final boolean checked;

        public ActionSwitchPreferenceState(boolean z) {
            this.checked = z;
        }

        public final ActionSwitchPreferenceState copy(boolean z) {
            return new ActionSwitchPreferenceState(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionSwitchPreferenceState) && this.checked == ((ActionSwitchPreferenceState) obj).checked;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.checked);
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel
        public com.android.settingslib.bluetooth.devicesettings.ActionSwitchPreferenceState toParcelable() {
            ActionSwitchPreferenceState.Builder builder = new ActionSwitchPreferenceState.Builder();
            builder.mExtras = Bundle.EMPTY;
            ActionSwitchPreferenceState.Builder checked = builder.setChecked(this.checked);
            checked.getClass();
            return new com.android.settingslib.bluetooth.devicesettings.ActionSwitchPreferenceState(checked.mChecked, checked.mExtras);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("ActionSwitchPreferenceState(checked=", ")", this.checked);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MultiTogglePreferenceState implements DeviceSettingStateModel {
        public final int selectedIndex;

        public MultiTogglePreferenceState(int i) {
            this.selectedIndex = i;
        }

        public final MultiTogglePreferenceState copy(int i) {
            return new MultiTogglePreferenceState(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MultiTogglePreferenceState) && this.selectedIndex == ((MultiTogglePreferenceState) obj).selectedIndex;
        }

        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        public final int hashCode() {
            return Integer.hashCode(this.selectedIndex);
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel
        public com.android.settingslib.bluetooth.devicesettings.MultiTogglePreferenceState toParcelable() {
            MultiTogglePreferenceState.Builder builder = new MultiTogglePreferenceState.Builder();
            builder.mExtras = Bundle.EMPTY;
            MultiTogglePreferenceState.Builder state = builder.setState(this.selectedIndex);
            state.getClass();
            return new com.android.settingslib.bluetooth.devicesettings.MultiTogglePreferenceState(state.mState, state.mExtras);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.selectedIndex, "MultiTogglePreferenceState(selectedIndex=", ")");
        }
    }

    DeviceSettingPreferenceState toParcelable();
}
