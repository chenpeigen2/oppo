package com.android.systemui.communal.smartspace;

import android.app.smartspace.SmartspaceConfig;
import android.app.smartspace.SmartspaceManager;
import android.app.smartspace.SmartspaceSession;
import android.app.smartspace.SmartspaceTargetEvent;
import android.util.Log;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.smartspace.SmartspacePrecondition;
import com.android.systemui.smartspace.SmartspaceTargetFilter;
import com.android.systemui.smartspace.preconditions.LockscreenPrecondition;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSmartspaceController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CommunalSmartspaceCtrlr";
    private final Execution execution;
    private SmartspaceTargetFilter.Listener filterListener;
    private Set<BcSmartspaceDataPlugin.SmartspaceTargetListener> listeners;
    private final Optional<SmartspaceTargetFilter> optionalTargetFilter;
    private final BcSmartspaceDataPlugin plugin;
    private final SmartspacePrecondition precondition;
    private SmartspacePrecondition.Listener preconditionListener;
    private SmartspaceSession session;
    private final SmartspaceSession.OnTargetsAvailableListener sessionListener;
    private SmartspaceTargetFilter targetFilter;
    private final Executor uiExecutor;
    private SmartspaceManager userSmartspaceManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.smartspace.CommunalSmartspaceController$connectSession$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements BcSmartspaceDataPlugin.SmartspaceEventDispatcher {
        public /* synthetic */ CommunalSmartspaceController this$0;

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceEventDispatcher
        public final void notifySmartspaceEvent(SmartspaceTargetEvent smartspaceTargetEvent) {
            SmartspaceSession smartspaceSession = this.this$0.session;
            if (smartspaceSession != null) {
                smartspaceSession.notifySmartspaceEvent(smartspaceTargetEvent);
            }
        }
    }

    public CommunalSmartspaceController(UserTracker userTracker, Execution execution, Executor executor, SmartspacePrecondition smartspacePrecondition, Optional<SmartspaceTargetFilter> optional, Optional<BcSmartspaceDataPlugin> optional2) {
        this.userTracker = userTracker;
        this.execution = execution;
        this.uiExecutor = executor;
        this.precondition = smartspacePrecondition;
        this.optionalTargetFilter = optional;
        this.plugin = optional2.orElse(null);
        if (optional.orElse(null) != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            throw null;
        }
        this.listeners = new LinkedHashSet();
        CommunalSmartspaceController$preconditionListener$1 communalSmartspaceController$preconditionListener$1 = new CommunalSmartspaceController$preconditionListener$1();
        communalSmartspaceController$preconditionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.preconditionListener = communalSmartspaceController$preconditionListener$1;
        smartspacePrecondition.addListener(communalSmartspaceController$preconditionListener$1);
        this.filterListener = new CommunalSmartspaceController$filterListener$1();
        CommunalSmartspaceController$sessionListener$1 communalSmartspaceController$sessionListener$1 = new CommunalSmartspaceController$sessionListener$1();
        communalSmartspaceController$sessionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sessionListener = communalSmartspaceController$sessionListener$1;
    }

    public final void addListener(BcSmartspaceDataPlugin.SmartspaceTargetListener smartspaceTargetListener) {
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.plugin;
        ((ExecutionImpl) this.execution).assertIsMainThread();
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.registerListener(smartspaceTargetListener);
        }
        this.listeners.add(smartspaceTargetListener);
        connectSession();
    }

    public final void connectSession() {
        if (this.userSmartspaceManager == null) {
            this.userSmartspaceManager = (SmartspaceManager) this.userTracker.getUserContext().getSystemService(SmartspaceManager.class);
        }
        if (this.userSmartspaceManager != null && this.plugin != null && this.session == null && hasActiveSessionListeners() && ((LockscreenPrecondition) this.precondition).conditionsMet()) {
            SmartspaceManager smartspaceManager = this.userSmartspaceManager;
            SmartspaceSession smartspaceSessionCreateSmartspaceSession = smartspaceManager != null ? smartspaceManager.createSmartspaceSession(new SmartspaceConfig.Builder(this.userTracker.getUserContext(), BcSmartspaceDataPlugin.UI_SURFACE_GLANCEABLE_HUB).build()) : null;
            Log.d(TAG, "Starting smartspace session for communal");
            if (smartspaceSessionCreateSmartspaceSession != null) {
                smartspaceSessionCreateSmartspaceSession.addOnTargetsAvailableListener(this.uiExecutor, this.sessionListener);
            }
            this.session = smartspaceSessionCreateSmartspaceSession;
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.plugin;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            bcSmartspaceDataPlugin.setEventDispatcher(anonymousClass1);
            reloadSmartspace();
        }
    }

    public final SmartspaceTargetFilter.Listener getFilterListener() {
        return this.filterListener;
    }

    public final SmartspacePrecondition.Listener getPreconditionListener() {
        return this.preconditionListener;
    }

    public final boolean hasActiveSessionListeners() {
        return !this.listeners.isEmpty();
    }

    public final void reloadSmartspace() {
        SmartspaceSession smartspaceSession = this.session;
        if (smartspaceSession != null) {
            smartspaceSession.requestSmartspaceUpdate();
        }
    }

    public final void removeListener(BcSmartspaceDataPlugin.SmartspaceTargetListener smartspaceTargetListener) {
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.plugin;
        ((ExecutionImpl) this.execution).assertIsMainThread();
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.unregisterListener(smartspaceTargetListener);
        }
        this.listeners.remove(smartspaceTargetListener);
        if (hasActiveSessionListeners()) {
            return;
        }
        ((ExecutionImpl) this.execution).assertIsMainThread();
        SmartspaceSession smartspaceSession = this.session;
        if (smartspaceSession == null) {
            return;
        }
        smartspaceSession.removeOnTargetsAvailableListener(this.sessionListener);
        smartspaceSession.close();
        this.session = null;
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.plugin;
        if (bcSmartspaceDataPlugin2 != null) {
            bcSmartspaceDataPlugin2.setEventDispatcher(null);
        }
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin3 = this.plugin;
        if (bcSmartspaceDataPlugin3 != null) {
            bcSmartspaceDataPlugin3.onTargetsAvailable(CollectionsKt__CollectionsKt.emptyList());
        }
        Log.d(TAG, "Ending smartspace session for communal");
    }

    public final void setFilterListener(SmartspaceTargetFilter.Listener listener) {
        this.filterListener = listener;
    }

    public final void setPreconditionListener(SmartspacePrecondition.Listener listener) {
        this.preconditionListener = listener;
    }
}
