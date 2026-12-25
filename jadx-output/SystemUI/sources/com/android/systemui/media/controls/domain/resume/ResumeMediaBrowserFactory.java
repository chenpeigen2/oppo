package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.SessionDestroyCallback;
import com.android.systemui.recordissue.IssueRecordingState;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ResumeMediaBrowserFactory {
    public final MediaBrowserFactory mBrowserFactory;
    public final Context mContext;
    public final ResumeMediaBrowserLogger mLogger;

    public ResumeMediaBrowserFactory(Context context, MediaBrowserFactory mediaBrowserFactory, ResumeMediaBrowserLogger resumeMediaBrowserLogger) {
        this.mContext = context;
        this.mBrowserFactory = mediaBrowserFactory;
        this.mLogger = resumeMediaBrowserLogger;
    }

    public final ResumeMediaBrowser create(ResumeMediaBrowser.Callback callback, ComponentName componentName, int i) {
        Context context = this.mContext;
        ResumeMediaBrowser resumeMediaBrowser = new ResumeMediaBrowser();
        resumeMediaBrowser.mMediaControllerCallback = resumeMediaBrowser.new SessionDestroyCallback();
        resumeMediaBrowser.mSubscriptionCallback = new MediaBrowser.SubscriptionCallback() { // from class: com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.1
            public AnonymousClass1() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(String str, List list) {
                ResumeMediaBrowser resumeMediaBrowser2;
                MediaBrowser mediaBrowser;
                if (list.size() == 0) {
                    Log.d("ResumeMediaBrowser", "No children found for " + ResumeMediaBrowser.this.mComponentName);
                    Callback callback2 = ResumeMediaBrowser.this.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                } else {
                    MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) list.get(0);
                    MediaDescription description = mediaItem.getDescription();
                    if (!mediaItem.isPlayable() || (mediaBrowser = (resumeMediaBrowser2 = ResumeMediaBrowser.this).mMediaBrowser) == null) {
                        Log.d("ResumeMediaBrowser", "Child found but not playable for " + ResumeMediaBrowser.this.mComponentName);
                        Callback callback3 = ResumeMediaBrowser.this.mCallback;
                        if (callback3 != null) {
                            callback3.onError();
                        }
                    } else {
                        Callback callback4 = resumeMediaBrowser2.mCallback;
                        if (callback4 != null) {
                            callback4.addTrack(description, mediaBrowser.getServiceComponent(), ResumeMediaBrowser.this);
                        }
                    }
                }
                ResumeMediaBrowser.this.disconnect();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str, Bundle bundle) {
                Log.d("ResumeMediaBrowser", "Subscribe error for " + ResumeMediaBrowser.this.mComponentName + IssueRecordingState.TAG_TITLE_DELIMITER + str + ", options: " + bundle);
                Callback callback2 = ResumeMediaBrowser.this.mCallback;
                if (callback2 != null) {
                    callback2.onError();
                }
                ResumeMediaBrowser.this.disconnect();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str) {
                Log.d("ResumeMediaBrowser", "Subscribe error for " + ResumeMediaBrowser.this.mComponentName + IssueRecordingState.TAG_TITLE_DELIMITER + str);
                Callback callback2 = ResumeMediaBrowser.this.mCallback;
                if (callback2 != null) {
                    callback2.onError();
                }
                ResumeMediaBrowser.this.disconnect();
            }
        };
        resumeMediaBrowser.mConnectionCallback = new ResumeMediaBrowser.AnonymousClass2(resumeMediaBrowser, 0);
        resumeMediaBrowser.mContext = context;
        resumeMediaBrowser.mCallback = callback;
        resumeMediaBrowser.mComponentName = componentName;
        resumeMediaBrowser.mBrowserFactory = this.mBrowserFactory;
        resumeMediaBrowser.mLogger = this.mLogger;
        resumeMediaBrowser.mUserId = i;
        VarHandle.storeStoreFence();
        return resumeMediaBrowser;
    }
}
