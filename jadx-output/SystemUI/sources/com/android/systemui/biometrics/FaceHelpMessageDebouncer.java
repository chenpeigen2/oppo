package com.android.systemui.biometrics;

import android.util.Log;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.GroupingKt__GroupingJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FaceHelpMessageDebouncer {
    public static final Companion Companion = new Companion();
    private final String TAG = "FaceHelpMessageDebouncer";
    private List<HelpFaceAuthenticationStatus> helpFaceAuthStatuses = new ArrayList();
    private Integer lastMessageIdShown;
    public final int shownFaceMessageFrequencyBoost;
    public long startTime;
    public final long startWindow;
    public final float threshold;
    public final long window;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ FaceHelpMessageDebouncer this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return Integer.valueOf(((Integer) obj2).intValue() + this.this$0.shownFaceMessageFrequencyBoost);
        }
    }

    public FaceHelpMessageDebouncer(float f, long j, long j2, int i) {
        this.window = j;
        this.startWindow = j2;
        this.shownFaceMessageFrequencyBoost = i;
        this.threshold = f;
    }

    private final HelpFaceAuthenticationStatus getMostFrequentHelpMessageSurpassingThreshold() {
        int iIntValue;
        List<HelpFaceAuthenticationStatus> list = this.helpFaceAuthStatuses;
        FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1 faceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1 = new FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1();
        faceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1.$this_groupingBy = list;
        VarHandle.storeStoreFence();
        Map mutableMap = MapsKt__MapsKt.toMutableMap(GroupingKt__GroupingJVMKt.eachCount(faceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1));
        Integer num = this.lastMessageIdShown;
        if (num != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            mutableMap.computeIfPresent(num, anonymousClass1);
        }
        Set setEntrySet = mutableMap.entrySet();
        FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1 faceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1 = new FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1();
        faceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1.this$0 = this;
        VarHandle.storeStoreFence();
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.maxWithOrNull(setEntrySet, faceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1);
        HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = null;
        Integer num2 = entry != null ? (Integer) entry.getKey() : null;
        if (num2 == null) {
            return null;
        }
        if (num2.equals(this.lastMessageIdShown)) {
            Object obj = mutableMap.get(num2);
            obj.getClass();
            iIntValue = ((Number) obj).intValue() - this.shownFaceMessageFrequencyBoost;
        } else {
            Object obj2 = mutableMap.get(num2);
            obj2.getClass();
            iIntValue = ((Number) obj2).intValue();
        }
        if (iIntValue / this.helpFaceAuthStatuses.size() < this.threshold) {
            return null;
        }
        List<HelpFaceAuthenticationStatus> list2 = this.helpFaceAuthStatuses;
        ListIterator<HelpFaceAuthenticationStatus> listIterator = list2.listIterator(list2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            HelpFaceAuthenticationStatus helpFaceAuthenticationStatusPrevious = listIterator.previous();
            if (helpFaceAuthenticationStatusPrevious.getMsgId() == num2.intValue()) {
                helpFaceAuthenticationStatus = helpFaceAuthenticationStatusPrevious;
                break;
            }
        }
        return helpFaceAuthenticationStatus;
    }

    public final void addMessage(HelpFaceAuthenticationStatus helpFaceAuthenticationStatus) {
        this.helpFaceAuthStatuses.add(helpFaceAuthenticationStatus);
        Objects.toString(helpFaceAuthenticationStatus);
    }

    public final HelpFaceAuthenticationStatus getMessageToShow(long j) {
        if (this.helpFaceAuthStatuses.isEmpty() || j - this.startTime < this.startWindow) {
            return null;
        }
        int size = this.helpFaceAuthStatuses.size();
        int i = 0;
        for (int i2 = 0; i2 < size && this.helpFaceAuthStatuses.get(i2).createdAt + this.window < j; i2++) {
            i++;
        }
        for (int i3 = 0; i3 < i; i3++) {
            CollectionsKt__MutableCollectionsKt.removeFirst(this.helpFaceAuthStatuses);
        }
        HelpFaceAuthenticationStatus mostFrequentHelpMessageSurpassingThreshold = getMostFrequentHelpMessageSurpassingThreshold();
        if (!Intrinsics.areEqual(this.lastMessageIdShown, mostFrequentHelpMessageSurpassingThreshold != null ? Integer.valueOf(mostFrequentHelpMessageSurpassingThreshold.getMsgId()) : null)) {
            this.helpFaceAuthStatuses.size();
            List<HelpFaceAuthenticationStatus> list = this.helpFaceAuthStatuses;
            Objects.toString(mostFrequentHelpMessageSurpassingThreshold);
            Objects.toString(list);
            this.lastMessageIdShown = mostFrequentHelpMessageSurpassingThreshold != null ? Integer.valueOf(mostFrequentHelpMessageSurpassingThreshold.getMsgId()) : null;
        }
        return mostFrequentHelpMessageSurpassingThreshold;
    }

    public final void startNewFaceAuthSession(long j) {
        Log.d(this.TAG, "startNewFaceAuthSession at startTime=" + this.startTime);
        this.startTime = j;
        this.helpFaceAuthStatuses.clear();
        this.lastMessageIdShown = null;
    }
}
