package com.android.systemui.statusbar.policy;

import android.app.Notification;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InflatedSmartReplyState {
    public final boolean hasPhishingAction;
    private final SmartReplyView.SmartActions smartActions;
    private final SmartReplyView.SmartReplies smartReplies;
    private final SuppressedActions suppressedActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SuppressedActions {
        private final List<Integer> suppressedActionIndices;

        public SuppressedActions(List<Integer> list) {
            this.suppressedActionIndices = list;
        }

        public final List<Integer> getSuppressedActionIndices() {
            return this.suppressedActionIndices;
        }
    }

    public InflatedSmartReplyState(SmartReplyView.SmartReplies smartReplies, SmartReplyView.SmartActions smartActions, SuppressedActions suppressedActions, boolean z) {
        this.smartReplies = smartReplies;
        this.smartActions = smartActions;
        this.suppressedActions = suppressedActions;
        this.hasPhishingAction = z;
    }

    public final boolean getHasPhishingAction() {
        return this.hasPhishingAction;
    }

    public final SmartReplyView.SmartActions getSmartActions() {
        return this.smartActions;
    }

    public final List<Notification.Action> getSmartActionsList() {
        List<Notification.Action> list;
        SmartReplyView.SmartActions smartActions = this.smartActions;
        return (smartActions == null || (list = smartActions.actions) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    public final SmartReplyView.SmartReplies getSmartReplies() {
        return this.smartReplies;
    }

    public final List<CharSequence> getSmartRepliesList() {
        List<CharSequence> list;
        SmartReplyView.SmartReplies smartReplies = this.smartReplies;
        return (smartReplies == null || (list = smartReplies.choices) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    public final List<Integer> getSuppressedActionIndices() {
        List<Integer> suppressedActionIndices;
        SuppressedActions suppressedActions = this.suppressedActions;
        return (suppressedActions == null || (suppressedActionIndices = suppressedActions.getSuppressedActionIndices()) == null) ? CollectionsKt__CollectionsKt.emptyList() : suppressedActionIndices;
    }

    public final SuppressedActions getSuppressedActions() {
        return this.suppressedActions;
    }
}
