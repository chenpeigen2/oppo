package com.android.systemui.statusbar.notification.collection;

import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BundleEntry extends PipelineEntry {
    private final ArrayList<ListEntry> _children;
    public final int bucket;
    private final BundleRepository bundleRepository;
    private final List<ListEntry> children;
    private IconPack icons;
    private final MutableStateFlow isSensitive;
    private final List<ListEntry> rawChildren;
    private ExpandableNotificationRow row;
    private final BundleSpec spec;

    public BundleEntry(BundleSpec bundleSpec) {
        super(bundleSpec.getKey());
        this.spec = bundleSpec;
        this.bucket = bundleSpec.getBucket();
        this.bundleRepository = new BundleRepository(bundleSpec.getTitleText(), bundleSpec.getIcon(), Integer.valueOf(bundleSpec.getSummaryTextRes()), bundleSpec.getSummaryText(), bundleSpec.getBundleType());
        this.isSensitive = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.icons = new IconPack(false, null, null, null, null);
        ArrayList<ListEntry> arrayList = new ArrayList<>();
        this._children = arrayList;
        this.rawChildren = arrayList;
        this.children = Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ void getRawChildren$annotations() {
    }

    public final void addChild(ListEntry listEntry) {
        this._children.add(listEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public ListEntry asListEntry() {
        return null;
    }

    public final void clearChildren() {
        this._children.clear();
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public int getBucket() {
        return this.bucket;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public int getBucketForLogging() {
        if (this.spec.getBucket() > 100) {
            return 15;
        }
        return this.spec.getBucket();
    }

    public final BundleRepository getBundleRepository() {
        return this.bundleRepository;
    }

    public final List<ListEntry> getChildren() {
        return this.children;
    }

    public final IconPack getIcons() {
        return this.icons;
    }

    public final List<ListEntry> getRawChildren() {
        return this.rawChildren;
    }

    public final ExpandableNotificationRow getRow() {
        return this.row;
    }

    public final BundleSpec getSpec() {
        return this.spec;
    }

    public final boolean isClearable() {
        StatusBarNotification sbn;
        ArrayList<ListEntry> arrayList = this._children;
        if (arrayList != null && arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ListEntry listEntry = arrayList.get(i);
            i++;
            NotificationEntry representativeEntry = listEntry.getRepresentativeEntry();
            if ((representativeEntry == null || (sbn = representativeEntry.getSbn()) == null || sbn.isClearable()) ? false : true) {
                return false;
            }
        }
        return true;
    }

    public final MutableStateFlow isSensitive() {
        return this.isSensitive;
    }

    public final void onDensityOrFontScaleChanged() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.onDensityOrFontScaleChanged();
        }
    }

    public final void onUiModeChanged() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.onUiModeChanged();
        }
    }

    public final void removeChild(ListEntry listEntry) {
        this._children.remove(listEntry);
    }

    public final void setIcons(IconPack iconPack) {
        this.icons = iconPack;
    }

    public final void setRow(ExpandableNotificationRow expandableNotificationRow) {
        this.row = expandableNotificationRow;
    }
}
