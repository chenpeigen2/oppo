package com.android.systemui.assist;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.internal.app.AssistUtils;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.assist.AssistantInvocationEvent;
import com.android.systemui.settings.UserTracker;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AssistLogger {
    public static final Companion Companion = new Companion();
    private static final Set<AssistantSessionEvent> SESSION_END_EVENTS = SetsKt__SetsKt.setOf((Object[]) new AssistantSessionEvent[]{AssistantSessionEvent.ASSISTANT_SESSION_INVOCATION_CANCELLED, AssistantSessionEvent.ASSISTANT_SESSION_CLOSE});
    protected static final String TAG = "AssistLogger";
    private final AssistUtils assistUtils;
    private final Context context;
    private InstanceId currentInstanceId;
    private final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
    private final PhoneStateMonitor phoneStateMonitor;
    private final UiEventLogger uiEventLogger;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AssistLogger(Context context, UiEventLogger uiEventLogger, AssistUtils assistUtils, PhoneStateMonitor phoneStateMonitor, UserTracker userTracker) {
        this.context = context;
        this.uiEventLogger = uiEventLogger;
        this.assistUtils = assistUtils;
        this.phoneStateMonitor = phoneStateMonitor;
        this.userTracker = userTracker;
    }

    public final ComponentName getAssistantComponentForCurrentUser() {
        return this.assistUtils.getAssistComponentForUser(this.userTracker.getUserId());
    }

    public final int getAssistantUid(ComponentName componentName) {
        if (componentName == null) {
            return 0;
        }
        try {
            return this.context.getPackageManager().getApplicationInfo(componentName.getPackageName(), 0).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Unable to find Assistant UID", e);
            return 0;
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final InstanceId getOrCreateInstanceId() {
        InstanceId instanceIdNewInstanceId = this.currentInstanceId;
        if (instanceIdNewInstanceId == null) {
            instanceIdNewInstanceId = this.instanceIdSequence.newInstanceId();
        }
        this.currentInstanceId = instanceIdNewInstanceId;
        instanceIdNewInstanceId.getClass();
        return instanceIdNewInstanceId;
    }

    public final UiEventLogger getUiEventLogger() {
        return this.uiEventLogger;
    }

    public final void reportAssistantInvocationEvent(UiEventLogger.UiEventEnum uiEventEnum, ComponentName componentName, Integer num) {
        int iIntValue;
        String strFlattenToString;
        if (componentName == null) {
            componentName = getAssistantComponentForCurrentUser();
        }
        int assistantUid = getAssistantUid(componentName);
        if (num == null) {
            AssistantInvocationEvent.Companion companion = AssistantInvocationEvent.Companion;
            int phoneState = this.phoneStateMonitor.getPhoneState();
            companion.getClass();
            switch (phoneState) {
                case 1:
                    iIntValue = 1;
                    break;
                case 2:
                    iIntValue = 2;
                    break;
                case 3:
                    iIntValue = 3;
                    break;
                case 4:
                    iIntValue = 4;
                    break;
                case 5:
                    iIntValue = 5;
                    break;
                case 6:
                    iIntValue = 6;
                    break;
                case 7:
                    iIntValue = 7;
                    break;
                case 8:
                    iIntValue = 8;
                    break;
                case 9:
                    iIntValue = 9;
                    break;
                case 10:
                    iIntValue = 10;
                    break;
                default:
                    iIntValue = 0;
                    break;
            }
        } else {
            iIntValue = num.intValue();
        }
        int i = iIntValue;
        int id = uiEventEnum.getId();
        if (componentName == null || (strFlattenToString = componentName.flattenToString()) == null) {
            strFlattenToString = "";
        }
        FrameworkStatsLog.write(281, id, assistantUid, strFlattenToString, getOrCreateInstanceId().getId(), i, false);
    }

    public final void reportAssistantInvocationEventFromLegacy(int i, boolean z, ComponentName componentName, Integer num) {
        int i2;
        Integer numValueOf;
        if (num == null) {
            numValueOf = null;
        } else {
            AssistantInvocationEvent.Companion companion = AssistantInvocationEvent.Companion;
            int iIntValue = num.intValue();
            companion.getClass();
            switch (iIntValue) {
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 5;
                    break;
                case 6:
                    i2 = 6;
                    break;
                case 7:
                    i2 = 7;
                    break;
                case 8:
                    i2 = 8;
                    break;
                case 9:
                    i2 = 9;
                    break;
                case 10:
                    i2 = 10;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            numValueOf = Integer.valueOf(i2);
        }
        reportAssistantInvocationEvent(AssistantInvocationEvent.Companion.eventFromLegacyInvocationType(i, z), componentName, numValueOf);
    }

    public final void reportAssistantSessionEvent(UiEventLogger.UiEventEnum uiEventEnum) {
        ComponentName assistantComponentForCurrentUser = getAssistantComponentForCurrentUser();
        this.uiEventLogger.logWithInstanceId(uiEventEnum, getAssistantUid(assistantComponentForCurrentUser), assistantComponentForCurrentUser != null ? assistantComponentForCurrentUser.flattenToString() : null, getOrCreateInstanceId());
        if (CollectionsKt___CollectionsKt.contains(SESSION_END_EVENTS, uiEventEnum)) {
            this.currentInstanceId = null;
        }
    }
}
