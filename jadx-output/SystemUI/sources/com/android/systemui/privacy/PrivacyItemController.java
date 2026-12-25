package com.android.systemui.privacy;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrivacyItemController implements Dumpable {
    public static final Companion Companion = new Companion(0);
    public static final String TAG = "PrivacyItemController";
    private final DelayableExecutor bgExecutor;
    private Runnable holdingRunnableCanceler;
    private final MyExecutor internalUiExecutor;
    public boolean listening;
    private final PrivacyLogger logger;
    private final Runnable notifyChanges;
    private final PrivacyItemController$optionsCallback$1 optionsCallback;
    private final PrivacyConfig privacyConfig;
    private final PrivacyItemController$privacyItemMonitorCallback$1 privacyItemMonitorCallback;
    private final Set<PrivacyItemMonitor> privacyItemMonitors;
    private final SystemClock systemClock;
    private final Runnable updateListAndNotifyChanges;
    private List<PrivacyItem> privacyList = CollectionsKt__CollectionsKt.emptyList();
    private final List<WeakReference<Callback>> callbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback extends PrivacyConfig.Callback {
        void onPrivacyItemsChanged(List<PrivacyItem> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class MyExecutor implements Executor {
        private final DelayableExecutor delegate;
        private Runnable listeningCanceller;

        public MyExecutor(DelayableExecutor delayableExecutor) {
            this.delegate = delayableExecutor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ((ExecutorImpl) this.delegate).execute(runnable);
        }

        public final void updateListeningState() {
            Runnable runnable = this.listeningCanceller;
            if (runnable != null) {
                runnable.run();
            }
            DelayableExecutor delayableExecutor = this.delegate;
            PrivacyItemController privacyItemController = PrivacyItemController.this;
            PrivacyItemController$update$1 privacyItemController$update$1 = new PrivacyItemController$update$1(1);
            privacyItemController$update$1.this$0 = privacyItemController;
            VarHandle.storeStoreFence();
            this.listeningCanceller = delayableExecutor.executeDelayed(privacyItemController$update$1, 0L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NotifyChangesToCallback implements Runnable {
        private final Callback callback;
        private final List<PrivacyItem> list;

        public NotifyChangesToCallback(Callback callback, List<PrivacyItem> list) {
            this.callback = callback;
            this.list = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Callback callback = this.callback;
            if (callback != null) {
                callback.onPrivacyItemsChanged(this.list);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.PrivacyItemController$removeCallback$1, reason: invalid class name */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ WeakReference $callback;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            Callback callback = (Callback) ((WeakReference) obj).get();
            if (callback != null) {
                return callback.equals(this.$callback.get());
            }
            return true;
        }
    }

    public PrivacyItemController(DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, PrivacyConfig privacyConfig, Set<PrivacyItemMonitor> set, PrivacyLogger privacyLogger, SystemClock systemClock, DumpManager dumpManager) {
        this.bgExecutor = delayableExecutor2;
        this.privacyConfig = privacyConfig;
        this.privacyItemMonitors = set;
        this.logger = privacyLogger;
        this.systemClock = systemClock;
        this.internalUiExecutor = new MyExecutor(delayableExecutor);
        PrivacyItemController$update$1 privacyItemController$update$1 = new PrivacyItemController$update$1(2);
        privacyItemController$update$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifyChanges = privacyItemController$update$1;
        PrivacyItemController$updateListAndNotifyChanges$1 privacyItemController$updateListAndNotifyChanges$1 = new PrivacyItemController$updateListAndNotifyChanges$1();
        privacyItemController$updateListAndNotifyChanges$1.this$0 = this;
        privacyItemController$updateListAndNotifyChanges$1.$uiExecutor = delayableExecutor;
        VarHandle.storeStoreFence();
        this.updateListAndNotifyChanges = privacyItemController$updateListAndNotifyChanges$1;
        PrivacyItemController$optionsCallback$1 privacyItemController$optionsCallback$1 = new PrivacyItemController$optionsCallback$1();
        privacyItemController$optionsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.optionsCallback = privacyItemController$optionsCallback$1;
        PrivacyItemController$privacyItemMonitorCallback$1 privacyItemController$privacyItemMonitorCallback$1 = new PrivacyItemController$privacyItemMonitorCallback$1();
        privacyItemController$privacyItemMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.privacyItemMonitorCallback = privacyItemController$privacyItemMonitorCallback$1;
        dumpManager.registerNormalDumpable(TAG, this);
        privacyConfig.addCallback(privacyItemController$optionsCallback$1);
    }

    public static final void access$setListeningState(PrivacyItemController privacyItemController) {
        boolean zIsEmpty = privacyItemController.callbacks.isEmpty();
        boolean z = !zIsEmpty;
        if (privacyItemController.listening == z) {
            return;
        }
        privacyItemController.listening = z;
        Set<PrivacyItemMonitor> set = privacyItemController.privacyItemMonitors;
        if (zIsEmpty) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((AppOpsPrivacyItemMonitor) ((PrivacyItemMonitor) it.next())).stopListening();
            }
            privacyItemController.update$3();
            return;
        }
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            ((PrivacyItemMonitor) it2.next()).startListening(privacyItemController.privacyItemMonitorCallback);
        }
        privacyItemController.update$3();
    }

    public static final void access$updatePrivacyList(PrivacyItemController privacyItemController) {
        Runnable runnable = privacyItemController.holdingRunnableCanceler;
        Object next = null;
        if (runnable != null) {
            runnable.run();
            privacyItemController.holdingRunnableCanceler = null;
        }
        if (!privacyItemController.listening) {
            privacyItemController.privacyList = CollectionsKt__CollectionsKt.emptyList();
            return;
        }
        Set<PrivacyItemMonitor> set = privacyItemController.privacyItemMonitors;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PrivacyItemMonitor) it.next()).getActivePrivacyItems());
        }
        List<PrivacyItem> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
        long j = PrivacyConfig.Companion.privacyItemsAreLocationOnly(CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) listDistinct, (Iterable) privacyItemController.getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()))) ? 10000L : 5000L;
        privacyItemController.logger.logRetrievedPrivacyItemsList(listDistinct);
        ((SystemClockImpl) privacyItemController.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - j;
        List<PrivacyItem> privacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = privacyItemController.getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : privacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core) {
            PrivacyItem privacyItem = (PrivacyItem) obj;
            if (privacyItem.getTimeStampElapsed() > jElapsedRealtime) {
                List<PrivacyItem> list = listDistinct;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (PrivacyItem privacyItem2 : list) {
                        if (privacyItem2.getPrivacyType() != privacyItem.getPrivacyType() || !Intrinsics.areEqual(privacyItem2.getApplication(), privacyItem.getApplication()) || privacyItem2.getTimeStampElapsed() != privacyItem.getTimeStampElapsed()) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            privacyItemController.logger.logPrivacyItemsToHold(arrayList2);
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long timeStampElapsed = ((PrivacyItem) next).getTimeStampElapsed();
                    do {
                        Object next2 = it2.next();
                        long timeStampElapsed2 = ((PrivacyItem) next2).getTimeStampElapsed();
                        if (timeStampElapsed > timeStampElapsed2) {
                            next = next2;
                            timeStampElapsed = timeStampElapsed2;
                        }
                    } while (it2.hasNext());
                }
            }
            next.getClass();
            long timeStampElapsed3 = ((PrivacyItem) next).getTimeStampElapsed() - jElapsedRealtime;
            privacyItemController.logger.logPrivacyItemsUpdateScheduled(timeStampElapsed3);
            privacyItemController.holdingRunnableCanceler = privacyItemController.bgExecutor.executeDelayed(privacyItemController.updateListAndNotifyChanges, timeStampElapsed3);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listDistinct) {
            if (!((PrivacyItem) obj2).getPaused()) {
                arrayList3.add(obj2);
            }
        }
        privacyItemController.privacyList = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList2);
    }

    @VisibleForTesting
    public static /* synthetic */ void getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public final void addCallback(Callback callback) {
        WeakReference<Callback> weakReference = new WeakReference<>(callback);
        this.callbacks.add(weakReference);
        if (!this.callbacks.isEmpty() && !this.listening) {
            this.internalUiExecutor.updateListeningState();
        } else if (this.listening) {
            this.internalUiExecutor.execute(new NotifyChangesToCallback(weakReference.get(), getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()));
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.println("PrivacyItemController state:");
        printWriterAsIndenting.increaseIndent();
        try {
            printWriterAsIndenting.println("Listening: " + this.listening);
            printWriterAsIndenting.println("Privacy Items:");
            printWriterAsIndenting.increaseIndent();
            try {
                Iterator<T> it = getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().iterator();
                while (it.hasNext()) {
                    printWriterAsIndenting.println(((PrivacyItem) it.next()).toString());
                }
                printWriterAsIndenting.decreaseIndent();
                printWriterAsIndenting.println("Callbacks:");
                printWriterAsIndenting.increaseIndent();
                try {
                    Iterator<T> it2 = this.callbacks.iterator();
                    while (it2.hasNext()) {
                        Callback callback = (Callback) ((WeakReference) it2.next()).get();
                        if (callback != null) {
                            printWriterAsIndenting.println(callback.toString());
                        }
                    }
                    printWriterAsIndenting.decreaseIndent();
                    printWriterAsIndenting.println("PrivacyItemMonitors:");
                    printWriterAsIndenting.increaseIndent();
                    try {
                        Iterator<T> it3 = this.privacyItemMonitors.iterator();
                        while (it3.hasNext()) {
                            ((PrivacyItemMonitor) it3.next()).dump(printWriterAsIndenting, strArr);
                        }
                        printWriterAsIndenting.decreaseIndent();
                        printWriterAsIndenting.flush();
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean getAllIndicatorsAvailable() {
        return getMicCameraAvailable() && getLocationAvailable() && this.privacyConfig.getMediaProjectionAvailable();
    }

    public final boolean getLocationAvailable() {
        return this.privacyConfig.getLocationAvailable();
    }

    public final boolean getMicCameraAvailable() {
        return this.privacyConfig.getMicCameraAvailable();
    }

    public final synchronized List<PrivacyItem> getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return CollectionsKt___CollectionsKt.toList(this.privacyList);
    }

    public final void removeCallback(Callback callback) {
        WeakReference weakReference = new WeakReference(callback);
        List<WeakReference<Callback>> list = this.callbacks;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        list.removeIf(anonymousClass1);
        if (this.callbacks.isEmpty()) {
            this.internalUiExecutor.updateListeningState();
        }
    }

    public final synchronized void setPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(List<PrivacyItem> list) {
        this.privacyList = list;
    }

    public final void update$3() {
        DelayableExecutor delayableExecutor = this.bgExecutor;
        PrivacyItemController$update$1 privacyItemController$update$1 = new PrivacyItemController$update$1(0);
        privacyItemController$update$1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(privacyItemController$update$1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes3.dex */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getTIME_TO_HOLD_INDICATORS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getTIME_TO_HOLD_INDICATORS_FOR_LOCATION$annotations() {
        }

        private Companion() {
        }
    }
}
