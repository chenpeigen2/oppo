package com.android.wm.shell.common.pip;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.UserHandle;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PipMediaController {
    private static final String ACTION_NEXT = "com.android.wm.shell.pip.NEXT";
    private static final String ACTION_PAUSE = "com.android.wm.shell.pip.PAUSE";
    private static final String ACTION_PLAY = "com.android.wm.shell.pip.PLAY";
    private static final String ACTION_PREV = "com.android.wm.shell.pip.PREV";
    public static final Companion Companion = new Companion(null);
    private static final String SYSTEMUI_PERMISSION = "com.android.systemui.permission.SELF";
    private final ArrayList<ActionListener> mActionListeners;
    private final Context mContext;
    private final HandlerExecutor mHandlerExecutor;
    private final Handler mMainHandler;
    private final BroadcastReceiver mMediaActionReceiver;
    private MediaController mMediaController;
    private final MediaSessionManager mMediaSessionManager;
    private final ArrayList<MetadataListener> mMetadataListeners;
    private final RemoteAction mNextAction;
    private final RemoteAction mPauseAction;
    private final RemoteAction mPlayAction;
    private final MediaController.Callback mPlaybackChangedListener;
    private final RemoteAction mPrevAction;
    private final MediaSessionManager.OnActiveSessionsChangedListener mSessionsChangedListener;
    private final ArrayList<TokenListener> mTokenListeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ActionListener {
        void onMediaActionsChanged(List<RemoteAction> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface MetadataListener {
        void onMediaMetadataChanged(MediaMetadata mediaMetadata);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface TokenListener {
        void onMediaSessionTokenChanged(MediaSession.Token token);
    }

    public PipMediaController(Context context, Handler handler) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mHandlerExecutor = new HandlerExecutor(handler);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.wm.shell.common.pip.PipMediaController$mMediaActionReceiver$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String action;
                if (this.this$0.mMediaController == null || (action = intent.getAction()) == null) {
                    return;
                }
                switch (action.hashCode()) {
                    case 40376596:
                        if (action.equals("com.android.wm.shell.pip.NEXT")) {
                            MediaController mediaController = this.this$0.mMediaController;
                            mediaController.getClass();
                            mediaController.getTransportControls().skipToNext();
                            break;
                        }
                        break;
                    case 40442197:
                        if (action.equals("com.android.wm.shell.pip.PLAY")) {
                            MediaController mediaController2 = this.this$0.mMediaController;
                            mediaController2.getClass();
                            mediaController2.getTransportControls().play();
                            break;
                        }
                        break;
                    case 40448084:
                        if (action.equals("com.android.wm.shell.pip.PREV")) {
                            MediaController mediaController3 = this.this$0.mMediaController;
                            mediaController3.getClass();
                            mediaController3.getTransportControls().skipToPrevious();
                            break;
                        }
                        break;
                    case 1253399509:
                        if (action.equals("com.android.wm.shell.pip.PAUSE")) {
                            MediaController mediaController4 = this.this$0.mMediaController;
                            mediaController4.getClass();
                            mediaController4.getTransportControls().pause();
                            break;
                        }
                        break;
                }
            }
        };
        this.mMediaActionReceiver = broadcastReceiver;
        this.mPlaybackChangedListener = new MediaController.Callback() { // from class: com.android.wm.shell.common.pip.PipMediaController$mPlaybackChangedListener$1
            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                this.this$0.notifyMetadataChanged(mediaMetadata);
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                this.this$0.notifyActionsChanged();
            }
        };
        this.mSessionsChangedListener = new MediaSessionManager.OnActiveSessionsChangedListener() { // from class: com.android.wm.shell.common.pip.PipMediaController$mSessionsChangedListener$1
            @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
            public final void onActiveSessionsChanged(List<MediaController> list) {
                this.this$0.resolveActiveMediaController(list);
            }
        };
        this.mActionListeners = new ArrayList<>();
        this.mMetadataListeners = new ArrayList<>();
        this.mTokenListeners = new ArrayList<>();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_PLAY);
        intentFilter.addAction(ACTION_PAUSE);
        intentFilter.addAction(ACTION_NEXT);
        intentFilter.addAction(ACTION_PREV);
        context.registerReceiverForAllUsers(broadcastReceiver, intentFilter, "com.android.systemui.permission.SELF", handler, 2);
        this.mPauseAction = getDefaultRemoteAction(R.string.pip_pause, R.drawable.pip_ic_pause_white, ACTION_PAUSE);
        this.mPlayAction = getDefaultRemoteAction(R.string.pip_play, R.drawable.pip_ic_play_arrow_white, ACTION_PLAY);
        this.mNextAction = getDefaultRemoteAction(R.string.pip_skip_to_next, R.drawable.pip_ic_skip_next_white, ACTION_NEXT);
        this.mPrevAction = getDefaultRemoteAction(R.string.pip_skip_to_prev, R.drawable.pip_ic_skip_previous_white, ACTION_PREV);
        this.mMediaSessionManager = (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
    }

    private final RemoteAction getDefaultRemoteAction(int i, int i2, String str) {
        String string = this.mContext.getString(i);
        Intent intent = new Intent(str);
        intent.setPackage(this.mContext.getPackageName());
        return new RemoteAction(Icon.createWithResource(this.mContext, i2), string, string, PendingIntent.getBroadcast(this.mContext, 0, intent, 201326592));
    }

    private final List<RemoteAction> getMediaActions() {
        MediaController mediaController = this.mMediaController;
        if (mediaController == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        mediaController.getClass();
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        boolean zIsActive = playbackState.isActive();
        long actions = playbackState.getActions();
        this.mPrevAction.setEnabled((16 & actions) != 0);
        arrayList.add(this.mPrevAction);
        if (!zIsActive && (4 & actions) != 0) {
            arrayList.add(this.mPlayAction);
        } else if (zIsActive && (2 & actions) != 0) {
            arrayList.add(this.mPauseAction);
        }
        this.mNextAction.setEnabled((actions & 32) != 0);
        arrayList.add(this.mNextAction);
        return arrayList;
    }

    private final MediaMetadata getMediaMetadata() {
        MediaController mediaController = this.mMediaController;
        if (mediaController == null) {
            return null;
        }
        mediaController.getClass();
        return mediaController.getMetadata();
    }

    private final MediaSession.Token getToken() {
        MediaController mediaController = this.mMediaController;
        if (mediaController == null) {
            return null;
        }
        mediaController.getClass();
        return mediaController.getSessionToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyActionsChanged() {
        if (this.mActionListeners.isEmpty()) {
            return;
        }
        final List<RemoteAction> mediaActions = getMediaActions();
        this.mActionListeners.forEach(new Consumer() { // from class: com.android.wm.shell.common.pip.PipMediaController.notifyActionsChanged.1
            @Override // java.util.function.Consumer
            public final void accept(ActionListener actionListener) {
                actionListener.onMediaActionsChanged(mediaActions);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyMetadataChanged(final MediaMetadata mediaMetadata) {
        if (this.mMetadataListeners.isEmpty()) {
            return;
        }
        this.mMetadataListeners.forEach(new Consumer() { // from class: com.android.wm.shell.common.pip.PipMediaController.notifyMetadataChanged.1
            @Override // java.util.function.Consumer
            public final void accept(MetadataListener metadataListener) {
                metadataListener.onMediaMetadataChanged(mediaMetadata);
            }
        });
    }

    private final void notifyTokenChanged(final MediaSession.Token token) {
        if (this.mTokenListeners.isEmpty()) {
            return;
        }
        this.mTokenListeners.forEach(new Consumer() { // from class: com.android.wm.shell.common.pip.PipMediaController.notifyTokenChanged.1
            @Override // java.util.function.Consumer
            public final void accept(TokenListener tokenListener) {
                tokenListener.onMediaSessionTokenChanged(token);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveActiveMediaController(List<MediaController> list) {
        ComponentName componentName;
        if (list != null && (componentName = (ComponentName) PipUtils.getTopPipActivity(this.mContext).first) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                MediaController mediaController = list.get(i);
                if (Intrinsics.areEqual(mediaController.getPackageName(), componentName.getPackageName())) {
                    setActiveMediaController(mediaController);
                    return;
                }
            }
        }
        setActiveMediaController(null);
    }

    private final void setActiveMediaController(MediaController mediaController) {
        if (Intrinsics.areEqual(mediaController, this.mMediaController)) {
            return;
        }
        MediaController mediaController2 = this.mMediaController;
        if (mediaController2 != null) {
            mediaController2.getClass();
            mediaController2.unregisterCallback(this.mPlaybackChangedListener);
        }
        this.mMediaController = mediaController;
        if (mediaController != null) {
            mediaController.registerCallback(this.mPlaybackChangedListener, this.mMainHandler);
        }
        notifyActionsChanged();
        notifyMetadataChanged(getMediaMetadata());
        notifyTokenChanged(getToken());
    }

    public final void addActionListener(ActionListener actionListener) {
        if (this.mActionListeners.contains(actionListener)) {
            return;
        }
        this.mActionListeners.add(actionListener);
        actionListener.onMediaActionsChanged(getMediaActions());
    }

    public final void addMetadataListener(MetadataListener metadataListener) {
        if (this.mMetadataListeners.contains(metadataListener)) {
            return;
        }
        this.mMetadataListeners.add(metadataListener);
        metadataListener.onMediaMetadataChanged(getMediaMetadata());
    }

    public final void addTokenListener(TokenListener tokenListener) {
        if (this.mTokenListeners.contains(tokenListener)) {
            return;
        }
        this.mTokenListeners.add(tokenListener);
        tokenListener.onMediaSessionTokenChanged(getToken());
    }

    public final boolean hasActiveMediaSession() {
        return this.mMediaController != null;
    }

    public final void onActivityPinned() {
        MediaSessionManager mediaSessionManager = this.mMediaSessionManager;
        mediaSessionManager.getClass();
        resolveActiveMediaController(mediaSessionManager.getActiveSessionsForUser(null, UserHandle.CURRENT));
    }

    public final void registerSessionListenerForCurrentUser() {
        MediaSessionManager mediaSessionManager = this.mMediaSessionManager;
        mediaSessionManager.getClass();
        mediaSessionManager.removeOnActiveSessionsChangedListener(this.mSessionsChangedListener);
        this.mMediaSessionManager.addOnActiveSessionsChangedListener(null, UserHandle.CURRENT, this.mHandlerExecutor, this.mSessionsChangedListener);
    }

    public final void removeActionListener(ActionListener actionListener) {
        actionListener.onMediaActionsChanged(CollectionsKt__CollectionsKt.emptyList());
        this.mActionListeners.remove(actionListener);
    }

    public final void removeMetadataListener(MetadataListener metadataListener) {
        metadataListener.onMediaMetadataChanged(null);
        this.mMetadataListeners.remove(metadataListener);
    }

    public final void removeTokenListener(TokenListener tokenListener) {
        tokenListener.onMediaSessionTokenChanged(null);
        this.mTokenListeners.remove(tokenListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
