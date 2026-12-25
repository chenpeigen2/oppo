package com.oplus.systemui.notification.mediapanel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.util.Assert;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyMediaBrowserHelper {
    private static final String BURIED_POINT_KEY = "com.spotify.music.extra.CONNECTION_POINT";
    private static final String BURIED_POINT_VALUE = "aod";
    public static final String SPOTIFY_PACKAGE_NAME = "com.spotify.music";
    private static final String TAG = "SpotifyMediaBrowserHelp";
    private final Runnable connectErrorRunnable;
    private final Runnable connectedRunnable;
    private final SpotifyMediaBrowserHelper$connectionCallback$1 connectionCallback;
    private Context context;
    private final SpotifyMediaBrowserHelper$controllerCallback$1 controllerCallback;
    private volatile MediaBrowser mediaBrowser;
    private volatile MediaController mediaController;
    private final Runnable playbackStateChangedRunnable;
    private SpotifyPluginCallBack pluginCallBack;
    public boolean requestedConnect;
    private final Runnable subscribeMediaItemsChangeRunnable;
    private final SpotifyMediaBrowserHelper$subscriptionCallback$1 subscriptionCallback;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SpotifyMediaBrowserHelper$$ExternalSyntheticLambda0());
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final CopyOnWriteArrayList<MediaBrowser.MediaItem> mediaItems = new CopyOnWriteArrayList<>();
    private String curSubscribeMediaId = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SpotifyMediaBrowserHelper getInstance() {
            return (SpotifyMediaBrowserHelper) SpotifyMediaBrowserHelper.instance$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SpotifyPluginCallBack {
        void onPlaybackStateChanged(PlaybackState playbackState);

        void onSubscribeMediaItemsChange(List<? extends MediaBrowser.MediaItem> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$getCurMediaData$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpotifyMediaBrowserHelper.this.getCurMediaData(null, null, null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$subscriptionCallback$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$controllerCallback$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$connectionCallback$1] */
    public SpotifyMediaBrowserHelper() {
        SpotifyMediaBrowserHelper$connectedRunnable$1 spotifyMediaBrowserHelper$connectedRunnable$1 = new SpotifyMediaBrowserHelper$connectedRunnable$1(0);
        spotifyMediaBrowserHelper$connectedRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectedRunnable = spotifyMediaBrowserHelper$connectedRunnable$1;
        SpotifyMediaBrowserHelper$connectedRunnable$1 spotifyMediaBrowserHelper$connectedRunnable$12 = new SpotifyMediaBrowserHelper$connectedRunnable$1(1);
        spotifyMediaBrowserHelper$connectedRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectErrorRunnable = spotifyMediaBrowserHelper$connectedRunnable$12;
        SpotifyMediaBrowserHelper$connectedRunnable$1 spotifyMediaBrowserHelper$connectedRunnable$13 = new SpotifyMediaBrowserHelper$connectedRunnable$1(3);
        spotifyMediaBrowserHelper$connectedRunnable$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.subscribeMediaItemsChangeRunnable = spotifyMediaBrowserHelper$connectedRunnable$13;
        SpotifyMediaBrowserHelper$connectedRunnable$1 spotifyMediaBrowserHelper$connectedRunnable$14 = new SpotifyMediaBrowserHelper$connectedRunnable$1(2);
        spotifyMediaBrowserHelper$connectedRunnable$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.playbackStateChangedRunnable = spotifyMediaBrowserHelper$connectedRunnable$14;
        this.subscriptionCallback = new MediaBrowser.SubscriptionCallback() { // from class: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$subscriptionCallback$1
            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(String str, List list) {
                Iterator it;
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "onChildrenLoaded begin--> list size: " + list.size());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) it2.next();
                    if (mediaItem.isBrowsable()) {
                        this.this$0.subscribe(mediaItem.getMediaId());
                    }
                    if (LogUtil.getSInternal()) {
                        MediaDescription description = mediaItem.getDescription();
                        String mediaId = mediaItem.getMediaId();
                        boolean zIsPlayable = mediaItem.isPlayable();
                        boolean zIsBrowsable = mediaItem.isBrowsable();
                        CharSequence title = description.getTitle();
                        CharSequence subtitle = description.getSubtitle();
                        CharSequence description2 = description.getDescription();
                        String mediaId2 = description.getMediaId();
                        Bundle extras = description.getExtras();
                        Bitmap iconBitmap = description.getIconBitmap();
                        Uri iconUri = description.getIconUri();
                        Uri mediaUri = description.getMediaUri();
                        it = it2;
                        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("mediaId = ", mediaId, ", playable = ", zIsPlayable, ", browsable = ");
                        sbM.append(zIsBrowsable);
                        sbM.append(", title = ");
                        sbM.append((Object) title);
                        sbM.append(", subtitle = ");
                        sbM.append((Object) subtitle);
                        sbM.append(", description = ");
                        sbM.append((Object) description2);
                        sbM.append(", itemMediaId = ");
                        sbM.append(mediaId2);
                        sbM.append(", extras = ");
                        sbM.append(extras);
                        sbM.append(" , iconBitmap = ");
                        sbM.append(iconBitmap);
                        sbM.append(", iconUri = ");
                        sbM.append(iconUri);
                        sbM.append(", mediaUri = ");
                        sbM.append(mediaUri);
                        OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "loop to log each item-->".concat(sbM.toString()));
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
                this.this$0.mediaItems.clear();
                List list2 = list;
                if (!list2.isEmpty()) {
                    this.this$0.mediaItems.addAll(list2);
                }
                SpotifyMediaBrowserHelper spotifyMediaBrowserHelper = this.this$0;
                SpotifyMediaBrowserHelper.access$runInMainThread(spotifyMediaBrowserHelper, spotifyMediaBrowserHelper.subscribeMediaItemsChangeRunnable);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str, Bundle bundle) {
                super.onError(str, bundle);
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "SubscriptionCallback -- onError() called with: parentId = [" + str + "], options = " + bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str) {
                super.onError(str);
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "SubscriptionCallback -- onError() called with: parentId = [" + str + "]");
            }
        };
        this.controllerCallback = new MediaController.Callback() { // from class: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$controllerCallback$1
            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                super.onMetadataChanged(mediaMetadata);
                String string = mediaMetadata != null ? mediaMetadata.getString("android.media.metadata.MEDIA_ID") : null;
                String string2 = mediaMetadata != null ? mediaMetadata.getString("android.media.metadata.MEDIA_URI") : null;
                String string3 = mediaMetadata != null ? mediaMetadata.getString("android.media.metadata.TITLE") : null;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("controllerCallback -- onMetadataChanged() mediaId = ", string, " mediaUri = ", string2, " title = ");
                sbM.append(string3);
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", sbM.toString());
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                super.onPlaybackStateChanged(playbackState);
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "controllerCallback -- onPlaybackStateChanged() state = " + (playbackState != null ? Integer.valueOf(playbackState.getState()) : null) + " actions = " + (playbackState != null ? Long.valueOf(playbackState.getActions()) : null) + " errorCode = " + ((Object) (playbackState != null ? playbackState.getErrorMessage() : null)));
                SpotifyMediaBrowserHelper spotifyMediaBrowserHelper = this.this$0;
                SpotifyMediaBrowserHelper.access$runInMainThread(spotifyMediaBrowserHelper, spotifyMediaBrowserHelper.playbackStateChangedRunnable);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                super.onSessionDestroyed();
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "controllerCallback -- onSessionDestroyed()");
            }
        };
        this.connectionCallback = new MediaBrowser.ConnectionCallback() { // from class: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$connectionCallback$1
            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "onConnected() called, connected");
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.connectErrorRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.connectErrorRunnable);
                }
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.playbackStateChangedRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.playbackStateChangedRunnable);
                }
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.subscribeMediaItemsChangeRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.subscribeMediaItemsChangeRunnable);
                }
                SpotifyMediaBrowserHelper spotifyMediaBrowserHelper = this.this$0;
                SpotifyMediaBrowserHelper.access$runInMainThread(spotifyMediaBrowserHelper, spotifyMediaBrowserHelper.connectedRunnable);
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                super.onConnectionFailed();
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "onConnectionFailed() called, connect failed");
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.connectedRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.connectedRunnable);
                }
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.playbackStateChangedRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.playbackStateChangedRunnable);
                }
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.subscribeMediaItemsChangeRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.subscribeMediaItemsChangeRunnable);
                }
                SpotifyMediaBrowserHelper spotifyMediaBrowserHelper = this.this$0;
                SpotifyMediaBrowserHelper.access$runInMainThread(spotifyMediaBrowserHelper, spotifyMediaBrowserHelper.connectErrorRunnable);
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                super.onConnectionSuspended();
                OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "onConnectionSuspended() called, connect suspended");
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.connectedRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.connectedRunnable);
                }
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.playbackStateChangedRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.playbackStateChangedRunnable);
                }
                if (this.this$0.mainHandler.hasCallbacks(this.this$0.subscribeMediaItemsChangeRunnable)) {
                    this.this$0.mainHandler.removeCallbacks(this.this$0.subscribeMediaItemsChangeRunnable);
                }
                SpotifyMediaBrowserHelper spotifyMediaBrowserHelper = this.this$0;
                SpotifyMediaBrowserHelper.access$runInMainThread(spotifyMediaBrowserHelper, spotifyMediaBrowserHelper.connectErrorRunnable);
            }
        };
    }

    public static final void access$onConnectError(SpotifyMediaBrowserHelper spotifyMediaBrowserHelper) {
        spotifyMediaBrowserHelper.requestDisconnectMediaService();
        SpotifyPluginCallBack spotifyPluginCallBack = spotifyMediaBrowserHelper.pluginCallBack;
        if (spotifyPluginCallBack != null) {
            OplusNotificationLogger.logAodMediaPanel("OplusAodMediaDataExtImp", "onConnectionError");
            AodMediaPromptController aodMediaPromptController = ((AodMediaPromptController$spotifyPluginCallBack$1) spotifyPluginCallBack).this$0;
            if (aodMediaPromptController.aodController == null || !aodMediaPromptController.isSpotifyActive()) {
                return;
            }
            AodMediaDataListener aodMediaDataListener = (AodMediaDataListener) aodMediaPromptController.aodMediaDataListener.get();
            if (aodMediaDataListener != null && aodMediaDataListener.hasAodMediaData()) {
                OplusNotificationLogger.logAodMediaPanel("OplusAodMediaDataExtImp", "onConnectionError: Skip for has aod media data!");
                return;
            }
            BaseAodClockLayoutController baseAodClockLayoutController = aodMediaPromptController.aodController;
            if (baseAodClockLayoutController != null) {
                baseAodClockLayoutController.unbindAodMedia();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$onConnected(com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper r11) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper.access$onConnected(com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper):void");
    }

    public static final void access$runInMainThread(SpotifyMediaBrowserHelper spotifyMediaBrowserHelper, Runnable runnable) {
        boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
        Handler handler = spotifyMediaBrowserHelper.mainHandler;
        if (zAreEqual) {
            if (handler.hasCallbacks(runnable)) {
                spotifyMediaBrowserHelper.mainHandler.removeCallbacks(runnable);
            }
            runnable.run();
        } else {
            if (handler.hasCallbacks(runnable)) {
                return;
            }
            spotifyMediaBrowserHelper.mainHandler.post(runnable);
        }
    }

    private final int getPlaybackLocation() {
        MediaController.PlaybackInfo playbackInfo;
        MediaController mediaController = this.mediaController;
        int i = 0;
        if (mediaController != null && (playbackInfo = mediaController.getPlaybackInfo()) != null && playbackInfo.getPlaybackType() == 1) {
            i = 1;
        }
        return i ^ 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void convertMediaItemsToOplusCustomActions(com.android.systemui.media.controls.shared.model.MediaButton r20) {
        /*
            r19 = this;
            r0 = r19
            if (r20 == 0) goto Laf
            com.android.systemui.media.controls.models.player.OplusMediaButtonEx r1 = r20.getMediaButtonEx()
            r2 = 0
            r1.setHasCustomAction(r2)
            com.android.systemui.media.controls.models.player.OplusMediaButtonEx r1 = r20.getMediaButtonEx()
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 4
            r3.<init>(r4)
            r5 = r2
        L17:
            r6 = 0
            if (r5 >= r4) goto L20
            r3.add(r6)
            int r5 = r5 + 1
            goto L17
        L20:
            r1.setOplusCustomActions(r3)
            java.util.concurrent.CopyOnWriteArrayList<android.media.browse.MediaBrowser$MediaItem> r1 = r0.mediaItems
            int r1 = r1.size()
            if (r4 <= r1) goto L2c
            r4 = r1
        L2c:
            if (r2 >= r4) goto Laf
            java.util.concurrent.CopyOnWriteArrayList<android.media.browse.MediaBrowser$MediaItem> r1 = r0.mediaItems
            java.lang.Object r1 = r1.get(r2)
            android.media.browse.MediaBrowser$MediaItem r1 = (android.media.browse.MediaBrowser.MediaItem) r1
            android.media.MediaDescription r3 = r1.getDescription()
            android.graphics.Bitmap r5 = r3.getIconBitmap()
            if (r5 == 0) goto L4a
            android.graphics.Bitmap r5 = r3.getIconBitmap()
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithBitmap(r5)
        L48:
            r9 = r5
            goto L5a
        L4a:
            android.net.Uri r5 = r3.getIconUri()
            if (r5 == 0) goto L59
            android.net.Uri r5 = r3.getIconUri()
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithContentUri(r5)
            goto L48
        L59:
            r9 = r6
        L5a:
            if (r9 == 0) goto Lab
            com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$convertMediaItemsToOplusCustomActions$1$action$1 r5 = new com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper$convertMediaItemsToOplusCustomActions$1$action$1
            r5.<init>()
            r5.$mediaItem = r1
            r5.this$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.CharSequence r1 = r3.getTitle()
            com.android.systemui.media.controls.models.player.OplusMediaButtonEx r7 = r20.getMediaButtonEx()
            java.util.List r7 = r7.getOplusCustomActions()
            if (r7 == 0) goto La3
            com.android.systemui.media.controls.shared.model.MediaAction r17 = new com.android.systemui.media.controls.shared.model.MediaAction
            android.content.Context r8 = r0.context
            android.graphics.drawable.Drawable r18 = com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil.getCustomActionDrawable(r9, r8)
            com.android.systemui.media.controls.models.player.OplusMediaActionEx r16 = new com.android.systemui.media.controls.models.player.OplusMediaActionEx
            android.net.Uri r11 = r3.getIconUri()
            r15 = 0
            r3 = r7
            r7 = r16
            r16 = 245(0xf5, float:3.43E-43)
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r10 = r17
            r17 = 16
            r14 = 0
            r13 = r1
            r12 = r5
            r16 = r7
            r11 = r18
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r3.add(r2, r10)
        La3:
            com.android.systemui.media.controls.models.player.OplusMediaButtonEx r1 = r20.getMediaButtonEx()
            r3 = 1
            r1.setHasCustomAction(r3)
        Lab:
            int r2 = r2 + 1
            goto L2c
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper.convertMediaItemsToOplusCustomActions(com.android.systemui.media.controls.shared.model.MediaButton):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCurMediaData(com.android.systemui.media.controls.domain.pipeline.MediaDataManager r47, com.android.systemui.media.controls.domain.pipeline.MediaDataLoader r48, com.android.systemui.media.controls.util.MediaUiEventLogger r49, kotlin.coroutines.Continuation r50) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper.getCurMediaData(com.android.systemui.media.controls.domain.pipeline.MediaDataManager, com.android.systemui.media.controls.domain.pipeline.MediaDataLoader, com.android.systemui.media.controls.util.MediaUiEventLogger, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String getKey() {
        String packageName;
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        MediaController mediaController = this.mediaController;
        if (mediaController == null || (packageName = mediaController.getPackageName()) == null) {
            packageName = "com.spotify.music";
        }
        return KeyguardLogger$$ExternalSyntheticOutline0.m("SpotifyMediaBrowserHelp|", currentUser, "|", packageName);
    }

    public final void init(Context context) {
        this.context = context;
    }

    public final void initSpotifyBrowserIfNeed() {
        ServiceInfo serviceInfo;
        Context context = this.context;
        if (context == null || this.mediaBrowser != null) {
            return;
        }
        List listQueryIntentServicesAsUser = context.getPackageManager().queryIntentServicesAsUser(new Intent("android.media.browse.MediaBrowserService"), 64, KeyguardUpdateMonitor.getCurrentUser());
        ComponentName componentName = null;
        if (!listQueryIntentServicesAsUser.isEmpty()) {
            Iterator it = listQueryIntentServicesAsUser.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ResolveInfo resolveInfo = (ResolveInfo) it.next();
                if ("com.spotify.music".equals((resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null) ? null : serviceInfo.packageName)) {
                    ServiceInfo serviceInfo2 = resolveInfo.serviceInfo;
                    componentName = new ComponentName(serviceInfo2.packageName, serviceInfo2.name);
                    break;
                }
            }
        }
        OplusNotificationLogger.logAodMediaPanel(TAG, "initSpotifyBrowserIfNeed serviceComponent = " + componentName + " userId = " + KeyguardUpdateMonitor.getCurrentUser());
        if (componentName != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.service.media.extra.SUGGESTED", true);
            bundle.putString(BURIED_POINT_KEY, BURIED_POINT_VALUE);
            this.mediaBrowser = new MediaBrowser(context, componentName, this.connectionCallback, bundle);
        }
    }

    public final boolean isConnected() {
        MediaBrowser mediaBrowser = this.mediaBrowser;
        OplusNotificationLogger.logAodMediaPanel(TAG, "isConnected:" + (mediaBrowser != null ? Boolean.valueOf(mediaBrowser.isConnected()) : null));
        MediaBrowser mediaBrowser2 = this.mediaBrowser;
        return mediaBrowser2 != null && mediaBrowser2.isConnected();
    }

    public final boolean isPaused(PlaybackState playbackState) {
        return playbackState != null && playbackState.getState() == 2;
    }

    public final void play() {
        MediaController mediaController;
        MediaController.TransportControls transportControls;
        MediaController mediaController2 = this.mediaController;
        if (!isPaused(mediaController2 != null ? mediaController2.getPlaybackState() : null) || (mediaController = this.mediaController) == null || (transportControls = mediaController.getTransportControls()) == null) {
            return;
        }
        transportControls.play();
    }

    public final synchronized boolean requestConnectMediaService(SpotifyPluginCallBack spotifyPluginCallBack) {
        Assert.isMainThread();
        if (this.requestedConnect) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "connect() called return, was requested connect");
            return false;
        }
        if (this.pluginCallBack != null) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "connect() called return, pluginCallBack in using");
            return false;
        }
        MediaBrowser mediaBrowser = this.mediaBrowser;
        if (mediaBrowser != null && mediaBrowser.isConnected()) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "connect() called return, mediaBrowser is connected");
            return false;
        }
        if (this.mainHandler.hasCallbacks(this.connectedRunnable)) {
            return false;
        }
        initSpotifyBrowserIfNeed();
        if (this.mediaBrowser == null) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "connect() called return, mediaBrowser is null");
            return false;
        }
        this.pluginCallBack = spotifyPluginCallBack;
        this.requestedConnect = true;
        MediaBrowser mediaBrowser2 = this.mediaBrowser;
        if (mediaBrowser2 != null) {
            mediaBrowser2.connect();
        }
        return true;
    }

    public final synchronized void requestDisconnectMediaService() {
        try {
            Assert.isMainThread();
            if (this.mainHandler.hasCallbacks(this.connectedRunnable)) {
                this.mainHandler.removeCallbacks(this.connectedRunnable);
            }
            if (this.mainHandler.hasCallbacks(this.connectErrorRunnable)) {
                this.mainHandler.removeCallbacks(this.connectErrorRunnable);
            }
            if (this.mainHandler.hasCallbacks(this.playbackStateChangedRunnable)) {
                this.mainHandler.removeCallbacks(this.playbackStateChangedRunnable);
            }
            if (this.mainHandler.hasCallbacks(this.subscribeMediaItemsChangeRunnable)) {
                this.mainHandler.removeCallbacks(this.subscribeMediaItemsChangeRunnable);
            }
            if (this.pluginCallBack != null) {
                this.pluginCallBack = null;
                OplusNotificationLogger.logAodMediaPanel(TAG, "disconnect() mediaBrowser");
                if (!TextUtils.isEmpty(this.curSubscribeMediaId)) {
                    MediaBrowser mediaBrowser = this.mediaBrowser;
                    if (mediaBrowser != null) {
                        String str = this.curSubscribeMediaId;
                        str.getClass();
                        mediaBrowser.unsubscribe(str);
                    }
                    this.curSubscribeMediaId = "";
                }
                MediaController mediaController = this.mediaController;
                if (mediaController != null) {
                    mediaController.unregisterCallback(this.controllerCallback);
                }
                this.mediaItems.clear();
                this.mediaController = null;
                MediaBrowser mediaBrowser2 = this.mediaBrowser;
                if (mediaBrowser2 != null) {
                    mediaBrowser2.disconnect();
                }
                this.requestedConnect = false;
                this.mediaBrowser = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void subscribe(String str) {
        if (!TextUtils.isEmpty(this.curSubscribeMediaId)) {
            MediaBrowser mediaBrowser = this.mediaBrowser;
            if (mediaBrowser != null) {
                String str2 = this.curSubscribeMediaId;
                str2.getClass();
                mediaBrowser.unsubscribe(str2);
            }
            this.curSubscribeMediaId = "";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.curSubscribeMediaId = str;
        MediaBrowser mediaBrowser2 = this.mediaBrowser;
        if (mediaBrowser2 != null) {
            str.getClass();
            mediaBrowser2.subscribe(str, this.subscriptionCallback);
        }
    }
}
