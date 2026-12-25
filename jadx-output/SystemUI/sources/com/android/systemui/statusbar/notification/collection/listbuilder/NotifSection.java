package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifSection implements PipelineDumpable {
    public final int bucket;
    private final NotifComparator comparator;
    private final NodeController headerController;
    public final int index;
    private final String label;
    private final NotifSectioner sectioner;

    public NotifSection(NotifSectioner notifSectioner, int i) {
        this.sectioner = notifSectioner;
        this.index = i;
        int bucket = notifSectioner.getBucket();
        this.bucket = bucket;
        this.label = i + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + bucket + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + notifSectioner.getName();
        this.headerController = notifSectioner.getHeaderNodeController();
        this.comparator = notifSectioner.getComparator();
    }

    public static /* synthetic */ void getBucket$annotations() {
    }

    public final NotifSectioner component1() {
        return this.sectioner;
    }

    public final NotifSection copy(NotifSectioner notifSectioner, int i) {
        return new NotifSection(notifSectioner, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(SeedlingMediaDataHandleUtils.PARAM_INDEX, Integer.valueOf(this.index));
        pipelineDumper.dump("bucket", Integer.valueOf(this.bucket));
        pipelineDumper.dump("sectioner", this.sectioner);
        pipelineDumper.dump("headerController", this.headerController);
        pipelineDumper.dump("comparator", this.comparator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotifSection)) {
            return false;
        }
        NotifSection notifSection = (NotifSection) obj;
        return Intrinsics.areEqual(this.sectioner, notifSection.sectioner) && this.index == notifSection.index;
    }

    public final int getBucket() {
        return this.bucket;
    }

    public final NotifComparator getComparator() {
        return this.comparator;
    }

    public final NodeController getHeaderController() {
        return this.headerController;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLabel() {
        return this.label;
    }

    public final NotifSectioner getSectioner() {
        return this.sectioner;
    }

    public final int hashCode() {
        return Integer.hashCode(this.index) + (this.sectioner.hashCode() * 31);
    }

    public String toString() {
        return "NotifSection(sectioner=" + this.sectioner + ", index=" + this.index + ")";
    }
}
