package com.android.settingslib.bluetooth;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.audiopolicy.AudioProductStrategy;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.util.CollectionUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class HearingAidAudioRoutingHelper {
    public final AudioManager mAudioManager;

    public HearingAidAudioRoutingHelper(Context context) {
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
    }

    public static boolean matchAddress(CachedBluetoothDevice cachedBluetoothDevice, AudioDeviceInfo audioDeviceInfo) {
        String address = audioDeviceInfo.getAddress();
        CachedBluetoothDevice subDevice = cachedBluetoothDevice.getSubDevice();
        Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice.getMemberDevice();
        if (cachedBluetoothDevice.getAddress().equals(address)) {
            return true;
        }
        if (subDevice != null && subDevice.getAddress().equals(address)) {
            return true;
        }
        int i = 0;
        if (!memberDevice.isEmpty()) {
            Stream<CachedBluetoothDevice> stream = memberDevice.stream();
            HearingAidAudioRoutingHelper$$ExternalSyntheticLambda0 hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0 = new HearingAidAudioRoutingHelper$$ExternalSyntheticLambda0(i);
            hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0.f$0 = address;
            VarHandle.storeStoreFence();
            if (stream.anyMatch(hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0)) {
                return true;
            }
        }
        return false;
    }

    public List<AudioProductStrategy> getAudioProductStrategies() {
        return AudioManager.getAudioProductStrategies();
    }

    public final AudioDeviceAttributes getMatchedHearingDeviceAttributesForOutput(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null || !cachedBluetoothDevice.isHearingDevice()) {
            return null;
        }
        for (AudioDeviceInfo audioDeviceInfo : this.mAudioManager.getDevices(2)) {
            if ((audioDeviceInfo.getType() == 23 || audioDeviceInfo.getType() == 26) && matchAddress(cachedBluetoothDevice, audioDeviceInfo)) {
                return new AudioDeviceAttributes(audioDeviceInfo);
            }
        }
        return null;
    }

    public final List getSupportedStrategies(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new AudioAttributes.Builder().setUsage(i).build());
        }
        List<AudioProductStrategy> audioProductStrategies = getAudioProductStrategies();
        ArrayList arrayList2 = new ArrayList();
        for (AudioProductStrategy audioProductStrategy : audioProductStrategies) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (audioProductStrategy.supportsAudioAttributes((AudioAttributes) obj)) {
                    arrayList2.add(audioProductStrategy);
                }
            }
        }
        return (List) arrayList2.stream().distinct().collect(Collectors.toList());
    }

    public final boolean removeDeviceAsNonDefaultForStrategies(List list, AudioDeviceAttributes audioDeviceAttributes) {
        Iterator it = list.iterator();
        boolean zRemoveDeviceAsNonDefaultForStrategy = true;
        while (it.hasNext()) {
            AudioProductStrategy audioProductStrategy = (AudioProductStrategy) it.next();
            if (!CollectionUtils.isEmpty(this.mAudioManager.getNonDefaultDevicesForStrategy(audioProductStrategy))) {
                zRemoveDeviceAsNonDefaultForStrategy &= this.mAudioManager.removeDeviceAsNonDefaultForStrategy(audioProductStrategy, audioDeviceAttributes);
            }
        }
        return zRemoveDeviceAsNonDefaultForStrategy;
    }

    public final void removeDevicesStrategies(List list, CachedBluetoothDevice cachedBluetoothDevice) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioProductStrategy audioProductStrategy = (AudioProductStrategy) it.next();
            Stream stream = this.mAudioManager.getNonDefaultDevicesForStrategy(audioProductStrategy).stream();
            HearingAidAudioRoutingHelper$$ExternalSyntheticLambda0 hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0 = new HearingAidAudioRoutingHelper$$ExternalSyntheticLambda0(1);
            hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0.f$0 = cachedBluetoothDevice;
            VarHandle.storeStoreFence();
            Iterator it2 = stream.filter(hearingAidAudioRoutingHelper$$ExternalSyntheticLambda0).toList().iterator();
            while (it2.hasNext()) {
                this.mAudioManager.removeDeviceAsNonDefaultForStrategy(audioProductStrategy, (AudioDeviceAttributes) it2.next());
            }
        }
    }

    public final boolean removePreferredDeviceForStrategies(List list) {
        Iterator it = list.iterator();
        boolean zRemovePreferredDeviceForStrategy = true;
        while (it.hasNext()) {
            AudioProductStrategy audioProductStrategy = (AudioProductStrategy) it.next();
            if (this.mAudioManager.getPreferredDeviceForStrategy(audioProductStrategy) != null) {
                zRemovePreferredDeviceForStrategy &= this.mAudioManager.removePreferredDeviceForStrategy(audioProductStrategy);
            }
        }
        return zRemovePreferredDeviceForStrategy;
    }

    public final boolean setPreferredInputDeviceForCalls(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        AudioDeviceAttributes audioDeviceAttributes = null;
        if (cachedBluetoothDevice != null && cachedBluetoothDevice.isHearingDevice()) {
            AudioDeviceInfo[] devices = this.mAudioManager.getDevices(1);
            int length = devices.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                AudioDeviceInfo audioDeviceInfo = devices[i2];
                if (audioDeviceInfo.getType() == 26 && matchAddress(cachedBluetoothDevice, audioDeviceInfo)) {
                    audioDeviceAttributes = new AudioDeviceAttributes(audioDeviceInfo);
                    break;
                }
                i2++;
            }
        }
        if (audioDeviceAttributes == null) {
            Log.w("HearingAidAudioRoutingHelper", "Can not find expected input AudioDeviceAttributes for hearing device: " + cachedBluetoothDevice.getDevice().getAnonymizedAddress());
            return false;
        }
        if (i == 0) {
            return this.mAudioManager.clearPreferredDevicesForCapturePreset(7);
        }
        if (i == 1) {
            this.mAudioManager.clearPreferredDevicesForCapturePreset(7);
            return this.mAudioManager.setPreferredDeviceForCapturePreset(7, audioDeviceAttributes);
        }
        if (i == 2) {
            this.mAudioManager.clearPreferredDevicesForCapturePreset(7);
            return this.mAudioManager.setPreferredDeviceForCapturePreset(7, HearingAidAudioRoutingConstants.BUILTIN_MIC);
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unexpected routingValue: "));
        return false;
    }
}
