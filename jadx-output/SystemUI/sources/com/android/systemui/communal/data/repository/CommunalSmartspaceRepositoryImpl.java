package com.android.systemui.communal.data.repository;

import android.app.smartspace.SmartspaceTarget;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.android.systemui.communal.data.model.CommunalSmartspaceTimer;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSmartspaceRepositoryImpl implements CommunalSmartspaceRepository, BcSmartspaceDataPlugin.SmartspaceTargetListener {
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _timers;
    private final CommunalSmartspaceController communalSmartspaceController;
    private final Logger logger;
    private final SystemClock systemClock;
    private Map<String, Long> targetCreationTimes;
    private final Flow timers;
    private final Executor uiExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String stableId(String str) {
            return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(StringsKt__StringsKt.split$default(str, new String[]{"-"}, 0, 6), 2), "-", null, null, null, 62);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalSmartspaceRepositoryImpl$stopListening$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ CommunalSmartspaceRepositoryImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.communalSmartspaceController.removeListener(this.this$0);
                    break;
                default:
                    this.this$0.communalSmartspaceController.addListener(this.this$0);
                    break;
            }
        }
    }

    public CommunalSmartspaceRepositoryImpl(CommunalSmartspaceController communalSmartspaceController, Executor executor, SystemClock systemClock, LogBuffer logBuffer) {
        this.communalSmartspaceController = communalSmartspaceController;
        this.uiExecutor = executor;
        this.systemClock = systemClock;
        this.logger = new Logger(logBuffer, "CommunalSmartspaceRepository");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._timers = MutableStateFlow;
        this.timers = MutableStateFlow;
        this.targetCreationTimes = MapsKt__MapsKt.emptyMap();
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSmartspaceRepository
    public Flow getTimers() {
        return this.timers;
    }

    @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceTargetListener
    public void onSmartspaceTargetsUpdated(List<? extends Parcelable> list) {
        Collection collectionEmptyList;
        long jCurrentTimeMillis;
        if (list != null) {
            collectionEmptyList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof SmartspaceTarget) {
                    collectionEmptyList.add(obj);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionEmptyList) {
            SmartspaceTarget smartspaceTarget = (SmartspaceTarget) obj2;
            if (smartspaceTarget.getFeatureType() == 21 && smartspaceTarget.getRemoteViews() != null) {
                arrayList.add(obj2);
            }
        }
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            linkedHashMap.put(Companion.stableId(((SmartspaceTarget) obj3).getSmartspaceTargetId()), obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Long l = this.targetCreationTimes.get((String) entry.getKey());
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                ((SystemClockImpl) this.systemClock).getClass();
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            linkedHashMap2.put(key, Long.valueOf(jCurrentTimeMillis));
        }
        this.targetCreationTimes = linkedHashMap2;
        MutableStateFlow mutableStateFlow = this._timers;
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            SmartspaceTarget smartspaceTarget2 = (SmartspaceTarget) entry2.getValue();
            Long l2 = this.targetCreationTimes.get(str);
            l2.getClass();
            long jLongValue = l2.longValue();
            RemoteViews remoteViews = smartspaceTarget2.getRemoteViews();
            remoteViews.getClass();
            arrayList2.add(new CommunalSmartspaceTimer(str, jLongValue, remoteViews));
        }
        if (!arrayList2.equals(this._timers.getValue())) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new CommunalSmartspaceRepositoryImpl$$ExternalSyntheticLambda0(), null);
            logMessageObtain.setStr1(arrayList2.toString());
            logger.getBuffer().commit(logMessageObtain);
        }
        mutableStateFlow.setValue(arrayList2);
    }

    public final void startListening() {
        Executor executor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void stopListening() {
        Executor executor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
