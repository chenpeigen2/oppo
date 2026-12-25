package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import android.media.MediaDescription;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.data.repository.MediaDataRepository;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.util.Assert;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDataProcessor implements CoreStartable {
    public static final Companion Companion = new Companion();
    private final MediaDataProcessor$appChangeReceiver$1 appChangeReceiver;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Executor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final DumpManager dumpManager;
    private final DelayableExecutor foregroundExecutor;
    private final Set<Listener> internalListeners;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final MediaUiEventLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final MediaControllerFactory mediaControllerFactory;
    private final Lazy mediaDataLoader;
    private final MediaDataRepository mediaDataRepository;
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
    public interface Listener {
        default void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        }

        default void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        }

        default void onMediaDataRemoved(String str, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$addResumptionControls$1, reason: invalid class name */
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
        final /* synthetic */ MediaDataProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, PendingIntent pendingIntent, MediaDescription mediaDescription, MediaSession.Token token, MediaDataProcessor mediaDataProcessor, Runnable runnable, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mediaDataProcessor;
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
            MediaDataProcessor mediaDataProcessor = this.this$0;
            int i = this.$userId;
            MediaDescription mediaDescription = this.$desc;
            Runnable runnable = this.$action;
            return new AnonymousClass1(i, this.$appIntent, mediaDescription, this.$token, mediaDataProcessor, runnable, this.$appName, this.$packageName, continuation);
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
                MediaDataProcessor mediaDataProcessor = this.this$0;
                int i2 = this.$userId;
                MediaDescription mediaDescription = this.$desc;
                Runnable runnable = this.$action;
                MediaSession.Token token = this.$token;
                String str = this.$appName;
                PendingIntent pendingIntent = this.$appIntent;
                String str2 = this.$packageName;
                this.label = 1;
                if (MediaDataProcessor.access$loadMediaDataForResumption(i2, pendingIntent, mediaDescription, token, mediaDataProcessor, runnable, str, str2, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$dismissMediaData$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC14471 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ MediaDataProcessor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaSession.Token token;
            MediaData mediaData = (MediaData) ((Map) this.this$0.mediaDataRepository.getMediaEntries().getValue()).get(this.$key);
            if (mediaData != null) {
                MediaDataProcessor mediaDataProcessor = this.this$0;
                if (mediaData.playbackLocation != 0 || (token = mediaData.getToken()) == null) {
                    return;
                }
                mediaDataProcessor.mediaControllerFactory.create(token).getTransportControls().stop();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$dismissMediaData$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ MediaDataProcessor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaDataProcessor.removeEntry$default(this.this$0, this.$key, this.$userInitiated, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$appChangeReceiver$1] */
    public MediaDataProcessor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Executor executor, DelayableExecutor delayableExecutor, CoroutineDispatcher coroutineDispatcher2, MediaControllerFactory mediaControllerFactory, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, boolean z, boolean z2, SystemClock systemClock, MediaFlags mediaFlags, MediaUiEventLogger mediaUiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, MediaDataRepository mediaDataRepository, Lazy lazy, MediaLogger mediaLogger) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.backgroundExecutor = executor;
        this.foregroundExecutor = delayableExecutor;
        this.mainDispatcher = coroutineDispatcher2;
        this.mediaControllerFactory = mediaControllerFactory;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dumpManager = dumpManager;
        this.useMediaResumption = z;
        this.useQsMediaPlayer = z2;
        this.systemClock = systemClock;
        this.mediaFlags = mediaFlags;
        this.logger = mediaUiEventLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mediaDataRepository = mediaDataRepository;
        this.mediaDataLoader = lazy;
        this.mediaLogger = mediaLogger;
        this.themeText = Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
        this.internalListeners = new LinkedHashSet();
        this.appChangeReceiver = new BroadcastReceiver() { // from class: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$appChangeReceiver$1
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
                        MediaDataProcessor.access$removeAllForPackage(this.this$0, encodedSchemeSpecificPart);
                        return;
                    }
                    if (action.equals("android.intent.action.PACKAGES_SUSPENDED") && (stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_package_list")) != null) {
                        MediaDataProcessor mediaDataProcessor = this.this$0;
                        for (String str : stringArrayExtra) {
                            str.getClass();
                            MediaDataProcessor.access$removeAllForPackage(mediaDataProcessor, str);
                        }
                    }
                }
            }
        };
    }

    public static final MediaButton access$createActionsFromState(MediaDataProcessor mediaDataProcessor, String str, MediaController mediaController, UserHandle userHandle) {
        if (mediaDataProcessor.mediaFlags.areMediaSessionActionsEnabled(str, userHandle)) {
            return MediaActionsKt.createActionsFromState(mediaDataProcessor.context, str, mediaController, userHandle.getIdentifier());
        }
        return null;
    }

    public static final Object access$loadMediaDataForResumption(int i, PendingIntent pendingIntent, MediaDescription mediaDescription, MediaSession.Token token, MediaDataProcessor mediaDataProcessor, Runnable runnable, String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(mediaDataProcessor.backgroundDispatcher, new MediaDataProcessor$loadMediaDataForResumption$2(i, pendingIntent, mediaDescription, token, mediaDataProcessor, runnable, str2, str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final Object access$loadMediaDataWithLoader(StatusBarNotification statusBarNotification, MediaDataProcessor mediaDataProcessor, String str, String str2, Continuation continuation, boolean z, boolean z2) {
        Object objWithContext = BuildersKt.withContext(mediaDataProcessor.backgroundDispatcher, new MediaDataProcessor$loadMediaDataWithLoader$2(statusBarNotification, mediaDataProcessor, str, str2, null, z2, z), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final void access$removeAllForPackage(MediaDataProcessor mediaDataProcessor, String str) {
        Assert.isMainThread();
        Map map = (Map) mediaDataProcessor.mediaDataRepository.getMediaEntries().getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((MediaData) entry.getValue()).getPackageName(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            removeEntry$default(mediaDataProcessor, (String) ((Map.Entry) it.next()).getKey(), false, 6);
        }
    }

    public static void notifyMediaDataRemoved$default(MediaDataProcessor mediaDataProcessor, String str) {
        Iterator<T> it = mediaDataProcessor.internalListeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onMediaDataRemoved(str, false);
        }
    }

    public static void removeEntry$default(MediaDataProcessor mediaDataProcessor, String str, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        MediaData mediaDataRemoveMediaEntry = mediaDataProcessor.mediaDataRepository.removeMediaEntry(str);
        if (mediaDataRemoveMediaEntry != null) {
            mediaDataProcessor.logger.logMediaRemoved(mediaDataRemoveMediaEntry.getAppUid(), mediaDataRemoveMediaEntry.getPackageName(), mediaDataRemoveMediaEntry.getInstanceId());
        }
        Iterator<T> it = mediaDataProcessor.internalListeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onMediaDataRemoved(str, z);
        }
    }

    public final boolean addInternalListener(Listener listener) {
        return this.internalListeners.add(listener);
    }

    public final void addResumptionControls(int i, MediaDescription mediaDescription, Runnable runnable, MediaSession.Token token, String str, PendingIntent pendingIntent, String str2) {
        int i2;
        String str3 = str2;
        if (!((Map) this.mediaDataRepository.getMediaEntries().getValue()).containsKey(str3)) {
            InstanceId newInstanceId = this.logger.getNewInstanceId();
            try {
                i2 = this.context.getPackageManager().getApplicationInfo(str3, 0).uid;
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaDataProcessor", "Could not get app UID for " + str3, e);
                i2 = -1;
            }
            int i3 = i2;
            MediaData mediaData = new MediaData(0, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 0, null, false, null, false, 0L, 0L, null, 0, false, null, null, Integer.MAX_VALUE);
            ((SystemClockImpl) this.systemClock).getClass();
            str3 = str2;
            this.mediaDataRepository.addMediaEntry(str3, MediaData.copy$default(mediaData, 0, null, null, null, null, null, null, str2, null, null, null, runnable, null, null, 0L, System.currentTimeMillis(), newInstanceId, i3, null, 1928264703));
            logSingleVsMultipleMediaAdded(i3, str3, newInstanceId);
            this.logger.logResumeMediaAdded(i3, str3, newInstanceId);
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(i, pendingIntent, mediaDescription, token, this, runnable, str, str3, null), 7);
    }

    public final void convertToResumePlayer(MediaData mediaData, String str) {
        Log.d("MediaDataProcessor", "Converting " + str + " to resume");
        CharSequence song = mediaData.getSong();
        if (song == null || StringsKt__StringsKt.isBlank(song)) {
            Log.e("MediaDataProcessor", "Description incomplete");
            notifyMediaDataRemoved$default(this, str);
            this.logger.logMediaRemoved(mediaData.getAppUid(), mediaData.getPackageName(), mediaData.getInstanceId());
            return;
        }
        Runnable resumeAction = mediaData.getResumeAction();
        MediaAction mediaAction = resumeAction != null ? new MediaAction(Icon.createWithResource(this.context, com.android.systemui.R.drawable.ic_media_play_button).setTint(this.themeText).loadDrawable(this.context), resumeAction, this.context.getString(com.android.systemui.R.string.controls_media_button_play), this.context.getDrawable(com.android.systemui.R.drawable.ic_media_play_button_container), null, null, 48) : null;
        if (mediaAction == null || CollectionsKt__CollectionsJVMKt.listOf(mediaAction) == null) {
            CollectionsKt__CollectionsKt.emptyList();
        }
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(mediaData.getPackageName());
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaData, 0, null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(0), new MediaButton(mediaAction, (MediaAction) null, (MediaAction) null, (MediaAction) null, (MediaAction) null, false, false, 254), null, launchIntentForPackage != null ? PendingIntent.getActivity(this.context, 0, launchIntentForPackage, 67108864) : null, null, null, null, null, Boolean.FALSE, mediaData.getActive() ? MediaProcessingHelperKt.getActiveTimestamp(this.systemClock) : mediaData.getLastActive(), 0L, null, 0, null, 2132501631);
        String packageName = mediaData.getPackageName();
        boolean z = this.mediaDataRepository.addMediaEntry(packageName, mediaDataCopy$default) == null;
        ExifInterface$$ExternalSyntheticOutline1.m(AuthenticationResultModel$$ExternalSyntheticOutline0.m("migrating? ", " from ", str, z, " -> "), packageName, "MediaDataProcessor");
        if (z) {
            notifyMediaDataLoaded$1(packageName, str, mediaDataCopy$default);
        } else {
            notifyMediaDataRemoved$default(this, str);
            notifyMediaDataLoaded$1(packageName, packageName, mediaDataCopy$default);
        }
        this.logger.logActiveConvertedToResume(mediaDataCopy$default.getAppUid(), packageName, mediaDataCopy$default.getInstanceId());
        Map map = (Map) this.mediaDataRepository.getMediaEntries().getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((MediaData) entry.getValue()).getResumption()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int size = linkedHashMap.size();
        if (size > 5) {
            for (Pair pair : CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap), new MediaDataProcessor$convertToResumePlayer$$inlined$sortedBy$1()).subList(0, size - 5)) {
                String str2 = (String) pair.component1();
                MediaData mediaData2 = (MediaData) pair.component2();
                Fragment$5$$ExternalSyntheticOutline0.m("Removing excess control ", str2, "MediaDataProcessor");
                this.mediaDataRepository.removeMediaEntry(str2);
                notifyMediaDataRemoved$default(this, str2);
                this.logger.logMediaRemoved(mediaData2.getAppUid(), mediaData2.getPackageName(), mediaData2.getInstanceId());
            }
        }
    }

    public final boolean dismissMediaData(InstanceId instanceId, long j, boolean z) {
        Map map = (Map) this.mediaDataRepository.getMediaEntries().getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((MediaData) entry.getValue()).getInstanceId(), instanceId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return false;
        }
        return dismissMediaData((String) CollectionsKt___CollectionsKt.first(linkedHashMap.keySet()), j, z);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("internalListeners: " + this.internalListeners);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "useMediaResumption: ", this.useMediaResumption);
    }

    public final boolean isAbleToResume(MediaData mediaData) {
        return this.useMediaResumption && mediaData.getResumeAction() != null && (mediaData.playbackLocation == 0);
    }

    public final void logSingleVsMultipleMediaAdded(int i, String str, InstanceId instanceId) {
        if (((Map) this.mediaDataRepository.getMediaEntries().getValue()).size() == 1) {
            this.logger.logSingleMediaPlayerInCarousel(i, str, instanceId);
        } else if (((Map) this.mediaDataRepository.getMediaEntries().getValue()).size() == 2) {
            this.logger.logMultipleMediaPlayersInCarousel(i, str, instanceId);
        }
    }

    public final void notifyMediaDataLoaded$1(String str, String str2, MediaData mediaData) {
        Iterator<T> it = this.internalListeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onMediaDataLoaded(str, str2, mediaData, true);
        }
    }

    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        String str3 = Trace.isTagEnabled(4096L) ? "MediaDataProcessor#onMediaDataLoaded" : null;
        boolean z = str3 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str3);
        }
        try {
            Assert.isMainThread();
            if (((Map) this.mediaDataRepository.getMediaEntries().getValue()).containsKey(str)) {
                this.mediaDataRepository.addMediaEntry(str, mediaData);
                notifyMediaDataLoaded$1(str, str2, mediaData);
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void onNotificationAdded(String str, StatusBarNotification statusBarNotification) {
        String str2;
        boolean z;
        boolean z2;
        if (!this.useQsMediaPlayer || !MediaDataManager.Companion.isMediaNotification(statusBarNotification)) {
            onNotificationRemoved(str);
            return;
        }
        Assert.isMainThread();
        String packageName = statusBarNotification.getPackageName();
        Map map = (Map) this.mediaDataRepository.getMediaEntries().getValue();
        if (map.containsKey(str)) {
            str2 = str;
        } else {
            if (!map.containsKey(packageName)) {
                packageName = null;
            }
            str2 = packageName;
        }
        if (str2 == null) {
            InstanceId newInstanceId = this.logger.getNewInstanceId();
            MediaData mediaData = new MediaData(0, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 0, null, false, null, false, 0L, 0L, null, 0, false, null, null, Integer.MAX_VALUE);
            String packageName2 = statusBarNotification.getPackageName();
            ((SystemClockImpl) this.systemClock).getClass();
            this.mediaDataRepository.addMediaEntry(str, MediaData.copy$default(mediaData, 0, null, null, null, null, null, null, packageName2, null, null, null, null, null, null, 0L, System.currentTimeMillis(), newInstanceId, 0, null, 2063596543));
            z2 = false;
            z = true;
        } else {
            if (str2.equals(str)) {
                z = false;
            } else {
                MediaData mediaDataRemoveMediaEntry = this.mediaDataRepository.removeMediaEntry(str2);
                mediaDataRemoveMediaEntry.getClass();
                this.mediaDataRepository.addMediaEntry(str, mediaDataRemoveMediaEntry);
                z = true;
            }
            z2 = z;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new MediaDataProcessor$loadMediaData$1(statusBarNotification, this, str, str2, null, z, z2), 7);
    }

    public final void onNotificationRemoved(String str) {
        Assert.isMainThread();
        MediaData mediaDataRemoveMediaEntry = this.mediaDataRepository.removeMediaEntry(str);
        if (mediaDataRemoveMediaEntry == null) {
            return;
        }
        if (this.keyguardUpdateMonitor.isUserInLockdown(mediaDataRemoveMediaEntry.getUserId())) {
            this.logger.logMediaRemoved(mediaDataRemoveMediaEntry.getAppUid(), mediaDataRemoveMediaEntry.getPackageName(), mediaDataRemoveMediaEntry.getInstanceId());
        } else if (isAbleToResume(mediaDataRemoveMediaEntry)) {
            convertToResumePlayer(mediaDataRemoveMediaEntry, str);
        } else {
            notifyMediaDataRemoved$default(this, str);
            this.logger.logMediaRemoved(mediaDataRemoveMediaEntry.getAppUid(), mediaDataRemoveMediaEntry.getPackageName(), mediaDataRemoveMediaEntry.getInstanceId());
        }
    }

    public final void onSessionDestroyed$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("session destroyed for ", str, "MediaDataProcessor");
        MediaData mediaDataRemoveMediaEntry = this.mediaDataRepository.removeMediaEntry(str);
        if (mediaDataRemoveMediaEntry == null) {
            return;
        }
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaDataRemoveMediaEntry, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147481599);
        boolean z = mediaDataCopy$default.getToken() != null;
        if (z && mediaDataCopy$default.getSemanticActions() != null) {
            Fragment$5$$ExternalSyntheticOutline0.m("Notification removed but using session actions ", str, "MediaDataProcessor");
            this.mediaDataRepository.addMediaEntry(str, mediaDataCopy$default);
            notifyMediaDataLoaded$1(str, str, mediaDataCopy$default);
            return;
        }
        if (mediaDataCopy$default.getSemanticActions() == null) {
            Fragment$5$$ExternalSyntheticOutline0.m("Session destroyed but using notification actions ", str, "MediaDataProcessor");
            this.mediaDataRepository.addMediaEntry(str, mediaDataCopy$default);
            notifyMediaDataLoaded$1(str, str, mediaDataCopy$default);
            return;
        }
        if (mediaDataCopy$default.getActive() && !isAbleToResume(mediaDataCopy$default)) {
            Log.d("MediaDataProcessor", "Removing still-active player " + str);
            notifyMediaDataRemoved$default(this, str);
            this.logger.logMediaRemoved(mediaDataCopy$default.getAppUid(), mediaDataCopy$default.getPackageName(), mediaDataCopy$default.getInstanceId());
            return;
        }
        if (!isAbleToResume(mediaDataCopy$default)) {
            Log.d("MediaDataProcessor", "Removing player " + str);
            notifyMediaDataRemoved$default(this, str);
            this.logger.logMediaRemoved(mediaDataCopy$default.getAppUid(), mediaDataCopy$default.getPackageName(), mediaDataCopy$default.getInstanceId());
            return;
        }
        Log.d("MediaDataProcessor", "Session (" + z + ") gone for inactive player " + str);
        convertToResumePlayer(mediaDataCopy$default, str);
    }

    public final void setInactive(String str, boolean z, boolean z2) {
        MediaData mediaData = (MediaData) ((Map) this.mediaDataRepository.getMediaEntries().getValue()).get(str);
        if (mediaData != null) {
            if (z && !z2) {
                this.logger.logMediaTimeout(mediaData.getAppUid(), mediaData.getPackageName(), mediaData.getInstanceId());
            }
            if (mediaData.getActive() == (!z) && !z2) {
                if (mediaData.getResumption()) {
                    Fragment$5$$ExternalSyntheticOutline0.m("timing out resume player ", str, "MediaDataProcessor");
                    dismissMediaData(str, 0L, false);
                    return;
                }
                return;
            }
            if (mediaData.getActive()) {
                mediaData.setLastActive(MediaProcessingHelperKt.getActiveTimestamp(this.systemClock));
            }
            mediaData.setActive(!z);
            StringBuilder sb = new StringBuilder("Updating ");
            sb.append(str);
            sb.append(" timedOut: ");
            ChildHelper$$ExternalSyntheticOutline0.m("MediaDataProcessor", sb, z);
            onMediaDataLoaded(str, str, mediaData);
        }
    }

    public final void setMediaResumptionEnabled(boolean z) {
        if (this.useMediaResumption == z) {
            return;
        }
        this.useMediaResumption = z;
        if (z) {
            return;
        }
        Map map = (Map) this.mediaDataRepository.getMediaEntries().getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!((MediaData) entry.getValue()).getActive()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            this.mediaDataRepository.removeMediaEntry((String) entry2.getKey());
            notifyMediaDataRemoved$default(this, (String) entry2.getKey());
            this.logger.logMediaRemoved(((MediaData) entry2.getValue()).getAppUid(), ((MediaData) entry2.getValue()).getPackageName(), ((MediaData) entry2.getValue()).getInstanceId());
        }
    }

    public final void setResumeAction(String str, Runnable runnable) {
        MediaData mediaData = (MediaData) ((Map) this.mediaDataRepository.getMediaEntries().getValue()).get(str);
        if (mediaData != null) {
            mediaData.setResumeAction(runnable);
            mediaData.setHasCheckedForResume(true);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }

    public final void updateState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str, PlaybackState playbackState) {
        MediaData mediaData = (MediaData) ((Map) this.mediaDataRepository.getMediaEntries().getValue()).get(str);
        if (mediaData != null) {
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new MediaDataProcessor$updateState$1$1(playbackState, this, mediaData, str, null), 7);
        }
    }

    public MediaDataProcessor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ThreadFactory threadFactory, DelayableExecutor delayableExecutor, CoroutineDispatcher coroutineDispatcher2, MediaControllerFactory mediaControllerFactory, DumpManager dumpManager, BroadcastDispatcher broadcastDispatcher, SystemClock systemClock, MediaFlags mediaFlags, MediaUiEventLogger mediaUiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, MediaDataRepository mediaDataRepository, Lazy lazy, MediaLogger mediaLogger) {
        this(context, coroutineScope, coroutineDispatcher, ((ThreadFactoryImpl) threadFactory).buildExecutorOnNewThread("MediaDataProcessor"), delayableExecutor, coroutineDispatcher2, mediaControllerFactory, broadcastDispatcher, dumpManager, com.android.systemui.util.Utils.useMediaResumption(context), com.android.systemui.util.Utils.useQsMediaPlayer(context), systemClock, mediaFlags, mediaUiEventLogger, keyguardUpdateMonitor, mediaDataRepository, lazy, mediaLogger);
    }

    public final boolean dismissMediaData(String str, long j, boolean z) {
        boolean z2 = ((Map) this.mediaDataRepository.getMediaEntries().getValue()).get(str) != null;
        Executor executor = this.backgroundExecutor;
        RunnableC14471 runnableC14471 = new RunnableC14471();
        runnableC14471.this$0 = this;
        runnableC14471.$key = str;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14471);
        DelayableExecutor delayableExecutor = this.foregroundExecutor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$key = str;
        anonymousClass2.$userInitiated = z;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(anonymousClass2, j);
        return z2;
    }
}
