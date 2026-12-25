package com.android.systemui.media.controls.domain.resume;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResumeMediaBrowser {
    public MediaBrowserFactory mBrowserFactory;
    public Callback mCallback;
    public ComponentName mComponentName;
    public AnonymousClass2 mConnectionCallback;
    public Context mContext;
    public ResumeMediaBrowserLogger mLogger;
    public MediaBrowser mMediaBrowser;
    public MediaController mMediaController;
    public SessionDestroyCallback mMediaControllerCallback;
    public AnonymousClass1 mSubscriptionCallback;
    public int mUserId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser$2, reason: invalid class name */
    public final class AnonymousClass2 extends MediaBrowser.ConnectionCallback {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ResumeMediaBrowser this$0;

        public /* synthetic */ AnonymousClass2(ResumeMediaBrowser resumeMediaBrowser, int i) {
            this.$r8$classId = i;
            this.this$0 = resumeMediaBrowser;
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnected() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ResumeMediaBrowser", "Service connected for " + this.this$0.mComponentName);
                    this.this$0.updateMediaController();
                    if (this.this$0.isBrowserConnected()) {
                        String root = this.this$0.mMediaBrowser.getRoot();
                        if (!TextUtils.isEmpty(root)) {
                            Callback callback = this.this$0.mCallback;
                            if (callback != null) {
                                callback.onConnected();
                            }
                            ResumeMediaBrowser resumeMediaBrowser = this.this$0;
                            MediaBrowser mediaBrowser = resumeMediaBrowser.mMediaBrowser;
                            if (mediaBrowser != null) {
                                mediaBrowser.subscribe(root, resumeMediaBrowser.mSubscriptionCallback);
                                break;
                            }
                        }
                    }
                    Callback callback2 = this.this$0.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                    this.this$0.disconnect();
                    break;
                default:
                    Log.d("ResumeMediaBrowser", "Connected for restart " + this.this$0.mMediaBrowser.isConnected());
                    this.this$0.updateMediaController();
                    boolean zIsBrowserConnected = this.this$0.isBrowserConnected();
                    ResumeMediaBrowser resumeMediaBrowser2 = this.this$0;
                    if (!zIsBrowserConnected) {
                        Callback callback3 = resumeMediaBrowser2.mCallback;
                        if (callback3 != null) {
                            callback3.onError();
                        }
                        this.this$0.disconnect();
                        break;
                    } else {
                        MediaController mediaControllerCreateMediaController = this.this$0.createMediaController(resumeMediaBrowser2.mMediaBrowser.getSessionToken());
                        mediaControllerCreateMediaController.getTransportControls().prepare();
                        mediaControllerCreateMediaController.getTransportControls().play();
                        Callback callback4 = this.this$0.mCallback;
                        if (callback4 != null) {
                            callback4.onConnected();
                            break;
                        }
                    }
                    break;
            }
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnectionFailed() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ResumeMediaBrowser", "Connection failed for " + this.this$0.mComponentName);
                    Callback callback = this.this$0.mCallback;
                    if (callback != null) {
                        callback.onError();
                    }
                    this.this$0.disconnect();
                    break;
                default:
                    Callback callback2 = this.this$0.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                    this.this$0.disconnect();
                    break;
            }
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnectionSuspended() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ResumeMediaBrowser", "Connection suspended for " + this.this$0.mComponentName);
                    Callback callback = this.this$0.mCallback;
                    if (callback != null) {
                        callback.onError();
                    }
                    this.this$0.disconnect();
                    break;
                default:
                    Callback callback2 = this.this$0.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                    this.this$0.disconnect();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class Callback {
        public abstract void addTrack(MediaDescription mediaDescription, ComponentName componentName, ResumeMediaBrowser resumeMediaBrowser);

        public void onConnected() {
        }

        public void onError() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SessionDestroyCallback extends MediaController.Callback {
        public SessionDestroyCallback() {
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            ResumeMediaBrowser resumeMediaBrowser = ResumeMediaBrowser.this;
            resumeMediaBrowser.mLogger.logSessionDestroyed(resumeMediaBrowser.isBrowserConnected(), ResumeMediaBrowser.this.mComponentName);
            ResumeMediaBrowser.this.disconnect();
        }
    }

    public final void connectBrowser(MediaBrowser mediaBrowser, String str) {
        this.mLogger.logConnection(this.mComponentName, str);
        disconnect();
        this.mMediaBrowser = mediaBrowser;
        mediaBrowser.connect();
        updateMediaController();
    }

    @VisibleForTesting
    public MediaController createMediaController(MediaSession.Token token) {
        return new MediaController(this.mContext, token);
    }

    public final void disconnect() {
        if (this.mMediaBrowser != null) {
            this.mLogger.logDisconnect(this.mComponentName);
            this.mMediaBrowser.disconnect();
        }
        this.mMediaBrowser = null;
        updateMediaController();
    }

    public PendingIntent getAppIntent() {
        return PendingIntent.getActivity(this.mContext, 0, this.mContext.getPackageManager().getLaunchIntentForPackage(this.mComponentName.getPackageName()), 67108864);
    }

    public MediaSession.Token getToken() {
        if (isBrowserConnected()) {
            return this.mMediaBrowser.getSessionToken();
        }
        return null;
    }

    public int getUserId() {
        return this.mUserId;
    }

    public final boolean isBrowserConnected() {
        MediaBrowser mediaBrowser = this.mMediaBrowser;
        return mediaBrowser != null && mediaBrowser.isConnected();
    }

    public final void updateMediaController() {
        SessionDestroyCallback sessionDestroyCallback = this.mMediaControllerCallback;
        MediaController mediaController = this.mMediaController;
        MediaSession.Token sessionToken = mediaController != null ? mediaController.getSessionToken() : null;
        MediaSession.Token token = getToken();
        if (sessionToken == null && token == null) {
            return;
        }
        if (sessionToken == null || !sessionToken.equals(token)) {
            MediaController mediaController2 = this.mMediaController;
            if (mediaController2 != null) {
                mediaController2.unregisterCallback(sessionDestroyCallback);
            }
            if (token == null) {
                this.mMediaController = null;
                return;
            }
            MediaController mediaControllerCreateMediaController = createMediaController(token);
            this.mMediaController = mediaControllerCreateMediaController;
            mediaControllerCreateMediaController.registerCallback(sessionDestroyCallback);
        }
    }
}
