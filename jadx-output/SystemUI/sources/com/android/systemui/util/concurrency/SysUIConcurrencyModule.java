package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.view.Choreographer;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.QueueAttr;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.TileHandlerThread;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SysUIConcurrencyModule {
    public static final SysUIConcurrencyModule INSTANCE = new SysUIConcurrencyModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.concurrency.SysUIConcurrencyModule$provideLongRunningLooper$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
            OplusSysUiSchedMgr.Companion.getInstance().reportKeyThread("SysUiLng", Process.myTid(), OplusSysUiSchedMgr.UafSceneEvent.SYSTEM_FOLDSCREEN_SPEED, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.concurrency.SysUIConcurrencyModule$provideNotifInflationLooper$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC17291 implements Runnable {
        public static final RunnableC17291 INSTANCE = new RunnableC17291();

        @Override // java.lang.Runnable
        public final void run() {
            OplusSysUiSchedMgr.Companion.getInstance().reportKeyThread("NotifInflation", Process.myTid(), OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_HEADSUP_INCALL_INFLATION, false);
        }
    }

    public final UiThreadContext provideBackPanelUiThreadContext(Looper looper, Handler handler, Executor executor) {
        return new UiThreadContext(looper, handler, executor, (Choreographer) UiThreadContextKt.runWithScissors(handler, new SysUIConcurrencyModule$$ExternalSyntheticLambda0()));
    }

    public final DelayableExecutor provideBackgroundDelayableExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Executor provideBackgroundExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final RepeatableExecutor provideBackgroundRepeatableExecutor(DelayableExecutor delayableExecutor) {
        return new RepeatableExecutorImpl(delayableExecutor);
    }

    public final Handler provideBgHandler(Looper looper) {
        return new Handler(looper);
    }

    public final Looper provideBgLooper() {
        return OplusThreadFactoryImpl.INSTANCE.buildNewThread("SysUiBg", 0).getLooper();
    }

    public final Handler provideBluetoothBgHandler() {
        return new OCDHandler(OplusThreadFactoryImpl.INSTANCE.buildOCDMessageQueue("SysUiBluetooth", QueueAttr.QUEUE_BG_TIME));
    }

    public final Executor provideBroadcastRunningExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Looper provideBroadcastRunningLooper() {
        return OplusThreadFactoryImpl.INSTANCE.buildNewThread("BroadcastRunning", 10).getLooper();
    }

    public final Executor provideDispatcherExecutor() {
        return new HandlerExecutor(new OCDHandler(OplusThreadFactoryImpl.INSTANCE.buildOCDMessageQueue("SysUiDispatcher", QueueAttr.QUEUE_SERIAL_TIME)));
    }

    public final Handler provideDumpUiHandler() {
        return new OCDHandler(OplusThreadFactoryImpl.INSTANCE.buildOCDMessageQueue("DumpUIThread", QueueAttr.QUEUE_BG_TIME));
    }

    public final Executor provideExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Executor provideIMSBgExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Handler provideIMSBgHandler(Looper looper) {
        return new Handler(looper);
    }

    public final Looper provideIMSLooper() {
        return OplusThreadFactoryImpl.INSTANCE.buildNewThread("SysUiIMSStatus", 10).getLooper();
    }

    public final DelayableExecutor provideLongRunningDelayableExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Executor provideLongRunningExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Looper provideLongRunningLooper() {
        HandlerThread handlerThreadBuildNewThread = OplusThreadFactoryImpl.INSTANCE.buildNewThread("SysUiLng", -19);
        handlerThreadBuildNewThread.getThreadHandler().post(AnonymousClass1.INSTANCE);
        return handlerThreadBuildNewThread.getLooper();
    }

    public final RepeatableExecutor provideMainRepeatableExecutor(DelayableExecutor delayableExecutor) {
        return new RepeatableExecutorImpl(delayableExecutor);
    }

    public final Executor provideNetworkBgExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Handler provideNetworkBgHandler(Looper looper) {
        return new Handler(looper);
    }

    public final Looper provideNetworkLooper() {
        return OplusThreadFactoryImpl.INSTANCE.buildNewThread("SysUiNetwork", 10).getLooper();
    }

    public final Executor provideNotifInflateExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Handler provideNotifInflateHandler(Looper looper) {
        return new Handler(looper);
    }

    public final Looper provideNotifInflateLooper() {
        return OplusThreadFactoryImpl.INSTANCE.buildNewThread("SysUiNotiInflBg", -4).getLooper();
    }

    public final Executor provideNotifInflationExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Looper provideNotifInflationLooper() {
        HandlerThread handlerThread = new HandlerThread("NotifInflation", 10);
        handlerThread.start();
        handlerThread.getThreadHandler().post(RunnableC17291.INSTANCE);
        Looper looper = handlerThread.getLooper();
        looper.setSlowLogThresholdMs(1000L, 1000L);
        return looper;
    }

    public final DelayableExecutor provideTileBgExecutor(Looper looper) {
        return new ExecutorImpl(looper);
    }

    public final Looper provideTileBgLooper() {
        return TileHandlerThread.Companion.getInstance().getLooper();
    }

    public final Handler provideTimeTickHandler() {
        return new OCDHandler(OplusThreadFactoryImpl.INSTANCE.buildOCDMessageQueue("TimeTick", QueueAttr.QUEUE_SERIAL_TIME));
    }

    public final MessageRouter providesBackgroundMessageRouter(DelayableExecutor delayableExecutor) {
        return new MessageRouterImpl(delayableExecutor);
    }

    public final Choreographer providesChoreographer() {
        return Choreographer.getInstance();
    }

    public final MessageRouter providesMainMessageRouter(DelayableExecutor delayableExecutor) {
        return new MessageRouterImpl(delayableExecutor);
    }
}
