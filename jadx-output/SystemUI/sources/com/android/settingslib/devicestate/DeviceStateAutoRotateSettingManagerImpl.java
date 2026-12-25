package com.android.settingslib.devicestate;

import android.annotation.NonNull;
import android.os.Handler;
import android.provider.Settings;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManager;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.io.PrintWriter;
import java.util.List;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceStateAutoRotateSettingManagerImpl implements DeviceStateAutoRotateSettingManager {
    public SparseIntArray mDefaultDeviceStateAutoRotateSetting;
    public SparseIntArray mFallbackPostureMap;
    public Handler mMainHandler;
    public PostureDeviceStateConverter mPostureDeviceStateConverter;
    public SecureSettings mSecureSettings;
    public List mSettableDeviceState;
    public List mSettingListeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class DeviceStateAutoRotateSettingImpl implements DeviceStateAutoRotateSettingManager.DeviceStateAutoRotateSetting {
        public final SparseIntArray mDeviceStateAutoRotateSetting;

        public DeviceStateAutoRotateSettingImpl(SparseIntArray sparseIntArray) {
            this.mDeviceStateAutoRotateSetting = sparseIntArray.clone();
        }

        private SparseIntArray getDeviceStateAutoRotateSettingMap() {
            return this.mDeviceStateAutoRotateSetting.clone();
        }

        public final Object clone() {
            return DeviceStateAutoRotateSettingManagerImpl.this.new DeviceStateAutoRotateSettingImpl(this.mDeviceStateAutoRotateSetting.clone());
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof DeviceStateAutoRotateSettingImpl)) {
                return false;
            }
            SparseIntArray sparseIntArray = this.mDeviceStateAutoRotateSetting;
            SparseIntArray deviceStateAutoRotateSettingMap = ((DeviceStateAutoRotateSettingImpl) obj).getDeviceStateAutoRotateSettingMap();
            if (sparseIntArray == deviceStateAutoRotateSettingMap) {
                return true;
            }
            if (sparseIntArray != null && deviceStateAutoRotateSettingMap != null && sparseIntArray.size() == deviceStateAutoRotateSettingMap.size()) {
                for (int i = 0; i < sparseIntArray.size(); i++) {
                    if (deviceStateAutoRotateSettingMap.keyAt(i) == sparseIntArray.keyAt(i) && deviceStateAutoRotateSettingMap.valueAt(i) == sparseIntArray.valueAt(i)) {
                    }
                }
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int iHash = 0;
            for (int i = 0; i < this.mDeviceStateAutoRotateSetting.size(); i++) {
                iHash = (iHash * 31) + Objects.hash(Integer.valueOf(this.mDeviceStateAutoRotateSetting.keyAt(i)), Integer.valueOf(this.mDeviceStateAutoRotateSetting.valueAt(i)));
            }
            return iHash;
        }

        public final void set(int i, int i2) {
            if (i2 == 0) {
                return;
            }
            if (!DeviceStateAutoRotateSettingManagerImpl.isValidDeviceStateAutoRotateSettingKey(i)) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Trying to set auto rotate value of invalid device posture: "));
                return;
            }
            if (i2 != 0 && i2 != 1 && i2 != 2) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Trying to set invalid auto rotate value: "));
                return;
            }
            if (DeviceStateAutoRotateSettingManagerImpl.getValueFromIntArray(i, this.mDeviceStateAutoRotateSetting) != 0) {
                this.mDeviceStateAutoRotateSetting.put(i, i2);
                return;
            }
            int i3 = DeviceStateAutoRotateSettingManagerImpl.this.mFallbackPostureMap.get(i);
            if (DeviceStateAutoRotateSettingManagerImpl.getValueFromIntArray(i3, this.mDeviceStateAutoRotateSetting) != 0) {
                this.mDeviceStateAutoRotateSetting.put(i3, i2);
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i3, "Chained fallback map is not supported. Fallback posture for given ignored device posture is ignored.\nDevice posture: ", ", fallback posture: "));
            }
        }

        public final String toString() {
            return "DeviceStateAutoRotateSetting: " + this.mDeviceStateAutoRotateSetting;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PostureEntry extends Record {
        public final int autoRotateValue;
        public final Integer fallbackPosture;
        public final int posture;

        public PostureEntry(int i, int i2, Integer num) {
            this.posture = i;
            this.autoRotateValue = i2;
            this.fallbackPosture = num;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof PostureEntry)) {
                return false;
            }
            PostureEntry postureEntry = (PostureEntry) obj;
            return this.posture == postureEntry.posture && this.autoRotateValue == postureEntry.autoRotateValue && Objects.equals(this.fallbackPosture, postureEntry.fallbackPosture);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.posture;
            int i2 = this.autoRotateValue;
            return Objects.hashCode(this.fallbackPosture) + (((i * 31) + i2) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.posture), Integer.valueOf(this.autoRotateValue), this.fallbackPosture};
            String[] strArrSplit = "posture;autoRotateValue;fallbackPosture".length() == 0 ? new String[0] : "posture;autoRotateValue;fallbackPosture".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(PostureEntry.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static int getValueFromIntArray(int i, SparseIntArray sparseIntArray) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            return sparseIntArray.valueAt(iIndexOfKey);
        }
        throw new IllegalStateException("Key " + i + " not found in SparseIntArray=" + sparseIntArray);
    }

    public static boolean isValidDeviceStateAutoRotateSettingKey(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3;
    }

    @Override // android.util.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("DeviceStateAutoRotateSettingManagerImpl");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("fallbackPostureMap: " + this.mFallbackPostureMap);
        indentingPrintWriter.println("settableDeviceState: " + this.mSettableDeviceState);
        indentingPrintWriter.decreaseIndent();
    }

    @Override // com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManager
    @NonNull
    public DeviceStateAutoRotateSettingManager.DeviceStateAutoRotateSetting getDefaultRotationLockSetting() {
        return new DeviceStateAutoRotateSettingImpl(this.mDefaultDeviceStateAutoRotateSetting);
    }

    @Override // com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManager
    public DeviceStateAutoRotateSettingManager.DeviceStateAutoRotateSetting getRotationLockSetting() throws NumberFormatException {
        String stringForUser = Settings.Secure.getStringForUser(((AndroidSecureSettings) this.mSecureSettings).mContentResolver, "device_state_rotation_lock", -2);
        if (stringForUser != null && !stringForUser.isEmpty()) {
            String[] strArrSplit = stringForUser.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            if (strArrSplit.length % 2 != 0) {
                Log.e("DSAutoRotateMngr", "Invalid format in serializedSetting=" + stringForUser + "\nOdd number of elements in the list");
                return null;
            }
            DeviceStateAutoRotateSettingImpl deviceStateAutoRotateSettingImpl = new DeviceStateAutoRotateSettingImpl(this.mDefaultDeviceStateAutoRotateSetting);
            SparseIntArray sparseIntArrayClone = this.mDefaultDeviceStateAutoRotateSetting.clone();
            for (int i = 0; i < strArrSplit.length; i += 2) {
                try {
                    int i2 = Integer.parseInt(strArrSplit[i]);
                    int i3 = Integer.parseInt(strArrSplit[i + 1]);
                    try {
                        deviceStateAutoRotateSettingImpl.set(i2, i3);
                        sparseIntArrayClone.put(i2, -1);
                        if (getValueFromIntArray(i2, this.mDefaultDeviceStateAutoRotateSetting) == 0 && i3 != 0) {
                            Log.e("DSAutoRotateMngr", "Invalid serializedSetting=" + stringForUser + "\nThe value for devicePosture=" + i2 + "should be IGNORED(0) but is " + i3);
                            return null;
                        }
                    } catch (IllegalArgumentException e) {
                        Log.e("DSAutoRotateMngr", e.getMessage());
                    }
                } catch (NumberFormatException e2) {
                    StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Invalid number format in serializedSetting=", stringForUser, "\nError parsing pair: ");
                    sbM.append(strArrSplit[i]);
                    sbM.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                    sbM.append(strArrSplit[i + 1]);
                    Log.e("DSAutoRotateMngr", sbM.toString(), e2);
                }
            }
            for (int i4 = 0; i4 < sparseIntArrayClone.size(); i4++) {
                if (sparseIntArrayClone.valueAt(i4) != -1) {
                    StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Invalid serializedSetting=", stringForUser, "\n One or more device postures missing including devicePosture=");
                    sbM2.append(sparseIntArrayClone.keyAt(i4));
                    Log.e("DSAutoRotateMngr", sbM2.toString());
                    return null;
                }
            }
            return deviceStateAutoRotateSettingImpl;
        }
        return null;
    }

    @Override // com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManager
    @NonNull
    public List<SettableDeviceState> getSettableDeviceStates() {
        return this.mSettableDeviceState;
    }
}
