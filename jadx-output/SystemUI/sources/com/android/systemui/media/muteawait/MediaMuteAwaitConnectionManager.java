package com.android.systemui.media.muteawait;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import com.android.settingslib.media.DeviceIconUtil;
import com.android.settingslib.media.LocalMediaManager;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaMuteAwaitConnectionManager {
    private final AudioManager audioManager;
    private final Context context;
    private AudioDeviceAttributes currentMutedDevice;
    private final DeviceIconUtil deviceIconUtil;
    private final LocalMediaManager localMediaManager;
    private final MediaMuteAwaitLogger logger;
    private final Executor mainExecutor;
    private final AudioManager.MuteAwaitConnectionCallback muteAwaitConnectionChangeListener = new AudioManager.MuteAwaitConnectionCallback() { // from class: com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager$muteAwaitConnectionChangeListener$1
        public final void onMutedUntilConnection(AudioDeviceAttributes audioDeviceAttributes, int[] iArr) {
            this.this$0.logger.logMutedDeviceAdded(audioDeviceAttributes.getAddress(), audioDeviceAttributes.getName(), ArraysKt___ArraysKt.contains(iArr, 1));
            if (ArraysKt___ArraysKt.contains(iArr, 1)) {
                this.this$0.setCurrentMutedDevice(audioDeviceAttributes);
                this.this$0.localMediaManager.dispatchAboutToConnectDeviceAdded(audioDeviceAttributes.getAddress(), this.this$0.getIcon(audioDeviceAttributes), audioDeviceAttributes.getName());
            }
        }

        public final void onUnmutedEvent(int i, AudioDeviceAttributes audioDeviceAttributes, int[] iArr) {
            boolean zAreEqual = Intrinsics.areEqual(this.this$0.getCurrentMutedDevice(), audioDeviceAttributes);
            this.this$0.logger.logMutedDeviceRemoved(audioDeviceAttributes.getAddress(), audioDeviceAttributes.getName(), ArraysKt___ArraysKt.contains(iArr, 1), zAreEqual);
            if (zAreEqual && ArraysKt___ArraysKt.contains(iArr, 1)) {
                this.this$0.setCurrentMutedDevice(null);
                this.this$0.localMediaManager.dispatchAboutToConnectDeviceRemoved();
            }
        }
    };

    public MediaMuteAwaitConnectionManager(Executor executor, LocalMediaManager localMediaManager, Context context, DeviceIconUtil deviceIconUtil, MediaMuteAwaitLogger mediaMuteAwaitLogger) {
        this.mainExecutor = executor;
        this.localMediaManager = localMediaManager;
        this.context = context;
        this.deviceIconUtil = deviceIconUtil;
        this.logger = mediaMuteAwaitLogger;
        this.audioManager = (AudioManager) context.getSystemService("audio");
    }

    public final AudioManager getAudioManager() {
        return this.audioManager;
    }

    public final AudioDeviceAttributes getCurrentMutedDevice() {
        return this.currentMutedDevice;
    }

    public final Drawable getIcon(AudioDeviceAttributes audioDeviceAttributes) {
        DeviceIconUtil deviceIconUtil = this.deviceIconUtil;
        return deviceIconUtil.mContext.getDrawable(deviceIconUtil.getIconResIdFromMediaRouteType(DeviceIconUtil.AUDIO_DEVICE_TO_MEDIA_ROUTE_TYPE.get(audioDeviceAttributes.getType(), -1)));
    }

    public final AudioManager.MuteAwaitConnectionCallback getMuteAwaitConnectionChangeListener() {
        return this.muteAwaitConnectionChangeListener;
    }

    public final void setCurrentMutedDevice(AudioDeviceAttributes audioDeviceAttributes) {
        this.currentMutedDevice = audioDeviceAttributes;
    }

    public final void startListening() {
        this.audioManager.registerMuteAwaitConnectionCallback(this.mainExecutor, this.muteAwaitConnectionChangeListener);
        AudioDeviceAttributes mutingExpectedDevice = this.audioManager.getMutingExpectedDevice();
        if (mutingExpectedDevice != null) {
            this.currentMutedDevice = mutingExpectedDevice;
            this.localMediaManager.dispatchAboutToConnectDeviceAdded(mutingExpectedDevice.getAddress(), getIcon(mutingExpectedDevice), mutingExpectedDevice.getName());
        }
    }

    public final void stopListening() {
        this.audioManager.unregisterMuteAwaitConnectionCallback(this.muteAwaitConnectionChangeListener);
    }
}
