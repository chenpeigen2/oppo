package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PatternMatcher;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActionReceiver extends BroadcastReceiver implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final AtomicInteger index = new AtomicInteger(0);
    private final String action;
    private final BroadcastDispatcherLogger logger;
    private final Function2 registerAction;
    public boolean registered;
    private final Function2 testPendingRemovalAction;
    private final Function1 unregisterAction;
    public final int userId;
    private final Executor workerExecutor;
    private final ArraySet<ReceiverData> receiverDatas = new ArraySet<>();
    private final ArraySet<String> activeCategories = new ArraySet<>();
    private final ArraySet<String> dataSchemes = new ArraySet<>();
    private final ArraySet<IntentFilter.AuthorityEntry> dataAuthorities = new ArraySet<>();
    private final ArraySet<PatternMatcher> dataSchemeSpecificParts = new ArraySet<>();
    private final AtomicInteger maxPriority = new AtomicInteger(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final AtomicInteger getIndex() {
            return ActionReceiver.index;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.broadcast.ActionReceiver$onReceive$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ int $id;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ ActionReceiver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ArraySet arraySet = this.this$0.receiverDatas;
            Intent intent = this.$intent;
            ActionReceiver actionReceiver = this.this$0;
            Context context = this.$context;
            int i = this.$id;
            Iterator it = arraySet.iterator();
            while (it.hasNext()) {
                ReceiverData receiverData = (ReceiverData) it.next();
                if (receiverData.getFilter().matchCategories(intent.getCategories()) == null && !((Boolean) actionReceiver.testPendingRemovalAction.invoke(receiverData.getReceiver(), Integer.valueOf(actionReceiver.userId))).booleanValue()) {
                    Executor executor = receiverData.getExecutor();
                    ActionReceiver$onReceive$1$1$1 actionReceiver$onReceive$1$1$1 = new ActionReceiver$onReceive$1$1$1();
                    actionReceiver$onReceive$1$1$1.$it = receiverData;
                    actionReceiver$onReceive$1$1$1.this$0 = actionReceiver;
                    actionReceiver$onReceive$1$1$1.$context = context;
                    actionReceiver$onReceive$1$1$1.$intent = intent;
                    actionReceiver$onReceive$1$1$1.$id = i;
                    VarHandle.storeStoreFence();
                    executor.execute(actionReceiver$onReceive$1$1$1);
                }
            }
        }
    }

    public ActionReceiver(String str, int i, Function2 function2, Function1 function1, Executor executor, BroadcastDispatcherLogger broadcastDispatcherLogger, Function2 function22) {
        this.action = str;
        this.userId = i;
        this.registerAction = function2;
        this.unregisterAction = function1;
        this.workerExecutor = executor;
        this.logger = broadcastDispatcherLogger;
        this.testPendingRemovalAction = function22;
    }

    public final void addReceiverData(ReceiverData receiverData) {
        Sequence sequenceEmptySequence;
        Sequence sequenceEmptySequence2;
        Sequence sequenceEmptySequence3;
        Sequence sequenceEmptySequence4;
        if (!receiverData.getFilter().hasAction(this.action)) {
            ActionReceiver$$ExternalSyntheticBUOutline0.m("Trying to attach to ", this.action, " without correct action,receiver: ", receiverData.getReceiver());
            return;
        }
        ArraySet<String> arraySet = this.activeCategories;
        Iterator<String> itCategoriesIterator = receiverData.getFilter().categoriesIterator();
        if (itCategoriesIterator == null || (sequenceEmptySequence = SequencesKt__SequencesKt.asSequence(itCategoriesIterator)) == null) {
            sequenceEmptySequence = SequencesKt__SequencesKt.emptySequence();
        }
        boolean zAddAll = CollectionsKt__MutableCollectionsKt.addAll(arraySet, sequenceEmptySequence);
        ArraySet<String> arraySet2 = this.dataSchemes;
        Iterator<String> itSchemesIterator = receiverData.getFilter().schemesIterator();
        if (itSchemesIterator == null || (sequenceEmptySequence2 = SequencesKt__SequencesKt.asSequence(itSchemesIterator)) == null) {
            sequenceEmptySequence2 = SequencesKt__SequencesKt.emptySequence();
        }
        boolean zAddAll2 = CollectionsKt__MutableCollectionsKt.addAll(arraySet2, sequenceEmptySequence2);
        ArraySet<IntentFilter.AuthorityEntry> arraySet3 = this.dataAuthorities;
        Iterator<IntentFilter.AuthorityEntry> itAuthoritiesIterator = receiverData.getFilter().authoritiesIterator();
        if (itAuthoritiesIterator == null || (sequenceEmptySequence3 = SequencesKt__SequencesKt.asSequence(itAuthoritiesIterator)) == null) {
            sequenceEmptySequence3 = SequencesKt__SequencesKt.emptySequence();
        }
        boolean zAddAll3 = CollectionsKt__MutableCollectionsKt.addAll(arraySet3, sequenceEmptySequence3);
        ArraySet<PatternMatcher> arraySet4 = this.dataSchemeSpecificParts;
        Iterator<PatternMatcher> itSchemeSpecificPartsIterator = receiverData.getFilter().schemeSpecificPartsIterator();
        if (itSchemeSpecificPartsIterator == null || (sequenceEmptySequence4 = SequencesKt__SequencesKt.asSequence(itSchemeSpecificPartsIterator)) == null) {
            sequenceEmptySequence4 = SequencesKt__SequencesKt.emptySequence();
        }
        boolean zAddAll4 = CollectionsKt__MutableCollectionsKt.addAll(arraySet4, sequenceEmptySequence4);
        boolean z = receiverData.getFilter().getPriority() > this.maxPriority.get();
        if (z) {
            this.maxPriority.set(receiverData.getFilter().getPriority());
        }
        if (this.receiverDatas.add(receiverData) && this.receiverDatas.size() == 1) {
            this.registerAction.invoke(this, createFilter());
            this.registered = true;
        } else if (zAddAll || zAddAll2 || zAddAll3 || zAddAll4 || z) {
            this.unregisterAction.invoke(this);
            this.registerAction.invoke(this, createFilter());
        }
    }

    public final IntentFilter createFilter() {
        IntentFilter intentFilter = new IntentFilter(this.action);
        Iterator<T> it = this.activeCategories.iterator();
        while (it.hasNext()) {
            intentFilter.addCategory((String) it.next());
        }
        Iterator<T> it2 = this.dataSchemes.iterator();
        while (it2.hasNext()) {
            intentFilter.addDataScheme((String) it2.next());
        }
        Iterator<T> it3 = this.dataAuthorities.iterator();
        while (it3.hasNext()) {
            intentFilter.addDataAuthority((IntentFilter.AuthorityEntry) it3.next());
        }
        Iterator<T> it4 = this.dataSchemeSpecificParts.iterator();
        while (it4.hasNext()) {
            intentFilter.addDataSchemeSpecificPart((PatternMatcher) it4.next());
        }
        intentFilter.setPriority(this.maxPriority.get());
        return intentFilter;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        if (printWriter instanceof IndentingPrintWriter) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        printWriter.println("Registered: " + this.registered);
        printWriter.println("Receivers:");
        boolean z = printWriter instanceof IndentingPrintWriter;
        if (z) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        Iterator<ReceiverData> it = this.receiverDatas.iterator();
        while (it.hasNext()) {
            printWriter.println(it.next().getReceiver());
        }
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
        ActionReceiver$$ExternalSyntheticOutline1.m("Categories: ", CollectionsKt___CollectionsKt.joinToString$default(this.activeCategories, ", ", null, null, null, 62), printWriter);
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
    }

    public final boolean getRegistered() {
        return this.registered;
    }

    public final boolean hasReceiver(BroadcastReceiver broadcastReceiver) {
        ArraySet<ReceiverData> arraySet = this.receiverDatas;
        if (arraySet != null && arraySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = arraySet.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((ReceiverData) it.next()).getReceiver(), broadcastReceiver)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!Intrinsics.areEqual(intent.getAction(), this.action)) {
            Log.e("ActionReceiver", CarZone$$ExternalSyntheticOutline0.m("Received intent for ", intent.getAction(), " in receiver for ", this.action, "}"));
            return;
        }
        int andIncrement = index.getAndIncrement();
        this.logger.logBroadcastReceived(andIncrement, this.userId, intent);
        Executor executor = this.workerExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$intent = intent;
        anonymousClass1.$context = context;
        anonymousClass1.$id = andIncrement;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void removeReceiver(BroadcastReceiver broadcastReceiver) {
        ArraySet<ReceiverData> arraySet = this.receiverDatas;
        ActionReceiver$$ExternalSyntheticLambda2 actionReceiver$$ExternalSyntheticLambda2 = new ActionReceiver$$ExternalSyntheticLambda2();
        actionReceiver$$ExternalSyntheticLambda2.f$0 = broadcastReceiver;
        VarHandle.storeStoreFence();
        if (CollectionsKt__MutableCollectionsKt.removeAll(arraySet, actionReceiver$$ExternalSyntheticLambda2) && this.receiverDatas.isEmpty() && this.registered) {
            this.unregisterAction.invoke(this);
            this.registered = false;
            this.activeCategories.clear();
        }
    }
}
