package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.Dumpable;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.Assert;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplus.media.OplusMediaPlayerInfo;
import com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LegacyMediaDataManagerImpl implements Dumpable, MediaDataManager {
    public static final Companion Companion = new Companion();
    public static final int MAX_NOTIFICATION_ACTIONS = MediaViewHolder.Companion.getGenericButtonIds().size();
    private final LegacyMediaDataManagerImpl$appChangeReceiver$1 appChangeReceiver;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Executor backgroundExecutor;
    private final CoroutineScope backgroundScope;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final DelayableExecutor foregroundExecutor;
    private final Set<MediaDataManager.Listener> internalListeners;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final MediaUiEventLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final MediaControllerFactory mediaControllerFactory;
    private final LegacyMediaDataFilterImpl mediaDataFilter;
    private final Lazy mediaDataLoader;
    private final OplusMediaDataManagerEx mediaDataManagerEx;
    private final MediaDeviceManager mediaDeviceManager;
    private final Map<String, MediaData> mediaEntries;
    private final MediaFlags mediaFlags;
    private final MediaLogger mediaLogger;
    private final SystemClock systemClock;
    public final int themeText;
    public boolean useMediaResumption;
    public final boolean useQsMediaPlayer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$addResumptionControls$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $action;
        final /* synthetic */ PendingIntent $appIntent;
        final /* synthetic */ String $appName;
        final /* synthetic */ MediaDescription $desc;
        final /* synthetic */ String $packageName;
        final /* synthetic */ MediaSession.Token $token;
        final /* synthetic */ int $userId;
        int label;
        final /* synthetic */ LegacyMediaDataManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, PendingIntent pendingIntent, MediaDescription mediaDescription, MediaSession.Token token, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, Runnable runnable, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.this$0 = legacyMediaDataManagerImpl;
            this.$userId = i;
            this.$desc = mediaDescription;
            this.$action = runnable;
            this.$token = token;
            this.$appName = str;
            this.$appIntent = pendingIntent;
            this.$packageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
            int i = this.$userId;
            MediaDescription mediaDescription = this.$desc;
            Runnable runnable = this.$action;
            return new AnonymousClass1(i, this.$appIntent, mediaDescription, this.$token, legacyMediaDataManagerImpl, runnable, this.$appName, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                int i2 = this.$userId;
                MediaDescription mediaDescription = this.$desc;
                Runnable runnable = this.$action;
                MediaSession.Token token = this.$token;
                String str = this.$appName;
                PendingIntent pendingIntent = this.$appIntent;
                String str2 = this.$packageName;
                this.label = 1;
                if (LegacyMediaDataManagerImpl.access$loadMediaDataForResumption(i2, pendingIntent, mediaDescription, token, legacyMediaDataManagerImpl, runnable, str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$dismissMediaData$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC14371 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ LegacyMediaDataManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaSession.Token token;
            MediaData mediaData = (MediaData) this.this$0.mediaEntries.get(this.$key);
            if (mediaData != null) {
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                if (mediaData.playbackLocation != 0 || (token = mediaData.getToken()) == null) {
                    return;
                }
                legacyMediaDataManagerImpl.mediaControllerFactory.create(token).getTransportControls().stop();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$dismissMediaData$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ LegacyMediaDataManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LegacyMediaDataManagerImpl.removeEntry$default(this.this$0, this.$key, this.$userInitiated, 2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$loadMediaData$1, reason: invalid class name and case insensitive filesystem */
    final class C14381 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isConvertingToActive;
        final /* synthetic */ boolean $isNewlyActiveEntry;
        final /* synthetic */ String $key;
        final /* synthetic */ String $oldKey;
        final /* synthetic */ StatusBarNotification $sbn;
        int label;
        final /* synthetic */ LegacyMediaDataManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14381(StatusBarNotification statusBarNotification, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, String str2, Continuation continuation, boolean z, boolean z2) {
            super(2, continuation);
            this.this$0 = legacyMediaDataManagerImpl;
            this.$key = str;
            this.$sbn = statusBarNotification;
            this.$oldKey = str2;
            this.$isNewlyActiveEntry = z;
            this.$isConvertingToActive = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C14381(this.$sbn, this.this$0, this.$key, this.$oldKey, continuation, this.$isNewlyActiveEntry, this.$isConvertingToActive);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14381) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                String str = this.$key;
                StatusBarNotification statusBarNotification = this.$sbn;
                String str2 = this.$oldKey;
                boolean z = this.$isNewlyActiveEntry;
                boolean z2 = this.$isConvertingToActive;
                this.label = 1;
                if (LegacyMediaDataManagerImpl.access$loadMediaDataWithLoader(statusBarNotification, legacyMediaDataManagerImpl, str, str2, this, z, z2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$notifyMediaDataRemoved$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class CallableC14391 implements Callable {
        public /* synthetic */ String $key;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return FileProvider$$ExternalSyntheticOutline0.m("notifyMediaDataRemoved: key = ", this.$key);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$onMediaPlayerAddedForce$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<String> $key;
        final /* synthetic */ OplusMediaPlayerInfo $mediaPlayerInfo;
        final /* synthetic */ String $oldKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref$ObjectRef ref$ObjectRef, OplusMediaPlayerInfo oplusMediaPlayerInfo, String str, Continuation continuation) {
            super(2, continuation);
            this.$key = ref$ObjectRef;
            this.$mediaPlayerInfo = oplusMediaPlayerInfo;
            this.$oldKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LegacyMediaDataManagerImpl.this.new AnonymousClass3(this.$key, this.$mediaPlayerInfo, this.$oldKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = LegacyMediaDataManagerImpl.this;
                String str = this.$key.element;
                OplusMediaPlayerInfo oplusMediaPlayerInfo = this.$mediaPlayerInfo;
                String str2 = this.$oldKey;
                this.label = 1;
                if (LegacyMediaDataManagerImpl.access$loadPlayerMediaDataInBg(legacyMediaDataManagerImpl, str, oplusMediaPlayerInfo, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$onMediaPlayerRemove$1, reason: invalid class name and case insensitive filesystem */
    public final class CallableC14401 implements Callable {
        public /* synthetic */ String $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $removed;

        public /* synthetic */ CallableC14401(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    return "normal: onMediaPlayerRemove media --key=" + this.$key + " removed=" + ((MediaData) this.$removed);
                case 1:
                    return "normal: onMediaPlayerAddedForce media --key=" + ((Ref$ObjectRef) this.$removed).element + ", pkg=" + this.$key;
                default:
                    return "normal: onMediaPlayerAddedForce media use oldkey=" + this.$key + ", key=" + ((Ref$ObjectRef) this.$removed).element;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$onMediaPlayerRemoveByPackage$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC14411 implements Runnable {
        public /* synthetic */ String $packageName;
        public /* synthetic */ String $removedKey;
        public /* synthetic */ LegacyMediaDataManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            String strFindExistingEntry = this.$removedKey;
            if (strFindExistingEntry == null) {
                strFindExistingEntry = this.this$0.getMediaDataManagerEx().findExistingEntry(this.$packageName);
            }
            MediaData mediaData = (MediaData) TypeIntrinsics.asMutableMap(this.this$0.mediaEntries).remove(strFindExistingEntry);
            String str = "onMediaPlayerRemoveByPackage media --key=" + strFindExistingEntry + " removed=" + mediaData;
            Handler handler = OplusNotificationLogger.LOG_HANDLER;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d("Media", "MediaDataManager", "AOD_MEDIA_PANEL-->".concat(str));
            }
            if (mediaData == null || strFindExistingEntry == null) {
                return;
            }
            this.this$0.notifyMediaDataRemoved(strFindExistingEntry, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$onStateUpdate$1, reason: invalid class name and case insensitive filesystem */
    final class C14421 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        final /* synthetic */ PlaybackState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14421(String str, PlaybackState playbackState, Continuation continuation) {
            super(2, continuation);
            this.$key = str;
            this.$state = playbackState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LegacyMediaDataManagerImpl.this.new C14421(this.$key, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14421) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = LegacyMediaDataManagerImpl.this;
                String str = this.$key;
                PlaybackState playbackState = this.$state;
                this.label = 1;
                if (LegacyMediaDataManagerImpl.access$updateState(legacyMediaDataManagerImpl, str, playbackState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$PgCFPKnJUvNlLdzWijDyfJv43es(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("session destroyed for ", str, "MediaDataManager");
        MediaData mediaDataRemove = legacyMediaDataManagerImpl.mediaEntries.remove(str);
        if (mediaDataRemove != null) {
            MediaData mediaDataCopy$default = MediaData.copy$default(mediaDataRemove, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147481599);
            boolean z = mediaDataCopy$default.getToken() != null;
            if (z && mediaDataCopy$default.getSemanticActions() != null) {
                Fragment$5$$ExternalSyntheticOutline0.m("Notification removed but using session actions ", str, "MediaDataManager");
                legacyMediaDataManagerImpl.mediaEntries.put(str, mediaDataCopy$default);
                legacyMediaDataManagerImpl.notifyMediaDataLoaded(str, str, mediaDataCopy$default);
            } else if (mediaDataCopy$default.getSemanticActions() == null) {
                Fragment$5$$ExternalSyntheticOutline0.m("Session destroyed but using notification actions ", str, "MediaDataManager");
                legacyMediaDataManagerImpl.mediaEntries.put(str, mediaDataCopy$default);
                legacyMediaDataManagerImpl.notifyMediaDataLoaded(str, str, mediaDataCopy$default);
            } else if (mediaDataCopy$default.getActive() && !legacyMediaDataManagerImpl.isAbleToResume$1(mediaDataCopy$default)) {
                Fragment$5$$ExternalSyntheticOutline0.m("Removing still-active player ", str, "MediaDataManager");
                legacyMediaDataManagerImpl.notifyMediaDataRemoved(str, false);
                legacyMediaDataManagerImpl.logger.logMediaRemoved(mediaDataCopy$default.getAppUid(), mediaDataCopy$default.getPackageName(), mediaDataCopy$default.getInstanceId());
            } else if (legacyMediaDataManagerImpl.isAbleToResume$1(mediaDataCopy$default)) {
                Log.d("MediaDataManager", "Session (" + z + ") gone for inactive player " + str);
                legacyMediaDataManagerImpl.convertToResumePlayer$1(mediaDataCopy$default, str);
            } else {
                Fragment$5$$ExternalSyntheticOutline0.m("Removing player ", str, "MediaDataManager");
                legacyMediaDataManagerImpl.notifyMediaDataRemoved(str, false);
                legacyMediaDataManagerImpl.logger.logMediaRemoved(mediaDataCopy$default.getAppUid(), mediaDataCopy$default.getPackageName(), mediaDataCopy$default.getInstanceId());
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$z6deMIT-CGo2B6O4kalKetiyC-8, reason: not valid java name */
    public static Unit m6088$r8$lambda$z6deMITCGo2B6O4kalKetiyC8(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, PlaybackState playbackState) {
        BuildersKt.launch$default(legacyMediaDataManagerImpl.applicationScope, null, null, new LegacyMediaDataManagerImpl$2$1(legacyMediaDataManagerImpl, str, playbackState, null), 3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.content.BroadcastReceiver, com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$appChangeReceiver$1] */
    public LegacyMediaDataManagerImpl(Context context, Executor executor, CoroutineDispatcher coroutineDispatcher, DelayableExecutor delayableExecutor, CoroutineDispatcher coroutineDispatcher2, CoroutineScope coroutineScope, MediaControllerFactory mediaControllerFactory, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, MediaTimeoutListener mediaTimeoutListener, MediaResumeListener mediaResumeListener, MediaSessionBasedFilter mediaSessionBasedFilter, MediaDeviceManager mediaDeviceManager, MediaDataCombineLatest mediaDataCombineLatest, LegacyMediaDataFilterImpl legacyMediaDataFilterImpl, boolean z, boolean z2, SystemClock systemClock, MediaFlags mediaFlags, MediaUiEventLogger mediaUiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy, MediaLogger mediaLogger, OplusMediaDataManagerEx oplusMediaDataManagerEx, CoroutineScope coroutineScope2) {
        this.context = context;
        this.backgroundExecutor = executor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.foregroundExecutor = delayableExecutor;
        this.mainDispatcher = coroutineDispatcher2;
        this.applicationScope = coroutineScope;
        this.mediaControllerFactory = mediaControllerFactory;
        this.broadcastDispatcher = broadcastDispatcher;
        this.mediaDeviceManager = mediaDeviceManager;
        this.mediaDataFilter = legacyMediaDataFilterImpl;
        this.useMediaResumption = z;
        this.useQsMediaPlayer = z2;
        this.systemClock = systemClock;
        this.mediaFlags = mediaFlags;
        this.logger = mediaUiEventLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mediaDataLoader = lazy;
        this.mediaLogger = mediaLogger;
        this.mediaDataManagerEx = oplusMediaDataManagerEx;
        this.backgroundScope = coroutineScope2;
        this.themeText = Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.internalListeners = linkedHashSet;
        this.mediaEntries = Collections.synchronizedMap(new LinkedHashMap());
        ?? r5 = new BroadcastReceiver() { // from class: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$appChangeReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String[] stringArrayExtra;
                String encodedSchemeSpecificPart;
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1001645458) {
                        if (iHashCode != -757780528) {
                            if (iHashCode != 525384130 || !action.equals("android.intent.action.PACKAGE_REMOVED")) {
                                return;
                            }
                        } else if (!action.equals("android.intent.action.PACKAGE_RESTARTED")) {
                            return;
                        }
                        Uri data = intent.getData();
                        if (data == null || (encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart()) == null) {
                            return;
                        }
                        LegacyMediaDataManagerImpl.access$removeAllForPackage(this.this$0, encodedSchemeSpecificPart);
                        return;
                    }
                    if (action.equals("android.intent.action.PACKAGES_SUSPENDED") && (stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_package_list")) != null) {
                        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                        for (String str : stringArrayExtra) {
                            str.getClass();
                            LegacyMediaDataManagerImpl.access$removeAllForPackage(legacyMediaDataManagerImpl, str);
                        }
                    }
                }
            }
        };
        this.appChangeReceiver = r5;
        dumpManager.registerNormalDumpable("MediaDataManager", this);
        linkedHashSet.add(mediaTimeoutListener);
        linkedHashSet.add(mediaResumeListener);
        linkedHashSet.add(mediaSessionBasedFilter);
        mediaSessionBasedFilter.addListener(mediaDeviceManager);
        mediaSessionBasedFilter.addListener(mediaDataCombineLatest);
        mediaDeviceManager.addListener(mediaDataCombineLatest);
        mediaDataCombineLatest.addListener(legacyMediaDataFilterImpl);
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = new LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0(0);
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mediaTimeoutListener.setTimeoutCallback(legacyMediaDataManagerImpl$$ExternalSyntheticLambda0);
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda02 = new LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0(1);
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        mediaTimeoutListener.setStateCallback(legacyMediaDataManagerImpl$$ExternalSyntheticLambda02);
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2 legacyMediaDataManagerImpl$$ExternalSyntheticLambda2 = new LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2();
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        mediaTimeoutListener.setSessionCallback(legacyMediaDataManagerImpl$$ExternalSyntheticLambda2);
        mediaResumeListener.setManager(this);
        legacyMediaDataFilterImpl.setMediaDataManager(this);
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, r5, new IntentFilter("android.intent.action.PACKAGES_SUSPENDED"), null, UserHandle.ALL, 0, 48);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
        intentFilter.addDataScheme("package");
        context.registerReceiver(r5, intentFilter);
        oplusMediaDataManagerEx.init(this);
    }

    public static final Object access$loadMediaDataForResumption(int i, PendingIntent pendingIntent, MediaDescription mediaDescription, MediaSession.Token token, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, Runnable runnable, String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(legacyMediaDataManagerImpl.backgroundDispatcher, new LegacyMediaDataManagerImpl$loadMediaDataForResumption$2(i, pendingIntent, mediaDescription, token, legacyMediaDataManagerImpl, runnable, str2, str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final Object access$loadMediaDataWithLoader(StatusBarNotification statusBarNotification, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, String str2, Continuation continuation, boolean z, boolean z2) {
        Object objWithContext = BuildersKt.withContext(legacyMediaDataManagerImpl.backgroundDispatcher, new LegacyMediaDataManagerImpl$loadMediaDataWithLoader$2(statusBarNotification, legacyMediaDataManagerImpl, str, str2, null, z2, z), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x031f A[Catch: all -> 0x0335, TRY_ENTER, TryCatch #10 {all -> 0x0335, blocks: (B:102:0x031f, B:104:0x0327, B:106:0x032d, B:109:0x033b, B:114:0x0356, B:121:0x036f), top: B:183:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f9 A[Catch: all -> 0x0467, TryCatch #1 {all -> 0x0467, blocks: (B:88:0x02e6, B:95:0x030e, B:97:0x0314, B:112:0x0348, B:119:0x0365, B:126:0x037e, B:125:0x0379, B:118:0x0360, B:91:0x02f9), top: B:165:0x02e6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadPlayerMediaDataInBg(com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl r43, java.lang.String r44, com.oplus.media.OplusMediaPlayerInfo r45, java.lang.String r46, kotlin.coroutines.jvm.internal.ContinuationImpl r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl.access$loadPlayerMediaDataInBg(com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl, java.lang.String, com.oplus.media.OplusMediaPlayerInfo, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$removeAllForPackage(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str) {
        Assert.isMainThread();
        Map<String, MediaData> map = legacyMediaDataManagerImpl.mediaEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, MediaData> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().getPackageName(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            removeEntry$default(legacyMediaDataManagerImpl, (String) ((Map.Entry) it.next()).getKey(), false, 6);
        }
    }

    public static final Object access$updateState(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, PlaybackState playbackState, SuspendLambda suspendLambda) {
        MediaData mediaData = legacyMediaDataManagerImpl.mediaEntries.get(str);
        if (mediaData != null) {
            Object objWithContext = BuildersKt.withContext(legacyMediaDataManagerImpl.backgroundDispatcher, new LegacyMediaDataManagerImpl$updateState$2$1(mediaData, legacyMediaDataManagerImpl, str, playbackState, null), suspendLambda);
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
        }
        return Unit.INSTANCE;
    }

    public static void removeEntry$default(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        String strM = FileProvider$$ExternalSyntheticOutline0.m("remove Media Entry-->", str);
        Handler handler = OplusNotificationLogger.LOG_HANDLER;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("Media", "MediaDataManager", "AOD_MEDIA_PANEL-->".concat(strM));
        }
        MediaData mediaDataRemove = legacyMediaDataManagerImpl.mediaEntries.remove(str);
        if (mediaDataRemove != null) {
            legacyMediaDataManagerImpl.logger.logMediaRemoved(mediaDataRemove.getAppUid(), mediaDataRemove.getPackageName(), mediaDataRemove.getInstanceId());
        }
        legacyMediaDataManagerImpl.notifyMediaDataRemoved(str, z);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void addListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter.addListener(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void addResumptionControls(int i, MediaDescription mediaDescription, Runnable runnable, MediaSession.Token token, String str, PendingIntent pendingIntent, String str2) throws PackageManager.NameNotFoundException {
        int iIntValue;
        String str3 = str2;
        if (!this.mediaEntries.containsKey(str3)) {
            InstanceId newInstanceId = this.logger.getNewInstanceId();
            try {
                ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(str3, 0);
                Integer numValueOf = applicationInfo != null ? Integer.valueOf(applicationInfo.uid) : null;
                numValueOf.getClass();
                iIntValue = numValueOf.intValue();
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaDataManager", "Could not get app UID for " + str3, e);
                iIntValue = -1;
            }
            int i2 = iIntValue;
            MediaData loading = LegacyMediaDataManagerImplKt.getLOADING();
            ((SystemClockImpl) this.systemClock).getClass();
            str3 = str2;
            this.mediaEntries.put(str3, MediaData.copy$default(loading, 0, null, null, null, null, null, null, str2, null, null, null, runnable, null, null, 0L, System.currentTimeMillis(), newInstanceId, i2, null, 1928264703));
            logSingleVsMultipleMediaAdded$1(i2, str3, newInstanceId);
            this.logger.logResumeMediaAdded(i2, str3, newInstanceId);
        }
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(i, pendingIntent, mediaDescription, token, this, runnable, str, str3, null), 3);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public boolean checkPlayBackStateActive(PlaybackState playbackState, String str, String str2, CharSequence charSequence, CharSequence charSequence2) {
        if (this.mediaDataManagerEx.isPlaybackActive(playbackState != null ? Integer.valueOf(playbackState.getState()) : null)) {
            return true;
        }
        OplusNotificationLogger.logMediaPanel("MediaDataManager", "checkPlayBackStateActive false key=" + str + " playbackState?.state=" + (playbackState != null ? Integer.valueOf(playbackState.getState()) : null));
        if (!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(charSequence2)) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MediaDataManager-->checkPlayBackStateActive notMusicData and return");
        }
        onMediaPlayerRemoveByPackage(str2, str);
        return false;
    }

    public final void convertToResumePlayer$1(MediaData mediaData, String str) {
        MediaAction mediaAction;
        Log.d("MediaDataManager", "Converting " + str + " to resume");
        CharSequence song = mediaData.getSong();
        if (song == null || StringsKt__StringsKt.isBlank(song)) {
            Log.e("MediaDataManager", "Description incomplete");
            notifyMediaDataRemoved(str, false);
            this.logger.logMediaRemoved(mediaData.getAppUid(), mediaData.getPackageName(), mediaData.getInstanceId());
            return;
        }
        Runnable resumeAction = mediaData.getResumeAction();
        if (resumeAction != null) {
            OplusMediaDataManagerEx oplusMediaDataManagerEx = this.mediaDataManagerEx;
            int i = this.themeText;
            MediaAction resumeMediaAction = oplusMediaDataManagerEx.getResumeMediaAction(resumeAction, i);
            if (resumeMediaAction == null) {
                resumeMediaAction = new MediaAction(Icon.createWithResource(this.context, com.android.systemui.R.drawable.ic_media_play_button).setTint(i).loadDrawable(this.context), resumeAction, this.context.getString(com.android.systemui.R.string.controls_media_button_play), this.context.getDrawable(com.android.systemui.R.drawable.ic_media_play_button_container), null, null, 48);
            }
            mediaAction = resumeMediaAction;
        } else {
            mediaAction = null;
        }
        if (mediaAction == null || CollectionsKt__CollectionsJVMKt.listOf(mediaAction) == null) {
            CollectionsKt__CollectionsKt.emptyList();
        }
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(mediaData.getPackageName());
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaData, 0, null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(0), new MediaButton(mediaAction, (MediaAction) null, (MediaAction) null, (MediaAction) null, (MediaAction) null, false, false, 254), null, launchIntentForPackage != null ? PendingIntent.getActivity(this.context, 0, launchIntentForPackage, 67108864) : null, null, null, null, null, Boolean.FALSE, mediaData.getActive() ? MediaProcessingHelperKt.getActiveTimestamp(this.systemClock) : mediaData.getLastActive(), 0L, null, 0, null, 2132501631);
        String packageName = mediaData.getPackageName();
        boolean z = this.mediaEntries.put(packageName, mediaDataCopy$default) == null;
        ExifInterface$$ExternalSyntheticOutline1.m(AuthenticationResultModel$$ExternalSyntheticOutline0.m("migrating? ", " from ", str, z, " -> "), packageName, "MediaDataManager");
        if (z) {
            notifyMediaDataLoaded(packageName, str, mediaDataCopy$default);
        } else {
            notifyMediaDataRemoved(str, false);
            notifyMediaDataLoaded(packageName, packageName, mediaDataCopy$default);
        }
        this.logger.logActiveConvertedToResume(mediaDataCopy$default.getAppUid(), packageName, mediaDataCopy$default.getInstanceId());
        Map<String, MediaData> map = this.mediaEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, MediaData> entry : map.entrySet()) {
            entry.getKey();
            if (entry.getValue().getResumption()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int size = linkedHashMap.size();
        if (size > 5) {
            for (Pair pair : CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap), new LegacyMediaDataManagerImpl$convertToResumePlayer$$inlined$sortedBy$1()).subList(0, size - 5)) {
                String str2 = (String) pair.component1();
                MediaData mediaData2 = (MediaData) pair.component2();
                Fragment$5$$ExternalSyntheticOutline0.m("Removing excess control ", str2, "MediaDataManager");
                this.mediaEntries.remove(str2);
                notifyMediaDataRemoved(str2, false);
                this.logger.logMediaRemoved(mediaData2.getAppUid(), mediaData2.getPackageName(), mediaData2.getInstanceId());
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public MediaButton createOplusActionsFromState(String str, MediaController mediaController, MediaFlags mediaFlags, UserHandle userHandle, List<Integer> list, MediaData mediaData) {
        return this.mediaDataManagerEx.createActionsFromState(str, mediaController, mediaFlags, userHandle, list, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public boolean dismissMediaData(String str, long j, boolean z) {
        boolean z2 = this.mediaEntries.get(str) != null;
        Executor executor = this.backgroundExecutor;
        RunnableC14371 runnableC14371 = new RunnableC14371();
        runnableC14371.this$0 = this;
        runnableC14371.$key = str;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14371);
        DelayableExecutor delayableExecutor = this.foregroundExecutor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$key = str;
        anonymousClass2.$userInitiated = z;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(anonymousClass2, j);
        return z2;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("internalListeners: " + this.internalListeners);
        printWriter.println("externalListeners: " + this.mediaDataFilter.getListeners());
        printWriter.println("mediaEntries: " + this.mediaEntries);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "useMediaResumption: ", this.useMediaResumption);
        this.mediaDataManagerEx.dump(printWriter);
    }

    public final String findExistingEntry(String str, String str2) {
        if (this.mediaEntries.containsKey(str)) {
            return str;
        }
        if (this.mediaEntries.containsKey(str2)) {
            return str2;
        }
        return null;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public MediaData getMediaData(String str) {
        return this.mediaEntries.get(str);
    }

    public final OplusMediaDataManagerEx getMediaDataManagerEx() {
        return this.mediaDataManagerEx;
    }

    public final MediaDeviceManager getMediaDeviceManager() {
        return this.mediaDeviceManager;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public MediaSession.Token getSessionToken(StatusBarNotification statusBarNotification) {
        return this.mediaDataManagerEx.getSessionToken(statusBarNotification, this.mediaDataManagerEx.isMediaCustomNotification(statusBarNotification));
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasActiveMedia() {
        return this.mediaDataFilter.hasActiveMedia();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasAnyMedia() {
        return this.mediaDataFilter.hasAnyMedia();
    }

    public final boolean isAbleToResume$1(MediaData mediaData) {
        return this.useMediaResumption && mediaData.getResumeAction() != null && (mediaData.playbackLocation == 0);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public boolean isOplusCustomMediaNotification(boolean z, NotificationEntry notificationEntry) {
        return this.mediaDataManagerEx.isOplusCustomMediaNotification(z, notificationEntry);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ Bitmap loadBitmapFromUri(MediaMetadata mediaMetadata) {
        return super.loadBitmapFromUri(mediaMetadata);
    }

    public final void loadMediaData(String str, StatusBarNotification statusBarNotification, String str2, boolean z, boolean z2) {
        BuildersKt.launch$default(this.applicationScope, null, null, new C14381(statusBarNotification, this, str, str2, null, z, z2), 3);
    }

    public final void logSingleVsMultipleMediaAdded$1(int i, String str, InstanceId instanceId) {
        if (this.mediaEntries.size() == 1) {
            this.logger.logSingleMediaPlayerInCarousel(i, str, instanceId);
        } else if (this.mediaEntries.size() == 2) {
            this.logger.logMultipleMediaPlayersInCarousel(i, str, instanceId);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void notifyMediaDataLoaded(String str, String str2, MediaData mediaData) {
        LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 = new LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1(2);
        legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$key = str;
        legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$oldKey = str2;
        legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$packageName = mediaData;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1);
        Iterator<T> it = this.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaData, true);
        }
    }

    public final void notifyMediaDataRemoved(String str, boolean z) {
        CallableC14391 callableC14391 = new CallableC14391();
        callableC14391.$key = str;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", callableC14391);
        Iterator<T> it = this.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, String str3) {
        String strM = CursorUtil$$ExternalSyntheticOutline0.m("MediaDataManager#onMediaDataLoaded, key:", str, ", reason:", str3);
        if (!Trace.isTagEnabled(4096L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            Assert.isMainThread();
            if (this.mediaEntries.containsKey(str)) {
                this.mediaEntries.put(str, mediaData);
                OplusMediaDataManagerEx oplusMediaDataManagerEx = this.mediaDataManagerEx;
                oplusMediaDataManagerEx.getClass();
                if (oplusMediaDataManagerEx instanceof OplusMediaDataManagerExImpl) {
                    LegacyMediaDataManagerImpl$onMediaDataLoaded$1$1 legacyMediaDataManagerImpl$onMediaDataLoaded$1$1 = new LegacyMediaDataManagerImpl$onMediaDataLoaded$1$1();
                    legacyMediaDataManagerImpl$onMediaDataLoaded$1$1.$reason = str3;
                    legacyMediaDataManagerImpl$onMediaDataLoaded$1$1.$key = str;
                    legacyMediaDataManagerImpl$onMediaDataLoaded$1$1.$oldKey = str2;
                    legacyMediaDataManagerImpl$onMediaDataLoaded$1$1.$data = mediaData;
                    VarHandle.storeStoreFence();
                    OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", legacyMediaDataManagerImpl$onMediaDataLoaded$1$1);
                    this.mediaDataManagerEx.onMediaDataLoaded(str, str2, mediaData);
                } else {
                    notifyMediaDataLoaded(str, str2, mediaData);
                }
            } else {
                OplusNotificationLogger.logMediaPanelNotShow("MediaDataManager", "key = " + str + ", mediaEntries not containsKey this key");
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onMediaPlayerAdded(OplusMediaPlayerInfo oplusMediaPlayerInfo) {
        int i;
        Object next;
        Iterator it = CollectionsKt___CollectionsKt.toList(this.mediaEntries.keySet()).iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (StringsKt__StringsKt.contains((CharSequence) next, (CharSequence) oplusMediaPlayerInfo.getPackageName(), false)) {
                    break;
                }
            }
        }
        if (((String) next) != null) {
            onMediaPlayerRemove(oplusMediaPlayerInfo);
            return;
        }
        String playerId = oplusMediaPlayerInfo.getPlayerId();
        String strM = FileProvider$$ExternalSyntheticOutline0.m("MediaDataManager#onMediaPlayerAdded, playerId:", playerId);
        if (!Trace.isTagEnabled(4096L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            String packageName = oplusMediaPlayerInfo.getPackageName();
            playerId.getClass();
            packageName.getClass();
            String strFindExistingEntry = findExistingEntry(playerId, packageName);
            LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 = new LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1(i);
            legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$key = playerId;
            legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$oldKey = strFindExistingEntry;
            legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$packageName = packageName;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1);
            if (strFindExistingEntry == null) {
                this.mediaEntries.put(playerId, MediaData.copy$default(LegacyMediaDataManagerImplKt.getLOADING(), 0, null, null, null, null, null, null, packageName, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147482623));
            } else if (!strFindExistingEntry.equals(playerId)) {
                MediaData mediaDataRemove = this.mediaEntries.remove(strFindExistingEntry);
                if (mediaDataRemove == null) {
                    this.mediaEntries.put(playerId, MediaData.copy$default(LegacyMediaDataManagerImplKt.getLOADING(), 0, null, null, null, null, null, null, packageName, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147482623));
                } else {
                    this.mediaEntries.put(playerId, mediaDataRemove);
                }
            }
            BuildersKt.launch$default(this.backgroundScope, ExecutorsKt.from(this.backgroundExecutor), null, new LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$2(this, playerId, oplusMediaPlayerInfo, strFindExistingEntry, null), 2);
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onMediaPlayerAddedForce(OplusMediaPlayerInfo oplusMediaPlayerInfo, String str) {
        int i;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = oplusMediaPlayerInfo.getPlayerId();
        String packageName = oplusMediaPlayerInfo.getPackageName();
        CallableC14401 callableC14401 = new CallableC14401(1);
        callableC14401.$removed = ref$ObjectRef;
        callableC14401.$key = packageName;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", callableC14401);
        packageName.getClass();
        ?? FindExistingEntry = findExistingEntry(str, packageName);
        if (FindExistingEntry != 0) {
            if (!FindExistingEntry.equals(ref$ObjectRef.element)) {
                i = 2;
                CallableC14401 callableC144012 = new CallableC14401(i);
                callableC144012.$key = FindExistingEntry;
                callableC144012.$removed = ref$ObjectRef;
                VarHandle.storeStoreFence();
                OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", callableC144012);
                ref$ObjectRef.element = FindExistingEntry;
            }
            BuildersKt.launch$default(this.backgroundScope, ExecutorsKt.from(this.backgroundExecutor), null, new AnonymousClass3(ref$ObjectRef, oplusMediaPlayerInfo, FindExistingEntry, null), i);
        }
        this.mediaEntries.put(ref$ObjectRef.element, MediaData.copy$default(LegacyMediaDataManagerImplKt.getLOADING(), 0, null, null, null, null, null, null, packageName, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147482623));
        i = 2;
        BuildersKt.launch$default(this.backgroundScope, ExecutorsKt.from(this.backgroundExecutor), null, new AnonymousClass3(ref$ObjectRef, oplusMediaPlayerInfo, FindExistingEntry, null), i);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onMediaPlayerRemove(OplusMediaPlayerInfo oplusMediaPlayerInfo) {
        String playerId = oplusMediaPlayerInfo.getPlayerId();
        MediaData mediaDataRemove = this.mediaEntries.remove(playerId);
        CallableC14401 callableC14401 = new CallableC14401(0);
        callableC14401.$key = playerId;
        callableC14401.$removed = mediaDataRemove;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", callableC14401);
        if (mediaDataRemove == null || playerId == null) {
            return;
        }
        notifyMediaDataRemoved(playerId, false);
    }

    public final void onMediaPlayerRemoveByPackage(String str, String str2) {
        DelayableExecutor delayableExecutor = this.foregroundExecutor;
        RunnableC14411 runnableC14411 = new RunnableC14411();
        runnableC14411.$removedKey = str2;
        runnableC14411.this$0 = this;
        runnableC14411.$packageName = str;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(runnableC14411);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onNotificationAdded(String str, NotificationEntry notificationEntry) {
        StatusBarNotification sbn = notificationEntry.getSbn();
        boolean z = true;
        if (this.mediaDataManagerEx.isOplusMediaDataSource()) {
            String strM = CursorUtil$$ExternalSyntheticOutline0.m("LegacyMediaDataManagerImpl#onNotificationAdded ", str, ", ", notificationEntry.getSbn().getKey());
            if (!Trace.isTagEnabled(4096L)) {
                strM = null;
            }
            z = strM != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, strM);
            }
            try {
                onNotificationAddedEx(str, sbn);
                this.mediaDataManagerEx.createActionsFromNotification(notificationEntry);
                if (z) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        }
        if (!this.mediaDataManagerEx.needLoadMediaData(this.useQsMediaPlayer, MediaDataManager.Companion.isMediaNotification(sbn), sbn)) {
            onNotificationRemoved(str);
            return;
        }
        Assert.isMainThread();
        String strFindExistingEntry = findExistingEntry(str, sbn.getPackageName());
        if (strFindExistingEntry == null) {
            InstanceId newInstanceId = this.logger.getNewInstanceId();
            MediaData loading = LegacyMediaDataManagerImplKt.getLOADING();
            String packageName = sbn.getPackageName();
            ((SystemClockImpl) this.systemClock).getClass();
            this.mediaEntries.put(str, MediaData.copy$default(loading, 0, null, null, null, null, null, null, packageName, null, null, null, null, null, null, 0L, System.currentTimeMillis(), newInstanceId, 0, null, 2063596543));
            z = false;
            z = true;
        } else if (strFindExistingEntry.equals(str)) {
            z = false;
        } else {
            MediaData mediaDataRemove = this.mediaEntries.remove(strFindExistingEntry);
            mediaDataRemove.getClass();
            this.mediaEntries.put(str, mediaDataRemove);
            z = true;
        }
        loadMediaData(str, sbn, strFindExistingEntry, z, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.String] */
    public final void onNotificationAddedEx(String str, StatusBarNotification statusBarNotification) {
        this.mediaDataManagerEx.onNotificationAdded(str, statusBarNotification);
        if (!MediaDataManager.Companion.isMediaNotification(statusBarNotification) && !this.mediaDataManagerEx.isMediaCustomNotification(statusBarNotification)) {
            onNotificationRemoved(str);
            return;
        }
        Assert.isMainThread();
        String playerId = this.mediaDataManagerEx.getPlayerId(statusBarNotification.getPackageName());
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        T tFindExistingEntry = playerId != null ? findExistingEntry(playerId, statusBarNotification.getPackageName()) : 0;
        ref$ObjectRef.element = tFindExistingEntry;
        if (tFindExistingEntry == 0) {
            ref$ObjectRef.element = findExistingEntry(str, statusBarNotification.getPackageName());
        }
        T t = ref$ObjectRef.element;
        boolean z = true;
        if (t == 0) {
            this.mediaEntries.put(str, MediaData.copy$default(LegacyMediaDataManagerImplKt.getLOADING(), 0, null, null, null, null, null, null, statusBarNotification.getPackageName(), null, null, null, null, null, null, 0L, 0L, this.logger.getNewInstanceId(), 0, null, 2080373759));
        } else if (t.equals(str)) {
            z = false;
        } else {
            MediaData mediaDataRemove = this.mediaEntries.remove(ref$ObjectRef.element);
            if (mediaDataRemove != null) {
                this.mediaEntries.put(str, mediaDataRemove);
                onMediaDataLoaded(str, (String) ref$ObjectRef.element, mediaDataRemove, "onNotificationAddedEx");
            }
        }
        LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 = new LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1(3);
        legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$key = str;
        legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$packageName = ref$ObjectRef;
        legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1.$oldKey = playerId;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaDataManager", legacyMediaDataManagerImpl$onMediaPlayerAdded$1$1);
        loadMediaData(str, statusBarNotification, (String) ref$ObjectRef.element, z, false);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onNotificationRemoved(String str) {
        Assert.isMainThread();
        this.mediaDataManagerEx.onNotificationRemoved(str, "onNotificationRemoved");
        MediaData mediaDataRemove = this.mediaEntries.remove(str);
        if (mediaDataRemove == null) {
            return;
        }
        if (this.keyguardUpdateMonitor.isUserInLockdown(mediaDataRemove.getUserId())) {
            this.logger.logMediaRemoved(mediaDataRemove.getAppUid(), mediaDataRemove.getPackageName(), mediaDataRemove.getInstanceId());
        } else if (isAbleToResume$1(mediaDataRemove)) {
            convertToResumePlayer$1(mediaDataRemove, str);
        } else {
            notifyMediaDataRemoved(str, false);
            this.logger.logMediaRemoved(mediaDataRemove.getAppUid(), mediaDataRemove.getPackageName(), mediaDataRemove.getInstanceId());
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onStateUpdate(String str, PlaybackState playbackState) {
        BuildersKt.launch$default(this.applicationScope, null, null, new C14421(str, playbackState, null), 3);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onSwipeToDismiss() {
        this.mediaDataFilter.onSwipeToDismiss();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void removeEntry(NotificationEntry notificationEntry) {
        super.removeEntry(notificationEntry);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void removeListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter.removeListener(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    /* renamed from: setInactive */
    public void mo6089setInactive(String str, boolean z, boolean z2) {
        MediaData mediaData = this.mediaEntries.get(str);
        if (mediaData != null) {
            if (z && !z2) {
                this.logger.logMediaTimeout(mediaData.getAppUid(), mediaData.getPackageName(), mediaData.getInstanceId());
            }
            boolean z3 = !z;
            if (mediaData.getActive() == z3 && !z2) {
                if (mediaData.getResumption()) {
                    OplusNotificationLogger.logAodMediaPanel("MediaDataManager", "timing out resume player " + str);
                    dismissMediaData(str, 0L, false);
                    return;
                }
                return;
            }
            if (mediaData.getActive()) {
                mediaData.setLastActive(MediaProcessingHelperKt.getActiveTimestamp(this.systemClock));
            }
            mediaData.setActive(z3);
            OplusNotificationLogger.logAodMediaPanel("MediaDataManager", "setInactive " + str + " timedOut: " + z + " dismissMediaData:" + z2);
            if (z2 || mediaData.getActive()) {
                onMediaDataLoaded(str, str, mediaData, "setInactive");
            } else {
                removeEntry$default(this, str, z2, 2);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void setMediaResumptionEnabled(boolean z) {
        if (this.useMediaResumption == z) {
            return;
        }
        this.useMediaResumption = z;
        if (z) {
            return;
        }
        Map<String, MediaData> map = this.mediaEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, MediaData> entry : map.entrySet()) {
            if (!entry.getValue().getActive()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            this.mediaEntries.remove(entry2.getKey());
            notifyMediaDataRemoved((String) entry2.getKey(), false);
            this.logger.logMediaRemoved(((MediaData) entry2.getValue()).getAppUid(), ((MediaData) entry2.getValue()).getPackageName(), ((MediaData) entry2.getValue()).getInstanceId());
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void setResumeAction(String str, Runnable runnable) {
        MediaData mediaData = this.mediaEntries.get(str);
        if (mediaData != null) {
            mediaData.setResumeAction(runnable);
            mediaData.setHasCheckedForResume(true);
        }
    }

    public LegacyMediaDataManagerImpl(Context context, ThreadFactory threadFactory, CoroutineDispatcher coroutineDispatcher, DelayableExecutor delayableExecutor, CoroutineDispatcher coroutineDispatcher2, CoroutineScope coroutineScope, MediaControllerFactory mediaControllerFactory, DumpManager dumpManager, BroadcastDispatcher broadcastDispatcher, MediaTimeoutListener mediaTimeoutListener, MediaResumeListener mediaResumeListener, MediaSessionBasedFilter mediaSessionBasedFilter, MediaDeviceManager mediaDeviceManager, MediaDataCombineLatest mediaDataCombineLatest, LegacyMediaDataFilterImpl legacyMediaDataFilterImpl, SystemClock systemClock, MediaFlags mediaFlags, MediaUiEventLogger mediaUiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy, MediaLogger mediaLogger, OplusMediaDataManagerEx oplusMediaDataManagerEx, CoroutineScope coroutineScope2) {
        this(context, ((ThreadFactoryImpl) threadFactory).buildExecutorOnNewThread("MediaDataManager"), coroutineDispatcher, delayableExecutor, coroutineDispatcher2, coroutineScope, mediaControllerFactory, broadcastDispatcher, dumpManager, mediaTimeoutListener, mediaResumeListener, mediaSessionBasedFilter, mediaDeviceManager, mediaDataCombineLatest, legacyMediaDataFilterImpl, com.android.systemui.util.Utils.useMediaResumption(context), com.android.systemui.util.Utils.useQsMediaPlayer(context), systemClock, mediaFlags, mediaUiEventLogger, keyguardUpdateMonitor, lazy, mediaLogger, oplusMediaDataManagerEx, coroutineScope2);
    }
}
