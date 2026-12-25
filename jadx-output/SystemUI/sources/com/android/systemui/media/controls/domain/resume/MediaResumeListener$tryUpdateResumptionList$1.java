package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.media.MediaDescription;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaResumeListener$tryUpdateResumptionList$1 extends ResumeMediaBrowser.Callback {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ String $key;
    public /* synthetic */ MediaResumeListener this$0;

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void addTrack(MediaDescription mediaDescription, ComponentName componentName, ResumeMediaBrowser resumeMediaBrowser) {
        MediaResumeListener mediaResumeListener = this.this$0;
        ComponentName componentName2 = this.$componentName;
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "Can get resumable media for " + resumeMediaBrowser.getUserId() + " from " + componentName2);
        }
        MediaDataManager mediaDataManager = mediaResumeListener.mediaDataManager;
        if (mediaDataManager == null) {
            mediaDataManager = null;
        }
        String str = this.$key;
        ComponentName componentName3 = this.$componentName;
        MediaResumeListener$getResumeAction$1 mediaResumeListener$getResumeAction$1 = new MediaResumeListener$getResumeAction$1();
        mediaResumeListener$getResumeAction$1.this$0 = mediaResumeListener;
        mediaResumeListener$getResumeAction$1.$componentName = componentName3;
        VarHandle.storeStoreFence();
        mediaDataManager.setResumeAction(str, mediaResumeListener$getResumeAction$1);
        MediaResumeListener.access$updateResumptionList(mediaResumeListener, this.$componentName);
        mediaResumeListener.setMediaBrowser(null);
    }

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void onConnected() {
        ComponentName componentName = this.$componentName;
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "Connected to " + componentName);
        }
    }

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void onError() {
        Log.e("MediaResumeListener", "Cannot resume with " + this.$componentName);
        this.this$0.setMediaBrowser(null);
    }
}
