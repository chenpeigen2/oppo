package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.ListAttachState;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.util.ListenerSet;
import com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PipelineEntry {
    private final ListAttachState attachState;
    public boolean isSeenInShade;
    private final String key;
    private OplusListEntryEx mListEntryEx = (OplusListEntryEx) makeEx();
    public final ListenerSet mOnSensitivityChangedListeners;
    private final ListAttachState previousAttachState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnSensitivityChangedListener {
        void onSensitivityChanged(NotificationEntry notificationEntry);
    }

    public PipelineEntry(String str) {
        this.key = str;
        ListAttachState.Companion companion = ListAttachState.Companion;
        this.attachState = companion.create();
        this.previousAttachState = companion.create();
        this.mOnSensitivityChangedListeners = new ListenerSet();
    }

    public final void addOnSensitivityChangedListener(OnSensitivityChangedListener onSensitivityChangedListener) {
        this.mOnSensitivityChangedListeners.addIfAbsent(onSensitivityChangedListener);
    }

    public abstract ListEntry asListEntry();

    public final void beginNewAttachState() {
        this.previousAttachState.clone(this.attachState);
        this.attachState.reset();
    }

    public final ListAttachState getAttachState() {
        return this.attachState;
    }

    public abstract int getBucket();

    public abstract int getBucketForLogging();

    public final String getKey() {
        return this.key;
    }

    public final OplusListEntryEx getMListEntryEx() {
        return this.mListEntryEx;
    }

    public final PipelineEntry getParent() {
        return this.attachState.getParent();
    }

    public final ListAttachState getPreviousAttachState() {
        return this.previousAttachState;
    }

    public final NotifSection getSection() {
        return this.attachState.getSection();
    }

    public final int getSectionIndex() {
        if (this.attachState.getSection() == null) {
            return -1;
        }
        NotifSection section = this.attachState.getSection();
        section.getClass();
        return section.getIndex();
    }

    public <T extends BaseBinder> T makeEx() {
        if (this.mListEntryEx == null) {
            OplusListEntryEx oplusListEntryEx = (OplusListEntryEx) DependencyEx.sDependency.createNewInstance(OplusListEntryEx.class);
            this.mListEntryEx = oplusListEntryEx;
            OplusListEntryExImpl oplusListEntryExImpl = (OplusListEntryExImpl) oplusListEntryEx;
            oplusListEntryExImpl.getClass();
            oplusListEntryExImpl.bind$1(this);
        }
        return this.mListEntryEx;
    }

    public final void removeOnSensitivityChangedListener(OnSensitivityChangedListener onSensitivityChangedListener) {
        this.mOnSensitivityChangedListeners.remove(onSensitivityChangedListener);
    }

    public final void setMListEntryEx(OplusListEntryEx oplusListEntryEx) {
        this.mListEntryEx = oplusListEntryEx;
    }

    public final void setParent(PipelineEntry pipelineEntry) {
        this.attachState.setParent(pipelineEntry);
    }

    public final void setSeenInShade(boolean z) {
        this.isSeenInShade = z;
    }

    public final boolean wasAttachedInPreviousPass() {
        return this.previousAttachState.getParent() != null;
    }
}
