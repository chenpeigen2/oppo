package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetHost;
import android.content.ComponentName;
import android.content.IntentSender;
import android.os.IBinder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.os.UserHandle;
import com.android.server.servicewatcher.ServiceWatcher;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlanceableHubWidgetManager implements ServiceWatcher.ServiceListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GlanceableHubWidgetManager";
    private final Executor bgExecutor;
    private final CoroutineScope bgScope;
    private final Logger logger;
    private final Lazy serviceWatcher$delegate;
    private final Flow widgets;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$getIntentSenderForConfigureActivity$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $appWidgetId;
        public /* synthetic */ Executor $executor;
        public /* synthetic */ OutcomeReceiver $outcomeReceiver;
        public /* synthetic */ GlanceableHubWidgetManager this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$getIntentSenderForConfigureActivity$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01641 implements ServiceWatcher.BinderOperation {
            public /* synthetic */ int $appWidgetId;
            public /* synthetic */ Executor $executor;
            public /* synthetic */ OutcomeReceiver $outcomeReceiver;

            public final void onError(Throwable th) {
                if (th != null) {
                    Executor executor = this.$executor;
                    OutcomeReceiver outcomeReceiver = this.$outcomeReceiver;
                    RunnableC12971 runnableC12971 = new RunnableC12971(1);
                    runnableC12971.this$0 = outcomeReceiver;
                    runnableC12971.$block = th;
                    VarHandle.storeStoreFence();
                    executor.execute(runnableC12971);
                }
            }

            public final void run(IBinder iBinder) {
                try {
                    IntentSender intentSenderForConfigureActivity = IGlanceableHubWidgetManagerService.Stub.asInterface(iBinder).getIntentSenderForConfigureActivity(this.$appWidgetId);
                    Executor executor = this.$executor;
                    OutcomeReceiver outcomeReceiver = this.$outcomeReceiver;
                    RunnableC12971 runnableC12971 = new RunnableC12971(2);
                    runnableC12971.this$0 = outcomeReceiver;
                    runnableC12971.$block = intentSenderForConfigureActivity;
                    VarHandle.storeStoreFence();
                    executor.execute(runnableC12971);
                } catch (RemoteException e) {
                    Executor executor2 = this.$executor;
                    OutcomeReceiver outcomeReceiver2 = this.$outcomeReceiver;
                    RunnableC12971 runnableC129712 = new RunnableC12971(3);
                    runnableC129712.this$0 = outcomeReceiver2;
                    runnableC129712.$block = e;
                    VarHandle.storeStoreFence();
                    executor2.execute(runnableC129712);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ServiceWatcher serviceWatcher = this.this$0.getServiceWatcher();
            int i = this.$appWidgetId;
            Executor executor = this.$executor;
            OutcomeReceiver outcomeReceiver = this.$outcomeReceiver;
            C01641 c01641 = new C01641();
            c01641.$appWidgetId = i;
            c01641.$executor = executor;
            c01641.$outcomeReceiver = outcomeReceiver;
            VarHandle.storeStoreFence();
            serviceWatcher.runOnBinder(c01641);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$runOnService$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC12971 implements Runnable {
        public /* synthetic */ Object $block;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$runOnService$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01651 implements ServiceWatcher.BinderOperation {
            public /* synthetic */ Function1 $block;

            public final void onError(Throwable th) {
            }

            public final void run(IBinder iBinder) {
                this.$block.invoke(IGlanceableHubWidgetManagerService.Stub.asInterface(iBinder));
            }
        }

        public /* synthetic */ RunnableC12971(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ServiceWatcher serviceWatcher = ((GlanceableHubWidgetManager) this.this$0).getServiceWatcher();
                    Function1 function1 = (Function1) this.$block;
                    C01651 c01651 = new C01651();
                    c01651.$block = function1;
                    VarHandle.storeStoreFence();
                    serviceWatcher.runOnBinder(c01651);
                    break;
                case 1:
                    ((OutcomeReceiver) this.this$0).onError((Throwable) this.$block);
                    break;
                case 2:
                    ((OutcomeReceiver) this.this$0).onResult((IntentSender) this.$block);
                    break;
                default:
                    ((OutcomeReceiver) this.this$0).onError((RemoteException) this.$block);
                    break;
            }
        }
    }

    public GlanceableHubWidgetManager(Executor executor, CoroutineScope coroutineScope, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper, LogBuffer logBuffer, ServiceWatcherFactory serviceWatcherFactory) {
        this.bgExecutor = executor;
        this.bgScope = coroutineScope;
        GlanceableHubMultiUserHelperImpl glanceableHubMultiUserHelperImpl = (GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper;
        if (glanceableHubMultiUserHelperImpl.getGlanceableHubHsumFlagEnabled() && !glanceableHubMultiUserHelperImpl.isInHeadlessSystemUser()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            throw null;
        }
        this.logger = new Logger(logBuffer, TAG);
        GlanceableHubWidgetManager$$ExternalSyntheticLambda2 glanceableHubWidgetManager$$ExternalSyntheticLambda2 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda2(0);
        glanceableHubWidgetManager$$ExternalSyntheticLambda2.f$0 = serviceWatcherFactory;
        glanceableHubWidgetManager$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        this.serviceWatcher$delegate = LazyKt__LazyJVMKt.lazy(glanceableHubWidgetManager$$ExternalSyntheticLambda2);
        this.widgets = FlowConflatedKt.conflatedCallbackFlow(new GlanceableHubWidgetManager$widgets$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ServiceWatcher getServiceWatcher() {
        return (ServiceWatcher) this.serviceWatcher$delegate.getValue();
    }

    public final void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        GlanceableHubWidgetManager$$ExternalSyntheticLambda3 glanceableHubWidgetManager$$ExternalSyntheticLambda3 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda3();
        glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$0 = componentName;
        glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$1 = userHandle;
        glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$2 = num;
        glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$3 = this;
        glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$4 = widgetConfigurator;
        VarHandle.storeStoreFence();
        runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda3);
    }

    public final void getIntentSenderForConfigureActivity(int i, OutcomeReceiver<IntentSender, Throwable> outcomeReceiver, Executor executor) {
        Executor executor2 = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$appWidgetId = i;
        anonymousClass1.$executor = executor;
        anonymousClass1.$outcomeReceiver = outcomeReceiver;
        VarHandle.storeStoreFence();
        executor2.execute(anonymousClass1);
    }

    public final Flow getWidgets() {
        return this.widgets;
    }

    public void onBind(IBinder iBinder, GlanceableHubWidgetManagerServiceInfo glanceableHubWidgetManagerServiceInfo) {
        Logger.i$default(this.logger, "Service bound", null, 2, null);
    }

    public final void onUnbind() {
        Logger.i$default(this.logger, "Service unbound", null, 2, null);
    }

    public final void register() {
        getServiceWatcher().register();
    }

    public final void resizeWidget(int i, int i2, Map<Integer, Integer> map) {
        GlanceableHubWidgetManager$$ExternalSyntheticLambda4 glanceableHubWidgetManager$$ExternalSyntheticLambda4 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda4();
        glanceableHubWidgetManager$$ExternalSyntheticLambda4.f$0 = i;
        glanceableHubWidgetManager$$ExternalSyntheticLambda4.f$1 = i2;
        glanceableHubWidgetManager$$ExternalSyntheticLambda4.f$2 = map;
        VarHandle.storeStoreFence();
        runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda4);
    }

    public final void runOnService(Function1 function1) {
        Executor executor = this.bgExecutor;
        RunnableC12971 runnableC12971 = new RunnableC12971(0);
        runnableC12971.this$0 = this;
        runnableC12971.$block = function1;
        VarHandle.storeStoreFence();
        executor.execute(runnableC12971);
    }

    public final void setAppWidgetHostListener(int i, AppWidgetHost.AppWidgetHostListener appWidgetHostListener) {
        GlanceableHubWidgetManager$$ExternalSyntheticLambda1 glanceableHubWidgetManager$$ExternalSyntheticLambda1 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda1();
        glanceableHubWidgetManager$$ExternalSyntheticLambda1.f$0 = i;
        glanceableHubWidgetManager$$ExternalSyntheticLambda1.f$1 = this;
        glanceableHubWidgetManager$$ExternalSyntheticLambda1.f$2 = appWidgetHostListener;
        VarHandle.storeStoreFence();
        runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda1);
    }

    public final void unregister() {
        getServiceWatcher().unregister();
    }

    public final void updateWidgetOrder(Map<Integer, Integer> map) {
        GlanceableHubWidgetManager$$ExternalSyntheticLambda0 glanceableHubWidgetManager$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda0(0);
        glanceableHubWidgetManager$$ExternalSyntheticLambda0.f$0 = map;
        VarHandle.storeStoreFence();
        runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda0);
    }
}
