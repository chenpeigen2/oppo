package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import com.android.settingslib.media.SuggestedDeviceState;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceManager$Entry$stop$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager.Entry this$0;
    public /* synthetic */ Object this$1;

    public /* synthetic */ MediaDeviceManager$Entry$stop$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController.PlaybackInfo playbackInfo;
        MediaController.PlaybackInfo playbackInfo2;
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager.Entry entry = this.this$0;
                if (entry.started) {
                    entry.started = false;
                    MediaController controller = entry.getController();
                    if (controller != null) {
                        controller.unregisterCallback(this.this$0);
                    }
                    this.this$0.getLocalMediaManager().unregisterCallback(this.this$0);
                    this.this$0.getSuggestedDeviceManager().removeListener(this.this$0);
                    this.this$0.getSuggestedDeviceManager().cancelAllRequests();
                    this.this$0.getMuteAwaitConnectionManager().stopListening();
                    ((MediaDeviceManager) this.this$1).configurationController.removeCallback(this.this$0.configListener);
                    break;
                }
                break;
            case 1:
                Executor executor = ((MediaDeviceManager) this.this$1).bgExecutor;
                MediaDeviceManager.Entry entry2 = this.this$0;
                MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(3);
                mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = entry2;
                VarHandle.storeStoreFence();
                executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
                break;
            case 2:
                MediaDeviceManager.access$processMediaDeviceAndSuggestionData((MediaDeviceManager) this.this$1, this.this$0.getKey(), this.this$0.getOldKey(), this.this$0.current, this.this$0.suggestionData);
                break;
            case 3:
                MediaDeviceManager.Entry entry3 = this.this$0;
                if (!entry3.started) {
                    entry3.getLocalMediaManager().registerCallback(this.this$0);
                    this.this$0.getMuteAwaitConnectionManager().startListening();
                    MediaDeviceManager.Entry entry4 = this.this$0;
                    MediaController controller2 = entry4.getController();
                    entry4.playbackType = (controller2 == null || (playbackInfo2 = controller2.getPlaybackInfo()) == null) ? 0 : playbackInfo2.getPlaybackType();
                    MediaDeviceManager.Entry entry5 = this.this$0;
                    MediaController controller3 = entry5.getController();
                    entry5.playbackVolumeControlId = (controller3 == null || (playbackInfo = controller3.getPlaybackInfo()) == null) ? null : playbackInfo.getVolumeControlId();
                    MediaController controller4 = this.this$0.getController();
                    if (controller4 != null) {
                        controller4.registerCallback(this.this$0);
                    }
                    this.this$0.updateCurrent(false);
                    MediaDeviceManager.Entry entry6 = this.this$0;
                    if (entry6.isResumption) {
                        entry6.updateSuggestion(null, false);
                    } else {
                        entry6.getSuggestedDeviceManager().addListener(this.this$0);
                        MediaDeviceManager.Entry entry7 = this.this$0;
                        entry7.updateSuggestion(entry7.getSuggestedDeviceManager().getSuggestedDevice(), false);
                    }
                    Executor executor2 = ((MediaDeviceManager) this.this$1).fgExecutor;
                    MediaDeviceManager mediaDeviceManager = (MediaDeviceManager) this.this$1;
                    MediaDeviceManager.Entry entry8 = this.this$0;
                    MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(2);
                    mediaDeviceManager$Entry$stop$1.this$1 = mediaDeviceManager;
                    mediaDeviceManager$Entry$stop$1.this$0 = entry8;
                    VarHandle.storeStoreFence();
                    executor2.execute(mediaDeviceManager$Entry$stop$1);
                    this.this$0.started = true;
                    ((MediaDeviceManager) this.this$1).configurationController.addCallback(this.this$0.configListener);
                    break;
                }
                break;
            default:
                MediaDeviceManager.Entry entry9 = this.this$0;
                SuggestedDeviceState suggestedDeviceState = (SuggestedDeviceState) this.this$1;
                int i = MediaDeviceManager.Entry.$r8$clinit;
                entry9.updateSuggestion(suggestedDeviceState, true);
                break;
        }
    }
}
