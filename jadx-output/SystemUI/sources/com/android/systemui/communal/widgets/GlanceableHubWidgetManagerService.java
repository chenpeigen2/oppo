package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.UserHandle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleService;
import com.android.systemui.communal.data.repository.CommunalWidgetRepository;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubWidgetManagerService extends LifecycleService {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GlanceableHubWidgetManagerService";
    private final CommunalAppWidgetHost appWidgetHost;
    private final CommunalWidgetHost communalWidgetHost;
    private final Logger logger;
    private final WidgetListenerRegistry widgetListenersRegistry;
    private final CommunalWidgetRepository widgetRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class WidgetListenerRegistry extends RemoteCallbackList {
        private final Map<IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener, Job> jobs = new LinkedHashMap();

        @Override // android.os.RemoteCallbackList
        public final void kill() {
            synchronized (this.jobs) {
                try {
                    for (Job job : this.jobs.values()) {
                        Job.Key key = Job.Key;
                        job.cancel(null);
                    }
                    this.jobs.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            super.kill();
        }

        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            synchronized (this.jobs) {
                Job job = (Job) TypeIntrinsics.asMutableMap(this.jobs).remove(iGlanceableHubWidgetsListener);
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
            }
            super.onCallbackDied((WidgetListenerRegistry) iGlanceableHubWidgetsListener);
        }

        public final void register(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener, Job job) {
            if (!register(iGlanceableHubWidgetsListener)) {
                Job.Key key = Job.Key;
                job.cancel(null);
            } else {
                synchronized (this.jobs) {
                    this.jobs.put(iGlanceableHubWidgetsListener, job);
                }
            }
        }

        @Override // android.os.RemoteCallbackList
        public boolean unregister(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            synchronized (this.jobs) {
                Job job = (Job) TypeIntrinsics.asMutableMap(this.jobs).remove(iGlanceableHubWidgetsListener);
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
            }
            return super.unregister((WidgetListenerRegistry) iGlanceableHubWidgetsListener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class WidgetManagerServiceBinder extends IGlanceableHubWidgetManagerService.Stub {
        public WidgetManagerServiceBinder() {
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void addWidget(ComponentName componentName, UserHandle userHandle, int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback iConfigureWidgetCallback) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$addWidgetInternal(GlanceableHubWidgetManagerService.this, componentName, userHandle, i, iConfigureWidgetCallback);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void addWidgetsListener(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$addWidgetsListenerInternal(GlanceableHubWidgetManagerService.this, iGlanceableHubWidgetsListener);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void deleteWidget(int i) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$deleteWidgetInternal(GlanceableHubWidgetManagerService.this, i);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public IntentSender getIntentSenderForConfigureActivity(int i) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return GlanceableHubWidgetManagerService.access$getIntentSenderForConfigureActivityInternal(GlanceableHubWidgetManagerService.this, i);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void removeAppWidgetHostListener(int i) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$removeAppWidgetHostListenerInternal(GlanceableHubWidgetManagerService.this, i);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void removeWidgetsListener(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$removeWidgetsListenerInternal(GlanceableHubWidgetManagerService.this, iGlanceableHubWidgetsListener);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void resizeWidget(int i, int i2, int[] iArr, int[] iArr2) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$resizeWidgetInternal(GlanceableHubWidgetManagerService.this, i, i2, iArr, iArr2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void setAppWidgetHostListener(int i, IGlanceableHubWidgetManagerService.IAppWidgetHostListener iAppWidgetHostListener) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$setAppWidgetHostListenerInternal(GlanceableHubWidgetManagerService.this, i, iAppWidgetHostListener);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public void updateWidgetOrder(int[] iArr, int[] iArr2) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$updateWidgetOrderInternal(GlanceableHubWidgetManagerService.this, iArr, iArr2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public GlanceableHubWidgetManagerService(CommunalWidgetRepository communalWidgetRepository, CommunalAppWidgetHost communalAppWidgetHost, CommunalWidgetHost communalWidgetHost, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper, LogBuffer logBuffer) {
        this.widgetRepository = communalWidgetRepository;
        this.appWidgetHost = communalAppWidgetHost;
        this.communalWidgetHost = communalWidgetHost;
        ((GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper).assertNotInHeadlessSystemUser();
        this.logger = new Logger(logBuffer, TAG);
        this.widgetListenersRegistry = new WidgetListenerRegistry();
    }

    public static final void access$addWidgetInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, ComponentName componentName, UserHandle userHandle, int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback iConfigureWidgetCallback) {
        GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1;
        glanceableHubWidgetManagerService.getClass();
        if (componentName == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Provider cannot be null");
            return;
        }
        if (userHandle == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("User cannot be null");
            return;
        }
        if (iConfigureWidgetCallback != null) {
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 = new GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1();
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1.$callback = iConfigureWidgetCallback;
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1.this$0 = glanceableHubWidgetManagerService;
            VarHandle.storeStoreFence();
        } else {
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 = null;
        }
        glanceableHubWidgetManagerService.widgetRepository.addWidget(componentName, userHandle, Integer.valueOf(i), glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1);
    }

    public static final void access$addWidgetsListenerInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        glanceableHubWidgetManagerService.getClass();
        if (iGlanceableHubWidgetsListener == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Listener cannot be null");
        } else if (!iGlanceableHubWidgetsListener.asBinder().isBinderAlive()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Listener binder is dead");
        } else {
            glanceableHubWidgetManagerService.widgetListenersRegistry.register(iGlanceableHubWidgetsListener, FlowKt.launchIn(FlowKt.onEach(glanceableHubWidgetManagerService.widgetRepository.getCommunalWidgets(), new GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1(iGlanceableHubWidgetsListener, glanceableHubWidgetManagerService, null)), LifecycleOwnerKt.getLifecycleScope(glanceableHubWidgetManagerService)));
        }
    }

    public static final void access$deleteWidgetInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int i) {
        glanceableHubWidgetManagerService.widgetRepository.deleteWidget(i);
    }

    public static final IntentSender access$getIntentSenderForConfigureActivityInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int i) {
        glanceableHubWidgetManagerService.getClass();
        int i2 = 0;
        try {
            return glanceableHubWidgetManagerService.appWidgetHost.getIntentSenderForConfigureActivity(i, 0);
        } catch (IntentSender.SendIntentException e) {
            Logger logger = glanceableHubWidgetManagerService.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(i2);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
            return null;
        }
    }

    public static final void access$removeAppWidgetHostListenerInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int i) {
        glanceableHubWidgetManagerService.appWidgetHost.removeListener(i);
    }

    public static final void access$removeWidgetsListenerInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        if (iGlanceableHubWidgetsListener != null) {
            glanceableHubWidgetManagerService.widgetListenersRegistry.unregister(iGlanceableHubWidgetsListener);
        } else {
            glanceableHubWidgetManagerService.getClass();
            Path$$ExternalSyntheticBUOutline0.m$1("Listener cannot be null");
        }
    }

    public static final void access$resizeWidgetInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int i, int i2, int[] iArr, int[] iArr2) {
        glanceableHubWidgetManagerService.getClass();
        if (iArr == null || iArr2 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("appWidgetIds and ranks cannot be null");
        } else if (iArr.length == iArr2.length) {
            glanceableHubWidgetManagerService.widgetRepository.resizeWidget(i, i2, MapsKt__MapsKt.toMap(ArraysKt___ArraysKt.zip(iArr, iArr2)));
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("appWidgetIds and ranks must be the same size");
        }
    }

    public static final void access$setAppWidgetHostListenerInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int i, IGlanceableHubWidgetManagerService.IAppWidgetHostListener iAppWidgetHostListener) {
        if (iAppWidgetHostListener == null) {
            glanceableHubWidgetManagerService.getClass();
            Path$$ExternalSyntheticBUOutline0.m$1("Listener cannot be null");
            return;
        }
        CommunalAppWidgetHost communalAppWidgetHost = glanceableHubWidgetManagerService.appWidgetHost;
        GlanceableHubWidgetManagerService$createListener$1 glanceableHubWidgetManagerService$createListener$1 = new GlanceableHubWidgetManagerService$createListener$1();
        glanceableHubWidgetManagerService$createListener$1.$listener = iAppWidgetHostListener;
        glanceableHubWidgetManagerService$createListener$1.this$0 = glanceableHubWidgetManagerService;
        VarHandle.storeStoreFence();
        communalAppWidgetHost.setListener(i, glanceableHubWidgetManagerService$createListener$1);
    }

    public static final void access$updateWidgetOrderInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int[] iArr, int[] iArr2) {
        glanceableHubWidgetManagerService.getClass();
        if (iArr == null || iArr2 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("appWidgetIds and ranks cannot be null");
        } else if (iArr.length == iArr2.length) {
            glanceableHubWidgetManagerService.widgetRepository.updateWidgetOrder(MapsKt__MapsKt.toMap(ArraysKt___ArraysKt.zip(iArr, iArr2)));
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("appWidgetIds and ranks must be the same size");
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public IBinder onBind(Intent intent) {
        super.onBind(intent);
        return new WidgetManagerServiceBinder().asBinder();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        Logger.i$default(this.logger, "Service created", null, 2, null);
        this.communalWidgetHost.startObservingHost();
        this.appWidgetHost.startListening();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Logger.i$default(this.logger, "Service destroyed", null, 2, null);
        this.appWidgetHost.stopListening();
        this.communalWidgetHost.stopObservingHost();
        this.widgetListenersRegistry.kill();
    }
}
