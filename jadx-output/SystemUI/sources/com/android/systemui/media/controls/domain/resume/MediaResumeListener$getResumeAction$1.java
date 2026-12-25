package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaResumeListener$getResumeAction$1 implements Runnable {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ MediaResumeListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaResumeListener mediaResumeListener = this.this$0;
        mediaResumeListener.setMediaBrowser(mediaResumeListener.mediaBrowserFactory.create(null, this.$componentName, this.this$0.currentUserId));
        ResumeMediaBrowser resumeMediaBrowser = this.this$0.mediaBrowser;
        if (resumeMediaBrowser != null) {
            Bundle bundleM = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("android.service.media.extra.RECENT", true);
            MediaBrowserFactory mediaBrowserFactory = resumeMediaBrowser.mBrowserFactory;
            ComponentName componentName = resumeMediaBrowser.mComponentName;
            ResumeMediaBrowser.AnonymousClass2 anonymousClass2 = new ResumeMediaBrowser.AnonymousClass2(resumeMediaBrowser, 1);
            mediaBrowserFactory.getClass();
            resumeMediaBrowser.connectBrowser(new MediaBrowser(mediaBrowserFactory.mContext, componentName, anonymousClass2, bundleM), "restart");
        }
    }
}
