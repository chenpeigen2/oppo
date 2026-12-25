package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ListAttachState {
    public static final Companion Companion = new Companion();
    public boolean suppressPromotionAnimations;
    private SuppressedAttachState suppressedChanges;
    private PipelineEntry parent = null;
    private NotifSection section = null;
    private NotifFilter excludingFilter = null;
    private NotifPromoter promoter = null;
    private String groupPruneReason = null;
    public int stableIndex = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ListAttachState create() {
            return new ListAttachState(SuppressedAttachState.Companion.create());
        }
    }

    public ListAttachState(SuppressedAttachState suppressedAttachState) {
        this.suppressedChanges = suppressedAttachState;
    }

    public static final ListAttachState create() {
        return Companion.create();
    }

    public final void clone(ListAttachState listAttachState) {
        this.parent = listAttachState.parent;
        this.section = listAttachState.section;
        this.excludingFilter = listAttachState.excludingFilter;
        this.promoter = listAttachState.promoter;
        this.groupPruneReason = listAttachState.groupPruneReason;
        this.suppressedChanges.clone(listAttachState.suppressedChanges);
        this.stableIndex = listAttachState.stableIndex;
        this.suppressPromotionAnimations = listAttachState.suppressPromotionAnimations;
    }

    public final PipelineEntry component1() {
        return this.parent;
    }

    public final NotifSection component2() {
        return this.section;
    }

    public final NotifFilter component3() {
        return this.excludingFilter;
    }

    public final NotifPromoter component4() {
        return this.promoter;
    }

    public final String component5() {
        return this.groupPruneReason;
    }

    public final SuppressedAttachState component6() {
        return this.suppressedChanges;
    }

    public final void detach() {
        this.parent = null;
        this.section = null;
        this.promoter = null;
        this.stableIndex = -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListAttachState)) {
            return false;
        }
        ListAttachState listAttachState = (ListAttachState) obj;
        return Intrinsics.areEqual(this.parent, listAttachState.parent) && Intrinsics.areEqual(this.section, listAttachState.section) && Intrinsics.areEqual(this.excludingFilter, listAttachState.excludingFilter) && Intrinsics.areEqual(this.promoter, listAttachState.promoter) && Intrinsics.areEqual(this.groupPruneReason, listAttachState.groupPruneReason) && Intrinsics.areEqual(this.suppressedChanges, listAttachState.suppressedChanges);
    }

    public final NotifFilter getExcludingFilter() {
        return this.excludingFilter;
    }

    public final String getGroupPruneReason() {
        return this.groupPruneReason;
    }

    public final PipelineEntry getParent() {
        return this.parent;
    }

    public final NotifPromoter getPromoter() {
        return this.promoter;
    }

    public final NotifSection getSection() {
        return this.section;
    }

    public final int getSectionIndex() {
        NotifSection notifSection = this.section;
        if (notifSection != null) {
            return notifSection.getIndex();
        }
        return -1;
    }

    public final int getStableIndex() {
        return this.stableIndex;
    }

    public final boolean getSuppressPromotionAnimations() {
        return this.suppressPromotionAnimations;
    }

    public final SuppressedAttachState getSuppressedChanges() {
        return this.suppressedChanges;
    }

    public final int hashCode() {
        PipelineEntry pipelineEntry = this.parent;
        int iHashCode = (pipelineEntry == null ? 0 : pipelineEntry.hashCode()) * 31;
        NotifSection notifSection = this.section;
        int iHashCode2 = (iHashCode + (notifSection == null ? 0 : notifSection.hashCode())) * 31;
        NotifFilter notifFilter = this.excludingFilter;
        int iHashCode3 = (iHashCode2 + (notifFilter == null ? 0 : notifFilter.hashCode())) * 31;
        NotifPromoter notifPromoter = this.promoter;
        int iHashCode4 = (iHashCode3 + (notifPromoter == null ? 0 : notifPromoter.hashCode())) * 31;
        String str = this.groupPruneReason;
        return this.suppressedChanges.hashCode() + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final void reset() {
        this.parent = null;
        this.section = null;
        this.excludingFilter = null;
        this.promoter = null;
        this.groupPruneReason = null;
        this.suppressedChanges.reset();
        this.stableIndex = -1;
        this.suppressPromotionAnimations = false;
    }

    public final void setExcludingFilter(NotifFilter notifFilter) {
        this.excludingFilter = notifFilter;
    }

    public final void setGroupPruneReason(String str) {
        this.groupPruneReason = str;
    }

    public final void setParent(PipelineEntry pipelineEntry) {
        this.parent = pipelineEntry;
    }

    public final void setPromoter(NotifPromoter notifPromoter) {
        this.promoter = notifPromoter;
    }

    public final void setSection(NotifSection notifSection) {
        this.section = notifSection;
    }

    public final void setStableIndex(int i) {
        this.stableIndex = i;
    }

    public final void setSuppressPromotionAnimations(boolean z) {
        this.suppressPromotionAnimations = z;
    }

    public final void setSuppressedChanges(SuppressedAttachState suppressedAttachState) {
        this.suppressedChanges = suppressedAttachState;
    }

    public String toString() {
        return "ListAttachState(parent=" + this.parent + ", section=" + this.section + ", excludingFilter=" + this.excludingFilter + ", promoter=" + this.promoter + ", groupPruneReason=" + this.groupPruneReason + ", suppressedChanges=" + this.suppressedChanges + ")";
    }
}
