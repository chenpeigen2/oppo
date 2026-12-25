package com.android.systemui.temporarydisplay;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.util.wakelock.WakeLock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TemporaryViewDisplayController implements CoreStartable {
    private final AccessibilityManager accessibilityManager;
    private final List<DisplayInfo> activeViews;
    private final WindowManager.LayoutParams commonWindowLayoutParams;
    private final ConfigurationController configurationController;
    private final Context context;
    private final TemporaryViewDisplayController$displayScaleListener$1 displayScaleListener;
    private final DumpManager dumpManager;
    private final Set<Listener> listeners;
    private final TemporaryViewLogger logger;
    private final DelayableExecutor mainExecutor;
    private final PowerManager powerManager;
    private final SystemClock systemClock;
    private final TemporaryViewUiEventLogger tempViewUiEventLogger;
    public final int viewLayoutRes;
    private final WakeLock.Builder wakeLockBuilder;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DisplayInfo {
        private Runnable cancelViewTimeout;
        private TemporaryViewInfo info;
        public long timeExpirationMillis;
        private ViewGroup view;
        private WakeLock wakeLock;

        public DisplayInfo(TemporaryViewDisplayController temporaryViewDisplayController, ViewGroup viewGroup, TemporaryViewInfo temporaryViewInfo, long j, WakeLock wakeLock, Runnable runnable) {
            this.view = viewGroup;
            this.info = temporaryViewInfo;
            this.timeExpirationMillis = j;
            this.wakeLock = wakeLock;
            this.cancelViewTimeout = runnable;
        }

        public final Runnable getCancelViewTimeout() {
            return this.cancelViewTimeout;
        }

        public final TemporaryViewInfo getInfo() {
            return this.info;
        }

        public final long getTimeExpirationMillis() {
            return this.timeExpirationMillis;
        }

        public final ViewGroup getView() {
            return this.view;
        }

        public final WakeLock getWakeLock() {
            return this.wakeLock;
        }

        public final void setCancelViewTimeout(Runnable runnable) {
            this.cancelViewTimeout = runnable;
        }

        public final void setInfo(TemporaryViewInfo temporaryViewInfo) {
            this.info = temporaryViewInfo;
        }

        public final void setTimeExpirationMillis(long j) {
            this.timeExpirationMillis = j;
        }

        public final void setView(ViewGroup viewGroup) {
            this.view = viewGroup;
        }

        public final void setWakeLock(WakeLock wakeLock) {
            this.wakeLock = wakeLock;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Listener {
        void onInfoPermanentlyRemoved(String str, String str2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.temporarydisplay.TemporaryViewDisplayController$removeViewFromWindow$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DisplayInfo $displayInfo;
        public /* synthetic */ ViewGroup $view;
        public /* synthetic */ TemporaryViewDisplayController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().logViewRemovedFromWindowManager(this.$displayInfo.getInfo(), this.$view, false);
            this.this$0.getWindowManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().removeView(this.$view);
            WakeLock wakeLock = this.$displayInfo.getWakeLock();
            if (wakeLock != null) {
                wakeLock.release(this.$displayInfo.getInfo().getWakeReason());
            }
        }
    }

    public TemporaryViewDisplayController(Context context, TemporaryViewLogger temporaryViewLogger, WindowManager windowManager, DelayableExecutor delayableExecutor, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DumpManager dumpManager, PowerManager powerManager, int i, WakeLock.Builder builder, SystemClock systemClock, TemporaryViewUiEventLogger temporaryViewUiEventLogger) {
        this.context = context;
        this.logger = temporaryViewLogger;
        this.windowManager = windowManager;
        this.mainExecutor = delayableExecutor;
        this.accessibilityManager = accessibilityManager;
        this.configurationController = configurationController;
        this.dumpManager = dumpManager;
        this.powerManager = powerManager;
        this.viewLayoutRes = i;
        this.wakeLockBuilder = builder;
        this.systemClock = systemClock;
        this.tempViewUiEventLogger = temporaryViewUiEventLogger;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.type = 2010;
        layoutParams.flags = 40;
        layoutParams.format = -3;
        layoutParams.setTrustedOverlay();
        this.commonWindowLayoutParams = layoutParams;
        this.activeViews = new ArrayList();
        this.listeners = new LinkedHashSet();
        TemporaryViewDisplayController$displayScaleListener$1 temporaryViewDisplayController$displayScaleListener$1 = new TemporaryViewDisplayController$displayScaleListener$1();
        temporaryViewDisplayController$displayScaleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayScaleListener = temporaryViewDisplayController$displayScaleListener$1;
    }

    public static final void access$reinflateView(TemporaryViewDisplayController temporaryViewDisplayController) {
        synchronized (temporaryViewDisplayController) {
            DisplayInfo currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = temporaryViewDisplayController.getCurrentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            if (currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null) {
                return;
            }
            ViewGroup view = currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getView();
            if (view == null) {
                throw new IllegalStateException("First item in activeViews list must have a valid view");
            }
            temporaryViewDisplayController.logger.logViewRemovedFromWindowManager(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo(), view, true);
            temporaryViewDisplayController.windowManager.removeView(view);
            temporaryViewDisplayController.inflateAndUpdateView(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
        }
    }

    public static /* synthetic */ void getActiveViews$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public void animateViewIn$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ViewGroup viewGroup) {
    }

    public void animateViewOut$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ViewGroup viewGroup, String str, Runnable runnable) {
        runnable.run();
    }

    public final synchronized void displayView(TemporaryViewInfo temporaryViewInfo) throws Throwable {
        TemporaryViewDisplayController temporaryViewDisplayController;
        Throwable th;
        try {
            try {
                int recommendedTimeoutMillis = this.accessibilityManager.getRecommendedTimeoutMillis(temporaryViewInfo.getTimeoutMs(), 7);
                try {
                    try {
                        ((SystemClockImpl) this.systemClock).getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() + recommendedTimeoutMillis;
                        DisplayInfo currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getCurrentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                        if (currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core != null) {
                            try {
                                if (Intrinsics.areEqual(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo().getId(), temporaryViewInfo.getId())) {
                                    ViewGroup view = currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getView();
                                    if (view == null) {
                                        throw new IllegalStateException("First item in activeViews list must have a valid view");
                                    }
                                    this.logger.logViewUpdate(temporaryViewInfo);
                                    currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.setInfo(temporaryViewInfo);
                                    currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.setTimeExpirationMillis(jCurrentTimeMillis);
                                    updateTimeout(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, recommendedTimeoutMillis);
                                    updateView(temporaryViewInfo, view);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                temporaryViewDisplayController = this;
                                throw th;
                            }
                        }
                        temporaryViewDisplayController = this;
                        DisplayInfo displayInfo = new DisplayInfo(temporaryViewDisplayController, null, temporaryViewInfo, jCurrentTimeMillis, null, null);
                        try {
                            try {
                                if (currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null) {
                                    temporaryViewDisplayController.configurationController.addCallback(temporaryViewDisplayController.displayScaleListener);
                                    temporaryViewDisplayController.activeViews.add(displayInfo);
                                    temporaryViewDisplayController.showNewView(displayInfo, recommendedTimeoutMillis);
                                    return;
                                }
                                int iCompareTo = currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo().getPriority().compareTo(temporaryViewInfo.getPriority());
                                TemporaryViewLogger temporaryViewLogger = temporaryViewDisplayController.logger;
                                int i = 0;
                                if (iCompareTo <= 0) {
                                    temporaryViewLogger.logViewHidden(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo());
                                    temporaryViewDisplayController.removeViewFromWindow(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, null);
                                    temporaryViewDisplayController.removeFromActivesIfNeeded(displayInfo.getInfo().getId());
                                    temporaryViewDisplayController.activeViews.add(0, displayInfo);
                                    temporaryViewDisplayController.showNewView(displayInfo, recommendedTimeoutMillis);
                                    return;
                                }
                                temporaryViewLogger.logViewAdditionDelayed(temporaryViewInfo);
                                temporaryViewDisplayController.removeFromActivesIfNeeded(temporaryViewInfo.getId());
                                while (i < temporaryViewDisplayController.activeViews.size() && temporaryViewDisplayController.activeViews.get(i).getInfo().getPriority().compareTo(temporaryViewInfo.getPriority()) > 0) {
                                    i++;
                                }
                                temporaryViewDisplayController.activeViews.add(i, displayInfo);
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        temporaryViewDisplayController = this;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    temporaryViewDisplayController = this;
                }
            } catch (Throwable th7) {
                th = th7;
                th = th;
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            temporaryViewDisplayController = this;
            th = th;
            throw th;
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public synchronized void dump(PrintWriter printWriter, String[] strArr) {
        try {
            ((SystemClockImpl) this.systemClock).getClass();
            printWriter.println("Current time millis: " + System.currentTimeMillis());
            printWriter.println("Active views size: " + this.activeViews.size());
            int i = 0;
            for (Object obj : this.activeViews) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                DisplayInfo displayInfo = (DisplayInfo) obj;
                printWriter.println("View[" + i + "]:");
                printWriter.println("  info=" + displayInfo.getInfo());
                printWriter.println("  hasView=" + (displayInfo.getView() != null));
                printWriter.println("  timeExpiration=" + displayInfo.getTimeExpirationMillis());
                i = i2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final List<DisplayInfo> getActiveViews$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.activeViews;
    }

    public final WindowManager.LayoutParams getCommonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.commonWindowLayoutParams;
    }

    public final Context getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.context;
    }

    public final DisplayInfo getCurrentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return (DisplayInfo) CollectionsKt___CollectionsKt.getOrNull(this.activeViews, 0);
    }

    public final TemporaryViewLogger getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.logger;
    }

    public final TemporaryViewUiEventLogger getTempViewUiEventLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.tempViewUiEventLogger;
    }

    public abstract void getTouchableRegion(View view, Rect rect);

    public abstract WindowManager.LayoutParams getWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();

    public final WindowManager getWindowManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.windowManager;
    }

    public final void inflateAndUpdateView(DisplayInfo displayInfo) {
        TemporaryViewInfo info = displayInfo.getInfo();
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(this.viewLayoutRes, (ViewGroup) null);
        displayInfo.setView(viewGroup);
        new TouchableRegionViewController(viewGroup, new TemporaryViewDisplayController$inflateAndUpdateView$newViewController$1(2, this, TemporaryViewDisplayController.class, "getTouchableRegion", "getTouchableRegion(Landroid/view/View;Landroid/graphics/Rect;)V", 0)).init();
        updateView(info, viewGroup);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(getWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        layoutParams.setTitle(info.getWindowTitle());
        viewGroup.setKeepScreenOn(true);
        this.logger.logViewAddedToWindowManager(displayInfo.getInfo(), viewGroup);
        this.windowManager.addView(viewGroup, layoutParams);
        animateViewIn$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(viewGroup);
    }

    public final void registerListener(Listener listener) {
        this.listeners.add(listener);
    }

    public final synchronized void removeFromActivesIfNeeded(String str) {
        Object next;
        try {
            Iterator<T> it = this.activeViews.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((DisplayInfo) next).getInfo().getId(), str)) {
                        break;
                    }
                }
            }
            DisplayInfo displayInfo = (DisplayInfo) next;
            if (displayInfo != null) {
                Runnable cancelViewTimeout = displayInfo.getCancelViewTimeout();
                if (cancelViewTimeout != null) {
                    cancelViewTimeout.run();
                }
                this.activeViews.remove(displayInfo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void removeTimedOutViews() {
        try {
            List<DisplayInfo> list = this.activeViews;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                long timeExpirationMillis = ((DisplayInfo) obj).getTimeExpirationMillis();
                ((SystemClockImpl) this.systemClock).getClass();
                if (timeExpirationMillis < System.currentTimeMillis() + 1000) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                DisplayInfo displayInfo = (DisplayInfo) obj2;
                this.activeViews.remove(displayInfo);
                this.logger.logViewExpiration(displayInfo.getInfo());
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onInfoPermanentlyRemoved(displayInfo.getInfo().getId(), "TIMEOUT_EXPIRED_BEFORE_REDISPLAY");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void removeView(String str, String str2) {
        Object next;
        try {
            this.logger.logViewRemoval(str, str2);
            Iterator<T> it = this.activeViews.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((DisplayInfo) next).getInfo().getId(), str)) {
                        break;
                    }
                }
            }
            DisplayInfo displayInfo = (DisplayInfo) next;
            if (displayInfo == null) {
                this.logger.logViewRemovalIgnored(str, "View not found in list");
                return;
            }
            DisplayInfo displayInfo2 = this.activeViews.get(0);
            this.activeViews.remove(displayInfo);
            Iterator<T> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                ((Listener) it2.next()).onInfoPermanentlyRemoved(str, str2);
            }
            Runnable cancelViewTimeout = displayInfo.getCancelViewTimeout();
            if (cancelViewTimeout != null) {
                cancelViewTimeout.run();
            }
            if (displayInfo.getView() == null) {
                this.logger.logViewRemovalIgnored(str, "No view to remove");
                return;
            }
            if (!Intrinsics.areEqual(displayInfo2.getInfo().getId(), str)) {
                this.logger.logViewRemovalIgnored(str, "View isn't the currently displayed view");
                return;
            }
            removeViewFromWindow(displayInfo, str2);
            removeTimedOutViews();
            DisplayInfo currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getCurrentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            if (currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core != null) {
                long timeExpirationMillis = currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getTimeExpirationMillis();
                ((SystemClockImpl) this.systemClock).getClass();
                showNewView(currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, (int) (timeExpirationMillis - System.currentTimeMillis()));
            } else {
                this.configurationController.removeCallback(this.displayScaleListener);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void removeViewFromWindow(DisplayInfo displayInfo, String str) {
        ViewGroup view = displayInfo.getView();
        if (view == null) {
            this.logger.logViewRemovalIgnored(displayInfo.getInfo().getId(), "View is null");
            return;
        }
        displayInfo.setView(null);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$displayInfo = displayInfo;
        anonymousClass1.$view = view;
        VarHandle.storeStoreFence();
        animateViewOut$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(view, str, anonymousClass1);
    }

    public final void showNewView(DisplayInfo displayInfo, int i) {
        this.logger.logViewAddition(displayInfo.getInfo());
        this.tempViewUiEventLogger.logViewAdded(displayInfo.getInfo().getInstanceId());
        boolean zIsScreenOn = this.powerManager.isScreenOn();
        WakeLock.Builder builder = this.wakeLockBuilder;
        WakeLock wakeLockBuild = !zIsScreenOn ? builder.setTag(displayInfo.getInfo().getWindowTitle()).setLevelsAndFlags(268435482).build() : builder.setTag(displayInfo.getInfo().getWindowTitle()).setLevelsAndFlags(10).build();
        displayInfo.setWakeLock(wakeLockBuild);
        wakeLockBuild.acquire(displayInfo.getInfo().getWakeReason());
        updateTimeout(displayInfo, i);
        inflateAndUpdateView(displayInfo);
    }

    @Override // com.android.systemui.CoreStartable
    public void start() {
        this.dumpManager.registerNormalDumpable(this);
    }

    public final void unregisterListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public final void updateTimeout(DisplayInfo displayInfo, int i) {
        DelayableExecutor delayableExecutor = this.mainExecutor;
        TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 = new TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1();
        temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1.this$0 = this;
        temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1.$displayInfo = displayInfo;
        VarHandle.storeStoreFence();
        ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = delayableExecutor.executeDelayed(temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1, i);
        Runnable cancelViewTimeout = displayInfo.getCancelViewTimeout();
        if (cancelViewTimeout != null) {
            cancelViewTimeout.run();
        }
        displayInfo.setCancelViewTimeout(executionTokenExecuteDelayed);
    }

    public abstract void updateView(TemporaryViewInfo temporaryViewInfo, ViewGroup viewGroup);
}
