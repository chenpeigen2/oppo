package com.android.settingslib.bluetooth.hearingdevices.metrics;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.KeyValueListParser;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.utils.ThreadUtils;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class HearingDeviceLocalDataManager {
    public static final Object sLock = new Object();
    public final Context mContext;
    public AmbientVolumeUiController mListener;
    public ListeningExecutorService mListenerExecutor;
    public final Map mAddrToDataMap = new HashMap();
    public boolean mIsStarted = false;
    public final SettingsObserver mSettingsObserver = new SettingsObserver(ThreadUtils.getUiThreadHandler());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsObserver extends ContentObserver {
        public final Uri mAmbientVolumeUri;

        public SettingsObserver(Handler handler) {
            super(handler);
            this.mAmbientVolumeUri = Settings.Global.getUriFor("hearing_device_local_ambient_volume");
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (this.mAmbientVolumeUri.equals(uri)) {
                Objects.toString(HearingDeviceLocalDataManager.this);
                HearingDeviceLocalDataManager.this.getLocalDataFromSettings();
            }
        }
    }

    public HearingDeviceLocalDataManager(Context context) {
        this.mContext = context;
    }

    public final synchronized void flush() {
        if (this.mIsStarted) {
            putAmbientVolumeSettings();
        }
    }

    public final Data get(BluetoothDevice bluetoothDevice) {
        Data data;
        if (!this.mIsStarted) {
            Log.w("HearingDeviceDataMgr", "Manager is not started. Please call start() first.");
            return new Data();
        }
        synchronized (sLock) {
            data = (Data) ((HashMap) this.mAddrToDataMap).getOrDefault(bluetoothDevice.getAnonymizedAddress(), new Data());
        }
        return data;
    }

    public void getLocalDataFromSettings() {
        synchronized (sLock) {
            Map fromSettings = parseFromSettings();
            Map map = this.mAddrToDataMap;
            HearingDeviceLocalDataManager$$ExternalSyntheticLambda0 hearingDeviceLocalDataManager$$ExternalSyntheticLambda0 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda0();
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda0.f$0 = this;
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda0.f$1 = map;
            VarHandle.storeStoreFence();
            ((ArrayMap) fromSettings).forEach(hearingDeviceLocalDataManager$$ExternalSyntheticLambda0);
            this.mAddrToDataMap.clear();
            this.mAddrToDataMap.putAll(fromSettings);
        }
    }

    public final Map parseFromSettings() {
        String stringForUser = Settings.Global.getStringForUser(this.mContext.getContentResolver(), "hearing_device_local_ambient_volume", 0);
        ArrayMap arrayMap = new ArrayMap();
        if (stringForUser != null && !stringForUser.isEmpty()) {
            for (String str : stringForUser.split(";")) {
                KeyValueListParser keyValueListParser = new KeyValueListParser(',');
                keyValueListParser.setString(str);
                String string = keyValueListParser.getString("addr", "");
                if (!string.isEmpty()) {
                    int i = Data.$r8$clinit;
                    arrayMap.put(string, new Data(keyValueListParser.getInt("ambient", Integer.MIN_VALUE), keyValueListParser.getInt("group_ambient", Integer.MIN_VALUE), keyValueListParser.getBoolean("control_expanded", false)));
                }
            }
        }
        return arrayMap;
    }

    public final void put(BluetoothDevice bluetoothDevice, Data data) {
        ListeningExecutorService listeningExecutorService;
        if (bluetoothDevice == null) {
            return;
        }
        synchronized (sLock) {
            try {
                String anonymizedAddress = bluetoothDevice.getAnonymizedAddress();
                this.mAddrToDataMap.put(anonymizedAddress, data);
                if (this.mListener != null && (listeningExecutorService = this.mListenerExecutor) != null) {
                    HearingDeviceLocalDataManager$$ExternalSyntheticLambda2 hearingDeviceLocalDataManager$$ExternalSyntheticLambda2 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda2(1);
                    hearingDeviceLocalDataManager$$ExternalSyntheticLambda2.f$0 = this;
                    hearingDeviceLocalDataManager$$ExternalSyntheticLambda2.f$1 = anonymizedAddress;
                    hearingDeviceLocalDataManager$$ExternalSyntheticLambda2.f$2 = data;
                    VarHandle.storeStoreFence();
                    ((MoreExecutors.ListeningDecorator) listeningExecutorService).execute(hearingDeviceLocalDataManager$$ExternalSyntheticLambda2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void putAmbientVolumeSettings() {
        synchronized (sLock) {
            try {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : ((HashMap) this.mAddrToDataMap).entrySet()) {
                    sb.append("addr");
                    sb.append("=");
                    sb.append((String) entry.getKey());
                    sb.append(((Data) entry.getValue()).toSettingsFormat());
                    sb.append(";");
                }
                HearingDeviceLocalDataManager$$ExternalSyntheticLambda3 hearingDeviceLocalDataManager$$ExternalSyntheticLambda3 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda3();
                hearingDeviceLocalDataManager$$ExternalSyntheticLambda3.f$0 = this;
                hearingDeviceLocalDataManager$$ExternalSyntheticLambda3.f$1 = sb;
                VarHandle.storeStoreFence();
                ThreadUtils.postOnBackgroundThread(hearingDeviceLocalDataManager$$ExternalSyntheticLambda3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateAmbient(BluetoothDevice bluetoothDevice, int i) {
        if (!this.mIsStarted) {
            Log.w("HearingDeviceDataMgr", "Manager is not started. Please call start() first.");
            return;
        }
        if (bluetoothDevice == null) {
            return;
        }
        synchronized (sLock) {
            try {
                Data data = get(bluetoothDevice);
                if (i == data.ambient) {
                    return;
                }
                put(bluetoothDevice, new Data(i, data.groupAmbient, data.ambientControlExpanded));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateAmbientControlExpanded(BluetoothDevice bluetoothDevice, boolean z) {
        if (!this.mIsStarted) {
            Log.w("HearingDeviceDataMgr", "Manager is not started. Please call start() first.");
            return;
        }
        if (bluetoothDevice == null) {
            return;
        }
        synchronized (sLock) {
            try {
                Data data = get(bluetoothDevice);
                if (z == data.ambientControlExpanded) {
                    return;
                }
                put(bluetoothDevice, new Data(data.ambient, data.groupAmbient, z));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateGroupAmbient(BluetoothDevice bluetoothDevice, int i) {
        if (!this.mIsStarted) {
            Log.w("HearingDeviceDataMgr", "Manager is not started. Please call start() first.");
            return;
        }
        if (bluetoothDevice == null) {
            return;
        }
        synchronized (sLock) {
            try {
                Data data = get(bluetoothDevice);
                if (i == data.groupAmbient) {
                    return;
                }
                put(bluetoothDevice, new Data(data.ambient, i, data.ambientControlExpanded));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Data extends Record {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final int ambient;
        public final boolean ambientControlExpanded;
        public final int groupAmbient;

        public Data(int i, int i2, boolean z) {
            this.ambient = i;
            this.groupAmbient = i2;
            this.ambientControlExpanded = z;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.ambientControlExpanded == data.ambientControlExpanded && this.ambient == data.ambient && this.groupAmbient == data.groupAmbient;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            boolean z = this.ambientControlExpanded;
            int i = this.ambient;
            return (((Boolean.hashCode(z) * 31) + i) * 31) + this.groupAmbient;
        }

        public final String toSettingsFormat() {
            String string;
            if (this.ambient != Integer.MIN_VALUE) {
                string = ",ambient=" + this.ambient;
            } else {
                string = "";
            }
            if (this.groupAmbient != Integer.MIN_VALUE) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, ",group_ambient=");
                sbM16m.append(this.groupAmbient);
                string = sbM16m.toString();
            }
            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(string, ",control_expanded=");
            sbM16m2.append(this.ambientControlExpanded);
            return sbM16m2.toString();
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.ambient), Integer.valueOf(this.groupAmbient), Boolean.valueOf(this.ambientControlExpanded)};
            String[] strArrSplit = "ambient;groupAmbient;ambientControlExpanded".length() == 0 ? new String[0] : "ambient;groupAmbient;ambientControlExpanded".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(Data.class.getSimpleName());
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

        public Data() {
            this(Integer.MIN_VALUE, Integer.MIN_VALUE, false);
        }
    }
}
