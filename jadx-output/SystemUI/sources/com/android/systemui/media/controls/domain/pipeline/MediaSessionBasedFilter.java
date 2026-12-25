package com.android.systemui.media.controls.domain.pipeline;

import android.content.ComponentName;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.util.Log;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.statusbar.phone.NotificationListenerWithPlugins;
import com.oplus.wrapper.os.Trace;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaSessionBasedFilter implements MediaDataManager.Listener {
    private final Executor backgroundExecutor;
    private final Executor foregroundExecutor;
    private final MediaSessionBasedFilter$sessionListener$1 sessionListener;
    private final MediaSessionManager sessionManager;
    private final Set<MediaDataManager.Listener> listeners = new LinkedHashSet();
    private final LinkedHashMap<String, List<MediaController>> packageControllers = new LinkedHashMap<>();
    private final Map<String, Set<TokenId>> keyedTokens = new LinkedHashMap();
    private final Set<TokenId> tokensWithNotifications = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ MediaSessionBasedFilter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ComponentName componentName = new ComponentName(this.$context, (Class<?>) NotificationListenerWithPlugins.class);
            this.this$0.sessionManager.addOnActiveSessionsChangedListener(this.this$0.sessionListener, componentName);
            MediaSessionBasedFilter mediaSessionBasedFilter = this.this$0;
            MediaSessionBasedFilter.access$handleControllersChanged(mediaSessionBasedFilter, mediaSessionBasedFilter.sessionManager.getActiveSessions(componentName));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter$onMediaDataLoaded$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14481 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ boolean $immediately;
        public /* synthetic */ String $key;
        public /* synthetic */ String $oldKey;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaSessionBasedFilter this$0;

        public /* synthetic */ RunnableC14481(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList;
            Set set;
            switch (this.$r8$classId) {
                case 0:
                    MediaSession.Token token = this.$data.getToken();
                    if (token != null) {
                        this.this$0.tokensWithNotifications.add(new TokenId(token));
                    }
                    String str = this.$oldKey;
                    boolean z = (str == null || Intrinsics.areEqual(this.$key, str)) ? false : true;
                    if (z && (set = (Set) this.this$0.keyedTokens.remove(this.$oldKey)) != null) {
                    }
                    if (this.$data.getToken() != null) {
                        Set set2 = (Set) this.this$0.keyedTokens.get(this.$key);
                        if (set2 != null) {
                            set2.add(new TokenId(this.$data.getToken()));
                        }
                    }
                    List list = (List) this.this$0.packageControllers.get(this.$data.getPackageName());
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj : list) {
                            MediaController.PlaybackInfo playbackInfo = ((MediaController) obj).getPlaybackInfo();
                            if (playbackInfo != null && playbackInfo.getPlaybackType() == 2) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    MediaController mediaController = (arrayList == null || arrayList.size() != 1) ? null : (MediaController) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (!z && mediaController != null && !Intrinsics.areEqual(mediaController.getSessionToken(), this.$data.getToken()) && this.this$0.tokensWithNotifications.contains(new TokenId(mediaController.getSessionToken()))) {
                        Log.d("MediaSessionBasedFilter", "filtering key=" + this.$key + " local=" + this.$data.getToken() + " remote=" + mediaController.getSessionToken());
                        Set set3 = (Set) this.this$0.keyedTokens.get(this.$key);
                        if (set3 != null) {
                            Set set4 = set3;
                            MediaSession.Token sessionToken = mediaController.getSessionToken();
                            if (CollectionsKt___CollectionsKt.contains(set4, sessionToken != null ? new TokenId(sessionToken) : null)) {
                            }
                        }
                        MediaSessionBasedFilter.access$dispatchMediaDataRemoved(this.this$0, this.$key, false);
                        break;
                    } else {
                        MediaSessionBasedFilter.access$dispatchMediaDataLoaded(this.this$0, this.$key, this.$oldKey, this.$data, this.$immediately);
                        break;
                    }
                    break;
                default:
                    Set<MediaDataManager.Listener> set5 = CollectionsKt___CollectionsKt.toSet(this.this$0.listeners);
                    String str2 = this.$oldKey;
                    String str3 = this.$key;
                    MediaData mediaData = this.$data;
                    boolean z2 = this.$immediately;
                    for (MediaDataManager.Listener listener : set5) {
                        long j = Trace.TRACE_TAG_VIEW;
                        Trace.traceBegin(j, listener + "#onMediaDataLoaded");
                        listener.onMediaDataLoaded(str2, str3, mediaData, z2);
                        Trace.traceEnd(j);
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter$onMediaDataRemoved$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14491 implements Runnable {
        public /* synthetic */ String $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ MediaSessionBasedFilter this$0;

        public /* synthetic */ RunnableC14491(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.keyedTokens.remove(this.$key);
                    MediaSessionBasedFilter.access$dispatchMediaDataRemoved(this.this$0, this.$key, this.$userInitiated);
                    break;
                default:
                    Set<MediaDataManager.Listener> set = CollectionsKt___CollectionsKt.toSet(this.this$0.listeners);
                    String str = this.$key;
                    boolean z = this.$userInitiated;
                    for (MediaDataManager.Listener listener : set) {
                        long j = Trace.TRACE_TAG_VIEW;
                        Trace.traceBegin(j, listener + "#onMediaDataRemoved");
                        listener.onMediaDataRemoved(str, z);
                        Trace.traceEnd(j);
                    }
                    break;
            }
        }
    }

    public MediaSessionBasedFilter(Context context, MediaSessionManager mediaSessionManager, Executor executor, Executor executor2) {
        this.sessionManager = mediaSessionManager;
        this.foregroundExecutor = executor;
        this.backgroundExecutor = executor2;
        MediaSessionBasedFilter$sessionListener$1 mediaSessionBasedFilter$sessionListener$1 = new MediaSessionBasedFilter$sessionListener$1();
        mediaSessionBasedFilter$sessionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sessionListener = mediaSessionBasedFilter$sessionListener$1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(anonymousClass1);
    }

    public static final void access$dispatchMediaDataLoaded(MediaSessionBasedFilter mediaSessionBasedFilter, String str, String str2, MediaData mediaData, boolean z) {
        Executor executor = mediaSessionBasedFilter.foregroundExecutor;
        RunnableC14481 runnableC14481 = new RunnableC14481(1);
        runnableC14481.this$0 = mediaSessionBasedFilter;
        runnableC14481.$oldKey = str;
        runnableC14481.$key = str2;
        runnableC14481.$data = mediaData;
        runnableC14481.$immediately = z;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14481);
    }

    public static final void access$dispatchMediaDataRemoved(MediaSessionBasedFilter mediaSessionBasedFilter, String str, boolean z) {
        Executor executor = mediaSessionBasedFilter.foregroundExecutor;
        RunnableC14491 runnableC14491 = new RunnableC14491(1);
        runnableC14491.this$0 = mediaSessionBasedFilter;
        runnableC14491.$key = str;
        runnableC14491.$userInitiated = z;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14491);
    }

    public static final void access$handleControllersChanged(MediaSessionBasedFilter mediaSessionBasedFilter, List list) {
        mediaSessionBasedFilter.packageControllers.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaController mediaController = (MediaController) it.next();
                List<MediaController> list2 = mediaSessionBasedFilter.packageControllers.get(mediaController.getPackageName());
                if (list2 != null) {
                    list2.add(mediaController);
                } else {
                    mediaSessionBasedFilter.packageControllers.put(mediaController.getPackageName(), CollectionsKt__CollectionsKt.mutableListOf(mediaController));
                }
            }
        }
        if (list != null) {
            List list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new TokenId(((MediaController) it2.next()).getSessionToken()));
            }
            mediaSessionBasedFilter.tokensWithNotifications.retainAll(arrayList);
        }
    }

    public final boolean addListener(MediaDataManager.Listener listener) {
        return this.listeners.add(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        Executor executor = this.backgroundExecutor;
        RunnableC14481 runnableC14481 = new RunnableC14481(0);
        runnableC14481.$data = mediaData;
        runnableC14481.$oldKey = str2;
        runnableC14481.$key = str;
        runnableC14481.this$0 = this;
        runnableC14481.$immediately = z;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14481);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        Executor executor = this.backgroundExecutor;
        RunnableC14491 runnableC14491 = new RunnableC14491(0);
        runnableC14491.this$0 = this;
        runnableC14491.$key = str;
        runnableC14491.$userInitiated = z;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14491);
    }

    public final boolean removeListener(MediaDataManager.Listener listener) {
        return this.listeners.remove(listener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class TokenId {
        public final int id;

        public TokenId(MediaSession.Token token) {
            this(token.hashCode());
        }

        public final TokenId copy(int i) {
            return new TokenId(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TokenId) && this.id == ((TokenId) obj).id;
        }

        public final int getId() {
            return this.id;
        }

        public final int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.id, "TokenId(id=", ")");
        }

        public TokenId(int i) {
            this.id = i;
        }
    }
}
