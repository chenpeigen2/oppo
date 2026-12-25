package com.oplus.systemui.media.seedling;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.seedlingservice.mediaControl.MediaRecommendationData;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplus.wrapper.os.Trace;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSeedlingMediaDataCombineLatest {
    private static final String TAG = "MediaDataCombineLatest";
    private final Runnable cancelSuppressSeekBarUpdate;
    private final Runnable cancelSuppressSort;
    private final Comparator<SeedlingMediaData> comparator;
    private final Context context;
    private final ConcurrentHashMap<String, SeedlingMediaData> entries;
    private final Handler mainHandler;
    private final MediaSeedling mediaSeedling;
    private Function0 onSeekBarSuppressEnd;
    private final ConcurrentHashMap<String, Integer> playingStateMap;
    private final CopyOnWriteArrayList<SeedlingMediaData> sortedEntries;
    public volatile boolean suppressMediaListSort;
    public volatile boolean suppressSeekBarUpdate;
    public static final Companion Companion = new Companion();
    private static final Lazy TEMP_SUPPRESS_MEDIA_SORT_TIME$delegate = LazyKt__LazyJVMKt.lazy(new OplusSeedlingMediaDataCombineLatest$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final long getTEMP_SUPPRESS_MEDIA_SORT_TIME() {
            return ((Number) OplusSeedlingMediaDataCombineLatest.TEMP_SUPPRESS_MEDIA_SORT_TIME$delegate.getValue()).longValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.OplusSeedlingMediaDataCombineLatest$onMediaDataLoaded$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Callable {
        public /* synthetic */ boolean $isCurrentPlaying;
        public /* synthetic */ Boolean $isOldPlaying;
        public /* synthetic */ String $key;
        public /* synthetic */ SeedlingMediaData $mediaData;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return "onMediaDataLoaded: isCurrentPlaying=" + this.$isCurrentPlaying + " isOldPlaying=" + this.$isOldPlaying + " mediaData.state=" + this.$mediaData.getState() + "  key=" + this.$key;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.OplusSeedlingMediaDataCombineLatest$onMediaDataRemoved$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $seedlingMediaData;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    SeedlingMediaData seedlingMediaData = (SeedlingMediaData) this.$seedlingMediaData;
                    return FileProvider$$ExternalSyntheticOutline0.m("onMediaDataRemoved seedlingMediaData.packageName :", seedlingMediaData != null ? seedlingMediaData.getPackageName() : null);
                default:
                    return FileProvider$$ExternalSyntheticOutline0.m("onMediaDataRemoved key :", (String) this.$seedlingMediaData);
            }
        }
    }

    public OplusSeedlingMediaDataCombineLatest(Context context, MediaSeedling mediaSeedling, Handler handler) {
        this.context = context;
        this.mediaSeedling = mediaSeedling;
        this.mainHandler = handler;
        OplusSeedlingMediaDataCombineLatest$special$$inlined$compareByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$compareByDescending$1 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$compareByDescending$1();
        int i = 0;
        OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1(i);
        oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1.$this_thenByDescending = oplusSeedlingMediaDataCombineLatest$special$$inlined$compareByDescending$1;
        VarHandle.storeStoreFence();
        int i2 = 1;
        OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$12 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1(i2);
        oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$12.$this_thenByDescending = oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1;
        VarHandle.storeStoreFence();
        OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$13 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1(2);
        oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$13.$this_thenByDescending = oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$12;
        VarHandle.storeStoreFence();
        OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$14 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1(3);
        oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$14.$this_thenByDescending = oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$13;
        VarHandle.storeStoreFence();
        OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$15 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1(4);
        oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$15.$this_thenByDescending = oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$14;
        VarHandle.storeStoreFence();
        OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1 oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$16 = new OplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$1(5);
        oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$16.$this_thenByDescending = oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$15;
        VarHandle.storeStoreFence();
        this.comparator = oplusSeedlingMediaDataCombineLatest$special$$inlined$thenByDescending$16;
        this.entries = new ConcurrentHashMap<>();
        this.playingStateMap = new ConcurrentHashMap<>();
        this.sortedEntries = new CopyOnWriteArrayList<>();
        OplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1 oplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1 = new OplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1(i);
        oplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelSuppressSort = oplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1;
        OplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1 oplusSeedlingMediaDataCombineLatest$cancelSuppressSort$12 = new OplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1(i2);
        oplusSeedlingMediaDataCombineLatest$cancelSuppressSort$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelSuppressSeekBarUpdate = oplusSeedlingMediaDataCombineLatest$cancelSuppressSort$12;
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println(TAG);
        Iterator<T> it = this.sortedEntries.iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("    sortedEntry: ", ((SeedlingMediaData) it.next()).toShortString(), printWriter);
        }
        for (Map.Entry<String, Integer> entry : this.playingStateMap.entrySet()) {
            String key = entry.getKey();
            printWriter.println("    playingState: " + ((Object) key) + " : " + entry.getValue());
        }
    }

    public final List<SeedlingMediaData> getSortedEntriesExceptNonActive() {
        CopyOnWriteArrayList<SeedlingMediaData> copyOnWriteArrayList = this.sortedEntries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (((SeedlingMediaData) obj).getActive()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean getSuppressMediaListSort() {
        return this.suppressMediaListSort;
    }

    public final boolean getSuppressSeekBarUpdate() {
        return this.suppressSeekBarUpdate;
    }

    public final void onMediaDataLoaded(String str, SeedlingMediaData seedlingMediaData, int i) {
        String string;
        OplusNotificationLogger.logMediaSeedling(TAG, "onMediaDataLoaded mediaData = " + seedlingMediaData);
        if (TextUtils.isEmpty(seedlingMediaData.getArtist()) && TextUtils.isEmpty(seedlingMediaData.getSong())) {
            return;
        }
        if (OsBinderCacheUtils.getCurrentUserId() == seedlingMediaData.getUserId() || OplusMultiAppManager.getInstance().isMultiAppUserId(seedlingMediaData.getUserId())) {
            SeedlingMediaData seedlingMediaData2 = this.entries.get(str);
            this.entries.put(str, seedlingMediaData);
            boolean z = seedlingMediaData2 == null;
            boolean z2 = seedlingMediaData2 == null;
            String string2 = this.context.getString(R.string.recommendation_item_voice_label_prefix);
            Iterator<T> it = seedlingMediaData.getRecommendations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MediaRecommendationData mediaRecommendationData = (MediaRecommendationData) it.next();
                CharSequence title = mediaRecommendationData.getMediaItem().getDescription().getTitle();
                if (title == null || (string = title.toString()) == null) {
                    CharSequence subtitle = mediaRecommendationData.getMediaItem().getDescription().getSubtitle();
                    if (subtitle != null) {
                        string = subtitle.toString();
                    } else {
                        CharSequence description = mediaRecommendationData.getMediaItem().getDescription().getDescription();
                        String string3 = description != null ? description.toString() : null;
                        string = string3 == null ? "" : string3;
                    }
                }
                mediaRecommendationData.setVoiceLabel(string2 + string);
            }
            SeedlingMediaData.Companion companion = SeedlingMediaData.Companion;
            boolean zIsPlayState = companion.isPlayState(seedlingMediaData.getState());
            Integer num = this.playingStateMap.get(str);
            Boolean boolValueOf = num != null ? Boolean.valueOf(companion.isPlayState(num.intValue())) : null;
            boolean zEquals = Boolean.valueOf(zIsPlayState).equals(boolValueOf);
            seedlingMediaData.setPlayStateChanged(!zEquals);
            this.playingStateMap.put(str, Integer.valueOf(seedlingMediaData.getState()));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$isCurrentPlaying = zIsPlayState;
            anonymousClass2.$isOldPlaying = boolValueOf;
            anonymousClass2.$mediaData = seedlingMediaData;
            anonymousClass2.$key = str;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug(TAG, anonymousClass2);
            seedlingMediaData.setLastActiveTime(SystemClock.elapsedRealtime());
            boolean z3 = zEquals ? z : true;
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.entries.values(), null, null, null, new OplusSeedlingMediaDataCombineLatest$$ExternalSyntheticLambda1(), 31);
            long j = Trace.TRACE_TAG_VIEW;
            boolean z4 = this.suppressMediaListSort;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("OplusSeedlingMediaDataCombineLatest#onMediaDataLoaded, ps=", strJoinToString$default, ", ns=", z3, ", ss=");
            sbM.append(z4);
            Trace.traceBegin(j, sbM.toString());
            Trace.traceEnd(j);
            if (z3 && !this.suppressMediaListSort) {
                this.sortedEntries.clear();
                Iterator<T> it2 = this.entries.values().iterator();
                while (it2.hasNext()) {
                    this.sortedEntries.add((SeedlingMediaData) it2.next());
                }
                CollectionsKt__MutableCollectionsJVMKt.sortWith(this.sortedEntries, this.comparator);
            }
            this.mediaSeedling.onMediaDataLoaded(str, seedlingMediaData, z2, i);
        }
    }

    public final void onMediaDataRemoved(String str) {
        SeedlingMediaData seedlingMediaData = this.entries.get(str);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$seedlingMediaData = seedlingMediaData;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaSeedlingDebug(TAG, anonymousClass1);
        if (seedlingMediaData == null || !TextUtils.equals(seedlingMediaData.getPackageName(), "com.spotify.music")) {
            SeedlingMediaData seedlingMediaDataRemove = this.entries.remove(str);
            if (seedlingMediaDataRemove != null) {
                this.sortedEntries.remove(seedlingMediaDataRemove);
            }
            this.playingStateMap.remove(str);
            this.mediaSeedling.onMediaDataRemoved(str);
            return;
        }
        for (String str2 : this.entries.keySet()) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$seedlingMediaData = str2;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug(TAG, anonymousClass12);
            SeedlingMediaData seedlingMediaData2 = this.entries.get(str2);
            if (TextUtils.equals("com.spotify.music", seedlingMediaData2 != null ? seedlingMediaData2.getPackageName() : null)) {
                str2.getClass();
                SeedlingMediaData seedlingMediaDataRemove2 = this.entries.remove(str2);
                if (seedlingMediaDataRemove2 != null) {
                    this.sortedEntries.remove(seedlingMediaDataRemove2);
                }
                this.playingStateMap.remove(str2);
                this.mediaSeedling.onMediaDataRemoved(str2);
            }
        }
    }

    public final void release() {
        this.sortedEntries.clear();
        this.playingStateMap.clear();
        this.entries.clear();
        this.mainHandler.removeCallbacks(this.cancelSuppressSort);
        this.mainHandler.removeCallbacks(this.cancelSuppressSeekBarUpdate);
        this.suppressSeekBarUpdate = false;
        this.onSeekBarSuppressEnd = null;
    }

    public final void setSuppressMediaListSort(boolean z) {
        this.suppressMediaListSort = z;
    }

    public final void setSuppressSeekBarUpdate(boolean z) {
        this.suppressSeekBarUpdate = z;
    }

    public final void tempSuppressMediaListSort() {
        if (this.mediaSeedling.isShowKeyguard) {
            return;
        }
        this.mainHandler.removeCallbacks(this.cancelSuppressSort);
        this.suppressMediaListSort = true;
        this.mainHandler.postDelayed(this.cancelSuppressSort, Companion.getTEMP_SUPPRESS_MEDIA_SORT_TIME());
    }

    public final void tempSuppressSeekBarUpdate(Function0 function0) {
        this.mainHandler.removeCallbacks(this.cancelSuppressSeekBarUpdate);
        this.onSeekBarSuppressEnd = function0;
        this.suppressSeekBarUpdate = true;
        this.mainHandler.postDelayed(this.cancelSuppressSeekBarUpdate, 2500L);
    }
}
