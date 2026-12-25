package com.android.systemui.volume;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioSystem;
import android.media.IAudioService;
import android.media.IVolumeController;
import android.media.VolumePolicy;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.Trace;
import android.os.VibrationEffect;
import android.provider.Settings;
import android.service.notification.Condition;
import android.service.notification.ZenModeConfig;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.Observer;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.RingerModeLiveData;
import com.android.systemui.util.RingerModeTracker;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import com.android.systemui.volume.shared.VolumeLogger;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplus.systemui.volume.eximpl.OplusVolumeControllerExImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class VolumeDialogControllerImpl implements VolumeDialogController, Dumpable {
    public static final ArrayMap STREAMS;
    public static final List sBtNativeDeviceTypesForCalls;
    public static final List sBtNativeDeviceTypesForMusic;
    public boolean hasReceiveMuteAction;
    public final ActivityManager mActivityManager;
    public final AudioManager mAudio;
    public final IAudioService mAudioService;
    public final AudioSharingInteractor mAudioSharingInteractor;
    public final C mCallbacks;
    public final AtomicReference mCaptioningManager;
    public final Context mContext;
    public boolean mDeviceInteractive;
    public final boolean mHasVibrator;
    public boolean mInAudioSharing;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardManager mKeyguardManager;
    public long mLastToggledRingerOn;
    public final MediaSessions mMediaSessions;
    public final MediaSessionsCallbacks mMediaSessionsCallbacksW;
    public final NotificationManager mNoMan;
    public OplusVolumeControllerEx mOplusVolumeController;
    public final PackageManager mPackageManager;
    public final RingerModeObservers mRingerModeObservers;
    public boolean mShowA11yStream;
    public boolean mShowSafetyWarning;
    public boolean mShowVolumeDialog;
    public final VolumeDialogController.State mState;
    public UserActivityListener mUserActivityListener;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final VibratorHelper mVibrator;
    public final VC mVolumeController;
    public final VolumeControllerAdapter mVolumeControllerAdapter;
    public final VolumeLogger mVolumeLogger;
    public VolumePolicy mVolumePolicy;
    public final Set mVolumeUnchangedCallBacks;
    public final AnonymousClass1 mWakefullnessLifecycleObserver;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final W mWorker;
    public static final String TAG = Util.logTag(VolumeDialogControllerImpl.class);
    public static final AudioAttributes SONIFICIATION_VIBRATION_ATTRIBUTES = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, "onStartedGoingToSleep");
            }
            this.this$0.mDeviceInteractive = false;
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, "onStartedWakingUp");
            }
            this.this$0.mDeviceInteractive = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MediaSessionsCallbacks implements MediaSessions.Callbacks {
        public Random mRandom;
        public Map mRemoteStreams;
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        @Override // com.android.settingslib.volume.MediaSessions.Callbacks
        public final void onRemoteRemoved(MediaSessions.SessionId sessionId) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, "onRemoteRemoved, SessionId: " + sessionId.toString());
            }
            synchronized (this.mRemoteStreams) {
                try {
                    Integer num = (Integer) this.mRemoteStreams.remove(sessionId);
                    if (num == null) {
                        Log.d(VolumeDialogControllerImpl.TAG, "onRemoteRemoved: stream doesn't exist, aborting remote removed for token:" + sessionId.toString());
                        return;
                    }
                    this.this$0.mState.states.remove(num.intValue());
                    if (this.this$0.mState.activeStream == num.intValue()) {
                        this.this$0.updateActiveStreamW(-1);
                    }
                    VolumeDialogControllerImpl volumeDialogControllerImpl = this.this$0;
                    volumeDialogControllerImpl.mCallbacks.onStateChanged(volumeDialogControllerImpl.mState);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.android.settingslib.volume.MediaSessions.Callbacks
        public final void onRemoteUpdate(MediaSessions.SessionId sessionId, String str, MediaSessions.VolumeInfo volumeInfo) {
            VolumeDialogControllerImpl volumeDialogControllerImpl = this.this$0;
            VolumeDialogController.State state = volumeDialogControllerImpl.mState;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, "onRemoteUpdate, SessionId: " + sessionId.toString());
            }
            int iPutStream = putStream(sessionId, "onRemoteUpdate");
            String str2 = VolumeDialogControllerImpl.TAG;
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iPutStream, "onRemoteUpdate: stream: ", " volume: ");
            sbM.append(volumeInfo.getCurrentVolume());
            Slog.d(str2, sbM.toString());
            boolean z = true;
            boolean z2 = state.states.indexOfKey(iPutStream) < 0;
            VolumeDialogController.StreamState streamStateStreamStateW = volumeDialogControllerImpl.streamStateW(iPutStream);
            streamStateStreamStateW.dynamic = true;
            streamStateStreamStateW.levelMin = 0;
            streamStateStreamStateW.levelMax = volumeInfo.getMaxVolume();
            if (streamStateStreamStateW.level != volumeInfo.getCurrentVolume()) {
                streamStateStreamStateW.level = volumeInfo.getCurrentVolume();
                z2 = true;
            }
            if (Objects.equals(streamStateStreamStateW.remoteLabel, str)) {
                z = z2;
            } else {
                streamStateStreamStateW.name = -1;
                streamStateStreamStateW.remoteLabel = str;
            }
            if (z) {
                StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("onRemoteUpdate: ", str, IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM2.append(streamStateStreamStateW.level);
                sbM2.append(" of ");
                Fragment$5$$ExternalSyntheticOutline0.m(streamStateStreamStateW.levelMax, str2, sbM2);
                volumeDialogControllerImpl.mCallbacks.onStateChanged(state);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
        @Override // com.android.settingslib.volume.MediaSessions.Callbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onRemoteVolumeChanged(com.android.settingslib.volume.MediaSessions.SessionId r6, int r7) {
            /*
                r5 = this;
                com.android.systemui.volume.VolumeDialogControllerImpl r0 = r5.this$0
                com.android.systemui.volume.VolumeDialogControllerImpl$C r1 = r0.mCallbacks
                boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r2 == 0) goto L24
                java.lang.String r2 = com.android.systemui.volume.VolumeDialogControllerImpl.TAG
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "onRemoteVolumeChanged, sessionId: "
                r3.<init>(r4)
                java.lang.String r4 = r6.toString()
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                java.lang.String r4 = "Volume"
                com.oplusos.systemui.common.util.LogUtil.d(r4, r2, r3)
            L24:
                java.lang.String r2 = "onRemoteVolumeChanged"
                int r5 = r5.putStream(r6, r2)
                java.lang.String r6 = com.android.systemui.volume.VolumeDialogControllerImpl.TAG
                boolean r6 = r0.isScreenOn$1()
                r2 = 0
                if (r6 == 0) goto L3d
                r6 = 1
                r7 = r7 & r6
                if (r7 == 0) goto L3d
                boolean r7 = r0.mShowVolumeDialog
                if (r7 == 0) goto L3d
                goto L3e
            L3d:
                r6 = r2
            L3e:
                java.lang.String r7 = com.android.systemui.volume.VolumeDialogControllerImpl.TAG
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "onRemoteVolumeChanged: stream: "
                r3.<init>(r4)
                r3.append(r5)
                java.lang.String r4 = " showui? "
                r3.append(r4)
                r3.append(r6)
                java.lang.String r3 = r3.toString()
                android.util.Slog.d(r7, r3)
                boolean r5 = r0.updateActiveStreamW(r5)
                if (r6 == 0) goto L66
                r3 = 3
                boolean r2 = r0.checkRoutedToBluetoothW(r3, r2)
                r5 = r5 | r2
            L66:
                if (r5 == 0) goto L73
                java.lang.String r5 = "onRemoteChanged: updatingState"
                android.util.Slog.d(r7, r5)
                com.android.systemui.plugins.VolumeDialogController$State r5 = r0.mState
                r1.onStateChanged(r5)
            L73:
                if (r6 == 0) goto L85
                android.app.KeyguardManager r5 = r0.mKeyguardManager
                boolean r5 = r5.isKeyguardLocked()
                android.app.ActivityManager r6 = r0.mActivityManager
                int r6 = r6.getLockTaskModeState()
                r7 = 2
                r1.onShowRequested(r7, r5, r6)
            L85:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.VolumeDialogControllerImpl.MediaSessionsCallbacks.onRemoteVolumeChanged(com.android.settingslib.volume.MediaSessions$SessionId, int):void");
        }

        public final int putStream(MediaSessions.SessionId sessionId, String str) {
            int iIntValue;
            synchronized (this.mRemoteStreams) {
                try {
                    Integer num = (Integer) this.mRemoteStreams.get(sessionId);
                    if (num == null) {
                        int iNextInt = this.mRandom.nextInt(100, Integer.MAX_VALUE);
                        while (this.mRemoteStreams.containsValue(Integer.valueOf(iNextInt))) {
                            iNextInt = this.mRandom.nextInt(100, Integer.MAX_VALUE);
                        }
                        this.mRemoteStreams.put(sessionId, Integer.valueOf(iNextInt));
                        Integer numValueOf = Integer.valueOf(iNextInt);
                        Log.d(VolumeDialogControllerImpl.TAG, str + ": added stream " + iNextInt + " from token + " + sessionId.toString());
                        num = numValueOf;
                    }
                    iIntValue = num.intValue();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00c3, code lost:
        
            if (r0.streamStateW(r10).level == r9.this$0.streamStateW(r10).levelMax) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0204  */
        /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onReceive(android.content.Context r10, android.content.Intent r11) {
            /*
                Method dump skipped, instructions count: 526
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.VolumeDialogControllerImpl.Receiver.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class RingerModeObservers {
        public RingerModeLiveData mRingerMode;
        public RingerModeLiveData mRingerModeInternal;
        public AnonymousClass1 mRingerModeInternalObserver;
        public AnonymousClass1 mRingerModeObserver;
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$RingerModeObservers$1, reason: invalid class name */
        /* loaded from: classes3.dex */
        public final class AnonymousClass1 implements Observer {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ RingerModeObservers this$1;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        W w = this.this$1.this$0.mWorker;
                        VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0(0);
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0.f$0 = this;
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0.f$1 = (Integer) obj;
                        VarHandle.storeStoreFence();
                        w.post(volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0);
                        break;
                    default:
                        W w2 = this.this$1.this$0.mWorker;
                        VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02 = new VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0(1);
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02.f$0 = this;
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02.f$1 = (Integer) obj;
                        VarHandle.storeStoreFence();
                        w2.post(volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02);
                        break;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SettingObserver extends ContentObserver {
        public static final Uri VIBRATE_ENABLED_URI = Settings.System.getUriFor("vibrate_on");
        public final Uri ZEN_MODE_CONFIG_URI;
        public final Uri ZEN_MODE_URI;

        public SettingObserver(W w) {
            super(w);
            this.ZEN_MODE_URI = Settings.Global.getUriFor(OplusNoDisturbListener.ZEN_MODE_SETTING);
            this.ZEN_MODE_CONFIG_URI = Settings.Global.getUriFor("zen_mode_config_etag");
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            boolean zUpdateHapticsEnabled;
            if (this.ZEN_MODE_URI.equals(uri)) {
                VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
                String str = VolumeDialogControllerImpl.TAG;
                zUpdateHapticsEnabled = volumeDialogControllerImpl.updateZenModeW();
            } else {
                zUpdateHapticsEnabled = false;
            }
            if (this.ZEN_MODE_CONFIG_URI.equals(uri)) {
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = VolumeDialogControllerImpl.this;
                String str2 = VolumeDialogControllerImpl.TAG;
                zUpdateHapticsEnabled |= volumeDialogControllerImpl2.updateZenConfig();
            }
            if (VIBRATE_ENABLED_URI.equals(uri)) {
                VolumeDialogControllerImpl volumeDialogControllerImpl3 = VolumeDialogControllerImpl.this;
                String str3 = VolumeDialogControllerImpl.TAG;
                zUpdateHapticsEnabled |= volumeDialogControllerImpl3.updateHapticsEnabled();
            }
            if (zUpdateHapticsEnabled) {
                VolumeDialogControllerImpl volumeDialogControllerImpl4 = VolumeDialogControllerImpl.this;
                volumeDialogControllerImpl4.mCallbacks.onStateChanged(volumeDialogControllerImpl4.mState);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface UserActivityListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class W extends Handler {
        public W(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z;
            VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
            VolumeDialogController.State state = volumeDialogControllerImpl.mState;
            C c = volumeDialogControllerImpl.mCallbacks;
            switch (message.what) {
                case 1:
                    int i = message.arg1;
                    int i2 = message.arg2;
                    if ((i2 & 1) != 0) {
                        JankUtils.asyncLatencySceneAppend("system_server", 80, "volumeChanged");
                    }
                    Trace.traceBegin(8L, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onVolumeChangedW#", "#"));
                    try {
                        volumeDialogControllerImpl.onVolumeChangedW(i, i2, true, false);
                        return;
                    } finally {
                        Trace.traceEnd(8L);
                    }
                case 2:
                    c.onDismissRequested(message.arg1);
                    return;
                case 3:
                    for (Integer num : VolumeDialogControllerImpl.STREAMS.keySet()) {
                        int iIntValue = num.intValue();
                        volumeDialogControllerImpl.updateStreamLevelW(iIntValue, volumeDialogControllerImpl.mAudio.getLastAudibleStreamVolume(iIntValue));
                        volumeDialogControllerImpl.streamStateW(iIntValue).levelMin = volumeDialogControllerImpl.mAudio.getStreamMinVolumeInt(iIntValue);
                        volumeDialogControllerImpl.streamStateW(iIntValue).levelMax = Math.max(1, volumeDialogControllerImpl.mAudio.getStreamMaxVolume(iIntValue));
                        volumeDialogControllerImpl.updateStreamMuteW(iIntValue, volumeDialogControllerImpl.mAudio.isStreamMute(iIntValue));
                        VolumeDialogController.StreamState streamStateStreamStateW = volumeDialogControllerImpl.streamStateW(iIntValue);
                        streamStateStreamStateW.muteSupported = volumeDialogControllerImpl.mAudio.isStreamMutableByUi(iIntValue);
                        streamStateStreamStateW.name = ((Integer) VolumeDialogControllerImpl.STREAMS.get(num)).intValue();
                        OplusVolumeControllerEx oplusVolumeController = volumeDialogControllerImpl.getOplusVolumeController();
                        int i3 = streamStateStreamStateW.name;
                        ((OplusVolumeControllerExImpl) oplusVolumeController).getClass();
                        if (iIntValue == 11) {
                            FeatureOption.INSTANCE.getClass();
                            if (!FeatureOption.isExpRegion()) {
                                i3 = R.string.volume_stream_assistant;
                            }
                        }
                        streamStateStreamStateW.name = i3;
                        volumeDialogControllerImpl.checkRoutedToBluetoothW(iIntValue, false);
                        volumeDialogControllerImpl.checkRoutedToWiredW(iIntValue, false);
                    }
                    Integer value = volumeDialogControllerImpl.mRingerModeObservers.mRingerMode.getValue();
                    int iIntValue2 = value.intValue();
                    if (iIntValue2 != state.ringerModeExternal) {
                        state.ringerModeExternal = iIntValue2;
                        Events.writeEvent(12, value);
                    }
                    volumeDialogControllerImpl.updateZenModeW();
                    volumeDialogControllerImpl.updateZenConfig();
                    volumeDialogControllerImpl.updateHapticsEnabled();
                    volumeDialogControllerImpl.updateEffectsSuppressorW(volumeDialogControllerImpl.mNoMan.getEffectsSuppressor());
                    state.ringingModeState = Settings.System.getIntForUser(volumeDialogControllerImpl.mContext.getContentResolver(), QsSettingsValueProxy.KEY_VIBRATE_WHEN_RINGING, 0, volumeDialogControllerImpl.mUserTracker.getUserId());
                    c.onStateChanged(state);
                    return;
                case 4:
                    int i4 = message.arg1;
                    z = message.arg2 != 0;
                    AudioManager audioManager = volumeDialogControllerImpl.mAudio;
                    if (z) {
                        audioManager.setRingerMode(i4);
                        return;
                    } else {
                        audioManager.setRingerModeInternal(i4);
                        return;
                    }
                case 5:
                    int i5 = message.arg1;
                    String str = VolumeDialogControllerImpl.TAG;
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i5, "onSetZenModeW ", LogUtil.TAG_VOLUME, str);
                    }
                    volumeDialogControllerImpl.mNoMan.setZenMode(i5, null, str);
                    return;
                case 6:
                    Condition condition = (Condition) message.obj;
                    volumeDialogControllerImpl.mNoMan.setZenMode(state.zenMode, condition != null ? condition.id : null, VolumeDialogControllerImpl.TAG);
                    return;
                case 7:
                    volumeDialogControllerImpl.mAudio.adjustStreamVolume(message.arg1, message.arg2 != 0 ? -100 : 100, 0);
                    return;
                case 8:
                    c.onLayoutDirectionChanged(message.arg1);
                    return;
                case 9:
                    c.onConfigurationChanged();
                    return;
                case 10:
                    int i6 = message.arg1;
                    int i7 = message.arg2;
                    String str2 = VolumeDialogControllerImpl.TAG;
                    volumeDialogControllerImpl.onSetStreamVolumeW(i6, i7);
                    return;
                case 11:
                    int i8 = message.arg1;
                    String str3 = VolumeDialogControllerImpl.TAG;
                    if (volumeDialogControllerImpl.updateActiveStreamW(i8)) {
                        c.onStateChanged(state);
                        return;
                    }
                    return;
                case 12:
                    z = message.arg1 != 0;
                    volumeDialogControllerImpl.mVolumeControllerAdapter.notifyVolumeControllerVisible(z);
                    if (z || !volumeDialogControllerImpl.updateActiveStreamW(-1)) {
                        return;
                    }
                    c.onStateChanged(state);
                    return;
                case 13:
                    int i9 = message.arg1;
                    if (volumeDialogControllerImpl.mShowSafetyWarning) {
                        c.onShowSafetyWarning(i9);
                        return;
                    }
                    return;
                case 14:
                    c.onAccessibilityModeChanged((Boolean) message.obj);
                    return;
                case 15:
                    volumeDialogControllerImpl.getOplusVolumeController().onGetCaptionsComponentStateW(((Boolean) message.obj).booleanValue(), (CaptioningManager) volumeDialogControllerImpl.mCaptioningManager.get());
                    return;
                case 16:
                    c.onShowCsdWarning(message.arg1, message.arg2);
                    return;
                default:
                    return;
            }
        }
    }

    static {
        ArrayMap arrayMap = new ArrayMap();
        STREAMS = arrayMap;
        arrayMap.put(4, Integer.valueOf(R.string.stream_alarm));
        arrayMap.put(8, Integer.valueOf(R.string.stream_dtmf));
        arrayMap.put(3, Integer.valueOf(R.string.stream_music));
        arrayMap.put(10, Integer.valueOf(R.string.stream_accessibility));
        arrayMap.put(5, Integer.valueOf(R.string.stream_notification));
        arrayMap.put(2, Integer.valueOf(R.string.stream_ring));
        arrayMap.put(1, Integer.valueOf(R.string.stream_system));
        arrayMap.put(7, Integer.valueOf(R.string.stream_system_enforced));
        arrayMap.put(9, Integer.valueOf(R.string.stream_tts));
        arrayMap.put(0, Integer.valueOf(R.string.stream_voice_call));
        arrayMap.put(11, Integer.valueOf(R.string.stream_assistant));
        sBtNativeDeviceTypesForMusic = List.of(128, 256, 512, 536870912, 536870913, 536870914, 536870916, 16, 32, 64);
        sBtNativeDeviceTypesForCalls = List.of(536870912, 536870916, 32, 64);
        new AudioAttributes.Builder().setUsage(1).build();
        new AudioAttributes.Builder().setUsage(2).build();
    }

    public VolumeDialogControllerImpl(Context context, BroadcastDispatcher broadcastDispatcher, RingerModeTracker ringerModeTracker, ThreadFactory threadFactory, AudioManager audioManager, NotificationManager notificationManager, VibratorHelper vibratorHelper, IAudioService iAudioService, VolumeControllerAdapter volumeControllerAdapter, AccessibilityManager accessibilityManager, PackageManager packageManager, WakefulnessLifecycle wakefulnessLifecycle, KeyguardManager keyguardManager, ActivityManager activityManager, GlobalSettings globalSettings, SecureSettings secureSettings, UserTracker userTracker, DumpManager dumpManager, AudioSharingInteractor audioSharingInteractor, JavaAdapter javaAdapter, VolumeLogger volumeLogger) {
        BroadcastReceiver receiver = new Receiver();
        AtomicReference atomicReference = new AtomicReference();
        this.mCaptioningManager = atomicReference;
        this.mCallbacks = new C();
        VolumeDialogController.State state = new VolumeDialogController.State();
        this.mState = state;
        this.mDeviceInteractive = true;
        this.mInAudioSharing = false;
        VC vc = new VC(this, 0);
        this.mVolumeController = vc;
        this.hasReceiveMuteAction = false;
        this.mVolumeUnchangedCallBacks = ConcurrentHashMap.newKeySet();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mPackageManager = packageManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        Events.writeEvent(5, new Object[0]);
        ((ThreadFactoryImpl) threadFactory).getClass();
        HandlerThread handlerThread = new HandlerThread("VolumeDialogControllerImpl");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        W w = new W(looper);
        this.mWorker = w;
        w.post(new VolumeDialogControllerImpl$$ExternalSyntheticLambda0());
        MediaSessionsCallbacks mediaSessionsCallbacks = new MediaSessionsCallbacks();
        mediaSessionsCallbacks.this$0 = this;
        mediaSessionsCallbacks.mRemoteStreams = new HashMap();
        mediaSessionsCallbacks.mRandom = new Random();
        VarHandle.storeStoreFence();
        this.mMediaSessionsCallbacksW = mediaSessionsCallbacks;
        this.mMediaSessions = new MediaSessions(applicationContext, looper, mediaSessionsCallbacks);
        this.mAudioSharingInteractor = audioSharingInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mVolumeLogger = volumeLogger;
        this.mAudio = audioManager;
        this.mNoMan = notificationManager;
        SettingObserver settingObserver = new SettingObserver(w);
        RingerModeLiveData ringerModeLiveData = (RingerModeLiveData) ringerModeTracker.getRingerMode();
        RingerModeLiveData ringerModeLiveData2 = (RingerModeLiveData) ringerModeTracker.getRingerModeInternal();
        RingerModeObservers ringerModeObservers = new RingerModeObservers();
        ringerModeObservers.this$0 = this;
        RingerModeObservers.AnonymousClass1 anonymousClass12 = new RingerModeObservers.AnonymousClass1(0);
        anonymousClass12.this$1 = ringerModeObservers;
        VarHandle.storeStoreFence();
        RingerModeObservers.AnonymousClass1 anonymousClass13 = new RingerModeObservers.AnonymousClass1(1);
        anonymousClass13.this$1 = ringerModeObservers;
        VarHandle.storeStoreFence();
        ringerModeObservers.mRingerMode = ringerModeLiveData;
        ringerModeObservers.mRingerModeInternal = ringerModeLiveData2;
        VarHandle.storeStoreFence();
        this.mRingerModeObservers = ringerModeObservers;
        this.mUserTracker = userTracker;
        int iIntValue = ringerModeLiveData.getValue().intValue();
        if (iIntValue != -1) {
            state.ringerModeExternal = iIntValue;
        }
        ringerModeLiveData.observeForever(anonymousClass12);
        int iIntValue2 = ringerModeLiveData2.getValue().intValue();
        if (iIntValue2 != -1) {
            state.ringerModeInternal = iIntValue2;
        }
        ringerModeLiveData2.observeForever(anonymousClass13);
        globalSettings.registerContentObserverAsync(settingObserver.ZEN_MODE_URI, false, (ContentObserver) settingObserver);
        globalSettings.registerContentObserverAsync(settingObserver.ZEN_MODE_CONFIG_URI, false, (ContentObserver) settingObserver);
        secureSettings.registerContentObserverAsync(SettingObserver.VIBRATE_ENABLED_URI, false, (ContentObserver) settingObserver);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        intentFilter.addAction("android.media.STREAM_DEVICES_CHANGED_ACTION");
        intentFilter.addAction("android.media.STREAM_MUTE_CHANGED_ACTION");
        intentFilter.addAction("android.media.INTERNAL_RINGER_MODE_CHANGED_ACTION");
        intentFilter.setPriority(1000);
        broadcastDispatcher.registerReceiverWithHandler(receiver, intentFilter, w);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.os.action.ACTION_EFFECTS_SUPPRESSOR_CHANGED");
        intentFilter2.addAction("android.intent.action.CONFIGURATION_CHANGED");
        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
        intentFilter2.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter2.addAction("android.intent.action.USER_SWITCHED");
        intentFilter2.addAction(OplusKeyguardUpdateMonitorExImpl.ACTION_SKIN_CHANGED);
        intentFilter2.addAction("android.intent.action.DATE_CHANGED");
        broadcastDispatcher.registerReceiverWithHandler(receiver, intentFilter2, w);
        getOplusVolumeController().register(w);
        updateHapticsEnabled();
        this.mVibrator = vibratorHelper;
        this.mHasVibrator = vibratorHelper.hasVibrator();
        this.mAudioService = iAudioService;
        this.mVolumeControllerAdapter = volumeControllerAdapter;
        this.mKeyguardManager = keyguardManager;
        this.mActivityManager = activityManager;
        userTracker.addCallback(anonymousClass2, new HandlerExecutor(w));
        atomicReference.set((CaptioningManager) userTracker.getUserContext().getSystemService(CaptioningManager.class));
        dumpManager.registerDumpable("VolumeDialogControllerImpl", this);
        vc.setA11yMode(accessibilityManager.isAccessibilityVolumeStreamActive() ? 1 : 0);
        wakefulnessLifecycle.mObservers.add(anonymousClass1);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void addCallback(VolumeDialogController.Callbacks callbacks, Handler handler) {
        C c = this.mCallbacks;
        c.getClass();
        if (callbacks == null || handler == null) {
            Path$$ExternalSyntheticBUOutline0.m$1();
        } else {
            c.mCallbackMap.put(callbacks, handler);
            callbacks.onAccessibilityModeChanged(Boolean.valueOf(this.mShowA11yStream));
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void addVolumeUnchangeCallback(VolumeDialogController.VolumeUnchangedCallBack volumeUnchangedCallBack) {
        ((ConcurrentHashMap.KeySetView) this.mVolumeUnchangedCallBacks).add(volumeUnchangedCallBack);
    }

    public final boolean checkRoutedToBluetoothW(int i, boolean z) {
        if (i == 3 || i == 11) {
            return updateStreamRoutedToBluetoothW(i, this.mInAudioSharing ? true : sBtNativeDeviceTypesForMusic.contains(Integer.valueOf(((OplusVolumeControllerExImpl) getOplusVolumeController()).getDevicesForStreamWithCache(i != 11 ? i : 3, z))));
        }
        if (i == 0) {
            return updateStreamRoutedToBluetoothW(i, sBtNativeDeviceTypesForCalls.contains(Integer.valueOf(((OplusVolumeControllerExImpl) getOplusVolumeController()).getDevicesForStreamWithCache(i, z))));
        }
        return false;
    }

    public final boolean checkRoutedToWiredW(int i, boolean z) {
        OplusVolumeControllerExImpl oplusVolumeControllerExImpl = (OplusVolumeControllerExImpl) getOplusVolumeController();
        oplusVolumeControllerExImpl.getClass();
        if (i == 0) {
            return oplusVolumeControllerExImpl.updateStreamRoutedToWiredW(i, (oplusVolumeControllerExImpl.getDevicesForStreamWithCache(i, z) & 67108876) != 0);
        }
        if (i == 3 || i == 11) {
            return oplusVolumeControllerExImpl.updateStreamRoutedToWiredW(i, (oplusVolumeControllerExImpl.getDevicesForStreamWithCache(i, z) & 67108876) != 0);
        }
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("VolumeDialogControllerImpl state:");
        printWriter.print("  mVolumePolicy: ");
        printWriter.println(this.mVolumePolicy);
        printWriter.print("  mState: ");
        printWriter.println(this.mState.toString(4));
        printWriter.print("  mHasVibrator: ");
        printWriter.println(this.mHasVibrator);
        synchronized (this.mMediaSessionsCallbacksW.mRemoteStreams) {
            printWriter.print("  mRemoteStreams: ");
            printWriter.println(this.mMediaSessionsCallbacksW.mRemoteStreams.values());
        }
        printWriter.print("  mShowA11yStream: ");
        printWriter.println(this.mShowA11yStream);
        printWriter.print("  mDeviceInteractive: ");
        printWriter.println(this.mDeviceInteractive);
        printWriter.print("  mShowVolumeDialog: ");
        printWriter.println(this.mShowVolumeDialog);
        printWriter.println();
        try {
            this.mMediaSessions.dump(printWriter);
        } catch (ConcurrentModificationException e) {
            printWriter.println("  mMediaSessions: dump skipped due to ConcurrentModificationException");
            LogUtil.w(LogUtil.TAG_VOLUME, TAG, "mMediaSessions.dump concurrent modification: " + e);
        }
    }

    public final void forceVolumeControlStreamW(int i, boolean z) {
        int i2 = i < (z ? 99 : 100) ? i : -1;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "forceVolumeControlStream ", ",activeStream="));
        }
        VolumeDialogControllerImpl$$ExternalSyntheticLambda6 volumeDialogControllerImpl$$ExternalSyntheticLambda6 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda6();
        volumeDialogControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        volumeDialogControllerImpl$$ExternalSyntheticLambda6.f$1 = i2;
        VarHandle.storeStoreFence();
        this.mWorker.post(volumeDialogControllerImpl$$ExternalSyntheticLambda6);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public AudioManager getAudioManager() {
        return this.mAudio;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public VolumeDialogController.Callbacks getCallbacks() {
        return this.mCallbacks;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void getCaptionsComponentState(boolean z) {
        this.mWorker.obtainMessage(15, Boolean.valueOf(z)).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void getCaptionsEnabledState(boolean z) {
        this.mWorker.obtainMessage(17, Boolean.valueOf(z)).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public VolumeDialogController.State getMyState() {
        return this.mState;
    }

    public OplusVolumeControllerEx getOplusVolumeController() {
        if (this.mOplusVolumeController == null) {
            this.mOplusVolumeController = ((OplusVolumeUIEx) DependencyEx.sDependency.getDependency(OplusVolumeUIEx.class)).getOplusVolumeController(this.mContext, this);
        }
        return this.mOplusVolumeController;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public void getState() {
        this.mWorker.sendEmptyMessage(3);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public Handler getWorkerHandler() {
        return this.mWorker;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final boolean hasVibrator() {
        return this.mHasVibrator && this.mState.hapticsEnabled;
    }

    public final boolean isScreenOn$1() {
        int wakefulness = this.mWakefulnessLifecycle.getWakefulness();
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(wakefulness, "shouldShowUI wakefulness:", " ,mDeviceInteractive:");
        sbM.append(this.mDeviceInteractive);
        sbM.append(" ,mShowVolumeDialog:");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_VOLUME, TAG, sbM, this.mShowVolumeDialog);
        return (wakefulness == 0 || wakefulness == 3 || !this.mDeviceInteractive) ? false : true;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void notifyVisible(boolean z) {
        this.mWorker.obtainMessage(12, z ? 1 : 0, 0).sendToTarget();
    }

    public final void onSetStreamVolumeW(int i, int i2) {
        MediaSessions.SessionId sessionId;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onSetStreamVolume: ", ",level="));
        }
        int i3 = 0;
        if (i == 99) {
            VolumeDialogControllerImpl$$ExternalSyntheticLambda4 volumeDialogControllerImpl$$ExternalSyntheticLambda4 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda4(i3);
            volumeDialogControllerImpl$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            JavaAdapter javaAdapter = this.mJavaAdapter;
            AudioSharingInteractor audioSharingInteractor = this.mAudioSharingInteractor;
            Objects.requireNonNull(audioSharingInteractor);
            VolumeDialogControllerImpl$$ExternalSyntheticLambda2 volumeDialogControllerImpl$$ExternalSyntheticLambda2 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda2();
            volumeDialogControllerImpl$$ExternalSyntheticLambda2.f$0 = audioSharingInteractor;
            VarHandle.storeStoreFence();
            Context context = this.mContext;
            VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda1 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1(2);
            volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
            volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$1 = i2;
            VarHandle.storeStoreFence();
            javaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda2, context, volumeDialogControllerImpl$$ExternalSyntheticLambda1, volumeDialogControllerImpl$$ExternalSyntheticLambda4, volumeDialogControllerImpl$$ExternalSyntheticLambda4);
            return;
        }
        if (i < 100) {
            if (((OplusVolumeControllerExImpl) getOplusVolumeController()).shouldSkipSetStreamVolume(i, i2)) {
                return;
            }
            this.mAudio.setStreamVolume(i, i2, 0);
            ((OplusVolumeControllerExImpl) getOplusVolumeController()).afterSetStreamVolume(i, i2);
            return;
        }
        MediaSessionsCallbacks mediaSessionsCallbacks = this.mMediaSessionsCallbacksW;
        mediaSessionsCallbacks.getClass();
        LogUtil.i(LogUtil.TAG_VOLUME, TAG, "setStreamVolume");
        synchronized (mediaSessionsCallbacks.mRemoteStreams) {
            try {
                Iterator it = ((HashMap) mediaSessionsCallbacks.mRemoteStreams).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        sessionId = null;
                        break;
                    } else {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((Integer) entry.getValue()).equals(Integer.valueOf(i))) {
                            sessionId = (MediaSessions.SessionId) entry.getKey();
                        }
                    }
                }
            } finally {
            }
        }
        if (sessionId == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "setStreamVolume: No token found for stream: ", TAG);
        } else {
            mediaSessionsCallbacks.this$0.mMediaSessions.setVolume(sessionId, i2);
        }
    }

    public final boolean onVolumeChangedW(int i, int i2, boolean z, boolean z2) {
        boolean z3 = isScreenOn$1() && (i2 & 1) != 0 && this.mShowVolumeDialog;
        boolean z4 = (i2 & 4096) != 0;
        boolean z5 = (i2 & 2048) != 0;
        boolean z6 = (i2 & 128) != 0;
        boolean zUpdateActiveStreamW = z3 ? updateActiveStreamW(i) : false;
        int lastAudibleStreamVolume = this.mAudio.getLastAudibleStreamVolume(i);
        boolean zCheckRoutedToBluetoothW = checkRoutedToBluetoothW((!z3 || i == 11) ? i : 3, z2) | zUpdateActiveStreamW | updateStreamLevelW(i, lastAudibleStreamVolume) | checkRoutedToWiredW((!z3 || i == 11) ? i : 3, true);
        C c = this.mCallbacks;
        if (zCheckRoutedToBluetoothW && z) {
            c.onStateChanged(this.mState, i, z4);
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onVolumeChangedW stream:", i, i2, ",flags:", " ,showUI:");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" ,fromKey:", " ,showVibrateHint:", sbM, z3, z4);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" ,showSilentHint:", " ,changed:", sbM, z5, z6);
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_VOLUME, TAG, sbM, zCheckRoutedToBluetoothW);
        if (z3) {
            c.onShowRequested(1, this.mKeyguardManager.isKeyguardLocked(), this.mActivityManager.getLockTaskModeState());
        }
        if (z5) {
            c.onShowVibrateHint();
        }
        if (z6) {
            c.onShowSilentHint();
        }
        if (zCheckRoutedToBluetoothW && z4) {
            Events.writeEvent(4, Integer.valueOf(i), Integer.valueOf(lastAudibleStreamVolume));
            c.onVolumeChangedFromKey();
        }
        ((OplusVolumeControllerExImpl) getOplusVolumeController()).onVolumeChangeW(i2, z3, z4, isScreenOn$1());
        if (!zCheckRoutedToBluetoothW && z4 && !((ConcurrentHashMap.KeySetView) this.mVolumeUnchangedCallBacks).isEmpty()) {
            Iterator it = ((ConcurrentHashMap.KeySetView) this.mVolumeUnchangedCallBacks).iterator();
            while (it.hasNext()) {
                ((VolumeDialogController.VolumeUnchangedCallBack) it.next()).onPressVolumeKey(i2);
            }
        }
        return zCheckRoutedToBluetoothW;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void removeCallback(VolumeDialogController.Callbacks callbacks) {
        this.mCallbacks.mCallbackMap.remove(callbacks);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final boolean removeSetStreamMessage(int i) {
        String strStreamToString = AudioSystem.streamToString(i);
        W w = this.mWorker;
        if (!w.hasMessages(10, strStreamToString)) {
            return false;
        }
        w.removeMessages(10, AudioSystem.streamToString(i));
        return true;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void removeVolumeUnchangeCallback(VolumeDialogController.VolumeUnchangedCallBack volumeUnchangedCallBack) {
        ((ConcurrentHashMap.KeySetView) this.mVolumeUnchangedCallBacks).remove(volumeUnchangedCallBack);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void scheduleTouchFeedback() {
        this.mLastToggledRingerOn = System.currentTimeMillis();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setActiveStream(int i, boolean z) {
        if (!z) {
            this.mWorker.obtainMessage(11, i, 0).sendToTarget();
        } else if (updateActiveStreamW(i)) {
            this.mCallbacks.onStateChanged(this.mState);
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public void setCaptionsEnabledState(boolean z) {
        getOplusVolumeController().setCaptionsEnabled(z);
    }

    public void setExitCondition(Condition condition) {
        this.mWorker.obtainMessage(6, condition).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setRingerMode(int i, boolean z) {
        this.mWorker.obtainMessage(4, i, z ? 1 : 0).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setStreamVolume(int i, int i2, boolean z) {
        if (z) {
            onSetStreamVolumeW(i, i2);
            return;
        }
        String strStreamToString = AudioSystem.streamToString(i);
        W w = this.mWorker;
        w.removeMessages(10, strStreamToString);
        Message messageObtainMessage = w.obtainMessage(10, i, i2);
        messageObtainMessage.obj = AudioSystem.streamToString(i);
        messageObtainMessage.sendToTarget();
    }

    public void setUserActivityListener(UserActivityListener userActivityListener) {
        this.mUserActivityListener = userActivityListener;
    }

    public void setVolumePolicy(VolumePolicy volumePolicy) {
        this.mVolumePolicy = volumePolicy;
        if (volumePolicy == null) {
            return;
        }
        try {
            this.mAudio.setVolumePolicy(volumePolicy);
        } catch (NoSuchMethodError unused) {
            Log.w(TAG, "No volume policy api");
        }
    }

    public void setZenMode(int i) {
        this.mWorker.obtainMessage(5, i, 0).sendToTarget();
    }

    public final VolumeDialogController.StreamState streamStateW(int i) {
        VolumeDialogController.State state = this.mState;
        VolumeDialogController.StreamState streamState = state.states.get(i);
        if (streamState != null) {
            return streamState;
        }
        VolumeDialogController.StreamState streamState2 = new VolumeDialogController.StreamState();
        state.states.put(i, streamState2);
        return streamState2;
    }

    public final boolean updateActiveStreamW(int i) {
        VolumeDialogController.State state = this.mState;
        if (i == state.activeStream) {
            return false;
        }
        state.activeStream = i;
        Events.writeEvent(2, Integer.valueOf(i));
        if (D.BUG) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "updateActiveStreamW ", TAG);
        }
        VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda1 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1(0);
        volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        AudioSharingInteractor audioSharingInteractor = this.mAudioSharingInteractor;
        Objects.requireNonNull(audioSharingInteractor);
        VolumeDialogControllerImpl$$ExternalSyntheticLambda2 volumeDialogControllerImpl$$ExternalSyntheticLambda2 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda2();
        volumeDialogControllerImpl$$ExternalSyntheticLambda2.f$0 = audioSharingInteractor;
        VarHandle.storeStoreFence();
        Context context = this.mContext;
        VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda12 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1(1);
        volumeDialogControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
        volumeDialogControllerImpl$$ExternalSyntheticLambda12.f$1 = i;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda2, context, volumeDialogControllerImpl$$ExternalSyntheticLambda12, volumeDialogControllerImpl$$ExternalSyntheticLambda1, volumeDialogControllerImpl$$ExternalSyntheticLambda1);
        return true;
    }

    public final boolean updateEffectsSuppressorW(ComponentName componentName) {
        String strTrim;
        VolumeDialogController.State state = this.mState;
        if (Objects.equals(state.effectsSuppressor, componentName)) {
            return false;
        }
        state.effectsSuppressor = componentName;
        PackageManager packageManager = this.mPackageManager;
        if (componentName == null) {
            strTrim = null;
        } else {
            String packageName = componentName.getPackageName();
            try {
                strTrim = Objects.toString(packageManager.getApplicationInfo(packageName, 0).loadLabel(packageManager), "").trim();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (strTrim.length() <= 0) {
                strTrim = packageName;
            }
        }
        state.effectsSuppressorName = strTrim;
        Events.writeEvent(14, state.effectsSuppressor, state.effectsSuppressorName);
        return true;
    }

    public final boolean updateHapticsEnabled() {
        boolean z = Settings.System.getInt(this.mContext.getContentResolver(), "vibrate_on", 1) == 1;
        VolumeDialogController.State state = this.mState;
        if (state.hapticsEnabled == z) {
            return false;
        }
        state.hapticsEnabled = z;
        return true;
    }

    public final boolean updateRingerModeInternalW(int i) {
        VolumeDialogController.State state = this.mState;
        if (i == state.ringerModeInternal) {
            return false;
        }
        state.ringerModeInternal = i;
        Events.writeEvent(11, Integer.valueOf(i));
        if (state.ringerModeInternal != 2 || System.currentTimeMillis() - this.mLastToggledRingerOn >= 1000) {
            return true;
        }
        try {
            this.mAudioService.playSoundEffect(5, this.mUserTracker.getUserId());
            return true;
        } catch (RemoteException unused) {
            return true;
        }
    }

    public final boolean updateStreamLevelW(int i, int i2) {
        VolumeDialogController.StreamState streamStateStreamStateW = streamStateW(i);
        if (streamStateStreamStateW.level == i2) {
            return false;
        }
        streamStateStreamStateW.level = i2;
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 11) {
            Events.writeEvent(10, Integer.valueOf(i), Integer.valueOf(i2));
        }
        return true;
    }

    public final boolean updateStreamMuteW(int i, boolean z) {
        VolumeDialogController.StreamState streamStateStreamStateW = streamStateW(i);
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_VOLUME, TAG, RowView$$ExternalSyntheticOutline0.m("updateStreamMuteW muted: ", " ss.muted: ", z), streamStateStreamStateW.muted);
        if (streamStateStreamStateW.muted == z) {
            return false;
        }
        streamStateStreamStateW.muted = z;
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 11) {
            Events.writeEvent(15, Integer.valueOf(i), Boolean.valueOf(z));
        }
        if (z && (i == 2 || i == 5)) {
            updateRingerModeInternalW(this.mRingerModeObservers.mRingerModeInternal.getValue().intValue());
        }
        return true;
    }

    public final boolean updateStreamRoutedToBluetoothW(int i, boolean z) {
        VolumeDialogController.StreamState streamStateStreamStateW = streamStateW(i);
        if (streamStateStreamStateW.routedToBluetooth == z) {
            return false;
        }
        streamStateStreamStateW.routedToBluetooth = z;
        if (!LogUtil.getNormalDebug()) {
            return true;
        }
        LogUtil.d(LogUtil.TAG_VOLUME, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("updateStreamRoutedToBluetoothW stream=", i, ",routedToBluetooth=", z));
        return true;
    }

    public final boolean updateZenConfig() {
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        int i = consolidatedNotificationPolicy.priorityCategories;
        boolean z = (i & 32) == 0;
        boolean z2 = (i & 64) == 0;
        boolean z3 = (i & 128) == 0;
        boolean zAreAllPriorityOnlyRingerSoundsMuted = ZenModeConfig.areAllPriorityOnlyRingerSoundsMuted(consolidatedNotificationPolicy);
        VolumeDialogController.State state = this.mState;
        if (state.disallowAlarms == z && state.disallowMedia == z2 && state.disallowRinger == zAreAllPriorityOnlyRingerSoundsMuted && state.disallowSystem == z3) {
            return false;
        }
        state.disallowAlarms = z;
        state.disallowMedia = z2;
        state.disallowSystem = z3;
        state.disallowRinger = zAreAllPriorityOnlyRingerSoundsMuted;
        Events.writeEvent(17, KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("disallowAlarms=", " disallowMedia=", " disallowSystem=", z, z2), z3, " disallowRinger=", zAreAllPriorityOnlyRingerSoundsMuted));
        return true;
    }

    public final boolean updateZenModeW() {
        int i = Settings.Global.getInt(this.mContext.getContentResolver(), OplusNoDisturbListener.ZEN_MODE_SETTING, 0);
        VolumeDialogController.State state = this.mState;
        if (state.zenMode == i) {
            return false;
        }
        state.zenMode = i;
        Events.writeEvent(13, Integer.valueOf(i));
        return true;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void userActivity() {
        UserActivityListener userActivityListener = this.mUserActivityListener;
        if (userActivityListener != null) {
            ((VolumeDialogComponent) userActivityListener).mKeyguardViewMediator.userActivity();
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void vibrate(VibrationEffect vibrationEffect) {
        this.mVibrator.vibrate(vibrationEffect, SONIFICIATION_VIBRATION_ATTRIBUTES);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            VolumeDialogControllerImpl volumeDialogControllerImpl = this.this$0;
            String str = VolumeDialogControllerImpl.TAG;
            volumeDialogControllerImpl.mCaptioningManager.set((CaptioningManager) context.getSystemService(CaptioningManager.class));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    final class VC extends IVolumeController.Stub {
        private final String TAG;

        private VC() {
            this.TAG = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), VolumeDialogControllerImpl.TAG, ".VC");
        }

        public void dismiss() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, this.TAG, "dismiss requested");
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(2, 2, 0).sendToTarget();
            VolumeDialogControllerImpl.this.mWorker.sendEmptyMessage(2);
        }

        public void displayCsdWarning(int i, int i2) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i2, "displayCsdWarning durMs=", LogUtil.TAG_VOLUME, this.TAG);
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(16, i, i2).sendToTarget();
        }

        public void displaySafeVolumeWarning(int i) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, this.TAG, "displaySafeVolumeWarning ".concat(com.android.settingslib.volume.Util.audioManagerFlagsToString(i)));
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(13, i, 0).sendToTarget();
        }

        public void masterMuteChanged(int i) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, this.TAG, "masterMuteChanged");
            }
        }

        public void setA11yMode(int i) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "setA11yMode to ", LogUtil.TAG_VOLUME, this.TAG);
            }
            if (i == 0) {
                VolumeDialogControllerImpl.this.mShowA11yStream = false;
            } else if (i != 1) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Invalid accessibility mode ", this.TAG);
            } else {
                VolumeDialogControllerImpl.this.mShowA11yStream = true;
            }
            VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
            volumeDialogControllerImpl.mWorker.obtainMessage(14, Boolean.valueOf(volumeDialogControllerImpl.mShowA11yStream)).sendToTarget();
        }

        public void setLayoutDirection(int i) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, this.TAG, "setLayoutDirection");
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(8, i, 0).sendToTarget();
        }

        public void volumeChanged(int i, int i2) {
            OplusSysUiSchedMgr.getInstance().schedForVolumeDialog(true);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, this.TAG, "volumeChanged " + AudioSystem.streamToString(i) + " " + com.android.settingslib.volume.Util.audioManagerFlagsToString(i2));
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(1, i, i2).sendToTarget();
        }

        public /* synthetic */ VC(VolumeDialogControllerImpl volumeDialogControllerImpl, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class C implements VolumeDialogController.Callbacks {
        public final Map mCallbackMap = new ConcurrentHashMap();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ boolean val$keyguardLocked;
            public /* synthetic */ int val$lockTaskModeState;
            public /* synthetic */ int val$reason;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowRequested(this.val$reason, this.val$keyguardLocked, this.val$lockTaskModeState);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$12, reason: invalid class name */
        /* loaded from: classes7.dex */
        public final class AnonymousClass12 implements Runnable {
            public /* synthetic */ int val$csdWarning;
            public /* synthetic */ int val$durationMs;
            public /* synthetic */ Map.Entry val$entry;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowCsdWarning(this.val$csdWarning, this.val$durationMs);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$14, reason: invalid class name */
        public final class AnonymousClass14 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ boolean val$show;

            public /* synthetic */ AnonymousClass14(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onAccessibilityModeChanged(Boolean.valueOf(this.val$show));
                        break;
                    default:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onVolumeKeyStateChange(this.val$show);
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$15, reason: invalid class name */
        public final class AnonymousClass15 implements Runnable {
            public /* synthetic */ VolumeDialogController.State val$copy;
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ boolean val$fromKey;
            public /* synthetic */ int val$stream;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onStateChanged(this.val$copy, this.val$stream, this.val$fromKey);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$2, reason: invalid class name */
        public final class AnonymousClass2 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ int val$reason;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onDismissRequested(this.val$reason);
                        break;
                    case 1:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowSafetyWarning(this.val$reason);
                        break;
                    default:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onLayoutDirectionChanged(this.val$reason);
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$3, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass3 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ VolumeDialogController.State val$copy;
            public /* synthetic */ Map.Entry val$entry;

            public /* synthetic */ AnonymousClass3(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.val$copy.ringerModeInternal, LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, new StringBuilder("onStateChanged entry.getValue().post:"));
                        }
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onStateChanged(this.val$copy);
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.val$copy.ringerModeInternal, LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, new StringBuilder("onInitStateChange entry.getValue().post:"));
                        }
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onStateChanged(this.val$copy);
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$4, reason: invalid class name */
        public final class AnonymousClass4 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Map.Entry val$entry;

            public /* synthetic */ AnonymousClass4(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onRingModeChanged();
                        break;
                    case 1:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onScreenOff();
                        break;
                    case 2:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onVolumeChangedFromKey();
                        break;
                    case 3:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onThemeChanged();
                        break;
                    case 4:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onVolumeKeyUp();
                        break;
                    case 5:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onDateChanged();
                        break;
                    case 6:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onConfigurationChanged();
                        break;
                    case 7:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowVibrateHint();
                        break;
                    default:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowSilentHint();
                        break;
                }
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onAccessibilityModeChanged(Boolean bool) {
            int i = 0;
            boolean z = bool != null && bool.booleanValue();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass14 anonymousClass14 = new AnonymousClass14(i);
                anonymousClass14.val$entry = entry;
                anonymousClass14.val$show = z;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass14);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
            boolean z = bool != null && bool.booleanValue();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0 volumeDialogControllerImpl$C$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0(1);
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$0 = entry;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$1 = z;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$2 = bool2;
                VarHandle.storeStoreFence();
                handler.post(volumeDialogControllerImpl$C$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
            boolean z = bool != null && bool.booleanValue();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0 volumeDialogControllerImpl$C$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0(0);
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$0 = entry;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$1 = z;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$2 = bool2;
                VarHandle.storeStoreFence();
                handler.post(volumeDialogControllerImpl$C$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onConfigurationChanged() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(6);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDateChanged() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(5);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDismissRequested(int i) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.val$entry = entry;
                anonymousClass2.val$reason = i;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onInitStateChange(VolumeDialogController.State state, AudioManager audioManager) {
            System.currentTimeMillis();
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(state.ringerModeInternal, LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, new StringBuilder("onInitStateChange before copy:"));
            }
            Iterator it = VolumeDialogControllerImpl.STREAMS.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (state.states.get(iIntValue) != null) {
                    state.states.get(iIntValue).muted = audioManager.isStreamMute(iIntValue);
                }
            }
            VolumeDialogController.State stateCopy = state.copy();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
                anonymousClass3.val$copy = stateCopy;
                anonymousClass3.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass3);
            }
            String str = Events.TAG;
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onLayoutDirectionChanged(int i) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
                anonymousClass2.val$entry = entry;
                anonymousClass2.val$reason = i;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onRingModeChanged() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(0);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onScreenOff() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(1);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowCsdWarning(int i, int i2) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass12 anonymousClass12 = new AnonymousClass12();
                anonymousClass12.val$entry = entry;
                anonymousClass12.val$csdWarning = i;
                anonymousClass12.val$durationMs = i2;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass12);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowRequested(int i, boolean z, int i2) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.val$entry = entry;
                anonymousClass1.val$reason = i;
                anonymousClass1.val$keyguardLocked = z;
                anonymousClass1.val$lockTaskModeState = i2;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSafetyWarning(int i) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
                anonymousClass2.val$entry = entry;
                anonymousClass2.val$reason = i;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSilentHint() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(8);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowVibrateHint() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(7);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onStateChanged(VolumeDialogController.State state) {
            System.currentTimeMillis();
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(state.ringerModeInternal, LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, new StringBuilder("onStateChanged before copy:"));
            }
            VolumeDialogController.State stateCopy = state.copy();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
                anonymousClass3.val$copy = stateCopy;
                anonymousClass3.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass3);
            }
            String str = Events.TAG;
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onThemeChanged() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(3);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeChangedFromKey() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(2);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeKeyStateChange(boolean z) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass14 anonymousClass14 = new AnonymousClass14(1);
                anonymousClass14.val$entry = entry;
                anonymousClass14.val$show = z;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass14);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeKeyUp() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(4);
                anonymousClass4.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass4);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onStateChanged(VolumeDialogController.State state, int i, boolean z) {
            System.currentTimeMillis();
            VolumeDialogController.State stateCopy = state.copy();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass15 anonymousClass15 = new AnonymousClass15();
                anonymousClass15.val$entry = entry;
                anonymousClass15.val$copy = stateCopy;
                anonymousClass15.val$stream = i;
                anonymousClass15.val$fromKey = z;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass15);
            }
            String str = Events.TAG;
        }
    }
}
