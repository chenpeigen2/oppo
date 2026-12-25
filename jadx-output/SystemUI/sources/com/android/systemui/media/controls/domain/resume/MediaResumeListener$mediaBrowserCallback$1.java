package com.android.systemui.media.controls.domain.resume;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import com.android.systemui.recordissue.IssueRecordingState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaResumeListener$mediaBrowserCallback$1 extends ResumeMediaBrowser.Callback {
    public /* synthetic */ MediaResumeListener this$0;

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void addTrack(MediaDescription mediaDescription, ComponentName componentName, ResumeMediaBrowser resumeMediaBrowser) {
        MediaSession.Token token = resumeMediaBrowser.getToken();
        PendingIntent appIntent = resumeMediaBrowser.getAppIntent();
        MediaResumeListener mediaResumeListener = this.this$0;
        PackageManager packageManager = mediaResumeListener.context.getPackageManager();
        CharSequence packageName = componentName.getPackageName();
        MediaResumeListener$getResumeAction$1 mediaResumeListener$getResumeAction$1 = new MediaResumeListener$getResumeAction$1();
        mediaResumeListener$getResumeAction$1.this$0 = mediaResumeListener;
        mediaResumeListener$getResumeAction$1.$componentName = componentName;
        VarHandle.storeStoreFence();
        try {
            packageName = packageManager.getApplicationLabel(packageManager.getApplicationInfo(componentName.getPackageName(), 0));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("MediaResumeListener", "Error getting package information", e);
        }
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "Adding resume controls for " + resumeMediaBrowser.getUserId() + IssueRecordingState.TAG_TITLE_DELIMITER + mediaDescription);
        }
        MediaDataManager mediaDataManager = mediaResumeListener.mediaDataManager;
        if (mediaDataManager == null) {
            mediaDataManager = null;
        }
        int userId = resumeMediaBrowser.getUserId();
        token.getClass();
        String string = packageName.toString();
        appIntent.getClass();
        mediaDataManager.addResumptionControls(userId, mediaDescription, mediaResumeListener$getResumeAction$1, token, string, appIntent, componentName.getPackageName());
    }
}
