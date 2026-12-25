package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.service.notification.NotificationListenerService;
import android.util.ArrayMap;
import android.util.IndentingPrintWriter;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifCollectionInconsistencyTracker {
    public boolean attached;
    public Function0 coalescedKeySetAccessor;
    public Function0 collectedKeySetAccessor;
    private final NotifCollectionLogger logger;
    private Set<String> notificationsWithoutRankings = SetsKt__SetsKt.emptySet();
    private Set<String> missingNotifications = SetsKt__SetsKt.emptySet();

    public NotifCollectionInconsistencyTracker(NotifCollectionLogger notifCollectionLogger) {
        this.logger = notifCollectionLogger;
    }

    public final void attach(Function0 function0, Function0 function02) {
        if (this.attached) {
            a$$ExternalSyntheticBUOutline0.m("attach() called twice");
            return;
        }
        this.attached = true;
        this.collectedKeySetAccessor = function0;
        this.coalescedKeySetAccessor = function02;
    }

    public final void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Set<String> set = this.notificationsWithoutRankings;
        indentingPrintWriterAsIndenting.append("notificationsWithoutRankings").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(set.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            Set<String> set2 = this.missingNotifications;
            indentingPrintWriterAsIndenting.append("missingNotifications").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(set2.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    indentingPrintWriterAsIndenting.println(it2.next());
                }
            } finally {
            }
        } finally {
        }
    }

    public final NotifCollectionLogger getLogger() {
        return this.logger;
    }

    public final void logNewInconsistentRankings(ArrayMap<String, NotificationEntry> arrayMap, NotificationListenerService.RankingMap rankingMap) {
        Set<String> setEmptySet;
        Set<String> setKeySet;
        maybeLogInconsistentRankings(this.notificationsWithoutRankings, arrayMap != null ? arrayMap : MapsKt__MapsKt.emptyMap(), rankingMap);
        if (arrayMap == null || (setKeySet = arrayMap.keySet()) == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(setKeySet)) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        this.notificationsWithoutRankings = setEmptySet;
    }

    public final void logNewMissingNotifications(NotificationListenerService.RankingMap rankingMap) {
        Function0 function0 = this.collectedKeySetAccessor;
        if (function0 == null) {
            function0 = null;
        }
        Set set = (Set) function0.invoke();
        Function0 function02 = this.coalescedKeySetAccessor;
        Set set2 = (Set) (function02 != null ? function02 : null).invoke();
        Sequence sequenceAsSequence = ArraysKt___ArraysKt.asSequence(rankingMap.getOrderedKeys());
        NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 notifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 = new NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0(0);
        notifCollectionInconsistencyTracker$$ExternalSyntheticLambda0.f$0 = set;
        VarHandle.storeStoreFence();
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, notifCollectionInconsistencyTracker$$ExternalSyntheticLambda0);
        NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 notifCollectionInconsistencyTracker$$ExternalSyntheticLambda02 = new NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0(1);
        notifCollectionInconsistencyTracker$$ExternalSyntheticLambda02.f$0 = set2;
        VarHandle.storeStoreFence();
        Set<String> set3 = SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.filter(sequenceFilter, notifCollectionInconsistencyTracker$$ExternalSyntheticLambda02));
        maybeLogMissingNotifications(this.missingNotifications, set3);
        this.missingNotifications = set3;
    }

    @VisibleForTesting
    public final void maybeLogInconsistentRankings(Set<String> set, Map<String, ? extends NotificationEntry> map, NotificationListenerService.RankingMap rankingMap) {
        if ((set.isEmpty() && map.isEmpty()) || set.equals(map.keySet())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            String str2 = ArraysKt___ArraysKt.contains(rankingMap.getOrderedKeys(), str) ? !map.containsKey(str) ? str : null : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        List<String> listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (!listSorted.isEmpty()) {
            this.logger.logRecoveredRankings(listSorted, map.size());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, ? extends NotificationEntry> entry : map.entrySet()) {
            String key = entry.getKey();
            NotificationEntry value = entry.getValue();
            if (set.contains(key)) {
                value = null;
            }
            if (value != null) {
                arrayList2.add(value);
            }
        }
        List<? extends NotificationEntry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new NotifCollectionInconsistencyTracker$maybeLogInconsistentRankings$$inlined$sortedBy$1());
        if (listSortedWith.isEmpty()) {
            return;
        }
        this.logger.logMissingRankings(listSortedWith, map.size(), rankingMap);
    }

    @VisibleForTesting
    public final void maybeLogMissingNotifications(Set<String> set, Set<String> set2) {
        if ((set.isEmpty() && set2.isEmpty()) || set.equals(set2)) {
            return;
        }
        List<String> listSorted = CollectionsKt___CollectionsKt.sorted(SetsKt___SetsKt.minus((Set) set, (Iterable) set2));
        if (!listSorted.isEmpty()) {
            this.logger.logFoundNotifications(listSorted, set2.size());
        }
        List<String> listSorted2 = CollectionsKt___CollectionsKt.sorted(SetsKt___SetsKt.minus((Set) set2, (Iterable) set));
        if (listSorted2.isEmpty()) {
            return;
        }
        this.logger.logMissingNotifications(listSorted2, set2.size());
    }
}
