package com.android.systemui.media;

import android.annotation.Nullable;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaMetadataUtils;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.OplusNotificationMediaManagerExt;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMediaManager implements Dumpable {
    public static final HashSet CONNECTING_MEDIA_STATES;
    public static final HashSet PAUSED_MEDIA_STATES;
    public final Executor mBackgroundExecutor;
    public final Context mContext;
    public final Handler mHandler;
    public MediaController mMediaController;
    public final MediaDataManager mMediaDataManager;
    public MediaMetadata mMediaMetadata;
    public String mMediaNotificationKey;
    public final MediaSessionManager mMediaSessionManager;
    public final NotifCollection mNotifCollection;
    public final NotifPipeline mNotifPipeline;
    public final NotificationVisibilityProvider mVisibilityProvider;
    public final MediaController.Callback mMediaListener = new AnonymousClass1();
    public final ArrayList mMediaListeners = new ArrayList();
    public OplusNotificationMediaManagerExt mOplusNotificationMediaManagerExt = (OplusNotificationMediaManagerExt) DependencyEx.sDependency.getDependency(OplusNotificationMediaManagerExt.class);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.NotificationMediaManager$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 extends MediaController.Callback {
        public AnonymousClass1() {
        }

        @Override // android.media.session.MediaController.Callback
        public final void onMetadataChanged(MediaMetadata mediaMetadata) {
            super.onMetadataChanged(mediaMetadata);
            Executor executor = NotificationMediaManager.this.mBackgroundExecutor;
            NotificationMediaManager$$ExternalSyntheticLambda3 notificationMediaManager$$ExternalSyntheticLambda3 = new NotificationMediaManager$$ExternalSyntheticLambda3(2);
            notificationMediaManager$$ExternalSyntheticLambda3.f$0 = this;
            notificationMediaManager$$ExternalSyntheticLambda3.f$1 = mediaMetadata;
            VarHandle.storeStoreFence();
            executor.execute(notificationMediaManager$$ExternalSyntheticLambda3);
            NotificationMediaManager.this.dispatchUpdateMediaMetaData();
        }

        @Override // android.media.session.MediaController.Callback
        public final void onPlaybackStateChanged(PlaybackState playbackState) {
            super.onPlaybackStateChanged(playbackState);
            if (playbackState != null) {
                int state = playbackState.getState();
                if (state == 1 || state == 7 || state == 0) {
                    NotificationMediaManager.this.clearCurrentMediaNotification();
                }
                boolean zIsOplusLogic = NotificationMediaManager.this.mOplusNotificationMediaManagerExt.isOplusLogic();
                NotificationMediaManager notificationMediaManager = NotificationMediaManager.this;
                if (zIsOplusLogic) {
                    notificationMediaManager.mOplusNotificationMediaManagerExt.findAndUpdateMediaNotifications(notificationMediaManager.mMediaListeners, playbackState);
                } else {
                    notificationMediaManager.findAndUpdateMediaNotifications();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.NotificationMediaManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements NotifCollectionListener {
        public /* synthetic */ NotificationMediaManager this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryAdded(NotificationEntry notificationEntry) {
            this.this$0.mMediaDataManager.onNotificationAdded(notificationEntry.getKey(), notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryBind(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
            NotificationMediaManager notificationMediaManager = this.this$0;
            if (notificationMediaManager.mOplusNotificationMediaManagerExt.isOplusLogic()) {
                notificationMediaManager.mOplusNotificationMediaManagerExt.findAndUpdateMediaNotifications(notificationEntry, notificationMediaManager.mMediaListeners);
            } else {
                notificationMediaManager.findAndUpdateMediaNotifications();
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            NotificationMediaManager.m6083$$Nest$mremoveEntry(this.this$0, notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            NotificationMediaManager.m6083$$Nest$mremoveEntry(this.this$0, notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            this.this$0.mMediaDataManager.onNotificationAdded(notificationEntry.getKey(), notificationEntry);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.NotificationMediaManager$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements MediaDataManager.Listener {
        public /* synthetic */ NotificationMediaManager this$0;

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
            super.onCurrentActiveMediaChanged(str, mediaData);
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public final void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public final void onMediaDataRemoved(String str, boolean z) {
            if (!z) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Not dismissing ", str, " because it was removed by the system", "NotificationMediaManager");
                return;
            }
            Stream<NotificationEntry> stream = this.this$0.mNotifPipeline.getAllNotifs().stream();
            NotificationMediaManager$3$$ExternalSyntheticLambda0 notificationMediaManager$3$$ExternalSyntheticLambda0 = new NotificationMediaManager$3$$ExternalSyntheticLambda0();
            notificationMediaManager$3$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            Optional<NotificationEntry> optionalFindAny = stream.filter(notificationMediaManager$3$$ExternalSyntheticLambda0).findAny();
            NotificationMediaManager$3$$ExternalSyntheticLambda1 notificationMediaManager$3$$ExternalSyntheticLambda1 = new NotificationMediaManager$3$$ExternalSyntheticLambda1();
            notificationMediaManager$3$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            optionalFindAny.ifPresent(notificationMediaManager$3$$ExternalSyntheticLambda1);
        }
    }

    /* renamed from: -$$Nest$mremoveEntry, reason: not valid java name */
    public static void m6083$$Nest$mremoveEntry(NotificationMediaManager notificationMediaManager, NotificationEntry notificationEntry) {
        if (notificationEntry.getKey().equals(notificationMediaManager.mMediaNotificationKey)) {
            notificationMediaManager.clearCurrentMediaNotification();
            notificationMediaManager.dispatchUpdateMediaMetaData();
        }
        notificationMediaManager.mMediaDataManager.onNotificationRemoved(notificationEntry.getKey());
    }

    static {
        HashSet hashSet = new HashSet();
        PAUSED_MEDIA_STATES = hashSet;
        HashSet hashSet2 = new HashSet();
        CONNECTING_MEDIA_STATES = hashSet2;
        hashSet.add(0);
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(7);
        hashSet2.add(8);
        hashSet2.add(6);
    }

    public NotificationMediaManager(Context context, NotificationVisibilityProvider notificationVisibilityProvider, NotifPipeline notifPipeline, NotifCollection notifCollection, MediaDataManager mediaDataManager, DumpManager dumpManager, Executor executor, Handler handler) {
        this.mContext = context;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mMediaDataManager = mediaDataManager;
        this.mNotifPipeline = notifPipeline;
        this.mNotifCollection = notifCollection;
        this.mBackgroundExecutor = executor;
        this.mHandler = handler;
        this.mMediaSessionManager = (MediaSessionManager) context.getSystemService("media_session");
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        mediaDataManager.addListener(anonymousClass3);
        dumpManager.registerDumpable(this);
    }

    public static boolean isPlayingState(int i) {
        return (PAUSED_MEDIA_STATES.contains(Integer.valueOf(i)) || CONNECTING_MEDIA_STATES.contains(Integer.valueOf(i))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaMetadata(MediaMetadata mediaMetadata) {
        this.mMediaMetadata = MediaMetadataUtils.copyWithoutArtworkBitmaps(mediaMetadata);
    }

    public final void clearCurrentMediaNotification() {
        Executor executor = this.mBackgroundExecutor;
        NotificationMediaManager$$ExternalSyntheticLambda2 notificationMediaManager$$ExternalSyntheticLambda2 = new NotificationMediaManager$$ExternalSyntheticLambda2();
        notificationMediaManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(notificationMediaManager$$ExternalSyntheticLambda2);
    }

    public final void clearCurrentMediaNotificationSession() {
        this.mMediaMetadata = null;
        MediaController mediaController = this.mMediaController;
        if (mediaController != null) {
            mediaController.unregisterCallback(this.mMediaListener);
        }
        this.mMediaController = null;
        this.mOplusNotificationMediaManagerExt.setPlaybackState(null);
    }

    public final void dispatchUpdateMediaMetaData() {
        ArrayList arrayList = new ArrayList(this.mMediaListeners);
        Executor executor = this.mBackgroundExecutor;
        NotificationMediaManager$$ExternalSyntheticLambda3 notificationMediaManager$$ExternalSyntheticLambda3 = new NotificationMediaManager$$ExternalSyntheticLambda3(0);
        notificationMediaManager$$ExternalSyntheticLambda3.f$0 = this;
        notificationMediaManager$$ExternalSyntheticLambda3.f$1 = arrayList;
        VarHandle.storeStoreFence();
        executor.execute(notificationMediaManager$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("mMediaSessionManager=");
        printWriter.println(this.mMediaSessionManager);
        printWriter.print("    mMediaNotificationKey=");
        printWriter.println(this.mMediaNotificationKey);
        printWriter.print("    mMediaController=");
        printWriter.print(this.mMediaController);
        if (this.mMediaController != null) {
            printWriter.print(" state=" + this.mMediaController.getPlaybackState());
        }
        printWriter.println();
        printWriter.print("    mMediaMetadata=");
        printWriter.print(this.mMediaMetadata);
        if (this.mMediaMetadata != null) {
            printWriter.print(" title=" + ((Object) this.mMediaMetadata.getText("android.media.metadata.TITLE")));
        }
        printWriter.println();
        OplusNotificationMediaManagerExt oplusNotificationMediaManagerExt = this.mOplusNotificationMediaManagerExt;
        if (oplusNotificationMediaManagerExt != null) {
            oplusNotificationMediaManagerExt.dump(printWriter);
        }
    }

    public final void findAndUpdateMediaNotifications() {
        Collection<NotificationEntry> allNotifs = this.mNotifPipeline.getAllNotifs();
        ArrayList arrayList = new ArrayList();
        Iterator<NotificationEntry> it = allNotifs.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSbn());
        }
        Executor executor = this.mBackgroundExecutor;
        NotificationMediaManager$$ExternalSyntheticLambda3 notificationMediaManager$$ExternalSyntheticLambda3 = new NotificationMediaManager$$ExternalSyntheticLambda3(1);
        notificationMediaManager$$ExternalSyntheticLambda3.f$0 = this;
        notificationMediaManager$$ExternalSyntheticLambda3.f$1 = arrayList;
        VarHandle.storeStoreFence();
        executor.execute(notificationMediaManager$$ExternalSyntheticLambda3);
        dispatchUpdateMediaMetaData();
    }

    public Icon getMediaIcon() {
        String str = this.mMediaNotificationKey;
        if (str == null) {
            return null;
        }
        final int i = 0;
        Optional map = Optional.ofNullable(this.mNotifPipeline.getEntry(str)).map(new Function() { // from class: com.android.systemui.media.NotificationMediaManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                switch (i) {
                    case 0:
                        return ((NotificationEntry) obj).getIcons().getShelfIcon();
                    default:
                        return ((StatusBarIconView) obj).getSourceIcon();
                }
            }
        });
        final int i2 = 1;
        return (Icon) map.map(new Function() { // from class: com.android.systemui.media.NotificationMediaManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                switch (i2) {
                    case 0:
                        return ((NotificationEntry) obj).getIcons().getShelfIcon();
                    default:
                        return ((StatusBarIconView) obj).getSourceIcon();
                }
            }
        }).orElse(null);
    }

    public MediaMetadata getMediaMetadata() {
        return this.mMediaMetadata;
    }

    @Nullable
    public String getMediaNotificationKey() {
        return this.mMediaNotificationKey;
    }

    public OplusNotificationMediaManagerExt getOplusNotificationMediaManagerExt() {
        if (this.mOplusNotificationMediaManagerExt == null) {
            this.mOplusNotificationMediaManagerExt = (OplusNotificationMediaManagerExt) DependencyEx.sDependency.getDependency(OplusNotificationMediaManagerExt.class);
        }
        return this.mOplusNotificationMediaManagerExt;
    }

    public void setUpWithPresenter(NotificationPresenter notificationPresenter) {
    }
}
