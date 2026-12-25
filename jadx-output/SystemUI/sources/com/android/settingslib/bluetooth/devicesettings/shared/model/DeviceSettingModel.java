package com.android.settingslib.bluetooth.devicesettings.shared.model;

import android.content.Intent;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DeviceSettingModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActionSwitchPreference implements DeviceSettingModel {
        private final DeviceSettingActionModel action;
        private final CachedBluetoothDevice cachedDevice;
        private final DeviceSettingIcon icon;
        public final int id;
        public final boolean isAllowedChangingState;
        private final String summary;
        private final DeviceSettingStateModel.ActionSwitchPreferenceState switchState;
        private final String title;
        private final Function1 updateState;

        public ActionSwitchPreference(CachedBluetoothDevice cachedBluetoothDevice, int i, String str, String str2, DeviceSettingIcon deviceSettingIcon, DeviceSettingActionModel deviceSettingActionModel, DeviceSettingStateModel.ActionSwitchPreferenceState actionSwitchPreferenceState, boolean z, Function1 function1) {
            this.cachedDevice = cachedBluetoothDevice;
            this.id = i;
            this.title = str;
            this.summary = str2;
            this.icon = deviceSettingIcon;
            this.action = deviceSettingActionModel;
            this.switchState = actionSwitchPreferenceState;
            this.isAllowedChangingState = z;
            this.updateState = function1;
        }

        public final CachedBluetoothDevice component1() {
            return this.cachedDevice;
        }

        public final String component3() {
            return this.title;
        }

        public final String component4() {
            return this.summary;
        }

        public final DeviceSettingIcon component5() {
            return this.icon;
        }

        public final DeviceSettingActionModel component6() {
            return this.action;
        }

        public final DeviceSettingStateModel.ActionSwitchPreferenceState component7() {
            return this.switchState;
        }

        public final Function1 component9() {
            return this.updateState;
        }

        public final ActionSwitchPreference copy(CachedBluetoothDevice cachedBluetoothDevice, int i, String str, String str2, DeviceSettingIcon deviceSettingIcon, DeviceSettingActionModel deviceSettingActionModel, DeviceSettingStateModel.ActionSwitchPreferenceState actionSwitchPreferenceState, boolean z, Function1 function1) {
            return new ActionSwitchPreference(cachedBluetoothDevice, i, str, str2, deviceSettingIcon, deviceSettingActionModel, actionSwitchPreferenceState, z, function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActionSwitchPreference)) {
                return false;
            }
            ActionSwitchPreference actionSwitchPreference = (ActionSwitchPreference) obj;
            return Intrinsics.areEqual(this.cachedDevice, actionSwitchPreference.cachedDevice) && this.id == actionSwitchPreference.id && Intrinsics.areEqual(this.title, actionSwitchPreference.title) && Intrinsics.areEqual(this.summary, actionSwitchPreference.summary) && Intrinsics.areEqual(this.icon, actionSwitchPreference.icon) && Intrinsics.areEqual(this.action, actionSwitchPreference.action) && Intrinsics.areEqual(this.switchState, actionSwitchPreference.switchState) && this.isAllowedChangingState == actionSwitchPreference.isAllowedChangingState && Intrinsics.areEqual(this.updateState, actionSwitchPreference.updateState);
        }

        public final DeviceSettingActionModel getAction() {
            return this.action;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public CachedBluetoothDevice getCachedDevice() {
            return this.cachedDevice;
        }

        public final DeviceSettingIcon getIcon() {
            return this.icon;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public int getId() {
            return this.id;
        }

        public final String getSummary() {
            return this.summary;
        }

        public final DeviceSettingStateModel.ActionSwitchPreferenceState getSwitchState() {
            return this.switchState;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Function1 getUpdateState() {
            return this.updateState;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.id, this.cachedDevice.hashCode() * 31, 31), 31, this.title);
            String str = this.summary;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            DeviceSettingIcon deviceSettingIcon = this.icon;
            int iHashCode2 = (iHashCode + (deviceSettingIcon == null ? 0 : deviceSettingIcon.hashCode())) * 31;
            DeviceSettingActionModel deviceSettingActionModel = this.action;
            int iHashCode3 = (iHashCode2 + (deviceSettingActionModel == null ? 0 : deviceSettingActionModel.hashCode())) * 31;
            DeviceSettingStateModel.ActionSwitchPreferenceState actionSwitchPreferenceState = this.switchState;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (actionSwitchPreferenceState == null ? 0 : Boolean.hashCode(actionSwitchPreferenceState.checked))) * 31, 31, this.isAllowedChangingState);
            Function1 function1 = this.updateState;
            return iM2 + (function1 != null ? function1.hashCode() : 0);
        }

        public String toString() {
            CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
            String str = this.title;
            String str2 = this.summary;
            DeviceSettingIcon deviceSettingIcon = this.icon;
            DeviceSettingActionModel deviceSettingActionModel = this.action;
            DeviceSettingStateModel.ActionSwitchPreferenceState actionSwitchPreferenceState = this.switchState;
            Function1 function1 = this.updateState;
            StringBuilder sb = new StringBuilder("ActionSwitchPreference(cachedDevice=");
            sb.append(cachedBluetoothDevice);
            sb.append(", id=");
            sb.append(this.id);
            sb.append(", title=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", summary=", str2, ", icon=");
            sb.append(deviceSettingIcon);
            sb.append(", action=");
            sb.append(deviceSettingActionModel);
            sb.append(", switchState=");
            sb.append(actionSwitchPreferenceState);
            sb.append(", isAllowedChangingState=");
            sb.append(this.isAllowedChangingState);
            sb.append(", updateState=");
            sb.append(function1);
            sb.append(")");
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BannerPreference implements DeviceSettingModel {
        private final CachedBluetoothDevice cachedDevice;
        private final DeviceSettingIcon icon;
        public final int id;
        private final String message;
        private final ButtonModel negativeButton;
        private final ButtonModel positiveButton;
        private final String title;

        public BannerPreference(CachedBluetoothDevice cachedBluetoothDevice, int i, String str, String str2, DeviceSettingIcon deviceSettingIcon, ButtonModel buttonModel, ButtonModel buttonModel2) {
            this.cachedDevice = cachedBluetoothDevice;
            this.id = i;
            this.title = str;
            this.message = str2;
            this.icon = deviceSettingIcon;
            this.positiveButton = buttonModel;
            this.negativeButton = buttonModel2;
        }

        public final CachedBluetoothDevice component1() {
            return this.cachedDevice;
        }

        public final String component3() {
            return this.title;
        }

        public final String component4() {
            return this.message;
        }

        public final DeviceSettingIcon component5() {
            return this.icon;
        }

        public final ButtonModel component6() {
            return this.positiveButton;
        }

        public final ButtonModel component7() {
            return this.negativeButton;
        }

        public final BannerPreference copy(CachedBluetoothDevice cachedBluetoothDevice, int i, String str, String str2, DeviceSettingIcon deviceSettingIcon, ButtonModel buttonModel, ButtonModel buttonModel2) {
            return new BannerPreference(cachedBluetoothDevice, i, str, str2, deviceSettingIcon, buttonModel, buttonModel2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BannerPreference)) {
                return false;
            }
            BannerPreference bannerPreference = (BannerPreference) obj;
            return Intrinsics.areEqual(this.cachedDevice, bannerPreference.cachedDevice) && this.id == bannerPreference.id && Intrinsics.areEqual(this.title, bannerPreference.title) && Intrinsics.areEqual(this.message, bannerPreference.message) && Intrinsics.areEqual(this.icon, bannerPreference.icon) && Intrinsics.areEqual(this.positiveButton, bannerPreference.positiveButton) && Intrinsics.areEqual(this.negativeButton, bannerPreference.negativeButton);
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public CachedBluetoothDevice getCachedDevice() {
            return this.cachedDevice;
        }

        public final DeviceSettingIcon getIcon() {
            return this.icon;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public int getId() {
            return this.id;
        }

        public final String getMessage() {
            return this.message;
        }

        public final ButtonModel getNegativeButton() {
            return this.negativeButton;
        }

        public final ButtonModel getPositiveButton() {
            return this.positiveButton;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.id, this.cachedDevice.hashCode() * 31, 31), 31, this.title), 31, this.message);
            DeviceSettingIcon deviceSettingIcon = this.icon;
            int iHashCode = (iM + (deviceSettingIcon == null ? 0 : deviceSettingIcon.hashCode())) * 31;
            ButtonModel buttonModel = this.positiveButton;
            int iHashCode2 = (iHashCode + (buttonModel == null ? 0 : buttonModel.hashCode())) * 31;
            ButtonModel buttonModel2 = this.negativeButton;
            return iHashCode2 + (buttonModel2 != null ? buttonModel2.hashCode() : 0);
        }

        public String toString() {
            CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
            String str = this.title;
            String str2 = this.message;
            DeviceSettingIcon deviceSettingIcon = this.icon;
            ButtonModel buttonModel = this.positiveButton;
            ButtonModel buttonModel2 = this.negativeButton;
            StringBuilder sb = new StringBuilder("BannerPreference(cachedDevice=");
            sb.append(cachedBluetoothDevice);
            sb.append(", id=");
            sb.append(this.id);
            sb.append(", title=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", message=", str2, ", icon=");
            sb.append(deviceSettingIcon);
            sb.append(", positiveButton=");
            sb.append(buttonModel);
            sb.append(", negativeButton=");
            sb.append(buttonModel2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FooterPreference implements DeviceSettingModel {
        private final CachedBluetoothDevice cachedDevice;
        private final String footerText;
        public final int id;

        public FooterPreference(CachedBluetoothDevice cachedBluetoothDevice, int i, String str) {
            this.cachedDevice = cachedBluetoothDevice;
            this.id = i;
            this.footerText = str;
        }

        public final CachedBluetoothDevice component1() {
            return this.cachedDevice;
        }

        public final String component3() {
            return this.footerText;
        }

        public final FooterPreference copy(CachedBluetoothDevice cachedBluetoothDevice, int i, String str) {
            return new FooterPreference(cachedBluetoothDevice, i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FooterPreference)) {
                return false;
            }
            FooterPreference footerPreference = (FooterPreference) obj;
            return Intrinsics.areEqual(this.cachedDevice, footerPreference.cachedDevice) && this.id == footerPreference.id && Intrinsics.areEqual(this.footerText, footerPreference.footerText);
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public CachedBluetoothDevice getCachedDevice() {
            return this.cachedDevice;
        }

        public final String getFooterText() {
            return this.footerText;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public int getId() {
            return this.id;
        }

        public final int hashCode() {
            return this.footerText.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.id, this.cachedDevice.hashCode() * 31, 31);
        }

        public String toString() {
            CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
            String str = this.footerText;
            StringBuilder sb = new StringBuilder("FooterPreference(cachedDevice=");
            sb.append(cachedBluetoothDevice);
            sb.append(", id=");
            sb.append(this.id);
            sb.append(", footerText=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HelpPreference implements DeviceSettingModel {
        private final CachedBluetoothDevice cachedDevice;
        public final int id;
        private final Intent intent;

        public HelpPreference(CachedBluetoothDevice cachedBluetoothDevice, int i, Intent intent) {
            this.cachedDevice = cachedBluetoothDevice;
            this.id = i;
            this.intent = intent;
        }

        public final CachedBluetoothDevice component1() {
            return this.cachedDevice;
        }

        public final Intent component3() {
            return this.intent;
        }

        public final HelpPreference copy(CachedBluetoothDevice cachedBluetoothDevice, int i, Intent intent) {
            return new HelpPreference(cachedBluetoothDevice, i, intent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HelpPreference)) {
                return false;
            }
            HelpPreference helpPreference = (HelpPreference) obj;
            return Intrinsics.areEqual(this.cachedDevice, helpPreference.cachedDevice) && this.id == helpPreference.id && Intrinsics.areEqual(this.intent, helpPreference.intent);
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public CachedBluetoothDevice getCachedDevice() {
            return this.cachedDevice;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public int getId() {
            return this.id;
        }

        public final Intent getIntent() {
            return this.intent;
        }

        public final int hashCode() {
            return this.intent.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.id, this.cachedDevice.hashCode() * 31, 31);
        }

        public String toString() {
            return "HelpPreference(cachedDevice=" + this.cachedDevice + ", id=" + this.id + ", intent=" + this.intent + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MultiTogglePreference implements DeviceSettingModel {
        private final CachedBluetoothDevice cachedDevice;
        public final int id;
        public final boolean isActive;
        public final boolean isAllowedChangingState;
        private final DeviceSettingStateModel.MultiTogglePreferenceState state;
        private final String title;
        private final List<ToggleModel> toggles;
        private final Function1 updateState;

        public MultiTogglePreference(CachedBluetoothDevice cachedBluetoothDevice, int i, String str, List<ToggleModel> list, boolean z, DeviceSettingStateModel.MultiTogglePreferenceState multiTogglePreferenceState, boolean z2, Function1 function1) {
            this.cachedDevice = cachedBluetoothDevice;
            this.id = i;
            this.title = str;
            this.toggles = list;
            this.isActive = z;
            this.state = multiTogglePreferenceState;
            this.isAllowedChangingState = z2;
            this.updateState = function1;
        }

        public final CachedBluetoothDevice component1() {
            return this.cachedDevice;
        }

        public final String component3() {
            return this.title;
        }

        public final List<ToggleModel> component4() {
            return this.toggles;
        }

        public final DeviceSettingStateModel.MultiTogglePreferenceState component6() {
            return this.state;
        }

        public final Function1 component8() {
            return this.updateState;
        }

        public final MultiTogglePreference copy(CachedBluetoothDevice cachedBluetoothDevice, int i, String str, List<ToggleModel> list, boolean z, DeviceSettingStateModel.MultiTogglePreferenceState multiTogglePreferenceState, boolean z2, Function1 function1) {
            return new MultiTogglePreference(cachedBluetoothDevice, i, str, list, z, multiTogglePreferenceState, z2, function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiTogglePreference)) {
                return false;
            }
            MultiTogglePreference multiTogglePreference = (MultiTogglePreference) obj;
            return Intrinsics.areEqual(this.cachedDevice, multiTogglePreference.cachedDevice) && this.id == multiTogglePreference.id && Intrinsics.areEqual(this.title, multiTogglePreference.title) && Intrinsics.areEqual(this.toggles, multiTogglePreference.toggles) && this.isActive == multiTogglePreference.isActive && Intrinsics.areEqual(this.state, multiTogglePreference.state) && this.isAllowedChangingState == multiTogglePreference.isAllowedChangingState && Intrinsics.areEqual(this.updateState, multiTogglePreference.updateState);
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public CachedBluetoothDevice getCachedDevice() {
            return this.cachedDevice;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public int getId() {
            return this.id;
        }

        public final DeviceSettingStateModel.MultiTogglePreferenceState getState() {
            return this.state;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<ToggleModel> getToggles() {
            return this.toggles;
        }

        public final Function1 getUpdateState() {
            return this.updateState;
        }

        public final int hashCode() {
            return this.updateState.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.state.selectedIndex, ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.id, this.cachedDevice.hashCode() * 31, 31), 31, this.title), 31, this.toggles), 31, this.isActive), 31), 31, this.isAllowedChangingState);
        }

        public String toString() {
            return "MultiTogglePreference(cachedDevice=" + this.cachedDevice + ", id=" + this.id + ", title=" + this.title + ", toggles=" + this.toggles + ", isActive=" + this.isActive + ", state=" + this.state + ", isAllowedChangingState=" + this.isAllowedChangingState + ", updateState=" + this.updateState + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unknown implements DeviceSettingModel {
        private final CachedBluetoothDevice cachedDevice;
        public final int id;

        public Unknown(CachedBluetoothDevice cachedBluetoothDevice, int i) {
            this.cachedDevice = cachedBluetoothDevice;
            this.id = i;
        }

        public final CachedBluetoothDevice component1() {
            return this.cachedDevice;
        }

        public final Unknown copy(CachedBluetoothDevice cachedBluetoothDevice, int i) {
            return new Unknown(cachedBluetoothDevice, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Unknown)) {
                return false;
            }
            Unknown unknown = (Unknown) obj;
            return Intrinsics.areEqual(this.cachedDevice, unknown.cachedDevice) && this.id == unknown.id;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public CachedBluetoothDevice getCachedDevice() {
            return this.cachedDevice;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel
        public int getId() {
            return this.id;
        }

        public final int hashCode() {
            return Integer.hashCode(this.id) + (this.cachedDevice.hashCode() * 31);
        }

        public String toString() {
            return "Unknown(cachedDevice=" + this.cachedDevice + ", id=" + this.id + ")";
        }
    }

    static /* synthetic */ void getId$annotations() {
    }

    CachedBluetoothDevice getCachedDevice();

    int getId();
}
