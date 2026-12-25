package com.android.systemui.statusbar.notification.interruption;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Trace;
import android.util.Log;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.datastore.preferences.protobuf.ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.interruption.FullScreenIntentDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.util.EventLog;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.bubbles.Bubbles;
import com.oplus.systemui.notification.interruption.OplusInterrupt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VisualInterruptionDecisionProviderImpl implements VisualInterruptionDecisionProvider {
    private final AmbientDisplayConfiguration ambientDisplayConfiguration;
    private final AvalancheProvider avalancheProvider;
    private final BatteryController batteryController;
    private final Optional<Bubbles> bubbles;
    private final Context context;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final EventLog eventLog;
    private final FullScreenIntentDecisionProvider fullScreenIntentDecisionProvider;
    private final GlobalSettings globalSettings;
    private final HeadsUpManager headsUpManager;
    private final KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider;
    private final VisualInterruptionDecisionLogger logger;
    private final Handler mainHandler;
    private final Lazy notifPipeline;
    private final NotificationManager notificationManager;
    private final OplusInterrupt oplusInterrupt;
    private final PackageManager packageManager;
    private final PowerManager powerManager;
    private final NotificationSettingsInteractor settingsInteractor;
    public boolean started;
    private final StatusBarStateController statusBarStateController;
    private final SystemClock systemClock;
    private final SystemSettings systemSettings;
    private final UiEventLogger uiEventLogger;
    private final UserTracker userTracker;
    private final Set<NotificationInterruptSuppressor> legacySuppressors = new LinkedHashSet();
    private final List<VisualInterruptionCondition> conditions = new ArrayList();
    private final List<VisualInterruptionFilter> filters = new ArrayList();
    private final List<VisualInterruptionFilter> filtersForLiveAlert = new ArrayList();
    private final List<VisualInterruptionCondition> conditionForFluid = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DecisionImpl implements VisualInterruptionDecisionProvider.Decision {
        private final String logReason;
        public final boolean shouldInterrupt;

        public DecisionImpl(boolean z, String str) {
            this.shouldInterrupt = z;
            this.logReason = str;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public String getLogReason() {
            return this.logReason;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public boolean getShouldInterrupt() {
            return this.shouldInterrupt;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullScreenIntentDecisionImpl implements VisualInterruptionDecisionProvider.FullScreenIntentDecision, Loggable {
        private final NotificationEntry entry;
        private final FullScreenIntentDecisionProvider.Decision fsiDecision;
        public boolean hasBeenLogged;

        public FullScreenIntentDecisionImpl(NotificationEntry notificationEntry, FullScreenIntentDecisionProvider.Decision decision) {
            this.entry = notificationEntry;
            this.fsiDecision = decision;
        }

        public final NotificationEntry getEntry() {
            return this.entry;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public VisualInterruptionSuppressor.EventLogData getEventLogData() {
            return this.fsiDecision.getEventLogData();
        }

        public final boolean getHasBeenLogged() {
            return this.hasBeenLogged;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.FullScreenIntentDecision, com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public String getLogReason() {
            return this.fsiDecision.getLogReason();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.FullScreenIntentDecision, com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
        public boolean getShouldInterrupt() {
            return this.fsiDecision.getShouldFsi();
        }

        public final boolean getShouldLog() {
            return this.fsiDecision.getShouldLog();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public UiEventLogger.UiEventEnum getUiEventId() {
            return this.fsiDecision.getUiEventId();
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.FullScreenIntentDecision
        public boolean getWouldInterruptWithoutDnd() {
            return this.fsiDecision.getWouldFsiWithoutDnd();
        }

        public final boolean isWarning() {
            return ((FullScreenIntentDecisionProvider.DecisionImpl) this.fsiDecision).isWarning();
        }

        public final void setHasBeenLogged(boolean z) {
            this.hasBeenLogged = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Loggable {
        VisualInterruptionSuppressor.EventLogData getEventLogData();

        UiEventLogger.UiEventEnum getUiEventId();
    }

    public VisualInterruptionDecisionProviderImpl(AmbientDisplayConfiguration ambientDisplayConfiguration, BatteryController batteryController, DeviceProvisionedController deviceProvisionedController, EventLog eventLog, GlobalSettings globalSettings, HeadsUpManager headsUpManager, KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider, KeyguardStateController keyguardStateController, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger, Handler handler, PowerManager powerManager, StatusBarStateController statusBarStateController, SystemClock systemClock, UiEventLogger uiEventLogger, UserTracker userTracker, AvalancheProvider avalancheProvider, SystemSettings systemSettings, PackageManager packageManager, Optional<Bubbles> optional, Context context, NotificationManager notificationManager, NotificationSettingsInteractor notificationSettingsInteractor, OplusInterrupt oplusInterrupt, DeviceProvisioningInteractor deviceProvisioningInteractor, Lazy lazy) {
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.batteryController = batteryController;
        this.eventLog = eventLog;
        this.globalSettings = globalSettings;
        this.headsUpManager = headsUpManager;
        this.keyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProvider;
        this.logger = visualInterruptionDecisionLogger;
        this.mainHandler = handler;
        this.powerManager = powerManager;
        this.statusBarStateController = statusBarStateController;
        this.systemClock = systemClock;
        this.uiEventLogger = uiEventLogger;
        this.userTracker = userTracker;
        this.avalancheProvider = avalancheProvider;
        this.systemSettings = systemSettings;
        this.packageManager = packageManager;
        this.bubbles = optional;
        this.context = context;
        this.notificationManager = notificationManager;
        this.settingsInteractor = notificationSettingsInteractor;
        this.oplusInterrupt = oplusInterrupt;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.notifPipeline = lazy;
        this.fullScreenIntentDecisionProvider = new FullScreenIntentDecisionProvider(deviceProvisionedController, keyguardStateController, powerManager, statusBarStateController);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void addCondition(VisualInterruptionCondition visualInterruptionCondition) {
        this.conditions.add(visualInterruptionCondition);
        visualInterruptionCondition.start();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void addConditionForFluid(VisualInterruptionCondition visualInterruptionCondition) {
        this.conditionForFluid.add(visualInterruptionCondition);
        visualInterruptionCondition.start();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void addFilter(VisualInterruptionFilter visualInterruptionFilter) {
        this.filters.add(visualInterruptionFilter);
        visualInterruptionFilter.getClass();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void addFilterForLiveAlert(VisualInterruptionFilter visualInterruptionFilter) {
        this.filtersForLiveAlert.add(visualInterruptionFilter);
        visualInterruptionFilter.getClass();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void addLegacySuppressor(NotificationInterruptSuppressor notificationInterruptSuppressor) {
        this.legacySuppressors.add(notificationInterruptSuppressor);
    }

    public final LoggableDecision checkConditions(VisualInterruptionType visualInterruptionType) {
        Object next;
        Iterator<T> it = this.conditions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VisualInterruptionCondition visualInterruptionCondition = (VisualInterruptionCondition) next;
            if (visualInterruptionCondition.getTypes().contains(visualInterruptionType) && visualInterruptionCondition.shouldSuppress()) {
                break;
            }
        }
        VisualInterruptionCondition visualInterruptionCondition2 = (VisualInterruptionCondition) next;
        if (visualInterruptionCondition2 != null) {
            return LoggableDecision.Companion.suppressed(visualInterruptionCondition2);
        }
        return null;
    }

    public final LoggableDecision checkFilters(VisualInterruptionType visualInterruptionType, NotificationEntry notificationEntry) {
        Object next;
        Iterator<T> it = this.filters.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VisualInterruptionFilter visualInterruptionFilter = (VisualInterruptionFilter) next;
            if (visualInterruptionFilter.getTypes().contains(visualInterruptionType) && visualInterruptionFilter.shouldSuppress(notificationEntry)) {
                break;
            }
        }
        VisualInterruptionFilter visualInterruptionFilter2 = (VisualInterruptionFilter) next;
        if (visualInterruptionFilter2 != null) {
            return LoggableDecision.Companion.suppressed(visualInterruptionFilter2);
        }
        return null;
    }

    public final LoggableDecision checkFluidCondition() {
        Object next;
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
        Iterator<T> it = this.conditionForFluid.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VisualInterruptionCondition visualInterruptionCondition = (VisualInterruptionCondition) next;
            if (visualInterruptionCondition.getTypes().contains(visualInterruptionType) && visualInterruptionCondition.shouldSuppress()) {
                break;
            }
        }
        VisualInterruptionCondition visualInterruptionCondition2 = (VisualInterruptionCondition) next;
        if (visualInterruptionCondition2 != null) {
            return LoggableDecision.Companion.suppressed(visualInterruptionCondition2);
        }
        return null;
    }

    public final void checkSuppressAwakeHeadsUp() {
        Iterator<T> it = this.legacySuppressors.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }

    public final LoggableDecision checkSuppressAwakeInterruptions() {
        Iterator<T> it = this.legacySuppressors.iterator();
        if (!it.hasNext()) {
            return null;
        }
        ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
        throw null;
    }

    public final void checkSuppressInterruptions() {
        Iterator<T> it = this.legacySuppressors.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }

    public final void logDecision(VisualInterruptionType visualInterruptionType, NotificationEntry notificationEntry, LoggableDecision loggableDecision) {
        if (!loggableDecision.isSpammy || this.logger.getSpew()) {
            this.logger.logDecision(visualInterruptionType.name(), notificationEntry, loggableDecision.getDecision());
        }
        logEvents(notificationEntry, loggableDecision);
        this.oplusInterrupt.logDecision(visualInterruptionType, notificationEntry, loggableDecision.getDecision());
    }

    public final void logEvents(NotificationEntry notificationEntry, Loggable loggable) {
        UiEventLogger.UiEventEnum uiEventId = loggable.getUiEventId();
        if (uiEventId != null) {
            this.uiEventLogger.log(uiEventId, notificationEntry.getSbn().getUid(), notificationEntry.getSbn().getPackageName());
        }
        VisualInterruptionSuppressor.EventLogData eventLogData = loggable.getEventLogData();
        if (eventLogData != null) {
            this.eventLog.writeEvent(1397638484, eventLogData.getNumber(), Integer.valueOf(notificationEntry.getSbn().getUid()), eventLogData.getDescription());
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void logFullScreenIntentDecision(VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecision) {
        String str = Trace.isTagEnabled(4096L) ? "VisualInterruptionDecisionProviderImpl#logFullScreenIntentDecision" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (!(fullScreenIntentDecision instanceof FullScreenIntentDecisionImpl)) {
                Log.wtf("VisualInterruptionDecisionProviderImpl", "FSI decision " + fullScreenIntentDecision + " was not created by this class");
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            if (((FullScreenIntentDecisionImpl) fullScreenIntentDecision).getHasBeenLogged()) {
                Log.wtf("VisualInterruptionDecisionProviderImpl", "FSI decision " + fullScreenIntentDecision + " has already been logged");
                if (z) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            ((FullScreenIntentDecisionImpl) fullScreenIntentDecision).setHasBeenLogged(true);
            this.oplusInterrupt.logDecision(VisualInterruptionType.FSI, ((FullScreenIntentDecisionImpl) fullScreenIntentDecision).getEntry(), fullScreenIntentDecision);
            if (!((FullScreenIntentDecisionImpl) fullScreenIntentDecision).getShouldLog()) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } else {
                this.logger.logFullScreenIntentDecision(((FullScreenIntentDecisionImpl) fullScreenIntentDecision).getEntry(), fullScreenIntentDecision, ((FullScreenIntentDecisionImpl) fullScreenIntentDecision).isWarning());
                logEvents(((FullScreenIntentDecisionImpl) fullScreenIntentDecision).getEntry(), (Loggable) fullScreenIntentDecision);
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public VisualInterruptionDecisionProvider.Decision makeAndLogBubbleDecision(NotificationEntry notificationEntry) {
        String str = Trace.isTagEnabled(4096L) ? "VisualInterruptionDecisionProviderImpl#makeAndLogBubbleDecision" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            VisualInterruptionType visualInterruptionType = VisualInterruptionType.BUBBLE;
            LoggableDecision loggableDecisionCheckConditions = checkConditions(visualInterruptionType);
            if (loggableDecisionCheckConditions == null && (loggableDecisionCheckConditions = checkFilters(visualInterruptionType, notificationEntry)) == null) {
                checkSuppressInterruptions();
                checkSuppressAwakeInterruptions();
                loggableDecisionCheckConditions = LoggableDecision.Companion.getUnsuppressed();
            }
            logDecision(visualInterruptionType, notificationEntry, loggableDecisionCheckConditions);
            return loggableDecisionCheckConditions.getDecision();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public VisualInterruptionDecisionProvider.Decision makeAndLogHeadsUpDecision(NotificationEntry notificationEntry) {
        LoggableDecision loggableDecisionMakeLoggablePeekDecision;
        String str = Trace.isTagEnabled(4096L) ? "VisualInterruptionDecisionProviderImpl#makeAndLogHeadsUpDecision" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.statusBarStateController.isDozing()) {
                loggableDecisionMakeLoggablePeekDecision = makeLoggablePulseDecision(notificationEntry);
                logDecision(VisualInterruptionType.PULSE, notificationEntry, loggableDecisionMakeLoggablePeekDecision);
            } else {
                loggableDecisionMakeLoggablePeekDecision = makeLoggablePeekDecision(notificationEntry);
                logDecision(VisualInterruptionType.PEEK, notificationEntry, loggableDecisionMakeLoggablePeekDecision);
            }
            DecisionImpl decision = loggableDecisionMakeLoggablePeekDecision.getDecision();
            if (z) {
                Trace.traceEnd(4096L);
            }
            return decision;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final LoggableDecision makeLoggablePeekDecision(NotificationEntry notificationEntry) {
        Object next;
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
        LoggableDecision loggableDecisionCheckConditions = checkConditions(visualInterruptionType);
        if (loggableDecisionCheckConditions != null || (loggableDecisionCheckConditions = checkFluidCondition()) != null || (loggableDecisionCheckConditions = checkFilters(visualInterruptionType, notificationEntry)) != null) {
            return loggableDecisionCheckConditions;
        }
        Iterator<T> it = this.filtersForLiveAlert.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VisualInterruptionFilter visualInterruptionFilter = (VisualInterruptionFilter) next;
            if (visualInterruptionFilter.getTypes().contains(visualInterruptionType) && visualInterruptionFilter.shouldSuppress(notificationEntry)) {
                break;
            }
        }
        VisualInterruptionFilter visualInterruptionFilter2 = (VisualInterruptionFilter) next;
        LoggableDecision loggableDecisionSuppressed = visualInterruptionFilter2 != null ? LoggableDecision.Companion.suppressed(visualInterruptionFilter2) : null;
        if (loggableDecisionSuppressed != null) {
            return loggableDecisionSuppressed;
        }
        checkSuppressInterruptions();
        checkSuppressAwakeInterruptions();
        checkSuppressAwakeHeadsUp();
        return LoggableDecision.Companion.getUnsuppressed();
    }

    public final LoggableDecision makeLoggablePulseDecision(NotificationEntry notificationEntry) {
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PULSE;
        LoggableDecision loggableDecisionCheckConditions = checkConditions(visualInterruptionType);
        if (loggableDecisionCheckConditions != null) {
            return loggableDecisionCheckConditions;
        }
        LoggableDecision loggableDecisionCheckFilters = checkFilters(visualInterruptionType, notificationEntry);
        if (loggableDecisionCheckFilters != null) {
            return loggableDecisionCheckFilters;
        }
        checkSuppressInterruptions();
        return LoggableDecision.Companion.getUnsuppressed();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public VisualInterruptionDecisionProvider.Decision makeUnLoggableAndUnFluidConditionDecision(NotificationEntry notificationEntry) {
        LoggableDecision unsuppressed;
        String str = Trace.isTagEnabled(4096L) ? "VisualInterruptionDecisionProviderImpl#makeUnloggedHeadsUpDecision" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.statusBarStateController.isDozing()) {
                unsuppressed = makeLoggablePulseDecision(notificationEntry);
            } else {
                VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
                LoggableDecision loggableDecisionCheckConditions = checkConditions(visualInterruptionType);
                if (loggableDecisionCheckConditions == null) {
                    LoggableDecision loggableDecisionCheckFilters = checkFilters(visualInterruptionType, notificationEntry);
                    if (loggableDecisionCheckFilters == null) {
                        checkSuppressInterruptions();
                        checkSuppressAwakeInterruptions();
                        checkSuppressAwakeHeadsUp();
                        unsuppressed = LoggableDecision.Companion.getUnsuppressed();
                    } else {
                        unsuppressed = loggableDecisionCheckFilters;
                    }
                } else {
                    unsuppressed = loggableDecisionCheckConditions;
                }
            }
            DecisionImpl decision = unsuppressed.getDecision();
            if (z) {
                Trace.traceEnd(4096L);
            }
            return decision;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public VisualInterruptionDecisionProvider.FullScreenIntentDecision makeUnloggedFullScreenIntentDecision(NotificationEntry notificationEntry) {
        String str = Trace.isTagEnabled(4096L) ? "VisualInterruptionDecisionProviderImpl#makeUnloggedFullScreenIntentDecision" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (this.started) {
                return new FullScreenIntentDecisionImpl(notificationEntry, this.fullScreenIntentDecisionProvider.makeFullScreenIntentDecision(notificationEntry, makeUnloggedHeadsUpDecision(notificationEntry).getShouldInterrupt()));
            }
            throw new IllegalStateException("Check failed.");
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public VisualInterruptionDecisionProvider.Decision makeUnloggedHeadsUpDecision(NotificationEntry notificationEntry) {
        LoggableDecision unsuppressed;
        String str = Trace.isTagEnabled(4096L) ? "VisualInterruptionDecisionProviderImpl#makeUnloggedHeadsUpDecision" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (!this.started) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.statusBarStateController.isDozing()) {
                unsuppressed = makeLoggablePulseDecision(notificationEntry);
            } else {
                VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
                LoggableDecision loggableDecisionCheckConditions = checkConditions(visualInterruptionType);
                if (loggableDecisionCheckConditions == null && (loggableDecisionCheckConditions = checkFluidCondition()) == null) {
                    LoggableDecision loggableDecisionCheckFilters = checkFilters(visualInterruptionType, notificationEntry);
                    if (loggableDecisionCheckFilters == null) {
                        checkSuppressInterruptions();
                        checkSuppressAwakeInterruptions();
                        checkSuppressAwakeHeadsUp();
                        unsuppressed = LoggableDecision.Companion.getUnsuppressed();
                    } else {
                        unsuppressed = loggableDecisionCheckFilters;
                    }
                } else {
                    unsuppressed = loggableDecisionCheckConditions;
                }
            }
            DecisionImpl decision = unsuppressed.getDecision();
            if (z) {
                Trace.traceEnd(4096L);
            }
            return decision;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    @VisibleForTesting
    public void removeCondition(VisualInterruptionCondition visualInterruptionCondition) {
        this.conditions.remove(visualInterruptionCondition);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void removeConditionForFluid(VisualInterruptionCondition visualInterruptionCondition) {
        this.conditionForFluid.remove(visualInterruptionCondition);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    @VisibleForTesting
    public void removeFilter(VisualInterruptionFilter visualInterruptionFilter) {
        this.filters.remove(visualInterruptionFilter);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void removeFilterForLiveAlert(VisualInterruptionFilter visualInterruptionFilter) {
        this.filtersForLiveAlert.remove(visualInterruptionFilter);
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider
    public void removeLegacySuppressor(NotificationInterruptSuppressor notificationInterruptSuppressor) {
        this.legacySuppressors.remove(notificationInterruptSuppressor);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.started) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        addCondition(new PeekDisabledSuppressor(this.globalSettings, this.headsUpManager, this.logger, this.mainHandler));
        addCondition(new PulseDisabledSuppressor(this.ambientDisplayConfiguration, this.userTracker));
        addCondition(new PulseBatterySaverSuppressor(this.batteryController));
        addFilter(new PeekPackageSnoozedSuppressor(this.headsUpManager));
        addFilter(new PeekAlreadyBubbledSuppressor(this.statusBarStateController, this.bubbles));
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
        addFilter(new PeekDndSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType), "suppressed by DND"));
        addFilter(new PeekNotImportantSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType), "importance < HIGH"));
        addCondition(new PeekDeviceNotInUseSuppressor(this.powerManager, this.statusBarStateController));
        addFilter(new PeekOldWhenSuppressor(this.systemClock));
        VisualInterruptionType visualInterruptionType2 = VisualInterruptionType.PULSE;
        addFilter(new PulseEffectSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType2), "suppressed by DND"));
        addFilter(new PulseLockscreenVisibilityPrivateSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType2), "hidden by lockscreen visibility override"));
        addFilter(new PulseLowImportanceSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType2), "importance < DEFAULT"));
        VisualInterruptionType visualInterruptionType3 = VisualInterruptionType.BUBBLE;
        addFilter(new BubbleNotAllowedSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType3), "cannot bubble", null, 12));
        addFilter(new BubbleNoMetadataSuppressor(SetsKt__SetsJVMKt.setOf(visualInterruptionType3), "has no or invalid bubble metadata"));
        VisualInterruptionDecisionProviderImpl$$ExternalSyntheticLambda0 visualInterruptionDecisionProviderImpl$$ExternalSyntheticLambda0 = new VisualInterruptionDecisionProviderImpl$$ExternalSyntheticLambda0();
        visualInterruptionDecisionProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        addFilter(new HunGroupAlertBehaviorSuppressor(visualInterruptionDecisionProviderImpl$$ExternalSyntheticLambda0));
        addFilter(new HunSilentNotificationSuppressor());
        addFilter(new HunJustLaunchedFsiSuppressor(SetsKt__SetsKt.setOf((Object[]) new VisualInterruptionType[]{visualInterruptionType, visualInterruptionType2}), "just launched FSI"));
        addFilter(new AlertAppSuspendedSuppressor());
        addFilter(new AlertKeyguardVisibilitySuppressor(this.keyguardNotificationVisibilityProvider));
        this.started = true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoggableDecision implements Loggable {
        public static final Companion Companion = new Companion();
        private static final LoggableDecision unsuppressed = new LoggableDecision(new DecisionImpl(true, "not suppressed"), null, null, false);
        private final DecisionImpl decision;
        private final VisualInterruptionSuppressor.EventLogData eventLogData;
        public final boolean isSpammy;
        private final UiEventLogger.UiEventEnum uiEventId;

        public LoggableDecision(DecisionImpl decisionImpl, UiEventLogger.UiEventEnum uiEventEnum, VisualInterruptionSuppressor.EventLogData eventLogData, boolean z) {
            this.decision = decisionImpl;
            this.uiEventId = uiEventEnum;
            this.eventLogData = eventLogData;
            this.isSpammy = z;
        }

        public final DecisionImpl component1() {
            return this.decision;
        }

        public final UiEventLogger.UiEventEnum component2() {
            return this.uiEventId;
        }

        public final VisualInterruptionSuppressor.EventLogData component3() {
            return this.eventLogData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoggableDecision)) {
                return false;
            }
            LoggableDecision loggableDecision = (LoggableDecision) obj;
            return Intrinsics.areEqual(this.decision, loggableDecision.decision) && Intrinsics.areEqual(this.uiEventId, loggableDecision.uiEventId) && Intrinsics.areEqual(this.eventLogData, loggableDecision.eventLogData) && this.isSpammy == loggableDecision.isSpammy;
        }

        public final DecisionImpl getDecision() {
            return this.decision;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public VisualInterruptionSuppressor.EventLogData getEventLogData() {
            return this.eventLogData;
        }

        @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl.Loggable
        public UiEventLogger.UiEventEnum getUiEventId() {
            return this.uiEventId;
        }

        public final int hashCode() {
            int iHashCode = this.decision.hashCode() * 31;
            UiEventLogger.UiEventEnum uiEventEnum = this.uiEventId;
            int iHashCode2 = (iHashCode + (uiEventEnum == null ? 0 : uiEventEnum.hashCode())) * 31;
            VisualInterruptionSuppressor.EventLogData eventLogData = this.eventLogData;
            return Boolean.hashCode(this.isSpammy) + ((iHashCode2 + (eventLogData != null ? eventLogData.hashCode() : 0)) * 31);
        }

        public String toString() {
            return "LoggableDecision(decision=" + this.decision + ", uiEventId=" + this.uiEventId + ", eventLogData=" + this.eventLogData + ", isSpammy=" + this.isSpammy + ")";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final LoggableDecision getUnsuppressed() {
                return LoggableDecision.unsuppressed;
            }

            public final LoggableDecision suppressed(VisualInterruptionSuppressor visualInterruptionSuppressor) {
                return new LoggableDecision(new DecisionImpl(false, visualInterruptionSuppressor.getReason()), visualInterruptionSuppressor.getUiEventId(), visualInterruptionSuppressor.getEventLogData(), visualInterruptionSuppressor.isSpammy());
            }

            public final LoggableDecision suppressed(NotificationInterruptSuppressor notificationInterruptSuppressor, String str) {
                ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(notificationInterruptSuppressor);
                throw null;
            }
        }
    }
}
