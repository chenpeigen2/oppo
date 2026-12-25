package com.android.systemui.media.controls.domain.resume;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListenerKt;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaResumeListener implements MediaDataManager.Listener, Dumpable {
    private final Executor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    public int currentUserId;
    private final Executor mainExecutor;
    private ResumeMediaBrowser mediaBrowser;
    private final MediaResumeListener$mediaBrowserCallback$1 mediaBrowserCallback;
    private final ResumeMediaBrowserFactory mediaBrowserFactory;
    public MediaDataManager mediaDataManager;
    private final ConcurrentLinkedQueue<Pair<ComponentName, Long>> resumeComponents = new ConcurrentLinkedQueue<>();
    private final SystemClock systemClock;
    private final TunerService tunerService;
    public boolean useMediaResumption;
    private final UserTracker userTracker;
    private final MediaResumeListener$userTrackerCallback$1 userTrackerCallback;
    private final BroadcastReceiver userUnlockReceiver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.resume.MediaResumeListener$onMediaDataLoaded$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ String $key;
        public /* synthetic */ MediaResumeListener this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaDataManager mediaDataManager = this.this$0.mediaDataManager;
            if (mediaDataManager == null) {
                mediaDataManager = null;
            }
            mediaDataManager.setResumeAction(this.$key, null);
            Fragment$5$$ExternalSyntheticOutline0.m("Checking for service component for ", this.$data.getPackageName(), "MediaResumeListener");
            List listQueryIntentServicesAsUser = this.this$0.context.getPackageManager().queryIntentServicesAsUser(new Intent("android.media.browse.MediaBrowserService"), 0, this.this$0.currentUserId);
            MediaData mediaData = this.$data;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listQueryIntentServicesAsUser) {
                if (Intrinsics.areEqual(((ResolveInfo) obj).serviceInfo.packageName, mediaData.getPackageName())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 0) {
                MediaResumeListener.access$tryUpdateResumptionList(this.this$0, this.$key, ((ResolveInfo) arrayList.get(0)).getComponentInfo().getComponentName());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.resume.MediaResumeListener$setManager$1, reason: invalid class name and case insensitive filesystem */
    public final class C14501 implements TunerService.Tunable {
        public /* synthetic */ MediaResumeListener this$0;

        @Override // com.android.systemui.tuner.TunerService.Tunable
        public final void onTuningChanged(String str, String str2) {
            MediaResumeListener mediaResumeListener = this.this$0;
            boolean zUseMediaResumption = Utils.useMediaResumption(mediaResumeListener.context);
            mediaResumeListener.useMediaResumption = zUseMediaResumption;
            MediaDataManager mediaDataManager = mediaResumeListener.mediaDataManager;
            if (mediaDataManager == null) {
                mediaDataManager = null;
            }
            mediaDataManager.setMediaResumptionEnabled(zUseMediaResumption);
        }
    }

    public MediaResumeListener(Context context, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, Executor executor, Executor executor2, TunerService tunerService, ResumeMediaBrowserFactory resumeMediaBrowserFactory, DumpManager dumpManager, SystemClock systemClock) {
        this.context = context;
        this.broadcastDispatcher = broadcastDispatcher;
        this.userTracker = userTracker;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        this.tunerService = tunerService;
        this.mediaBrowserFactory = resumeMediaBrowserFactory;
        this.systemClock = systemClock;
        this.useMediaResumption = Utils.useMediaResumption(context);
        this.currentUserId = context.getUserId();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.media.controls.domain.resume.MediaResumeListener$userUnlockReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.USER_UNLOCKED".equals(intent.getAction())) {
                    int intExtra = intent.getIntExtra("android.intent.extra.user_handle", -1);
                    MediaResumeListener mediaResumeListener = this.this$0;
                    if (intExtra == mediaResumeListener.currentUserId) {
                        MediaResumeListener.access$loadMediaResumptionControls(mediaResumeListener);
                    }
                }
            }
        };
        this.userUnlockReceiver = broadcastReceiver;
        MediaResumeListener$userTrackerCallback$1 mediaResumeListener$userTrackerCallback$1 = new MediaResumeListener$userTrackerCallback$1();
        mediaResumeListener$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = mediaResumeListener$userTrackerCallback$1;
        MediaResumeListener$mediaBrowserCallback$1 mediaResumeListener$mediaBrowserCallback$1 = new MediaResumeListener$mediaBrowserCallback$1();
        mediaResumeListener$mediaBrowserCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mediaBrowserCallback = mediaResumeListener$mediaBrowserCallback$1;
        if (this.useMediaResumption) {
            dumpManager.registerNormalDumpable("MediaResumeListener", this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, broadcastReceiver, intentFilter, executor2, UserHandle.ALL, 0, 48);
            userTracker.addCallback(mediaResumeListener$userTrackerCallback$1, executor);
            loadSavedComponents();
        }
    }

    public static final void access$loadMediaResumptionControls(MediaResumeListener mediaResumeListener) {
        if (mediaResumeListener.useMediaResumption) {
            PackageManager packageManager = mediaResumeListener.context.getPackageManager();
            ((SystemClockImpl) mediaResumeListener.systemClock).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<T> it = mediaResumeListener.resumeComponents.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (jCurrentTimeMillis - ((Number) pair.getSecond()).longValue() <= MediaTimeoutListenerKt.getRESUME_MEDIA_TIMEOUT()) {
                    Intent intent = new Intent("android.media.browse.MediaBrowserService");
                    intent.setComponent((ComponentName) pair.getFirst());
                    if (packageManager.resolveServiceAsUser(intent, 0, mediaResumeListener.currentUserId) != null) {
                        ResumeMediaBrowser resumeMediaBrowserCreate = mediaResumeListener.mediaBrowserFactory.create(mediaResumeListener.mediaBrowserCallback, (ComponentName) pair.getFirst(), mediaResumeListener.currentUserId);
                        Bundle bundleM = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("android.service.media.extra.RECENT", true);
                        MediaBrowserFactory mediaBrowserFactory = resumeMediaBrowserCreate.mBrowserFactory;
                        ComponentName componentName = resumeMediaBrowserCreate.mComponentName;
                        ResumeMediaBrowser.AnonymousClass2 anonymousClass2 = resumeMediaBrowserCreate.mConnectionCallback;
                        mediaBrowserFactory.getClass();
                        resumeMediaBrowserCreate.connectBrowser(new MediaBrowser(mediaBrowserFactory.mContext, componentName, anonymousClass2, bundleM), "findRecentMedia");
                    } else if (Log.isLoggable("MediaResumeListener", 3)) {
                        Log.d("MediaResumeListener", "User " + mediaResumeListener.currentUserId + " does not have component " + pair.getFirst());
                    }
                }
            }
        }
    }

    public static final void access$tryUpdateResumptionList(MediaResumeListener mediaResumeListener, String str, ComponentName componentName) {
        Log.d("MediaResumeListener", "Testing if we can connect to " + componentName);
        ResumeMediaBrowserFactory resumeMediaBrowserFactory = mediaResumeListener.mediaBrowserFactory;
        MediaResumeListener$tryUpdateResumptionList$1 mediaResumeListener$tryUpdateResumptionList$1 = new MediaResumeListener$tryUpdateResumptionList$1();
        mediaResumeListener$tryUpdateResumptionList$1.$componentName = componentName;
        mediaResumeListener$tryUpdateResumptionList$1.this$0 = mediaResumeListener;
        mediaResumeListener$tryUpdateResumptionList$1.$key = str;
        VarHandle.storeStoreFence();
        mediaResumeListener.setMediaBrowser(resumeMediaBrowserFactory.create(mediaResumeListener$tryUpdateResumptionList$1, componentName, mediaResumeListener.currentUserId));
        ResumeMediaBrowser resumeMediaBrowser = mediaResumeListener.mediaBrowser;
        if (resumeMediaBrowser != null) {
            Bundle bundleM = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("android.service.media.extra.RECENT", true);
            MediaBrowserFactory mediaBrowserFactory = resumeMediaBrowser.mBrowserFactory;
            ComponentName componentName2 = resumeMediaBrowser.mComponentName;
            ResumeMediaBrowser.AnonymousClass2 anonymousClass2 = resumeMediaBrowser.mConnectionCallback;
            mediaBrowserFactory.getClass();
            resumeMediaBrowser.connectBrowser(new MediaBrowser(mediaBrowserFactory.mContext, componentName2, anonymousClass2, bundleM), "testConnection");
        }
    }

    public static final void access$updateResumptionList(MediaResumeListener mediaResumeListener, ComponentName componentName) {
        Object next;
        ConcurrentLinkedQueue<Pair<ComponentName, Long>> concurrentLinkedQueue = mediaResumeListener.resumeComponents;
        Iterator<T> it = concurrentLinkedQueue.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ComponentName) ((Pair) next).getFirst()).equals(componentName)) {
                    break;
                }
            }
        }
        concurrentLinkedQueue.remove(next);
        ((SystemClockImpl) mediaResumeListener.systemClock).getClass();
        mediaResumeListener.resumeComponents.add(TuplesKt.to(componentName, Long.valueOf(System.currentTimeMillis())));
        if (mediaResumeListener.resumeComponents.size() > 5) {
            mediaResumeListener.resumeComponents.remove();
        }
        mediaResumeListener.writeSharedPrefs();
    }

    @VisibleForTesting
    public static /* synthetic */ void getUserUnlockReceiver$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMediaBrowser(ResumeMediaBrowser resumeMediaBrowser) {
        ResumeMediaBrowser resumeMediaBrowser2 = this.mediaBrowser;
        if (resumeMediaBrowser2 != null) {
            resumeMediaBrowser2.disconnect();
        }
        this.mediaBrowser = resumeMediaBrowser;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("resumeComponents: " + this.resumeComponents);
    }

    public final BroadcastReceiver getUserUnlockReceiver() {
        return this.userUnlockReceiver;
    }

    public final void loadSavedComponents() {
        long jCurrentTimeMillis;
        List<String> listSplit;
        this.resumeComponents.clear();
        boolean z = false;
        List listEmptyList = null;
        String string = this.context.getSharedPreferences("media_control_prefs", 0).getString("browser_components_" + this.currentUserId, null);
        if (string != null && (listSplit = new Regex(UserA11yQsShortcutsRepository.SETTING_SEPARATOR).split(string, 0)) != null) {
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        if (listEmptyList != null) {
            Iterator it = listEmptyList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"/"}, 0, 6);
                ComponentName componentName = new ComponentName((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                if (listSplit$default.size() == 3) {
                    try {
                        jCurrentTimeMillis = Long.parseLong((String) listSplit$default.get(2));
                    } catch (NumberFormatException unused) {
                        ((SystemClockImpl) this.systemClock).getClass();
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    this.resumeComponents.add(TuplesKt.to(componentName, Long.valueOf(jCurrentTimeMillis)));
                } else {
                    ((SystemClockImpl) this.systemClock).getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                z2 = true;
                this.resumeComponents.add(TuplesKt.to(componentName, Long.valueOf(jCurrentTimeMillis)));
            }
            z = z2;
        }
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "loaded resume components for " + this.currentUserId + IssueRecordingState.TAG_TITLE_DELIMITER + Arrays.toString(this.resumeComponents.toArray()));
        }
        if (z) {
            writeSharedPrefs();
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        if (this.useMediaResumption) {
            if (!str.equals(str2)) {
                setMediaBrowser(null);
            }
            boolean z2 = mediaData.playbackLocation == 0;
            if (mediaData.getResumeAction() == null && !mediaData.getHasCheckedForResume() && z2) {
                Executor executor = this.backgroundExecutor;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.$key = str;
                anonymousClass1.$data = mediaData;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onMediaDataRemoved(String str, boolean z) {
        super.onMediaDataRemoved(str, z);
    }

    public final void setManager(MediaDataManager mediaDataManager) {
        this.mediaDataManager = mediaDataManager;
        TunerService tunerService = this.tunerService;
        C14501 c14501 = new C14501();
        c14501.this$0 = this;
        VarHandle.storeStoreFence();
        tunerService.addTunable(c14501, "qs_media_resumption");
    }

    public final void writeSharedPrefs() {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = this.resumeComponents.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            sb.append(((ComponentName) pair.getFirst()).flattenToString());
            sb.append("/");
            sb.append(((Number) pair.getSecond()).longValue());
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        }
        this.context.getSharedPreferences("media_control_prefs", 0).edit().putString(ListPopupWindow$$ExternalSyntheticOutline0.m(this.currentUserId, "browser_components_"), sb.toString()).apply();
    }
}
