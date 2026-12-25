package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SectionStyleProvider {
    private final HighPriorityProvider highPriorityProvider;
    public Set lowPrioritySections;
    public Set silentSections;

    public SectionStyleProvider(HighPriorityProvider highPriorityProvider) {
        this.highPriorityProvider = highPriorityProvider;
    }

    public final boolean isMinimized(PipelineEntry pipelineEntry, boolean z) {
        NotifSection section = pipelineEntry.getSection();
        return section == null ? z : isMinimizedSection(section);
    }

    public final boolean isMinimizedSection(NotifSection notifSection) {
        Set set = this.lowPrioritySections;
        if (set == null) {
            set = null;
        }
        return set.contains(notifSection.getSectioner());
    }

    public final boolean isSilent(PipelineEntry pipelineEntry, boolean z) {
        NotifSection section = pipelineEntry.getSection();
        if (section == null) {
            return z;
        }
        NotifSection section2 = pipelineEntry.getSection();
        return (section2 == null || section2.getBucket() != 4) ? isSilentSection(section) : !this.highPriorityProvider.isHighPriorityConversation(pipelineEntry);
    }

    public final boolean isSilentSection(NotifSection notifSection) {
        Set set = this.silentSections;
        if (set == null) {
            set = null;
        }
        return set.contains(notifSection.getSectioner());
    }

    public final void setMinimizedSections(Collection<? extends NotifSectioner> collection) {
        this.lowPrioritySections = CollectionsKt___CollectionsKt.toSet(collection);
    }

    public final void setSilentSections(Collection<? extends NotifSectioner> collection) {
        this.silentSections = CollectionsKt___CollectionsKt.toSet(collection);
    }

    public final boolean isMinimized(PipelineEntry pipelineEntry) {
        return isMinimized(pipelineEntry, true);
    }

    public final boolean isSilent(PipelineEntry pipelineEntry) {
        return isSilent(pipelineEntry, true);
    }
}
