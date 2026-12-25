package com.oplus.systemui.aod.bitmoji.triggers;

import android.app.ActivityManager;
import android.media.AudioAttributes;
import android.media.AudioPlaybackConfiguration;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VideoTrigger extends AudioTrigger {
    public ActivityManager mActivityManager;
    public AtomicLong mPlayStart2;
    public AtomicBoolean mUsing;
    public ArrayList mWhitelist;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Task implements Runnable {
        public /* synthetic */ VideoTrigger this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList;
            String activeAudioPids = this.this$0.getActiveAudioPids();
            if (LogUtil.getNormalDebug()) {
                FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("activeAudioPids= ", activeAudioPids, LogUtil.TAG_AOD, this.this$0.mTag);
            }
            int i = 0;
            if (!this.this$0.mUsing.get() || activeAudioPids != null) {
                VideoTrigger videoTrigger = this.this$0;
                String str = videoTrigger.mTag;
                if (activeAudioPids == null) {
                    arrayList = null;
                } else {
                    String[] strArrSplit = activeAudioPids.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                    ArrayList arrayList2 = new ArrayList();
                    for (String str2 : strArrSplit) {
                        try {
                            arrayList2.add(Integer.valueOf(Integer.parseInt(str2)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, str, "+activePidList = " + arrayList2);
                    }
                    arrayList = new ArrayList();
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : videoTrigger.mActivityManager.getRunningAppProcesses()) {
                        if (arrayList2.contains(Integer.valueOf(runningAppProcessInfo.pid))) {
                            arrayList.add(runningAppProcessInfo.processName);
                        }
                    }
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, str, "+activeAudioAppList = " + arrayList);
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str3 = (String) obj;
                    if (TextUtils.isEmpty(str3) ? true : this.this$0.mWhitelist.contains(str3)) {
                        this.this$0.mUsing.set(true);
                    }
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, this.this$0.mTag, "onVideoChanged: not in whitelist");
                    return;
                }
                return;
            }
            this.this$0.mUsing.set(false);
            VideoTrigger videoTrigger2 = this.this$0;
            videoTrigger2.mPlayStart2.set(videoTrigger2.mUsing.get() ? SystemClock.elapsedRealtime() : -1L);
            Handler handler = this.this$0.getHandler();
            VideoTrigger$Task$$ExternalSyntheticLambda0 videoTrigger$Task$$ExternalSyntheticLambda0 = new VideoTrigger$Task$$ExternalSyntheticLambda0();
            videoTrigger$Task$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(videoTrigger$Task$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getActiveAudioPids() {
        String parameters = this.mAudioManager.getParameters("get_pid");
        if (parameters == null || parameters.length() == 0) {
            return null;
        }
        return parameters;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean checkAudioAttributes(AudioAttributes audioAttributes) {
        return audioAttributes.getContentType() == 3 && audioAttributes.getUsage() == 1;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"watching"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "watching";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "video";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "video";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean inCondition() {
        List<AudioPlaybackConfiguration> activePlaybackConfigurations = this.mAudioManager.getActivePlaybackConfigurations();
        if (activePlaybackConfigurations == null) {
            return false;
        }
        for (AudioPlaybackConfiguration audioPlaybackConfiguration : activePlaybackConfigurations) {
            if (checkAudioAttributes(audioPlaybackConfiguration.getAudioAttributes()) && audioPlaybackConfiguration.isActive()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public final boolean isActiveInner() {
        return this.mPlayStart != -1 ? SystemClock.elapsedRealtime() - this.mPlayStart >= ((long) this.mDuration) : this.mPlayStart2.get() != -1;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final void onPlaybackStateActiveChanged() {
        OplusUiOffloadThread oplusUiOffloadThread = OplusUiOffloadThread.getInstance();
        Task task = new Task();
        task.this$0 = this;
        VarHandle.storeStoreFence();
        oplusUiOffloadThread.submitOnThreadExecutor(task);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final String tagStartCountToCheckPlay() {
        return "Bitmoji#VideoTrigger";
    }
}
