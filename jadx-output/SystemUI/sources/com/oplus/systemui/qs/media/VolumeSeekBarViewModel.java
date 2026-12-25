package com.oplus.systemui.qs.media;

import android.app.NotificationManager;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.VolumeDialogController;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplus.systemui.qs.media.VolumeSeekBarViewModel;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeSeekBarViewModel implements SeekBar.OnSeekBarChangeListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VolumeSeekBarViewModel";
    private final Context context;
    public int curVolumeLevel;
    public boolean disallowHandleStateChange;
    private final Runnable disallowHandleStateChangeRunnable;
    private final VolumeSeekBarViewModel$mAccessibilityDelegate$1 mAccessibilityDelegate;
    private final AudioManager mAudioManager;
    private SeekBar mBar;
    public boolean mIsUserTouchTracking;
    public boolean mIsZenModeOn;
    public long mLastVolumeUpdateTime;
    private final AtomicInteger mMusicVolumeLevel = new AtomicInteger(-1);
    private final NotificationManager mNoMan;
    private final VolumeSeekBarViewModel$mSeekBarHandler$1 mSeekBarHandler;
    private final VolumeDialogController.Callbacks mVolumeCallback;
    private final VolumeDialogController mVolumeController;
    private ContentObserver mZenModeObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final int access$convertProgressToVolumeLevel(Companion companion, SeekBar seekBar, int i) {
            companion.getClass();
            int max = seekBar.getMax();
            int i2 = max / 100;
            int i3 = i2 - 1;
            if (i == 0) {
                return 0;
            }
            return i == max ? i2 : ((int) ((i / max) * i3)) + 1;
        }

        public static final int access$convertVolumeLevelToProgress(Companion companion, int i) {
            companion.getClass();
            return i * 100;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface VolumeControllerCallbackAdapter extends VolumeDialogController.Callbacks {
        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onAccessibilityModeChanged(Boolean bool) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onConfigurationChanged() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onDismissRequested(int i) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onLayoutDirectionChanged(int i) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onScreenOff() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowCsdWarning(int i, int i2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowRequested(int i, boolean z, int i2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowSafetyWarning(int i) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowSilentHint() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowVibrateHint() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onStateChanged(VolumeDialogController.State state) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.VolumeSeekBarViewModel$initVolumeBar$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.systemui.qs.media.VolumeSeekBarViewModel$mAccessibilityDelegate$1] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.systemui.qs.media.VolumeSeekBarViewModel$mSeekBarHandler$1] */
    public VolumeSeekBarViewModel(Context context, Handler handler) {
        this.context = context;
        VolumeSeekBarViewModel$disallowHandleStateChangeRunnable$1 volumeSeekBarViewModel$disallowHandleStateChangeRunnable$1 = new VolumeSeekBarViewModel$disallowHandleStateChangeRunnable$1();
        volumeSeekBarViewModel$disallowHandleStateChangeRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.disallowHandleStateChangeRunnable = volumeSeekBarViewModel$disallowHandleStateChangeRunnable$1;
        this.mZenModeObserver = new ContentObserver() { // from class: com.oplus.systemui.qs.media.VolumeSeekBarViewModel$mZenModeObserver$1
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zIsZenModeOn = this.this$0.isZenModeOn();
                VolumeSeekBarViewModel volumeSeekBarViewModel = this.this$0;
                if (volumeSeekBarViewModel.mIsZenModeOn != zIsZenModeOn) {
                    volumeSeekBarViewModel.mIsZenModeOn = zIsZenModeOn;
                    SeekBar seekBar = volumeSeekBarViewModel.mBar;
                    if (seekBar != null) {
                        this.this$0.initVolumeBar(seekBar);
                    }
                }
            }
        };
        this.mAccessibilityDelegate = new View.AccessibilityDelegate() { // from class: com.oplus.systemui.qs.media.VolumeSeekBarViewModel$mAccessibilityDelegate$1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                accessibilityNodeInfo.setTraversalBefore(this.this$0.mBar);
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            }
        };
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
        this.mVolumeController = (VolumeDialogController) Dependency.sDependency.getDependencyInner(VolumeDialogController.class);
        this.mNoMan = (NotificationManager) context.getSystemService("notification");
        VolumeSeekBarViewModel$mVolumeCallback$1 volumeSeekBarViewModel$mVolumeCallback$1 = new VolumeSeekBarViewModel$mVolumeCallback$1();
        volumeSeekBarViewModel$mVolumeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mVolumeCallback = volumeSeekBarViewModel$mVolumeCallback$1;
        final Looper looper = handler.getLooper();
        this.mSeekBarHandler = new Handler(looper) { // from class: com.oplus.systemui.qs.media.VolumeSeekBarViewModel$mSeekBarHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.what;
                VolumeSeekBarViewModel volumeSeekBarViewModel = this.this$0;
                if (i == 1001) {
                    volumeSeekBarViewModel.updateStreamMusicVolumeLevel(message.arg1);
                    return;
                }
                if (i != 1002) {
                    return;
                }
                VolumeSeekBarViewModel.Companion companion = VolumeSeekBarViewModel.Companion;
                AudioManager audioManager = volumeSeekBarViewModel.mAudioManager;
                companion.getClass();
                int lastAudibleStreamVolume = audioManager != null ? audioManager.getLastAudibleStreamVolume(3) : 0;
                VolumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1 volumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1 = new VolumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1();
                volumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1.this$0 = volumeSeekBarViewModel;
                volumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1.$curLevel = lastAudibleStreamVolume;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(volumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1);
            }
        };
    }

    public static final void access$applyInitCurrentVolume(VolumeSeekBarViewModel volumeSeekBarViewModel, int i) {
        if (volumeSeekBarViewModel.mBar == null || volumeSeekBarViewModel.mIsUserTouchTracking) {
            return;
        }
        int iAccess$convertVolumeLevelToProgress = Companion.access$convertVolumeLevelToProgress(Companion, i);
        volumeSeekBarViewModel.setVolumeBarProgress(iAccess$convertVolumeLevelToProgress, "initVolumeBar curLevel=" + i);
        volumeSeekBarViewModel.curVolumeLevel = iAccess$convertVolumeLevelToProgress;
    }

    private final int getSavedMusicVolumeLevel() {
        return this.mMusicVolumeLevel.get();
    }

    public final Context getContext() {
        return this.context;
    }

    public final void initVolumeBar(SeekBar seekBar) {
        this.mBar = seekBar;
        Companion companion = Companion;
        AudioManager audioManager = this.mAudioManager;
        companion.getClass();
        seekBar.setMax(Companion.access$convertVolumeLevelToProgress(companion, audioManager != null ? audioManager.getStreamMaxVolume(3) : 16));
        seekBar.setMin(Companion.access$convertVolumeLevelToProgress(companion, 0));
        boolean zIsVolumeBarUnavailable = isVolumeBarUnavailable();
        seekBar.setEnabled(!zIsVolumeBarUnavailable);
        seekBar.setAlpha(zIsVolumeBarUnavailable ? 0.5f : 1.0f);
        Drawable thumb = seekBar.getThumb();
        if (thumb != null) {
            thumb.setAlpha(0);
        }
        savedMusicVolumeLevel(-1);
        if (zIsVolumeBarUnavailable) {
            seekBar.setProgress(Companion.access$convertVolumeLevelToProgress(companion, 0));
            this.curVolumeLevel = seekBar.getProgress();
        } else {
            removeMessages(1002);
            sendEmptyMessage(1002);
        }
        seekBar.setOnSeekBarChangeListener(this);
        seekBar.setOnTouchListener(AnonymousClass1.INSTANCE);
        seekBar.setAccessibilityDelegate(this.mAccessibilityDelegate);
    }

    public final boolean isVolumeBarUnavailable() {
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        return this.mIsZenModeOn && consolidatedNotificationPolicy != null && (consolidatedNotificationPolicy.priorityCategories & 64) == 0;
    }

    public final boolean isZenModeOn() {
        return Settings.Global.getInt(this.context.getContentResolver(), OplusNoDisturbListener.ZEN_MODE_SETTING, 0) > 0;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Drawable thumb;
        int iAccess$convertProgressToVolumeLevel;
        if (z && this.mIsUserTouchTracking && getSavedMusicVolumeLevel() != (iAccess$convertProgressToVolumeLevel = Companion.access$convertProgressToVolumeLevel(Companion, seekBar, i))) {
            Message messageObtainMessage = obtainMessage(1001);
            messageObtainMessage.arg1 = iAccess$convertProgressToVolumeLevel;
            sendMessageDelayed(messageObtainMessage, 0L);
        }
        SeekBar seekBar2 = this.mBar;
        if (seekBar2 == null || (thumb = seekBar2.getThumb()) == null) {
            return;
        }
        thumb.setAlpha(z ? 255 : 0);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        SystemUIThreadUtil.removeCallbacksInUiThread(this.disallowHandleStateChangeRunnable);
        this.mIsUserTouchTracking = true;
        this.disallowHandleStateChange = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Drawable thumb;
        int iAccess$convertProgressToVolumeLevel = Companion.access$convertProgressToVolumeLevel(Companion, seekBar, seekBar.getProgress());
        int i = iAccess$convertProgressToVolumeLevel * 100;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onStopTrackingTouch: volumeLevel=", iAccess$convertProgressToVolumeLevel, seekBar.getProgress(), " currentProgress=", " quantizedProgress=");
        sbM.append(i);
        OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
        SeekBar seekBar2 = this.mBar;
        if (seekBar2 != null && (thumb = seekBar2.getThumb()) != null) {
            thumb.setAlpha(0);
        }
        removeMessages(1001);
        updateStreamMusicVolumeLevel(iAccess$convertProgressToVolumeLevel);
        this.mIsUserTouchTracking = false;
        setVolumeBarProgress(i, "onStopTrackingTouch quantizedProgress");
        SystemUIThreadUtil.removeCallbacksInUiThread(this.disallowHandleStateChangeRunnable);
        SystemUIThreadUtil.runOnUiThreadDelay(this.disallowHandleStateChangeRunnable, 500L);
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.forceVolumeControlStream(-1);
        }
    }

    public final void onViewAttached(SeekBar seekBar) {
        this.mVolumeController.addCallback(this.mVolumeCallback, new Handler(Looper.getMainLooper()));
        this.mIsZenModeOn = isZenModeOn();
        initVolumeBar(seekBar);
        ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(OplusNoDisturbListener.ZEN_MODE_SETTING), this.mZenModeObserver);
    }

    public final void onViewDetached() {
        this.mVolumeController.removeCallback(this.mVolumeCallback);
        this.context.getContentResolver().unregisterContentObserver(this.mZenModeObserver);
        SystemUIThreadUtil.removeCallbacksInUiThread(this.disallowHandleStateChangeRunnable);
        removeMessages(1002);
        this.mBar = null;
    }

    public final void savedMusicVolumeLevel(int i) {
        this.mMusicVolumeLevel.set(i);
    }

    public final void setVolumeBarProgress(int i, String str) {
        SeekBar seekBar;
        SeekBar seekBar2 = this.mBar;
        Integer numValueOf = seekBar2 != null ? Integer.valueOf(seekBar2.getProgress()) : null;
        boolean z = this.disallowHandleStateChange;
        boolean z2 = this.mIsUserTouchTracking;
        StringBuilder sb = new StringBuilder("setVolumeBarProgress: newProgress=");
        sb.append(i);
        sb.append(" current=");
        sb.append(numValueOf);
        sb.append(" disallowHandleStateChange:");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" mIsUserTouchTracking:", " reason:", sb, z, z2);
        sb.append(str);
        OplusNotificationLogger.logMediaPanel(TAG, sb.toString());
        SeekBar seekBar3 = this.mBar;
        if ((seekBar3 == null || seekBar3.getProgress() != i) && (seekBar = this.mBar) != null) {
            seekBar.setProgress(i);
        }
    }

    public final void updateStreamMusicVolumeLevel(int i) {
        if (SystemClock.uptimeMillis() - this.mLastVolumeUpdateTime >= 50) {
            this.mLastVolumeUpdateTime = SystemClock.uptimeMillis();
            this.mVolumeController.setActiveStream(3, true);
            this.mVolumeController.setStreamVolume(3, i, true);
            savedMusicVolumeLevel(i);
            return;
        }
        removeMessages(1001);
        if (getSavedMusicVolumeLevel() == i) {
            return;
        }
        Message messageObtainMessage = obtainMessage(1001);
        messageObtainMessage.arg1 = i;
        sendMessageDelayed(messageObtainMessage, 50L);
    }
}
