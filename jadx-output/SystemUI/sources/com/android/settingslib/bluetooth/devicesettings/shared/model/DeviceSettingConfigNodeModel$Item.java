package com.android.settingslib.bluetooth.devicesettings.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DeviceSettingConfigNodeModel$Item {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppProvidedItem implements DeviceSettingConfigNodeModel$Item {
        public final boolean highlighted;
        public final int settingId;

        public AppProvidedItem(int i, boolean z) {
            this.settingId = i;
            this.highlighted = z;
        }

        public final AppProvidedItem copy(int i, boolean z) {
            return new AppProvidedItem(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppProvidedItem)) {
                return false;
            }
            AppProvidedItem appProvidedItem = (AppProvidedItem) obj;
            return this.settingId == appProvidedItem.settingId && this.highlighted == appProvidedItem.highlighted;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
        public boolean getHighlighted() {
            return this.highlighted;
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
        public int getSettingId() {
            return this.settingId;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.highlighted) + (Integer.hashCode(this.settingId) * 31);
        }

        public String toString() {
            return "AppProvidedItem(settingId=" + this.settingId + ", highlighted=" + this.highlighted + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BuiltinItem extends DeviceSettingConfigNodeModel$Item {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class BluetoothProfilesItem implements BuiltinItem {
            public final boolean highlighted;
            private final List<String> invisibleProfiles;
            private final String preferenceKey;
            public final int settingId;

            public BluetoothProfilesItem(int i, boolean z, String str, List<String> list) {
                this.settingId = i;
                this.highlighted = z;
                this.preferenceKey = str;
                this.invisibleProfiles = list;
            }

            public final String component3() {
                return this.preferenceKey;
            }

            public final List<String> component4() {
                return this.invisibleProfiles;
            }

            public final BluetoothProfilesItem copy(int i, boolean z, String str, List<String> list) {
                return new BluetoothProfilesItem(i, z, str, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BluetoothProfilesItem)) {
                    return false;
                }
                BluetoothProfilesItem bluetoothProfilesItem = (BluetoothProfilesItem) obj;
                return this.settingId == bluetoothProfilesItem.settingId && this.highlighted == bluetoothProfilesItem.highlighted && Intrinsics.areEqual(this.preferenceKey, bluetoothProfilesItem.preferenceKey) && Intrinsics.areEqual(this.invisibleProfiles, bluetoothProfilesItem.invisibleProfiles);
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item.BuiltinItem, com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
            public boolean getHighlighted() {
                return this.highlighted;
            }

            public final List<String> getInvisibleProfiles() {
                return this.invisibleProfiles;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item.BuiltinItem
            public String getPreferenceKey() {
                return this.preferenceKey;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item.BuiltinItem, com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
            public int getSettingId() {
                return this.settingId;
            }

            public final int hashCode() {
                return this.invisibleProfiles.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.settingId) * 31, 31, this.highlighted), 31, this.preferenceKey);
            }

            public String toString() {
                String str = this.preferenceKey;
                List<String> list = this.invisibleProfiles;
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("BluetoothProfilesItem(settingId=", this.settingId, ", highlighted=", ", preferenceKey=", this.highlighted);
                sbM.append(str);
                sbM.append(", invisibleProfiles=");
                sbM.append(list);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CommonBuiltinItem implements BuiltinItem {
            public final boolean highlighted;
            private final String preferenceKey;
            public final int settingId;

            public CommonBuiltinItem(int i, boolean z, String str) {
                this.settingId = i;
                this.highlighted = z;
                this.preferenceKey = str;
            }

            public final String component3() {
                return this.preferenceKey;
            }

            public final CommonBuiltinItem copy(int i, boolean z, String str) {
                return new CommonBuiltinItem(i, z, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CommonBuiltinItem)) {
                    return false;
                }
                CommonBuiltinItem commonBuiltinItem = (CommonBuiltinItem) obj;
                return this.settingId == commonBuiltinItem.settingId && this.highlighted == commonBuiltinItem.highlighted && Intrinsics.areEqual(this.preferenceKey, commonBuiltinItem.preferenceKey);
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item.BuiltinItem, com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
            public boolean getHighlighted() {
                return this.highlighted;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item.BuiltinItem
            public String getPreferenceKey() {
                return this.preferenceKey;
            }

            @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item.BuiltinItem, com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
            public int getSettingId() {
                return this.settingId;
            }

            public final int hashCode() {
                return this.preferenceKey.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.settingId) * 31, 31, this.highlighted);
            }

            public String toString() {
                return DebugInfo$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("CommonBuiltinItem(settingId=", this.settingId, ", highlighted=", ", preferenceKey=", this.highlighted), this.preferenceKey, ")");
            }
        }

        static /* synthetic */ void getSettingId$annotations() {
        }

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
        /* synthetic */ boolean getHighlighted();

        String getPreferenceKey();

        @Override // com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingConfigNodeModel$Item
        int getSettingId();
    }

    static /* synthetic */ void getSettingId$annotations() {
    }

    boolean getHighlighted();

    int getSettingId();
}
