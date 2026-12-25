package com.android.systemui.statusbar.notification.collection;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SuppressedAttachState {
    public static final Companion Companion = new Companion();
    private NotifSection section = null;
    private PipelineEntry parent = null;
    public boolean wasPruneSuppressed = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SuppressedAttachState create() {
            return new SuppressedAttachState();
        }
    }

    public static final SuppressedAttachState create() {
        return Companion.create();
    }

    public final void clone(SuppressedAttachState suppressedAttachState) {
        this.parent = suppressedAttachState.parent;
        this.section = suppressedAttachState.section;
        this.wasPruneSuppressed = suppressedAttachState.wasPruneSuppressed;
    }

    public final NotifSection component1() {
        return this.section;
    }

    public final PipelineEntry component2() {
        return this.parent;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuppressedAttachState)) {
            return false;
        }
        SuppressedAttachState suppressedAttachState = (SuppressedAttachState) obj;
        return Intrinsics.areEqual(this.section, suppressedAttachState.section) && Intrinsics.areEqual(this.parent, suppressedAttachState.parent) && this.wasPruneSuppressed == suppressedAttachState.wasPruneSuppressed;
    }

    public final PipelineEntry getParent() {
        return this.parent;
    }

    public final NotifSection getSection() {
        return this.section;
    }

    public final boolean getWasPruneSuppressed() {
        return this.wasPruneSuppressed;
    }

    public final int hashCode() {
        NotifSection notifSection = this.section;
        int iHashCode = (notifSection == null ? 0 : notifSection.hashCode()) * 31;
        PipelineEntry pipelineEntry = this.parent;
        return Boolean.hashCode(this.wasPruneSuppressed) + ((iHashCode + (pipelineEntry != null ? pipelineEntry.hashCode() : 0)) * 31);
    }

    public final void reset() {
        this.parent = null;
        this.section = null;
        this.wasPruneSuppressed = false;
    }

    public final void setParent(PipelineEntry pipelineEntry) {
        this.parent = pipelineEntry;
    }

    public final void setSection(NotifSection notifSection) {
        this.section = notifSection;
    }

    public final void setWasPruneSuppressed(boolean z) {
        this.wasPruneSuppressed = z;
    }

    public String toString() {
        NotifSection notifSection = this.section;
        PipelineEntry pipelineEntry = this.parent;
        boolean z = this.wasPruneSuppressed;
        StringBuilder sb = new StringBuilder("SuppressedAttachState(section=");
        sb.append(notifSection);
        sb.append(", parent=");
        sb.append(pipelineEntry);
        sb.append(", wasPruneSuppressed=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
    }
}
