package com.android.wm.shell.bubbles.logging;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker;
import com.android.wm.shell.dagger.Bubbles;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class BubbleSessionTrackerImpl implements BubbleSessionTracker {
    private Session currentSession;
    private final InstanceIdSequence instanceIdSequence;
    private final BubbleLogger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class Session {
        private final String appPackage;
        private final InstanceId id;

        public Session(InstanceId instanceId, String str) {
            this.id = instanceId;
            this.appPackage = str;
        }

        public static /* synthetic */ Session copy$default(Session session, InstanceId instanceId, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                instanceId = session.id;
            }
            if ((i & 2) != 0) {
                str = session.appPackage;
            }
            return session.copy(instanceId, str);
        }

        public final InstanceId component1() {
            return this.id;
        }

        public final String component2() {
            return this.appPackage;
        }

        public final Session copy(InstanceId instanceId, String str) {
            return new Session(instanceId, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Session)) {
                return false;
            }
            Session session = (Session) obj;
            return Intrinsics.areEqual(this.id, session.id) && Intrinsics.areEqual(this.appPackage, session.appPackage);
        }

        public final String getAppPackage() {
            return this.appPackage;
        }

        public final InstanceId getId() {
            return this.id;
        }

        public int hashCode() {
            return this.appPackage.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "Session(id=" + this.id + ", appPackage=" + this.appPackage + ")";
        }
    }

    public BubbleSessionTrackerImpl(@Bubbles InstanceIdSequence instanceIdSequence, BubbleLogger bubbleLogger) {
        this.instanceIdSequence = instanceIdSequence;
        this.logger = bubbleLogger;
    }

    private final void sessionEnded(BubbleSessionTracker.SessionEvent.Ended ended) {
        Session session = this.currentSession;
        if (session == null) {
            ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleSessionTracker: session tracking stopped but current session is null", new Object[0]);
        } else {
            this.logger.logWithSessionId(ended.getForBubbleBar() ? BubbleLogger.Event.BUBBLE_BAR_SESSION_ENDED : BubbleLogger.Event.BUBBLE_SESSION_ENDED, session.getAppPackage(), session.getId());
            this.currentSession = null;
        }
    }

    private final void sessionStarted(BubbleSessionTracker.SessionEvent.Started started) {
        if (this.currentSession != null) {
            ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleSessionTracker: starting to track a new session. previous session still active", new Object[0]);
        }
        BubbleLogger.Event event = started.getForBubbleBar() ? BubbleLogger.Event.BUBBLE_BAR_SESSION_STARTED : BubbleLogger.Event.BUBBLE_SESSION_STARTED;
        Session session = new Session(this.instanceIdSequence.newInstanceId(), started.getSelectedBubblePackage());
        this.logger.logWithSessionId(event, session.getAppPackage(), session.getId());
        this.currentSession = session;
    }

    private final void switchedBubble(BubbleSessionTracker.SessionEvent.SwitchedBubble switchedBubble) {
        Session session = this.currentSession;
        if (session == null) {
            ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleSessionTracker: tracking bubble switch but current session is null", new Object[0]);
            return;
        }
        this.logger.logWithSessionId(switchedBubble.getForBubbleBar() ? BubbleLogger.Event.BUBBLE_BAR_SESSION_SWITCHED_FROM : BubbleLogger.Event.BUBBLE_SESSION_SWITCHED_FROM, session.getAppPackage(), session.getId());
        this.logger.logWithSessionId(switchedBubble.getForBubbleBar() ? BubbleLogger.Event.BUBBLE_BAR_SESSION_SWITCHED_TO : BubbleLogger.Event.BUBBLE_SESSION_SWITCHED_TO, switchedBubble.getToBubblePackage(), session.getId());
        this.currentSession = Session.copy$default(session, null, switchedBubble.getToBubblePackage(), 1, null);
    }

    @Override // com.android.wm.shell.bubbles.logging.BubbleSessionTracker
    public void log(BubbleSessionTracker.SessionEvent sessionEvent) {
        if (sessionEvent instanceof BubbleSessionTracker.SessionEvent.Started) {
            sessionStarted((BubbleSessionTracker.SessionEvent.Started) sessionEvent);
            return;
        }
        if (sessionEvent instanceof BubbleSessionTracker.SessionEvent.Ended) {
            sessionEnded((BubbleSessionTracker.SessionEvent.Ended) sessionEvent);
        } else if (sessionEvent instanceof BubbleSessionTracker.SessionEvent.SwitchedBubble) {
            switchedBubble((BubbleSessionTracker.SessionEvent.SwitchedBubble) sessionEvent);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }
}
