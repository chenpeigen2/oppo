package com.android.settingslib.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceAttributes;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.text.TextUtils;
import android.util.Slog;
import com.android.internal.annotations.VisibleForTesting;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputRouteManager {

    @VisibleForTesting
    static final AudioAttributes INPUT_ATTRIBUTES = new AudioAttributes.Builder().setCapturePreset(1).build();

    @VisibleForTesting
    static final int[] PRESETS = {1, 5, 6, 7, 9, 10};

    @VisibleForTesting
    final AudioDeviceCallback mAudioDeviceCallback;
    public final AudioManager mAudioManager;
    public final Context mContext;
    public final InfoMediaManager mInfoMediaManager;
    public AudioDeviceAttributes mSelectedDeviceAttributes;

    @VisibleForTesting
    final List<MediaDevice> mInputMediaDevices = new CopyOnWriteArrayList();
    public final Collection mCallbacks = new CopyOnWriteArrayList();
    public final Object mCallbackLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InputDeviceCallback {
        void onInputDeviceListUpdated(List list);
    }

    public InputRouteManager(Context context, AudioManager audioManager, InfoMediaManager infoMediaManager) {
        AudioDeviceCallback audioDeviceCallback = new AudioDeviceCallback() { // from class: com.android.settingslib.media.InputRouteManager.1
            @Override // android.media.AudioDeviceCallback
            public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                MediaDevice next;
                InputRouteManager.this.applyDefaultSelectedTypeToAllPresets();
                AudioDeviceAttributes audioDeviceAttributes = InputRouteManager.this.mSelectedDeviceAttributes;
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    audioDeviceInfo.getType();
                    Objects.toString(audioDeviceInfo.getProductName());
                    audioDeviceInfo.isSource();
                    audioDeviceInfo.isSink();
                    if (audioDeviceInfo.isSource()) {
                        int type = audioDeviceInfo.getType();
                        String address = audioDeviceInfo.getAddress();
                        if (InputMediaDevice.isSupportedInputDevice(type)) {
                            Iterator<MediaDevice> it = InputRouteManager.this.mInputMediaDevices.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                InputMediaDevice inputMediaDevice = (InputMediaDevice) next;
                                if (inputMediaDevice.getAudioDeviceInfoType() == type && (TextUtils.isEmpty(address) || inputMediaDevice.getAddress().equals(address))) {
                                    break;
                                }
                            }
                            if (next == null) {
                                audioDeviceAttributes = new AudioDeviceAttributes(1, type, address);
                            }
                        }
                    }
                }
                if (InputRouteManager.this.mSelectedDeviceAttributes.equals(audioDeviceAttributes)) {
                    return;
                }
                InputRouteManager inputRouteManager = InputRouteManager.this;
                inputRouteManager.mSelectedDeviceAttributes = audioDeviceAttributes;
                inputRouteManager.setPreferredDeviceForAllPresets(audioDeviceAttributes);
            }

            @Override // android.media.AudioDeviceCallback
            public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    audioDeviceInfo.getType();
                    Objects.toString(audioDeviceInfo.getProductName());
                    audioDeviceInfo.isSource();
                    audioDeviceInfo.isSink();
                    if (audioDeviceInfo.isSource()) {
                        int type = audioDeviceInfo.getType();
                        String address = audioDeviceInfo.getAddress();
                        if (InputMediaDevice.isSupportedInputDevice(type) && InputRouteManager.this.mSelectedDeviceAttributes.getType() == type && InputRouteManager.this.mSelectedDeviceAttributes.getAddress().equals(address)) {
                            InputRouteManager.this.applyDefaultSelectedTypeToAllPresets();
                            return;
                        }
                    }
                }
            }
        };
        this.mAudioDeviceCallback = audioDeviceCallback;
        this.mContext = context;
        this.mAudioManager = audioManager;
        this.mInfoMediaManager = infoMediaManager;
        Handler handler = new Handler(context.getMainLooper());
        audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        Executor handlerExecutor = new HandlerExecutor(handler);
        InputRouteManager$$ExternalSyntheticLambda0 inputRouteManager$$ExternalSyntheticLambda0 = new InputRouteManager$$ExternalSyntheticLambda0();
        inputRouteManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        audioManager.addOnPreferredDevicesForCapturePresetChangedListener(handlerExecutor, inputRouteManager$$ExternalSyntheticLambda0);
        applyDefaultSelectedTypeToAllPresets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreferredDeviceForAllPresets(AudioDeviceAttributes audioDeviceAttributes) {
        for (int i : PRESETS) {
            this.mAudioManager.setPreferredDeviceForCapturePreset(i, audioDeviceAttributes);
        }
    }

    public final void applyDefaultSelectedTypeToAllPresets() {
        AudioDeviceAttributes audioDeviceAttributesRetrieveDefaultSelectedInputDeviceAttrs = retrieveDefaultSelectedInputDeviceAttrs();
        this.mSelectedDeviceAttributes = audioDeviceAttributesRetrieveDefaultSelectedInputDeviceAttrs;
        setPreferredDeviceForAllPresets(audioDeviceAttributesRetrieveDefaultSelectedInputDeviceAttrs);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchInputDeviceListUpdate() {
        /*
            r14 = this;
            android.media.AudioManager r0 = r14.mAudioManager
            r1 = 1
            android.media.AudioDeviceInfo[] r0 = r0.getDevices(r1)
            java.util.List<com.android.settingslib.media.MediaDevice> r2 = r14.mInputMediaDevices
            r2.clear()
            int r2 = r0.length
            r3 = 0
        Le:
            if (r3 >= r2) goto L84
            r4 = r0[r3]
            int r5 = r4.getType()
            java.lang.String r6 = r4.getAddress()
            boolean r5 = r14.isSelectedDevice(r5, r6)
            android.content.Context r6 = r14.mContext
            int r7 = r4.getId()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = r4.getAddress()
            int r9 = r4.getType()
            int r10 = r14.getMaxInputGain()
            int r11 = r14.getCurrentInputGain()
            java.lang.CharSequence r4 = r4.getProductName()
            r12 = 0
            if (r4 != 0) goto L41
        L3f:
            r4 = r12
            goto L4c
        L41:
            java.lang.String r4 = r4.toString()
            boolean r13 = r4.isBlank()
            if (r13 == 0) goto L4c
            goto L3f
        L4c:
            boolean r13 = com.android.settingslib.media.InputMediaDevice.isSupportedInputDevice(r9)
            if (r13 != 0) goto L53
            goto L6f
        L53:
            com.android.settingslib.media.InputMediaDevice r13 = new com.android.settingslib.media.InputMediaDevice
            r13.<init>(r6, r12, r12, r12)
            r13.mId = r7
            r13.mAddress = r8
            r13.mAudioDeviceInfoType = r9
            r13.mMaxVolume = r10
            r13.mCurrentVolume = r11
            r13.mIsVolumeFixed = r1
            r13.mIsSelected = r5
            r13.mProductName = r4
            r13.initDeviceRecord()
            java.lang.invoke.VarHandle.storeStoreFence()
            r12 = r13
        L6f:
            if (r12 == 0) goto L81
            if (r5 == 0) goto L7c
            com.android.settingslib.media.InfoMediaManager r4 = r14.mInfoMediaManager
            r4.getClass()
            r4 = 4
            com.android.settingslib.media.InfoMediaManager.setDeviceState(r12, r4)
        L7c:
            java.util.List<com.android.settingslib.media.MediaDevice> r4 = r14.mInputMediaDevices
            r4.add(r12)
        L81:
            int r3 = r3 + 1
            goto Le
        L84:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.android.settingslib.media.MediaDevice> r1 = r14.mInputMediaDevices
            r0.<init>(r1)
            java.lang.Object r1 = r14.mCallbackLock
            monitor-enter(r1)
            java.util.Collection r14 = r14.mCallbacks     // Catch: java.lang.Throwable -> La6
            java.util.concurrent.CopyOnWriteArrayList r14 = (java.util.concurrent.CopyOnWriteArrayList) r14     // Catch: java.lang.Throwable -> La6
            java.util.Iterator r14 = r14.iterator()     // Catch: java.lang.Throwable -> La6
        L96:
            boolean r2 = r14.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r2 == 0) goto La8
            java.lang.Object r2 = r14.next()     // Catch: java.lang.Throwable -> La6
            com.android.settingslib.media.InputRouteManager$InputDeviceCallback r2 = (com.android.settingslib.media.InputRouteManager.InputDeviceCallback) r2     // Catch: java.lang.Throwable -> La6
            r2.onInputDeviceListUpdated(r0)     // Catch: java.lang.Throwable -> La6
            goto L96
        La6:
            r14 = move-exception
            goto Laa
        La8:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La6
            return
        Laa:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La6
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.InputRouteManager.dispatchInputDeviceListUpdate():void");
    }

    public int getCurrentInputGain() {
        return 100;
    }

    public int getMaxInputGain() {
        return 100;
    }

    public final boolean isSelectedDevice(int i, String str) {
        if (i == this.mSelectedDeviceAttributes.getType()) {
            return TextUtils.isEmpty(this.mSelectedDeviceAttributes.getAddress()) || str.equals(this.mSelectedDeviceAttributes.getAddress());
        }
        return false;
    }

    @VisibleForTesting
    public void onPreferredDevicesForCapturePresetChangedListener(int i, List<AudioDeviceAttributes> list) {
        if (i == 1) {
            if (list.isEmpty()) {
                this.mSelectedDeviceAttributes = retrieveDefaultSelectedInputDeviceAttrs();
            } else {
                this.mSelectedDeviceAttributes = list.get(0);
            }
            dispatchInputDeviceListUpdate();
        }
    }

    public final void registerCallback(InputDeviceCallback inputDeviceCallback) {
        synchronized (this.mCallbackLock) {
            try {
                if (!((CopyOnWriteArrayList) this.mCallbacks).contains(inputDeviceCallback)) {
                    ((CopyOnWriteArrayList) this.mCallbacks).add(inputDeviceCallback);
                    dispatchInputDeviceListUpdate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AudioDeviceAttributes retrieveDefaultSelectedInputDeviceAttrs() {
        String address;
        int i;
        List devicesForAttributes = this.mAudioManager.getDevicesForAttributes(INPUT_ATTRIBUTES);
        if (devicesForAttributes.isEmpty()) {
            Slog.e("InputRouteManager", "Unexpected empty list of input devices. Using built-in mic.");
            i = 15;
            address = "";
        } else {
            if (devicesForAttributes.size() > 1) {
                Slog.w("InputRouteManager", "AudioManager.getDevicesForAttributes returned more than one element. Using the first one.");
            }
            int type = ((AudioDeviceAttributes) devicesForAttributes.get(0)).getType();
            address = ((AudioDeviceAttributes) devicesForAttributes.get(0)).getAddress();
            i = type;
        }
        return new AudioDeviceAttributes(1, i, address);
    }

    public final void selectDevice(MediaDevice mediaDevice) {
        if (mediaDevice instanceof InputMediaDevice) {
            InputMediaDevice inputMediaDevice = (InputMediaDevice) mediaDevice;
            if (!isSelectedDevice(inputMediaDevice.getAudioDeviceInfoType(), inputMediaDevice.getAddress()) && this.mInputMediaDevices.contains(mediaDevice)) {
                AudioDeviceAttributes audioDeviceAttributes = new AudioDeviceAttributes(1, inputMediaDevice.getAudioDeviceInfoType(), inputMediaDevice.getAddress());
                this.mSelectedDeviceAttributes = audioDeviceAttributes;
                audioDeviceAttributes.getType();
                this.mSelectedDeviceAttributes.getAddress();
                dispatchInputDeviceListUpdate();
                try {
                    setPreferredDeviceForAllPresets(this.mSelectedDeviceAttributes);
                } catch (IllegalArgumentException e) {
                    Slog.e("InputRouteManager", "Illegal argument exception while setPreferredDeviceForAllPreset: " + mediaDevice.getName(), e);
                }
            }
        }
    }
}
