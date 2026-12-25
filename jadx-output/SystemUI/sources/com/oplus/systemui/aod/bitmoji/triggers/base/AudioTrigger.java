package com.oplus.systemui.aod.bitmoji.triggers.base;

import android.app.AlarmManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.os.SystemClock;
import android.util.Log;
import com.android.internal.util.IndentingPrintWriter;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AudioTrigger extends DelayTrigger {
    public final AlarmManager mAlarmManager;
    public final AudioManager mAudioManager;
    public final AnonymousClass2 mAudioPlaybackCallback;
    public final AudioTrigger$$ExternalSyntheticLambda0 mCheckStartRunnable;
    public final AudioTrigger$$ExternalSyntheticLambda0 mCheckStopRunnable;
    public final AnonymousClass1 mCountToCheckPlay;
    public int mDuration;
    public long mPlayStart;
    public final AtomicBoolean mPlaybackStateActive;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger$1, reason: invalid class name */
    public final class AnonymousClass1 implements AlarmManager.OnAlarmListener {
        public /* synthetic */ AudioTrigger this$0;

        @Override // android.app.AlarmManager.OnAlarmListener
        public final void onAlarm() {
            AudioTrigger audioTrigger = this.this$0;
            AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda0 = new AudioTrigger$$ExternalSyntheticLambda0(2);
            audioTrigger$$ExternalSyntheticLambda0.f$0 = audioTrigger;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(audioTrigger$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger$2] */
    public AudioTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        this.mDuration = 0;
        this.mPlayStart = -1L;
        this.mPlaybackStateActive = new AtomicBoolean(false);
        AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda0 = new AudioTrigger$$ExternalSyntheticLambda0(0);
        audioTrigger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckStartRunnable = audioTrigger$$ExternalSyntheticLambda0;
        AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda02 = new AudioTrigger$$ExternalSyntheticLambda0(1);
        audioTrigger$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckStopRunnable = audioTrigger$$ExternalSyntheticLambda02;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCountToCheckPlay = anonymousClass1;
        this.mAudioPlaybackCallback = new AudioManager.AudioPlaybackCallback() { // from class: com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger.2
            @Override // android.media.AudioManager.AudioPlaybackCallback
            public final void onPlaybackConfigChanged(List list) {
                if (list != null && list.size() > 0) {
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        AudioPlaybackConfiguration audioPlaybackConfiguration = (AudioPlaybackConfiguration) it.next();
                        if (AudioTrigger.this.checkAudioAttributes(audioPlaybackConfiguration.getAudioAttributes())) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, AudioTrigger.this.mTag, "onPlaybackConfigChanged: " + audioPlaybackConfiguration);
                            }
                            boolean zCheckConfigIsActive = AudioTrigger.this.checkConfigIsActive(audioPlaybackConfiguration);
                            AudioTrigger.this.setPlaybackStateActive(zCheckConfigIsActive);
                            if (zCheckConfigIsActive) {
                                AudioTrigger audioTrigger = AudioTrigger.this;
                                audioTrigger.getHandler().removeCallbacks(audioTrigger.mCheckStopRunnable);
                                if (AudioTrigger.this.mPlayStart != -1) {
                                    if (LogUtil.getNormalDebug()) {
                                        LogUtil.d(LogUtil.TAG_AOD, AudioTrigger.this.mTag, "already been played");
                                        return;
                                    }
                                    return;
                                }
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_AOD, AudioTrigger.this.mTag, "start playing");
                                }
                                AudioTrigger.this.mPlayStart = SystemClock.elapsedRealtime();
                                AudioTrigger audioTrigger2 = AudioTrigger.this;
                                OplusBitmojiManager oplusBitmojiManager2 = audioTrigger2.mBitmojiManager;
                                AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda03 = audioTrigger2.mCheckStartRunnable;
                                if (audioTrigger2.mDuration > 0) {
                                    audioTrigger2.mAlarmManager.cancel(audioTrigger2.mCountToCheckPlay);
                                } else {
                                    audioTrigger2.getHandler().removeCallbacks(audioTrigger$$ExternalSyntheticLambda03);
                                }
                                if (audioTrigger2.mDuration > 0) {
                                    audioTrigger2.mAlarmManager.setExact(2, SystemClock.elapsedRealtime() + audioTrigger2.mDuration, audioTrigger2.tagStartCountToCheckPlay(), audioTrigger2.mCountToCheckPlay, oplusBitmojiManager2.getHandler());
                                    return;
                                } else {
                                    oplusBitmojiManager2.getWakeLock().acquire(500L);
                                    audioTrigger2.getHandler().postDelayed(audioTrigger$$ExternalSyntheticLambda03, 500L);
                                    return;
                                }
                            }
                            z = true;
                        }
                    }
                    if (z) {
                        AudioTrigger.this.setPlaybackStateActive(false);
                        AudioTrigger audioTrigger3 = AudioTrigger.this;
                        AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda04 = audioTrigger3.mCheckStopRunnable;
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, audioTrigger3.mTag, "startDelayToCheckIfStop: mPlayStart= " + audioTrigger3.mPlayStart);
                        }
                        if (audioTrigger3.mPlayStart == -1) {
                            return;
                        }
                        audioTrigger3.getHandler().removeCallbacks(audioTrigger$$ExternalSyntheticLambda04);
                        audioTrigger3.mBitmojiManager.getWakeLock().acquire(500L);
                        audioTrigger3.getHandler().postDelayed(audioTrigger$$ExternalSyntheticLambda04, 500L);
                        return;
                    }
                }
                AudioTrigger.this.setPlaybackStateActive(false);
                AudioTrigger audioTrigger4 = AudioTrigger.this;
                audioTrigger4.getHandler().removeCallbacks(audioTrigger4.mCheckStopRunnable);
                AudioTrigger.this.audioStopOrPause();
            }
        };
        this.mAlarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        if (inCondition()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, this.mTag, "audio is active");
            }
            this.mPlayStart = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackStateActive(boolean z) {
        this.mPlaybackStateActive.set(z);
        onPlaybackStateActiveChanged();
    }

    public final void audioStopOrPause() {
        if (this.mPlayStart != -1) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, this.mTag, "audio stop or pause");
            }
            this.mPlayStart = -1L;
            if (this.mDuration > 0) {
                this.mAlarmManager.cancel(this.mCountToCheckPlay);
            } else {
                getHandler().removeCallbacks(this.mCheckStartRunnable);
            }
            onTriggerChanged(getTriggerId(), false);
        }
    }

    public abstract boolean checkAudioAttributes(AudioAttributes audioAttributes);

    public boolean checkConfigIsActive(AudioPlaybackConfiguration audioPlaybackConfiguration) {
        return audioPlaybackConfiguration.isActive();
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        indentingPrintWriter.println("duration=" + this.mDuration);
        indentingPrintWriter.println("startTime=" + this.mPlayStart);
        if (this.mPlayStart != -1) {
            indentingPrintWriter.println("currentTime=" + SystemClock.elapsedRealtime());
        }
        indentingPrintWriter.println("isAudioActive=" + isAudioActive());
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void dynamicConfig(String[] strArr) {
        String str = this.mTag;
        int i = 2;
        if (strArr.length != 2) {
            Log.w(str, "dynamicConfig: args error");
            return;
        }
        try {
            this.mDuration = Integer.parseInt(strArr[1]);
            if (this.mPlayStart != -1) {
                if (!isActiveInner()) {
                    this.mBitmojiManager.onTriggerChanged(getTriggerId(), false);
                    return;
                }
                AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda0 = new AudioTrigger$$ExternalSyntheticLambda0(i);
                audioTrigger$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                AodThreadUtil.runOnWorkThread(audioTrigger$$ExternalSyntheticLambda0);
            }
        } catch (Exception e) {
            Log.e(str, "dynamicConfig: occur error", e);
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 3;
    }

    public boolean inCondition() {
        return isAudioActive();
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void init() {
        super.init();
        try {
            this.mAudioManager.registerAudioPlaybackCallback(this.mAudioPlaybackCallback, AodThreadUtil.getsWorkHandler());
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_AOD, this.mTag, "registerAudioPlaybackCallback Exception: " + e.getMessage());
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public boolean isActiveInner() {
        return this.mPlayStart != -1 && SystemClock.elapsedRealtime() - this.mPlayStart >= ((long) this.mDuration);
    }

    public boolean isAudioActive() {
        return this.mAudioManager.isMusicActive();
    }

    public void onPlaybackStateActiveChanged() {
    }

    public abstract String tagStartCountToCheckPlay();
}
