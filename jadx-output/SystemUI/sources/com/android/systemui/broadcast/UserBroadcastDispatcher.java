package com.android.systemui.broadcast;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.recordissue.IssueRecordingState;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class UserBroadcastDispatcher implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final AtomicInteger index = new AtomicInteger(0);
    private final Context context;
    private final BroadcastDispatcherLogger logger;
    private final PendingRemovalStore removalPendingStore;
    public final int userId;
    private final Executor workerExecutor;
    private final Handler workerHandler;
    private final Looper workerLooper;
    private final String wrongThreadErrorMsg = "This method should only be called from the worker thread (which is expected to be the BroadcastRunning thread)";
    private final ArrayMap<ReceiverProperties, ActionReceiver> actionsToActionsReceivers = new ArrayMap<>();
    private final ArrayMap<BroadcastReceiver, Set<String>> receiverToActions = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final AtomicInteger getIndex() {
            return UserBroadcastDispatcher.index;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReceiverProperties {
        private final String action;
        public final int flags;
        private final String permission;

        public ReceiverProperties(String str, int i, String str2) {
            this.action = str;
            this.flags = i;
            this.permission = str2;
        }

        public final String component1() {
            return this.action;
        }

        public final String component3() {
            return this.permission;
        }

        public final ReceiverProperties copy(String str, int i, String str2) {
            return new ReceiverProperties(str, i, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReceiverProperties)) {
                return false;
            }
            ReceiverProperties receiverProperties = (ReceiverProperties) obj;
            return Intrinsics.areEqual(this.action, receiverProperties.action) && this.flags == receiverProperties.flags && Intrinsics.areEqual(this.permission, receiverProperties.permission);
        }

        public final String getAction() {
            return this.action;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPermission() {
            return this.permission;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.flags, this.action.hashCode() * 31, 31);
            String str = this.permission;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.action;
            return DebugInfo$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.flags, "ReceiverProperties(action=", str, ", flags=", ", permission="), this.permission, ")");
        }
    }

    public static Unit $r8$lambda$c5YgaxN0FaZIkNhq2VCFsJQcnFE(String str, UserBroadcastDispatcher userBroadcastDispatcher, BroadcastReceiver broadcastReceiver) {
        int i = userBroadcastDispatcher.userId;
        try {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "unregisterReceiver act=" + str + " user=" + i);
            }
            userBroadcastDispatcher.context.unregisterReceiver(broadcastReceiver);
            Trace.endSection();
            userBroadcastDispatcher.logger.logContextReceiverUnregistered(i, str);
        } catch (IllegalArgumentException e) {
            Log.e("UserBroadcastDispatcher", KeyguardLogger$$ExternalSyntheticOutline0.m("Trying to unregister unregistered receiver for user ", i, ", action ", str), new IllegalStateException(e));
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$mR9Ag1Zu1_1lAA1baVdV-11xJQ8, reason: not valid java name */
    public static Unit m5559$r8$lambda$mR9Ag1Zu1_1lAA1baVdV11xJQ8(String str, UserBroadcastDispatcher userBroadcastDispatcher, String str2, int i, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i2 = userBroadcastDispatcher.userId;
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, KeyguardLogger$$ExternalSyntheticOutline0.m("registerReceiver act=", str, " user=", i2));
        }
        userBroadcastDispatcher.context.registerReceiverAsUser(broadcastReceiver, UserHandle.of(i2), intentFilter, str2, userBroadcastDispatcher.workerHandler, i);
        Trace.endSection();
        userBroadcastDispatcher.logger.logContextReceiverRegistered(i2, i, intentFilter);
        return Unit.INSTANCE;
    }

    public UserBroadcastDispatcher(Context context, int i, Looper looper, Executor executor, BroadcastDispatcherLogger broadcastDispatcherLogger, PendingRemovalStore pendingRemovalStore) {
        this.context = context;
        this.userId = i;
        this.workerLooper = looper;
        this.workerExecutor = executor;
        this.logger = broadcastDispatcherLogger;
        this.removalPendingStore = pendingRemovalStore;
        this.workerHandler = new Handler(looper);
    }

    public static /* synthetic */ void getActionsToActionsReceivers$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    @SuppressLint({"RegisterReceiverViaContextDetector"})
    public ActionReceiver createActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str, String str2, int i) {
        UserBroadcastDispatcher$$ExternalSyntheticLambda0 userBroadcastDispatcher$$ExternalSyntheticLambda0 = new UserBroadcastDispatcher$$ExternalSyntheticLambda0();
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$0 = str;
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$1 = this;
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$2 = str2;
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$3 = i;
        VarHandle.storeStoreFence();
        UserBroadcastDispatcher$$ExternalSyntheticLambda1 userBroadcastDispatcher$$ExternalSyntheticLambda1 = new UserBroadcastDispatcher$$ExternalSyntheticLambda1();
        userBroadcastDispatcher$$ExternalSyntheticLambda1.f$0 = str;
        userBroadcastDispatcher$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return new ActionReceiver(str, this.userId, userBroadcastDispatcher$$ExternalSyntheticLambda0, userBroadcastDispatcher$$ExternalSyntheticLambda1, this.workerExecutor, this.logger, new UserBroadcastDispatcher$createActionReceiver$3(2, this.removalPendingStore, PendingRemovalStore.class, "isPendingRemoval", "isPendingRemoval(Landroid/content/BroadcastReceiver;I)Z", 0));
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        boolean z = printWriter instanceof IndentingPrintWriter;
        if (z) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        for (Map.Entry<ReceiverProperties, ActionReceiver> entry : this.actionsToActionsReceivers.entrySet()) {
            ReceiverProperties key = entry.getKey();
            ActionReceiver value = entry.getValue();
            String action = key.getAction();
            String strFlagToString = BroadcastDispatcherLogger.Companion.flagToString(key.getFlags());
            String strM = "):";
            if (key.getPermission() != null) {
                strM = Bundler$$ExternalSyntheticOutline0.m(UserA11yQsShortcutsRepository.SETTING_SEPARATOR, key.getPermission(), "):");
            }
            printWriter.println(CarZone$$ExternalSyntheticOutline0.m("(", action, IssueRecordingState.TAG_TITLE_DELIMITER, strFlagToString, strM));
            value.dump(printWriter, strArr);
        }
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
    }

    public final ArrayMap<ReceiverProperties, ActionReceiver> getActionsToActionsReceivers$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.actionsToActionsReceivers;
    }

    public final boolean isReceiverReferenceHeld$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(BroadcastReceiver broadcastReceiver) {
        Collection<ActionReceiver> collectionValues = this.actionsToActionsReceivers.values();
        if (!collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((ActionReceiver) it.next()).hasReceiver(broadcastReceiver)) {
                    return true;
                }
            }
        }
        return this.receiverToActions.containsKey(broadcastReceiver);
    }

    public final void registerReceiver(ReceiverData receiverData, int i) {
        Sequence sequenceEmptySequence;
        Preconditions.checkState(this.workerLooper.isCurrentThread(), this.wrongThreadErrorMsg);
        ArrayMap<BroadcastReceiver, Set<String>> arrayMap = this.receiverToActions;
        BroadcastReceiver receiver = receiverData.getReceiver();
        Set<String> arraySet = arrayMap.get(receiver);
        if (arraySet == null) {
            arraySet = new ArraySet<>();
            arrayMap.put(receiver, arraySet);
        }
        Set<String> set = arraySet;
        Iterator<String> itActionsIterator = receiverData.getFilter().actionsIterator();
        if (itActionsIterator == null || (sequenceEmptySequence = SequencesKt__SequencesKt.asSequence(itActionsIterator)) == null) {
            sequenceEmptySequence = SequencesKt__SequencesKt.emptySequence();
        }
        CollectionsKt__MutableCollectionsKt.addAll(set, sequenceEmptySequence);
        Iterator<String> itActionsIterator2 = receiverData.getFilter().actionsIterator();
        while (itActionsIterator2.hasNext()) {
            String next = itActionsIterator2.next();
            ArrayMap<ReceiverProperties, ActionReceiver> arrayMap2 = this.actionsToActionsReceivers;
            next.getClass();
            ReceiverProperties receiverProperties = new ReceiverProperties(next, i, receiverData.getPermission());
            ActionReceiver actionReceiverCreateActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = arrayMap2.get(receiverProperties);
            if (actionReceiverCreateActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null) {
                actionReceiverCreateActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = createActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(next, receiverData.getPermission(), i);
                arrayMap2.put(receiverProperties, actionReceiverCreateActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
            }
            actionReceiverCreateActionReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.addReceiverData(receiverData);
        }
        this.logger.logReceiverRegistered(this.userId, receiverData.getReceiver(), i);
    }

    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        Preconditions.checkState(this.workerLooper.isCurrentThread(), this.wrongThreadErrorMsg);
        for (String str : this.receiverToActions.getOrDefault(broadcastReceiver, new LinkedHashSet())) {
            for (Map.Entry<ReceiverProperties, ActionReceiver> entry : this.actionsToActionsReceivers.entrySet()) {
                ReceiverProperties key = entry.getKey();
                ActionReceiver value = entry.getValue();
                if (Intrinsics.areEqual(key.getAction(), str)) {
                    value.removeReceiver(broadcastReceiver);
                }
            }
        }
        this.receiverToActions.remove(broadcastReceiver);
        this.logger.logReceiverUnregistered(this.userId, broadcastReceiver);
    }
}
