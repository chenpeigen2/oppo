package com.android.systemui.media.dialog;

import android.content.Context;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaItem;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputMetricLogger {
    public int mConnectedBluetoothDeviceCount;
    private final Context mContext;
    private final String mPackageName;
    public int mRemoteDeviceCount;
    private MediaDevice mSourceDevice;
    private MediaDevice mTargetDevice;
    public int mWiredDeviceCount;
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaOutputMetricLogger";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final int access$getLoggingSuggestionProvider(Companion companion, Integer num) {
            companion.getClass();
            if (num == null || num.intValue() == 0) {
                return 0;
            }
            if (num.intValue() == 1) {
                return 1;
            }
            if (num.intValue() == 2) {
                return 2;
            }
            if (num.intValue() == 3) {
                return 3;
            }
            Gson$$ExternalSyntheticBUOutline0.m(num, "Unknown suggestion provider: ");
            return 0;
        }
    }

    public MediaOutputMetricLogger(Context context, String str) {
        this.mContext = context;
        this.mPackageName = str;
    }

    public static int getInteractionDeviceType(MediaDevice mediaDevice) {
        if (mediaDevice == null) {
            return 0;
        }
        int deviceType = mediaDevice.getDeviceType();
        if (deviceType == 1) {
            return 1;
        }
        if (deviceType == 2) {
            return 200;
        }
        if (deviceType == 3) {
            return 100;
        }
        if (deviceType == 5) {
            return 300;
        }
        if (deviceType != 6) {
            return deviceType != 7 ? 0 : 500;
        }
        return 400;
    }

    public static int getLoggingDeviceType(MediaDevice mediaDevice) {
        if (mediaDevice == null) {
            return 0;
        }
        switch (mediaDevice.getDeviceType()) {
            case 1:
                return 1;
            case 2:
                return 200;
            case 3:
                return 100;
            case 4:
            default:
                return 0;
            case 5:
                return 300;
            case 6:
                return 400;
            case 7:
                return 500;
            case 8:
                return 600;
        }
    }

    private final String getLoggingPackageName() {
        String str = this.mPackageName;
        if (str != null && str.length() != 0) {
            try {
                int i = this.mContext.getPackageManager().getApplicationInfo(this.mPackageName, 0).flags;
                if ((i & 1) != 0 || (i & 128) != 0) {
                    return this.mPackageName;
                }
            } catch (Exception unused) {
                Log.e(TAG, this.mPackageName + " is invalid.");
            }
        }
        return "";
    }

    public final void logInteractionAdjustVolume(MediaDevice mediaDevice) {
        if (DEBUG) {
            Log.d(TAG, "logInteraction - AdjustVolume");
        }
        SysUiStatsLog.write(1, getLoggingPackageName(), mediaDevice.isSuggestedDevice(), getInteractionDeviceType(mediaDevice), Companion.access$getLoggingSuggestionProvider(Companion, Integer.valueOf(mediaDevice.getSuggestionProvider())));
    }

    public final void logInteractionContraction(MediaDevice mediaDevice) {
        if (DEBUG) {
            Log.d(TAG, "logInteraction - Contraction");
        }
        SysUiStatsLog.write(6, getLoggingPackageName(), mediaDevice.isSuggestedDevice(), getInteractionDeviceType(mediaDevice), Companion.access$getLoggingSuggestionProvider(Companion, Integer.valueOf(mediaDevice.getSuggestionProvider())));
    }

    public final void logInteractionExpansion(MediaDevice mediaDevice) {
        if (DEBUG) {
            Log.d(TAG, "logInteraction - Expansion");
        }
        SysUiStatsLog.write(0, getLoggingPackageName(), mediaDevice.isSuggestedDevice(), getInteractionDeviceType(mediaDevice), Companion.access$getLoggingSuggestionProvider(Companion, Integer.valueOf(mediaDevice.getSuggestionProvider())));
    }

    public final void logInteractionStopCasting() {
        if (DEBUG) {
            Log.d(TAG, "logInteraction - Stop casting");
        }
        SysUiStatsLog.write(2, getLoggingPackageName(), false, 0, 0);
    }

    public final void logInteractionStopSharing() {
        if (DEBUG) {
            Log.d(TAG, "logInteraction - Stop sharing");
        }
        SysUiStatsLog.write(5, getLoggingPackageName(), false, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logOutputItemFailure(java.util.List<? extends com.android.systemui.media.dialog.MediaItem> r12, int r13) {
        /*
            r11 = this;
            boolean r0 = com.android.systemui.media.dialog.MediaOutputMetricLogger.DEBUG
            if (r0 == 0) goto Lb
            java.lang.String r0 = "MediaOutputMetricLogger"
            java.lang.String r1 = "logRequestFailed - "
            androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(r13, r1, r0)
        Lb:
            com.android.settingslib.media.MediaDevice r0 = r11.mSourceDevice
            if (r0 != 0) goto L14
            com.android.settingslib.media.MediaDevice r0 = r11.mTargetDevice
            if (r0 != 0) goto L14
            return
        L14:
            r11.updateLoggingMediaItemCount(r12)
            com.android.settingslib.media.MediaDevice r12 = r11.mSourceDevice
            int r0 = getLoggingDeviceType(r12)
            com.android.settingslib.media.MediaDevice r12 = r11.mTargetDevice
            int r1 = getLoggingDeviceType(r12)
            r12 = 0
            if (r13 == 0) goto L32
            r2 = 1
            r3 = 2
            if (r13 == r2) goto L37
            r2 = 3
            if (r13 == r3) goto L36
            r3 = 4
            if (r13 == r2) goto L37
            if (r13 == r3) goto L34
        L32:
            r3 = r12
            goto L37
        L34:
            r3 = 5
            goto L37
        L36:
            r3 = r2
        L37:
            java.lang.String r4 = r11.getLoggingPackageName()
            int r5 = r11.mWiredDeviceCount
            int r6 = r11.mConnectedBluetoothDeviceCount
            int r7 = r11.mRemoteDeviceCount
            com.android.settingslib.media.MediaDevice r13 = r11.mTargetDevice
            if (r13 == 0) goto L4b
            boolean r13 = r13.isSuggestedDevice()
            r8 = r13
            goto L4c
        L4b:
            r8 = r12
        L4c:
            com.android.settingslib.media.MediaDevice r13 = r11.mTargetDevice
            if (r13 == 0) goto L56
            android.media.RouteListingPreference$Item r12 = r13.mRlpItem
            boolean r12 = com.android.settingslib.media.MediaDevice.Api34Impl.hasOngoingSession(r12)
        L56:
            r9 = r12
            com.android.systemui.media.dialog.MediaOutputMetricLogger$Companion r12 = com.android.systemui.media.dialog.MediaOutputMetricLogger.Companion
            com.android.settingslib.media.MediaDevice r11 = r11.mTargetDevice
            if (r11 == 0) goto L66
            int r11 = r11.getSuggestionProvider()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L67
        L66:
            r11 = 0
        L67:
            int r10 = com.android.systemui.media.dialog.MediaOutputMetricLogger.Companion.access$getLoggingSuggestionProvider(r12, r11)
            r2 = 0
            com.android.systemui.shared.system.SysUiStatsLog.write(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.dialog.MediaOutputMetricLogger.logOutputItemFailure(java.util.List, int):void");
    }

    public final void logOutputItemSuccess(String str, List<? extends MediaItem> list) {
        if (DEBUG) {
            Fragment$5$$ExternalSyntheticOutline0.m("logOutputSuccess - selected device: ", str, TAG);
        }
        if (this.mSourceDevice == null && this.mTargetDevice == null) {
            return;
        }
        updateLoggingMediaItemCount(list);
        int loggingDeviceType = getLoggingDeviceType(this.mSourceDevice);
        int loggingDeviceType2 = getLoggingDeviceType(this.mTargetDevice);
        String loggingPackageName = getLoggingPackageName();
        int i = this.mWiredDeviceCount;
        int i2 = this.mConnectedBluetoothDeviceCount;
        int i3 = this.mRemoteDeviceCount;
        MediaDevice mediaDevice = this.mTargetDevice;
        boolean zIsSuggestedDevice = mediaDevice != null ? mediaDevice.isSuggestedDevice() : false;
        MediaDevice mediaDevice2 = this.mTargetDevice;
        boolean zHasOngoingSession = mediaDevice2 != null ? MediaDevice.Api34Impl.hasOngoingSession(mediaDevice2.mRlpItem) : false;
        Companion companion = Companion;
        MediaDevice mediaDevice3 = this.mTargetDevice;
        SysUiStatsLog.write(loggingDeviceType, loggingDeviceType2, 1, 1, loggingPackageName, i, i2, i3, zIsSuggestedDevice, zHasOngoingSession, Companion.access$getLoggingSuggestionProvider(companion, mediaDevice3 != null ? Integer.valueOf(mediaDevice3.getSuggestionProvider()) : null));
    }

    public final void updateLoggingMediaItemCount(List list) {
        int i = 0;
        this.mRemoteDeviceCount = 0;
        this.mConnectedBluetoothDeviceCount = 0;
        this.mWiredDeviceCount = 0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MediaItem.DeviceMediaItem) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((MediaItem.DeviceMediaItem) obj2).getMediaDevice().isConnected()) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            int deviceType = ((MediaItem.DeviceMediaItem) obj3).getMediaDevice().getDeviceType();
            if (deviceType == 2 || deviceType == 3) {
                this.mWiredDeviceCount++;
            } else if (deviceType == 5) {
                this.mConnectedBluetoothDeviceCount++;
            } else if (deviceType == 6 || deviceType == 7) {
                this.mRemoteDeviceCount++;
            }
        }
        if (DEBUG) {
            Fragment$5$$ExternalSyntheticOutline0.m(this.mRemoteDeviceCount, TAG, FloatList$$ExternalSyntheticOutline0.m("connected devices: wired: ", this.mWiredDeviceCount, this.mConnectedBluetoothDeviceCount, " bluetooth: ", " remote: "));
        }
    }

    public final void updateOutputEndPoints(MediaDevice mediaDevice, MediaDevice mediaDevice2) {
        this.mSourceDevice = mediaDevice;
        this.mTargetDevice = mediaDevice2;
        if (DEBUG) {
            Log.d(TAG, "updateOutputEndPoints - source: " + mediaDevice + ", target: " + mediaDevice2);
        }
    }
}
