package com.oplus.systemui.media.controls.pipeline;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.media.MediaCarouselControllerEx;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImplKt;
import com.android.systemui.media.controls.domain.pipeline.MediaActionsKt;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.models.player.MediaActionPriority;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.statusbar.OplusNotificationMediaManagerExt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.oplus.media.OplusMediaEvent;
import com.oplus.media.OplusMediaPlayerInfo;
import com.oplus.systemui.media.MediaNotificationExtKt;
import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl;
import com.oplus.systemui.media.model.OplusMediaDataModelImpl;
import com.oplus.systemui.media.seedling.MediaSeedlingBgThread;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusMediaDataManagerExImpl extends OplusMediaDataManagerEx {
    public static final String OPLUS_SESSION_KEY = "oplus.mediaSession";
    public static final String TAG = "OplusMediaDataManagerEx";
    public final /* synthetic */ OplusMediaDataModelImpl $$delegate_0;
    private final Context context;
    private final DelayableExecutor foregroundExecutor;
    private final Lazy isOplusMediaDataSource$delegate;
    private final dagger.Lazy logBuffer;
    private final MediaUiEventLogger logger;
    private final Lazy mediaActionPrioritySelector$delegate;
    private final Handler mediaBgHandler;
    private final CoroutineScope mediaBgScope;
    private final MediaCarouselControllerEx mediaCarouselControllerEx;
    private final MediaControllerFactory mediaControllerFactory;
    private final Lazy mediaDataFlowLimiter$delegate;
    private final dagger.Lazy mediaDataLoaderLazy;
    private final dagger.Lazy mediaDataManagerLazy;
    private final OplusMediaPlayerManager mediaPlayerDataInfo;
    private final List<MediaSessionHolder> mediaSessionHolderList;
    private final ConcurrentHashMap<String, Job> metadataUpdateJobs;
    private final NotificationResolverEx notifcationResolverEx;
    private final Lazy oplusMediaDataManagerStrategy$delegate;
    private final OplusMediaDataManagerExImpl$oplusMediaPlayerInfoCallback$1 oplusMediaPlayerInfoCallback;
    private final Lazy oplusNotificationMediaManagerExt$delegate;
    private final Map<String, MediaPlayerDataInfo> playerInfoMap;
    private final Map<String, StatusBarNotification> sbnMap;
    private final Lazy spotifyMediaDataManagerStrategy$delegate;
    public static final Companion Companion = new Companion();
    private static final List<String> sessionActionsMediaWhiteList = CollectionsKt__CollectionsJVMKt.listOf("com.tencent.qqmusic");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaSessionHolder {
        private final String key;
        private final MediaController mediaController;
        private final MediaController.Callback mediaControllerCallback;
        private final MediaSession.Token token;

        public MediaSessionHolder(String str, MediaSession.Token token, MediaController mediaController, MediaController.Callback callback) {
            this.key = str;
            this.token = token;
            this.mediaController = mediaController;
            this.mediaControllerCallback = callback;
        }

        public static /* synthetic */ MediaSessionHolder copy$default(MediaSessionHolder mediaSessionHolder, String str) {
            return mediaSessionHolder.copy(str, mediaSessionHolder.token, mediaSessionHolder.mediaController, mediaSessionHolder.mediaControllerCallback);
        }

        public final String component1() {
            return this.key;
        }

        public final MediaSession.Token component2() {
            return this.token;
        }

        public final MediaController component3() {
            return this.mediaController;
        }

        public final MediaController.Callback component4() {
            return this.mediaControllerCallback;
        }

        public final MediaSessionHolder copy(String str, MediaSession.Token token, MediaController mediaController, MediaController.Callback callback) {
            return new MediaSessionHolder(str, token, mediaController, callback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaSessionHolder)) {
                return false;
            }
            MediaSessionHolder mediaSessionHolder = (MediaSessionHolder) obj;
            return Intrinsics.areEqual(this.key, mediaSessionHolder.key) && Intrinsics.areEqual(this.token, mediaSessionHolder.token) && Intrinsics.areEqual(this.mediaController, mediaSessionHolder.mediaController) && Intrinsics.areEqual(this.mediaControllerCallback, mediaSessionHolder.mediaControllerCallback);
        }

        public final String getKey() {
            return this.key;
        }

        public final MediaController getMediaController() {
            return this.mediaController;
        }

        public final MediaController.Callback getMediaControllerCallback() {
            return this.mediaControllerCallback;
        }

        public final MediaSession.Token getToken() {
            return this.token;
        }

        public final int hashCode() {
            return this.mediaControllerCallback.hashCode() + ((this.mediaController.hashCode() + ((this.token.hashCode() + (this.key.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return "MediaSessionHolder(key=" + this.key + ", token=" + this.token + ", mediaController=" + this.mediaController + ", mediaControllerCallback=" + this.mediaControllerCallback + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$createActionsFromNotification$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ StatusBarNotification $sbn;
        public /* synthetic */ OplusMediaDataManagerExImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$createActionsFromNotification$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes8.dex */
        public final class CallableC07401 implements Callable {
            public /* synthetic */ List $actionIcons;
            public /* synthetic */ List $actionsToShowCollapsed;
            public /* synthetic */ String $key;
            public /* synthetic */ StatusBarNotification $sbn;
            public /* synthetic */ OplusMediaDataManagerExImpl this$0;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str = this.$key;
                String packageName = this.$sbn.getPackageName();
                int size = this.$actionIcons.size();
                List list = this.$actionIcons;
                int size2 = this.$actionsToShowCollapsed.size();
                List list2 = this.$actionsToShowCollapsed;
                MediaData mediaData = this.this$0.getMediaDataManager().getMediaData(str);
                Boolean boolValueOf = mediaData != null ? Boolean.valueOf(mediaData.getInitialized()) : null;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("debug: createActionsFromNotification media --key=", str, ", packageName=", packageName, ", actions(");
                sbM.append(size);
                sbM.append(")=");
                sbM.append(list);
                sbM.append(", actionsToShowCollapsed(");
                sbM.append(size2);
                sbM.append(")=");
                sbM.append(list2);
                sbM.append(", initialized=");
                sbM.append(boolValueOf);
                return sbM.toString();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$createActionsFromNotification$1$2, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ List $actionIcons;
            public /* synthetic */ List $actionsToShowCollapsed;
            public /* synthetic */ String $key;
            public /* synthetic */ StatusBarNotification $sbn;
            public /* synthetic */ OplusMediaDataManagerExImpl this$0;

            @Override // java.lang.Runnable
            public final void run() {
                MediaData mediaData = this.this$0.getMediaDataManager().getMediaData(this.$key);
                MediaData mediaDataCopy$default = mediaData != null ? MediaData.copy$default(mediaData, 0, null, null, null, this.$actionIcons, this.$actionsToShowCollapsed, null, null, this.$sbn.getNotification().contentIntent, null, null, null, null, null, 0L, 0L, null, 0, OplusMediaDataEx.copy$default(mediaData.getMediaDataEx(), null, null, 0, 0L, false, 0, 4095), 1073737343) : null;
                MediaData mediaData2 = this.this$0.getMediaDataManager().getMediaData(this.$key);
                boolean z = false;
                if (mediaData2 != null && this.$sbn.getNormalizedUserId() == mediaData2.getUserId()) {
                    z = true;
                }
                if (mediaDataCopy$default != null && mediaDataCopy$default.getInitialized() && z) {
                    mediaDataCopy$default.getMediaDataEx().setNoUpdateTime(true);
                    MediaDataManager mediaDataManager = this.this$0.getMediaDataManager();
                    String str = this.$key;
                    mediaDataManager.onMediaDataLoaded(str, str, mediaDataCopy$default, "createActionsFromNotification");
                    return;
                }
                String str2 = this.$key;
                OplusMediaDataManagerExImpl$onMetaDataChanged$3 oplusMediaDataManagerExImpl$onMetaDataChanged$3 = new OplusMediaDataManagerExImpl$onMetaDataChanged$3(1);
                oplusMediaDataManagerExImpl$onMetaDataChanged$3.$key = str2;
                VarHandle.storeStoreFence();
                OplusNotificationLogger.logMediaPanelDebug(OplusMediaDataManagerExImpl.TAG, oplusMediaDataManagerExImpl$onMetaDataChanged$3);
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<MediaNotificationAction> actions;
            numValueOf = null;
            Integer numValueOf = null;
            int i = 1;
            switch (this.$r8$classId) {
                case 0:
                    Pair<List<MediaNotificationAction>, List<Integer>> pairCreateActionsFromNotification = MediaActionsKt.createActionsFromNotification(this.this$0.context, this.$sbn);
                    List<MediaNotificationAction> first = pairCreateActionsFromNotification.getFirst();
                    List<Integer> second = pairCreateActionsFromNotification.getSecond();
                    String str = this.$key;
                    StatusBarNotification statusBarNotification = this.$sbn;
                    OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl = this.this$0;
                    CallableC07401 callableC07401 = new CallableC07401();
                    callableC07401.$key = str;
                    callableC07401.$sbn = statusBarNotification;
                    callableC07401.$actionIcons = first;
                    callableC07401.$actionsToShowCollapsed = second;
                    callableC07401.this$0 = oplusMediaDataManagerExImpl;
                    VarHandle.storeStoreFence();
                    OplusNotificationLogger.logMediaPanelDebug(OplusMediaDataManagerExImpl.TAG, callableC07401);
                    DelayableExecutor delayableExecutor = this.this$0.foregroundExecutor;
                    OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl2 = this.this$0;
                    String str2 = this.$key;
                    StatusBarNotification statusBarNotification2 = this.$sbn;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = oplusMediaDataManagerExImpl2;
                    anonymousClass2.$key = str2;
                    anonymousClass2.$sbn = statusBarNotification2;
                    anonymousClass2.$actionIcons = first;
                    anonymousClass2.$actionsToShowCollapsed = second;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(anonymousClass2);
                    break;
                case 1:
                    MediaData mediaData = this.this$0.getMediaDataManager().getMediaData(this.$key);
                    MediaData mediaDataCopy$default = mediaData != null ? MediaData.copy$default(mediaData, 0, null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, null, this.$sbn.getNotification().contentIntent, null, null, null, null, null, 0L, 0L, null, 0, OplusMediaDataEx.copy$default(mediaData.getMediaDataEx(), null, null, 0, 0L, false, 0, 4095), 1073737343) : null;
                    MediaData mediaData2 = this.this$0.getMediaDataManager().getMediaData(this.$key);
                    boolean z = false;
                    if (mediaData2 != null && this.$sbn.getNormalizedUserId() == mediaData2.getUserId()) {
                        z = true;
                    }
                    if (mediaDataCopy$default != null && mediaDataCopy$default.getInitialized() && z) {
                        mediaDataCopy$default.getMediaDataEx().setNoUpdateTime(true);
                        MediaDataManager mediaDataManager = this.this$0.getMediaDataManager();
                        String str3 = this.$key;
                        mediaDataManager.onMediaDataLoaded(str3, str3, mediaDataCopy$default, "createActionsFromNotification---2");
                        break;
                    }
                    break;
                default:
                    MediaData mediaData3 = this.this$0.getMediaDataManager().getMediaData(this.$key);
                    if (mediaData3 != null && (actions = mediaData3.getActions()) != null) {
                        numValueOf = Integer.valueOf(actions.size());
                    }
                    if (numValueOf != null && numValueOf.intValue() > 0) {
                        String str4 = this.$key;
                        StatusBarNotification statusBarNotification3 = this.$sbn;
                        OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl3 = this.this$0;
                        CallableC20891 callableC20891 = new CallableC20891(i);
                        callableC20891.$key = str4;
                        callableC20891.$sbnEntry = statusBarNotification3;
                        callableC20891.$token = oplusMediaDataManagerExImpl3;
                        VarHandle.storeStoreFence();
                        OplusNotificationLogger.logMediaPanelDebug(OplusMediaDataManagerExImpl.TAG, callableC20891);
                        DelayableExecutor delayableExecutor2 = this.this$0.foregroundExecutor;
                        OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl4 = this.this$0;
                        String str5 = this.$key;
                        StatusBarNotification statusBarNotification4 = this.$sbn;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                        anonymousClass1.this$0 = oplusMediaDataManagerExImpl4;
                        anonymousClass1.$key = str5;
                        anonymousClass1.$sbn = statusBarNotification4;
                        VarHandle.storeStoreFence();
                        ((ExecutorImpl) delayableExecutor2).execute(anonymousClass1);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$getArtWorkIconByMediaMetaData$1, reason: invalid class name and case insensitive filesystem */
    final class C20881 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C20881(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusMediaDataManagerExImpl.getArtWorkIconByMediaMetaData$suspendImpl(OplusMediaDataManagerExImpl.this, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$updateMediaSession$1, reason: invalid class name and case insensitive filesystem */
    public final class CallableC20891 implements Callable {
        public /* synthetic */ String $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $sbnEntry;
        public /* synthetic */ Object $token;

        public /* synthetic */ CallableC20891(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    String str = this.$key;
                    String packageName = ((StatusBarNotification) ((Map.Entry) this.$sbnEntry).getValue()).getPackageName();
                    MediaSession.Token token = (MediaSession.Token) this.$token;
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("debug: update media session from sbn,key=", str, ", ", packageName, " token=");
                    sbM.append(token);
                    return sbM.toString();
                case 1:
                    String str2 = this.$key;
                    String packageName2 = ((StatusBarNotification) this.$sbnEntry).getPackageName();
                    MediaData mediaData = ((OplusMediaDataManagerExImpl) this.$token).getMediaDataManager().getMediaData(str2);
                    Boolean boolValueOf = mediaData != null ? Boolean.valueOf(mediaData.getInitialized()) : null;
                    StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("debug: createActionsFromNotification media --key=", str2, ", packageName=", packageName2, ",  isMediaNotification from media framework, clear actions and actionsToShowInCompact,  initialized=");
                    sbM2.append(boolValueOf);
                    return sbM2.toString();
                default:
                    return "debug: onNotificationRemoved media key=" + this.$key + ", sbn=" + ((StatusBarNotification) this.$sbnEntry) + ", reason=" + ((String) this.$token);
            }
        }
    }

    public static OplusMediaDataManagerStrategy $r8$lambda$0HUdYLjmHyym7xxWGjz95MXLA0U(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl) {
        return new OplusMediaDataManagerStrategy(oplusMediaDataManagerExImpl.context);
    }

    public static SpotifyMediaDataManagerStrategy $r8$lambda$efWdZjpUDTVdjKMuYp4lNjAmIV4(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl) {
        return new SpotifyMediaDataManagerStrategy(oplusMediaDataManagerExImpl.context);
    }

    public static MediaDataFlowLimiter $r8$lambda$jh_eAvGPZFt6UUTsFxeCK3vAOrA(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl) {
        return new MediaDataFlowLimiter(oplusMediaDataManagerExImpl.getMediaDataManager(), oplusMediaDataManagerExImpl.context);
    }

    public OplusMediaDataManagerExImpl(Context context, MediaControllerFactory mediaControllerFactory, DelayableExecutor delayableExecutor, NotificationResolverEx notificationResolverEx, MediaCarouselControllerEx mediaCarouselControllerEx, dagger.Lazy lazy, MediaUiEventLogger mediaUiEventLogger, dagger.Lazy lazy2, OplusMediaPlayerManager oplusMediaPlayerManager, dagger.Lazy lazy3) {
        this.$$delegate_0 = new OplusMediaDataModelImpl(context);
        this.context = context;
        this.mediaControllerFactory = mediaControllerFactory;
        this.foregroundExecutor = delayableExecutor;
        this.notifcationResolverEx = notificationResolverEx;
        this.mediaCarouselControllerEx = mediaCarouselControllerEx;
        this.mediaDataLoaderLazy = lazy;
        this.logger = mediaUiEventLogger;
        this.mediaDataManagerLazy = lazy2;
        this.mediaPlayerDataInfo = oplusMediaPlayerManager;
        this.logBuffer = lazy3;
        final int i = 0;
        OplusMediaDataManagerExImpl$$ExternalSyntheticLambda0 oplusMediaDataManagerExImpl$$ExternalSyntheticLambda0 = new OplusMediaDataManagerExImpl$$ExternalSyntheticLambda0(i);
        oplusMediaDataManagerExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.spotifyMediaDataManagerStrategy$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaDataManagerExImpl$$ExternalSyntheticLambda0);
        final int i2 = 1;
        OplusMediaDataManagerExImpl$$ExternalSyntheticLambda0 oplusMediaDataManagerExImpl$$ExternalSyntheticLambda02 = new OplusMediaDataManagerExImpl$$ExternalSyntheticLambda0(i2);
        oplusMediaDataManagerExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusMediaDataManagerStrategy$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaDataManagerExImpl$$ExternalSyntheticLambda02);
        this.oplusNotificationMediaManagerExt$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        OplusMediaDataManagerExImpl.Companion companion = OplusMediaDataManagerExImpl.Companion;
                        return (OplusNotificationMediaManagerExt) DependencyEx.sDependency.getDependency(OplusNotificationMediaManagerExt.class);
                    case 1:
                        OplusMediaDataManagerExImpl.Companion companion2 = OplusMediaDataManagerExImpl.Companion;
                        return MediaActionPrioritySelector.Companion.getInstance();
                    default:
                        OplusMediaDataManagerExImpl.Companion companion3 = OplusMediaDataManagerExImpl.Companion;
                        return Boolean.valueOf(FeatureOption.isOplusMediaControlSupport());
                }
            }
        });
        MediaSeedlingBgThread mediaSeedlingBgThread = MediaSeedlingBgThread.INSTANCE;
        Handler handler = new Handler(mediaSeedlingBgThread.getThreadLooper());
        this.mediaBgHandler = handler;
        this.mediaBgScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(HandlerDispatcherKt.from(handler, mediaSeedlingBgThread.getThreadName())));
        this.metadataUpdateJobs = new ConcurrentHashMap<>();
        final int i3 = 2;
        OplusMediaDataManagerExImpl$$ExternalSyntheticLambda0 oplusMediaDataManagerExImpl$$ExternalSyntheticLambda03 = new OplusMediaDataManagerExImpl$$ExternalSyntheticLambda0(i3);
        oplusMediaDataManagerExImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mediaDataFlowLimiter$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaDataManagerExImpl$$ExternalSyntheticLambda03);
        this.mediaActionPrioritySelector$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        OplusMediaDataManagerExImpl.Companion companion = OplusMediaDataManagerExImpl.Companion;
                        return (OplusNotificationMediaManagerExt) DependencyEx.sDependency.getDependency(OplusNotificationMediaManagerExt.class);
                    case 1:
                        OplusMediaDataManagerExImpl.Companion companion2 = OplusMediaDataManagerExImpl.Companion;
                        return MediaActionPrioritySelector.Companion.getInstance();
                    default:
                        OplusMediaDataManagerExImpl.Companion companion3 = OplusMediaDataManagerExImpl.Companion;
                        return Boolean.valueOf(FeatureOption.isOplusMediaControlSupport());
                }
            }
        });
        this.isOplusMediaDataSource$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        OplusMediaDataManagerExImpl.Companion companion = OplusMediaDataManagerExImpl.Companion;
                        return (OplusNotificationMediaManagerExt) DependencyEx.sDependency.getDependency(OplusNotificationMediaManagerExt.class);
                    case 1:
                        OplusMediaDataManagerExImpl.Companion companion2 = OplusMediaDataManagerExImpl.Companion;
                        return MediaActionPrioritySelector.Companion.getInstance();
                    default:
                        OplusMediaDataManagerExImpl.Companion companion3 = OplusMediaDataManagerExImpl.Companion;
                        return Boolean.valueOf(FeatureOption.isOplusMediaControlSupport());
                }
            }
        });
        this.sbnMap = new LinkedHashMap();
        this.playerInfoMap = new LinkedHashMap();
        this.mediaSessionHolderList = new ArrayList();
        OplusMediaDataManagerExImpl$oplusMediaPlayerInfoCallback$1 oplusMediaDataManagerExImpl$oplusMediaPlayerInfoCallback$1 = new OplusMediaDataManagerExImpl$oplusMediaPlayerInfoCallback$1();
        oplusMediaDataManagerExImpl$oplusMediaPlayerInfoCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.oplusMediaPlayerInfoCallback = oplusMediaDataManagerExImpl$oplusMediaPlayerInfoCallback$1;
    }

    public static final void access$onMediaPlayerInfoAdded(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, MediaPlayerDataInfo mediaPlayerDataInfo) {
        OplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1 oplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1 = new OplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1(0);
        oplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1.$playerInfo = mediaPlayerDataInfo;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1);
        oplusMediaDataManagerExImpl.playerInfoMap.remove(mediaPlayerDataInfo.getOplusMediaPlayerInfo().getPlayerId());
        oplusMediaDataManagerExImpl.playerInfoMap.put(mediaPlayerDataInfo.getOplusMediaPlayerInfo().getPlayerId(), mediaPlayerDataInfo);
        MediaSession.Token token = mediaPlayerDataInfo.getOplusMediaPlayerInfo().getToken();
        token.getClass();
        oplusMediaDataManagerExImpl.updateMediaSession(token);
        oplusMediaDataManagerExImpl.getMediaDataManager().onMediaPlayerAdded(mediaPlayerDataInfo.getOplusMediaPlayerInfo());
    }

    public static final void access$onMediaPlayerInfoRemoved(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, MediaPlayerDataInfo mediaPlayerDataInfo) {
        OplusMediaPlayerInfo oplusMediaPlayerInfo;
        MediaSession.Token token;
        OplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1 oplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1 = new OplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1(1);
        oplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1.$playerInfo = mediaPlayerDataInfo;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1);
        MediaPlayerDataInfo mediaPlayerDataInfoRemove = oplusMediaDataManagerExImpl.playerInfoMap.remove(mediaPlayerDataInfo.getOplusMediaPlayerInfo().getPlayerId());
        if (mediaPlayerDataInfoRemove != null && (oplusMediaPlayerInfo = mediaPlayerDataInfoRemove.getOplusMediaPlayerInfo()) != null && (token = oplusMediaPlayerInfo.getToken()) != null) {
            oplusMediaDataManagerExImpl.updateMediaSession(token);
        }
        oplusMediaDataManagerExImpl.getMediaDataManager().onMediaPlayerRemove(mediaPlayerDataInfo.getOplusMediaPlayerInfo());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:25|(1:27)|28|(1:36)(1:35)|37|(1:46)(1:45)|(1:48)(5:50|(1:52)|(1:54)(1:55)|56|(6:58|60|(3:64|(1:73)(1:72)|74)|114|75|(1:77)(5:78|113|79|91|(4:93|95|(0)(0)|(4:100|104|(0)|107)(0))(0)))(1:59))|49|60|(3:62|64|(3:66|73|74)(0))|114|75|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b4, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b6, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0210  */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10, types: [T, com.android.systemui.media.controls.shared.model.MediaAction] */
    /* JADX WARN: Type inference failed for: r13v12, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$onMetaDataChanged(com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl r17, java.lang.String r18, android.media.MediaMetadata r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl.access$onMetaDataChanged(com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl, java.lang.String, android.media.MediaMetadata, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$updateMediaDataFromMetaData(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, String str, MediaMetadata mediaMetadata) {
        if (oplusMediaDataManagerExImpl.getMediaPlayerIndex(str) != -1) {
            Job jobPut = oplusMediaDataManagerExImpl.metadataUpdateJobs.put(str, BuildersKt.launch$default(oplusMediaDataManagerExImpl.mediaBgScope, null, null, new OplusMediaDataManagerExImpl$updateMediaDataFromMetaData$job$1(oplusMediaDataManagerExImpl, str, mediaMetadata, null), 3));
            if (jobPut != null) {
                Job.Key key = Job.Key;
                jobPut.cancel(null);
            }
        }
    }

    public static final void access$updateMediaDataFromPlayState(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, String str, PlaybackState playbackState) {
        MediaPlayerDataInfo mediaPlayerDataInfo = oplusMediaDataManagerExImpl.playerInfoMap.get(str);
        if (mediaPlayerDataInfo != null) {
            oplusMediaDataManagerExImpl.getMediaDataManager().onMediaPlayerAdded(mediaPlayerDataInfo.getOplusMediaPlayerInfo());
        }
        boolean z = 3 == playbackState.getState();
        int mediaPlayerIndex = oplusMediaDataManagerExImpl.getMediaPlayerIndex(str);
        OplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2 oplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2 = new OplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2();
        oplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2.$mediaPlayerIndex = mediaPlayerIndex;
        oplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2.$key = str;
        oplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2.$playbackState = playbackState;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2);
        if (mediaPlayerIndex != -1 || z) {
            oplusMediaDataManagerExImpl.getMediaDataManager().onStateUpdate(str, playbackState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object getArtWorkIconByMediaMetaData$suspendImpl(com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl r5, android.media.MediaMetadata r6, java.lang.String r7, android.os.UserHandle r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl.C20881
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$getArtWorkIconByMediaMetaData$1 r0 = (com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl.C20881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$getArtWorkIconByMediaMetaData$1 r0 = new com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$getArtWorkIconByMediaMetaData$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L46
            if (r2 != r3) goto L40
            java.lang.Object r5 = r0.L$4
            android.media.MediaMetadata r5 = (android.media.MediaMetadata) r5
            java.lang.Object r5 = r0.L$3
            android.os.UserHandle r5 = (android.os.UserHandle) r5
            java.lang.Object r5 = r0.L$2
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.L$1
            android.media.MediaMetadata r5 = (android.media.MediaMetadata) r5
            java.lang.Object r6 = r0.L$0
            com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl r6 = (com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl) r6
            kotlin.ResultKt.throwOnFailure(r9)
            r6 = r5
            goto L75
        L40:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r6 == 0) goto L78
            dagger.Lazy r9 = r5.mediaDataLoaderLazy
            java.lang.Object r9 = r9.get()
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader r9 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader) r9
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$3 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$4 = r5
            r5 = 0
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r9 = r9.loadBitmapFromUri(r6, r8, r0)
            if (r9 != r1) goto L75
            return r1
        L75:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            goto L79
        L78:
            r9 = r4
        L79:
            if (r9 != 0) goto L86
            if (r6 == 0) goto L85
            java.lang.String r5 = "android.media.metadata.ART"
            android.graphics.Bitmap r5 = r6.getBitmap(r5)
            r9 = r5
            goto L86
        L85:
            r9 = r4
        L86:
            if (r9 != 0) goto L93
            if (r6 == 0) goto L92
            java.lang.String r5 = "android.media.metadata.ALBUM_ART"
            android.graphics.Bitmap r5 = r6.getBitmap(r5)
            r9 = r5
            goto L93
        L92:
            r9 = r4
        L93:
            if (r9 == 0) goto L99
            android.graphics.drawable.Icon r4 = android.graphics.drawable.Icon.createWithBitmap(r9)
        L99:
            if (r4 != 0) goto Lab
            com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$onMetaDataChanged$3 r5 = new com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$onMetaDataChanged$3
            r6 = 2
            r5.<init>(r6)
            r5.$key = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.String r6 = "OplusMediaDataManagerEx"
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaPanelDebug(r6, r5)
        Lab:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl.getArtWorkIconByMediaMetaData$suspendImpl(com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl, android.media.MediaMetadata, java.lang.String, android.os.UserHandle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaActionPrioritySelector getMediaActionPrioritySelector() {
        return (MediaActionPrioritySelector) this.mediaActionPrioritySelector$delegate.getValue();
    }

    private final MediaDataFlowLimiter getMediaDataFlowLimiter() {
        return (MediaDataFlowLimiter) this.mediaDataFlowLimiter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaDataManager getMediaDataManager() {
        return (MediaDataManager) this.mediaDataManagerLazy.get();
    }

    private final OplusMediaDataManagerStrategy getOplusMediaDataManagerStrategy() {
        return (OplusMediaDataManagerStrategy) this.oplusMediaDataManagerStrategy$delegate.getValue();
    }

    private final OplusNotificationMediaManagerExt getOplusNotificationMediaManagerExt() {
        return (OplusNotificationMediaManagerExt) this.oplusNotificationMediaManagerExt$delegate.getValue();
    }

    private final SpotifyMediaDataManagerStrategy getSpotifyMediaDataManagerStrategy() {
        return (SpotifyMediaDataManagerStrategy) this.spotifyMediaDataManagerStrategy$delegate.getValue();
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void addOplusMediaDataCallback(OplusMediaDataManagerEx.OplusMediaDataCallBack oplusMediaDataCallBack) {
        this.$$delegate_0.addOplusMediaDataCallback(oplusMediaDataCallBack);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public void createActionsFromNotification(NotificationEntry notificationEntry) {
        String strFindExistingEntry;
        StatusBarNotification sbn = notificationEntry.getSbn();
        String packageName = sbn.getPackageName();
        if (packageName == null || (strFindExistingEntry = findExistingEntry(packageName)) == null) {
            return;
        }
        if (LegacyMediaDataManagerImplKt.isMediaNotification(sbn) || isMediaCustomNotification(sbn)) {
            Handler handler = this.mediaBgHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            anonymousClass1.$sbn = sbn;
            anonymousClass1.$key = strFindExistingEntry;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
            return;
        }
        if (getOplusNotificationMediaManagerExt().isMediaNotification(notificationEntry)) {
            Handler handler2 = this.mediaBgHandler;
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
            anonymousClass12.this$0 = this;
            anonymousClass12.$key = strFindExistingEntry;
            anonymousClass12.$sbn = sbn;
            VarHandle.storeStoreFence();
            handler2.post(anonymousClass12);
        }
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public MediaButton createActionsFromState(String str, MediaController mediaController, MediaFlags mediaFlags, UserHandle userHandle, List<Integer> list, MediaData mediaData) {
        if (str != null) {
            if (!isOplusMediaDataSource()) {
                int size = list.size();
                if (this.notifcationResolverEx.getTargetSdkByPkg(str, userHandle.getIdentifier()) <= 31 && !sessionActionsMediaWhiteList.contains(str) && !AodMediaDataListener.Companion.isAodMediaSupportWithoutFeature(str) && size != 0 && (mediaFlags == null || !mediaFlags.areMediaSessionActionsEnabled(str, userHandle))) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "OplusMediaDataManagerEx-->createActionsFromState, do nothing.");
                    }
                    return null;
                }
            }
            if (getSpotifyMediaDataManagerStrategy().onMatching(str)) {
                return getSpotifyMediaDataManagerStrategy().createActionsFromState(str, mediaData, mediaController);
            }
            if (getOplusMediaDataManagerStrategy().onMatching(str)) {
                return getOplusMediaDataManagerStrategy().createActionsFromState(str, mediaData, mediaController);
            }
        }
        return null;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public MediaNotificationAction createMediaActionForNotification(StatusBarNotification statusBarNotification, Notification.Action action, Drawable drawable) {
        Icon icon = action.getIcon();
        if (icon != null && icon.getType() == 2) {
            icon = Icon.createWithResource(statusBarNotification.getPackageName(), icon.getResId());
        }
        Icon icon2 = icon;
        boolean zIsAuthenticationRequired = action.isAuthenticationRequired();
        PendingIntent pendingIntent = action.actionIntent;
        return new MediaNotificationAction(zIsAuthenticationRequired, pendingIntent, drawable, action.title, new OplusMediaActionEx(false, icon2, null, null, pendingIntent != null ? pendingIntent.isActivity() : false, null, false, null, 237));
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public void dump(PrintWriter printWriter) {
        MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
        printWriter.println(StringsKt__IndentKt.trimIndent("\n                OplusMediaDataManagerExImpl:\n                    mediaData=" + mediaPlayerData.mediaData() + "\n                    playerKeys=" + mediaPlayerData.playerKeys() + "\n                    sbnMap=" + this.sbnMap + "\n                    playerInfoMap=" + this.playerInfoMap + "\n                    mediaSessionHolderList=" + this.mediaSessionHolderList + "\n            "));
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public String findExistingEntry(String str) {
        Object next;
        Iterator<T> it = this.playerInfoMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MediaPlayerDataInfo) ((Map.Entry) next).getValue()).getOplusMediaPlayerInfo().getPackageName(), str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        String str2 = entry != null ? (String) entry.getKey() : null;
        OplusMediaDataManagerExImpl$needUpdateFavorite$2 oplusMediaDataManagerExImpl$needUpdateFavorite$2 = new OplusMediaDataManagerExImpl$needUpdateFavorite$2(1);
        oplusMediaDataManagerExImpl$needUpdateFavorite$2.$hasHeart = str;
        oplusMediaDataManagerExImpl$needUpdateFavorite$2.$oldState = str2;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$needUpdateFavorite$2);
        return str2 == null ? this.mediaCarouselControllerEx.findExistingEntry(str) : str2;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public Object getArtWorkIconByMediaMetaData(MediaMetadata mediaMetadata, String str, UserHandle userHandle, Continuation continuation) {
        return getArtWorkIconByMediaMetaData$suspendImpl(this, mediaMetadata, str, userHandle, continuation);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public List<OplusMediaPlayerInfo> getCurrentPlayerInfoList() {
        return this.$$delegate_0.getCurrentPlayerInfoList();
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public List<OplusMediaPlayerInfo> getHistoryMediaPlayerInfoList() {
        return this.$$delegate_0.getHistoryMediaPlayerInfoList();
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public String getLabelByPkg(String str) {
        return this.notifcationResolverEx.getLabelByPkg(str);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public int getMediaPlayerIndex(String str) {
        return OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getMediaPlayerIndex(str);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public String getPlayerId(String str) {
        Object next;
        Iterator<T> it = this.playerInfoMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MediaPlayerDataInfo) ((Map.Entry) next).getValue()).getOplusMediaPlayerInfo().getPackageName(), str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public int getPreState(MediaData mediaData) {
        if (mediaData == null) {
            return 0;
        }
        PlaybackState state = mediaData.getMediaDataEx().getState();
        int state2 = state != null ? state.getState() : 0;
        return !NotificationMediaManager.CONNECTING_MEDIA_STATES.contains(Integer.valueOf(state2)) ? state2 : mediaData.getMediaDataEx().getPreState();
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public MediaAction getResumeMediaAction(Runnable runnable, int i) {
        Icon tint = Icon.createWithResource(this.context, R.drawable.ic_media_play_button).setTint(i);
        return new MediaAction(tint.loadDrawable(this.context), runnable, this.context.getString(R.string.controls_media_button_play), null, null, new OplusMediaActionEx(false, tint, null, null, false, null, false, null, 253), 16);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public MediaSession.Token getSessionToken(StatusBarNotification statusBarNotification, boolean z) {
        return z ? (MediaSession.Token) statusBarNotification.getNotification().extras.getParcelable(OPLUS_SESSION_KEY, MediaSession.Token.class) : (MediaSession.Token) statusBarNotification.getNotification().extras.getParcelable("android.mediaSession", MediaSession.Token.class);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public int getUserIdForPlayerId(String str) {
        MediaPlayerDataInfo orDefault = str != null ? this.playerInfoMap.getOrDefault(str, null) : null;
        return orDefault != null ? orDefault.getUserId() : OsBinderCacheUtils.getCurrentUserId();
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public void init(MediaDataManager mediaDataManager) {
        super.init(mediaDataManager);
        this.mediaPlayerDataInfo.addMediaPlayerDataInfoCallback(this.oplusMediaPlayerInfoCallback);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public boolean isMediaCustomNotification(StatusBarNotification statusBarNotification) {
        boolean z = statusBarNotification.getNotification().contentView != null;
        Bundle bundle = statusBarNotification.getNotification().extras;
        Parcelable parcelable = bundle != null ? bundle.getParcelable(OPLUS_SESSION_KEY) : null;
        if (parcelable == null) {
            parcelable = null;
        }
        if (z) {
            if (!(parcelable instanceof MediaSession.Token)) {
                MediaSessionCompat.Token token = parcelable instanceof MediaSessionCompat.Token ? (MediaSessionCompat.Token) parcelable : null;
                if ((token != null ? token.getToken() : null) instanceof MediaSession.Token) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public boolean isOplusCustomMediaNotification(boolean z, NotificationEntry notificationEntry) {
        if (!isOplusMediaDataSource()) {
            return isMediaCustomNotification(notificationEntry.getSbn());
        }
        if (!z && !isMediaCustomNotification(notificationEntry.getSbn())) {
            return false;
        }
        Set<Map.Entry<String, MediaPlayerDataInfo>> setEntrySet = this.playerInfoMap.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(notificationEntry.getSbn().getPackageName(), ((MediaPlayerDataInfo) ((Map.Entry) it.next()).getValue()).getOplusMediaPlayerInfo().getPackageName())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public final boolean isOplusMediaDataSource() {
        return ((Boolean) this.isOplusMediaDataSource$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public boolean isPlaybackActive(Integer num) {
        return (num == null || num.intValue() == 7) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ee, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8, r9 != null ? r9.getArtist() : null) == false) goto L61;
     */
    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.systemui.media.controls.models.player.OplusMediaLyricData loadLyricInBg(java.lang.String r4, android.media.MediaMetadata r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, com.android.systemui.media.controls.models.player.OplusMediaLyricData r9) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl.loadLyricInBg(java.lang.String, android.media.MediaMetadata, java.lang.String, java.lang.String, java.lang.String, com.android.systemui.media.controls.models.player.OplusMediaLyricData):com.android.systemui.media.controls.models.player.OplusMediaLyricData");
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public boolean needCreateActionsFromNotification(String str, UserHandle userHandle, MediaFlags mediaFlags, boolean z) {
        return true;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public boolean needLoadMediaData(boolean z, boolean z2, StatusBarNotification statusBarNotification) {
        if (z) {
            return z2 || isMediaCustomNotification(statusBarNotification);
        }
        return false;
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        Pair<MediaActionPriority, String> mediaActionPriority = ((MediaActionPrioritySelectorImpl) getMediaActionPrioritySelector()).getMediaActionPriority(mediaData.getPackageName(), mediaData.getActions(), mediaData.getSemanticActions());
        MediaActionPriority mediaActionPriority2 = (MediaActionPriority) mediaActionPriority.component1();
        String str3 = (String) mediaActionPriority.component2();
        Pair<MediaActionPriority, String> mediaActionPriorityQs = ((MediaActionPrioritySelectorImpl) getMediaActionPrioritySelector()).getMediaActionPriorityQs(mediaData.getPackageName(), mediaData.getActions(), mediaData.getSemanticActions());
        MediaActionPriority mediaActionPriority3 = (MediaActionPriority) mediaActionPriorityQs.component1();
        String str4 = (String) mediaActionPriorityQs.component2();
        mediaData.getMediaDataEx().setMediaActionPriority(mediaActionPriority2);
        mediaData.getMediaDataEx().setMediaActionPriorityQs(mediaActionPriority3);
        mediaData.getMediaDataEx().setLyricSupport(((MediaActionPrioritySelectorImpl) getMediaActionPrioritySelector()).resolveLyricSupport(mediaData.getPackageName(), mediaData.getMediaDataEx().getMetadata()));
        mediaData.getMediaDataEx().setImmersiveFullBgMode(((MediaActionPrioritySelectorImpl) getMediaActionPrioritySelector()).getImmersiveFullBg(mediaData.getPackageName()));
        LogBuffer logBuffer = (LogBuffer) this.logBuffer.get();
        LogLevel logLevel = LogLevel.DEBUG;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m(" rule: ", str3, ", ruleQs: ", str4, ", OplusMediaDataLoaded: ");
        sbM.append(mediaData);
        logBuffer.log(TAG, logLevel, sbM.toString(), (Throwable) null);
        getMediaDataFlowLimiter().onMediaDataLoaded(str, str2, mediaData);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public void onNotificationAdded(String str, StatusBarNotification statusBarNotification) {
        MediaSession.Token oplusCustomMediaToken;
        Notification notification;
        Notification notification2;
        if (!LegacyMediaDataManagerImplKt.isMediaNotification(statusBarNotification) && !isMediaCustomNotification(statusBarNotification)) {
            onNotificationRemoved(str, "onNotificationAdded");
            return;
        }
        StatusBarNotification statusBarNotificationRemove = this.sbnMap.remove(str);
        this.sbnMap.put(str, statusBarNotification);
        Object obj = null;
        if (statusBarNotificationRemove == null || (notification2 = statusBarNotificationRemove.getNotification()) == null || (oplusCustomMediaToken = MediaNotificationExtKt.getMediaToken(notification2)) == null) {
            oplusCustomMediaToken = (statusBarNotificationRemove == null || (notification = statusBarNotificationRemove.getNotification()) == null) ? null : MediaNotificationExtKt.getOplusCustomMediaToken(notification);
        }
        MediaSession.Token mediaToken = MediaNotificationExtKt.getMediaToken(statusBarNotification.getNotification());
        if (mediaToken == null) {
            mediaToken = MediaNotificationExtKt.getOplusCustomMediaToken(statusBarNotification.getNotification());
        }
        if (!Intrinsics.areEqual(oplusCustomMediaToken, mediaToken) && oplusCustomMediaToken != null) {
            OplusMediaDataManagerExImpl$needUpdateFavorite$1 oplusMediaDataManagerExImpl$needUpdateFavorite$1 = new OplusMediaDataManagerExImpl$needUpdateFavorite$1(1);
            oplusMediaDataManagerExImpl$needUpdateFavorite$1.$oldData = statusBarNotification;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$needUpdateFavorite$1);
            Iterator<T> it = this.mediaSessionHolderList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                MediaSessionHolder mediaSessionHolder = (MediaSessionHolder) next;
                if (Intrinsics.areEqual(mediaSessionHolder.getToken(), oplusCustomMediaToken) && Intrinsics.areEqual(str, mediaSessionHolder.getKey())) {
                    obj = next;
                    break;
                }
            }
            MediaSessionHolder mediaSessionHolder2 = (MediaSessionHolder) obj;
            OplusMediaDataManagerExImpl$removeMediaSession$2 oplusMediaDataManagerExImpl$removeMediaSession$2 = new OplusMediaDataManagerExImpl$removeMediaSession$2(0);
            oplusMediaDataManagerExImpl$removeMediaSession$2.$key = str;
            oplusMediaDataManagerExImpl$removeMediaSession$2.$token = oplusCustomMediaToken;
            oplusMediaDataManagerExImpl$removeMediaSession$2.$oldHolder = mediaSessionHolder2;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$removeMediaSession$2);
            if (mediaSessionHolder2 != null) {
                mediaSessionHolder2.getMediaController().unregisterCallback(mediaSessionHolder2.getMediaControllerCallback());
                this.mediaSessionHolderList.remove(mediaSessionHolder2);
            }
        }
        OplusMediaDataManagerExImpl$needUpdateFavorite$2 oplusMediaDataManagerExImpl$needUpdateFavorite$2 = new OplusMediaDataManagerExImpl$needUpdateFavorite$2(2);
        oplusMediaDataManagerExImpl$needUpdateFavorite$2.$hasHeart = str;
        oplusMediaDataManagerExImpl$needUpdateFavorite$2.$oldState = mediaToken;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$needUpdateFavorite$2);
        if (mediaToken != null) {
            updateMediaSession(mediaToken);
        }
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx
    public void onNotificationRemoved(String str, String str2) {
        MediaSession.Token oplusCustomMediaToken;
        StatusBarNotification statusBarNotificationRemove = this.sbnMap.remove(str);
        if (statusBarNotificationRemove != null) {
            CallableC20891 callableC20891 = new CallableC20891(2);
            callableC20891.$key = str;
            callableC20891.$sbnEntry = statusBarNotificationRemove;
            callableC20891.$token = str2;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(TAG, callableC20891);
        }
        if (statusBarNotificationRemove != null) {
            Notification notification = statusBarNotificationRemove.getNotification();
            if (notification == null || (oplusCustomMediaToken = MediaNotificationExtKt.getMediaToken(notification)) == null) {
                Notification notification2 = statusBarNotificationRemove.getNotification();
                oplusCustomMediaToken = notification2 != null ? MediaNotificationExtKt.getOplusCustomMediaToken(notification2) : null;
            }
            if (oplusCustomMediaToken != null) {
                updateMediaSession(oplusCustomMediaToken);
            }
        }
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void removeOplusMediaDataCallback(OplusMediaDataManagerEx.OplusMediaDataCallBack oplusMediaDataCallBack) {
        this.$$delegate_0.removeOplusMediaDataCallback(oplusMediaDataCallBack);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void requestFavoriteState(String str) {
        this.$$delegate_0.requestFavoriteState(str);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void requestMediaMetadata(String str) {
        this.$$delegate_0.requestMediaMetadata(str);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void requestPlaybackState(String str) {
        this.$$delegate_0.requestPlaybackState(str);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void sendEvent(OplusMediaEvent oplusMediaEvent) {
        this.$$delegate_0.sendEvent(oplusMediaEvent);
    }

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx, com.android.systemui.media.controls.models.OplusMediaDataModel
    public void setMediaControlBlackList(List<String> list) {
        this.$$delegate_0.setMediaControlBlackList(list);
    }

    public final void tryAddMediaSession(String str, final MediaSession.Token token) {
        Object next;
        Iterator<T> it = this.mediaSessionHolderList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((MediaSessionHolder) next).getToken(), token)) {
                    break;
                }
            }
        }
        MediaSessionHolder mediaSessionHolder = (MediaSessionHolder) next;
        OplusMediaDataManagerExImpl$removeMediaSession$2 oplusMediaDataManagerExImpl$removeMediaSession$2 = new OplusMediaDataManagerExImpl$removeMediaSession$2(1);
        oplusMediaDataManagerExImpl$removeMediaSession$2.$key = str;
        oplusMediaDataManagerExImpl$removeMediaSession$2.$token = token;
        oplusMediaDataManagerExImpl$removeMediaSession$2.$oldHolder = mediaSessionHolder;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$removeMediaSession$2);
        if (mediaSessionHolder != null) {
            if (Intrinsics.areEqual(mediaSessionHolder.getKey(), str)) {
                return;
            }
            MediaSessionHolder mediaSessionHolderCopy$default = MediaSessionHolder.copy$default(mediaSessionHolder, str);
            this.mediaSessionHolderList.remove(mediaSessionHolder);
            this.mediaSessionHolderList.add(mediaSessionHolderCopy$default);
            return;
        }
        MediaController mediaController = new MediaController(this.context, token);
        MediaController.Callback callback = new MediaController.Callback() { // from class: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl$tryAddMediaSession$callback$1
            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                Object next2;
                String key;
                if (mediaMetadata != null) {
                    OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl = this.this$0;
                    MediaSession.Token token2 = token;
                    Iterator it2 = oplusMediaDataManagerExImpl.mediaSessionHolderList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it2.next();
                            if (Intrinsics.areEqual(((OplusMediaDataManagerExImpl.MediaSessionHolder) next2).getToken(), token2)) {
                                break;
                            }
                        }
                    }
                    OplusMediaDataManagerExImpl.MediaSessionHolder mediaSessionHolder2 = (OplusMediaDataManagerExImpl.MediaSessionHolder) next2;
                    if (mediaSessionHolder2 == null || (key = mediaSessionHolder2.getKey()) == null) {
                        return;
                    }
                    OplusMediaDataManagerExImpl.access$updateMediaDataFromMetaData(oplusMediaDataManagerExImpl, key, mediaMetadata);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                Object next2;
                String key;
                if (playbackState != null) {
                    OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl = this.this$0;
                    MediaSession.Token token2 = token;
                    Iterator it2 = oplusMediaDataManagerExImpl.mediaSessionHolderList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it2.next();
                            if (Intrinsics.areEqual(((OplusMediaDataManagerExImpl.MediaSessionHolder) next2).getToken(), token2)) {
                                break;
                            }
                        }
                    }
                    OplusMediaDataManagerExImpl.MediaSessionHolder mediaSessionHolder2 = (OplusMediaDataManagerExImpl.MediaSessionHolder) next2;
                    if (mediaSessionHolder2 == null || (key = mediaSessionHolder2.getKey()) == null) {
                        return;
                    }
                    OplusMediaDataManagerExImpl.access$updateMediaDataFromPlayState(oplusMediaDataManagerExImpl, key, playbackState);
                }
            }
        };
        mediaController.registerCallback(callback);
        this.mediaSessionHolderList.add(new MediaSessionHolder(str, token, mediaController, callback));
    }

    public final void updateMediaSession(MediaSession.Token token) {
        Object obj;
        Object next;
        Object next2;
        Iterator<T> it = this.sbnMap.entrySet().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            MediaSession.Token mediaToken = MediaNotificationExtKt.getMediaToken(((StatusBarNotification) entry.getValue()).getNotification());
            if (mediaToken == null) {
                mediaToken = MediaNotificationExtKt.getOplusCustomMediaToken(((StatusBarNotification) entry.getValue()).getNotification());
            }
            if (Intrinsics.areEqual(mediaToken, token)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            String key = ((StatusBarNotification) entry2.getValue()).getKey();
            CallableC20891 callableC20891 = new CallableC20891(0);
            callableC20891.$key = key;
            callableC20891.$sbnEntry = entry2;
            callableC20891.$token = token;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(TAG, callableC20891);
            key.getClass();
            tryAddMediaSession(key, token);
            return;
        }
        Iterator<T> it2 = this.playerInfoMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (Intrinsics.areEqual(((MediaPlayerDataInfo) ((Map.Entry) next2).getValue()).getOplusMediaPlayerInfo().getToken(), token)) {
                    break;
                }
            }
        }
        Map.Entry entry3 = (Map.Entry) next2;
        if (entry3 != null) {
            OplusMediaDataManagerExImpl$needUpdateFavorite$2 oplusMediaDataManagerExImpl$needUpdateFavorite$2 = new OplusMediaDataManagerExImpl$needUpdateFavorite$2(4);
            oplusMediaDataManagerExImpl$needUpdateFavorite$2.$hasHeart = entry3;
            oplusMediaDataManagerExImpl$needUpdateFavorite$2.$oldState = token;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$needUpdateFavorite$2);
            tryAddMediaSession(((MediaPlayerDataInfo) entry3.getValue()).getOplusMediaPlayerInfo().getPlayerId(), token);
            return;
        }
        Iterator<T> it3 = this.mediaSessionHolderList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (Intrinsics.areEqual(((MediaSessionHolder) next3).getToken(), token)) {
                obj = next3;
                break;
            }
        }
        MediaSessionHolder mediaSessionHolder = (MediaSessionHolder) obj;
        OplusMediaDataManagerExImpl$needUpdateFavorite$2 oplusMediaDataManagerExImpl$needUpdateFavorite$22 = new OplusMediaDataManagerExImpl$needUpdateFavorite$2(3);
        oplusMediaDataManagerExImpl$needUpdateFavorite$22.$hasHeart = token;
        oplusMediaDataManagerExImpl$needUpdateFavorite$22.$oldState = mediaSessionHolder;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusMediaDataManagerExImpl$needUpdateFavorite$22);
        if (mediaSessionHolder != null) {
            mediaSessionHolder.getMediaController().unregisterCallback(mediaSessionHolder.getMediaControllerCallback());
            this.mediaSessionHolderList.remove(mediaSessionHolder);
        }
    }
}
