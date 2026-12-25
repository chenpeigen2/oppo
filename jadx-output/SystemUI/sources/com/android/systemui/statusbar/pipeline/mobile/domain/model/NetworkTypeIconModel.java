package com.android.systemui.statusbar.pipeline.mobile.domain.model;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface NetworkTypeIconModel extends Diffable {
    public static final String COL_NETWORK_ICON = "networkTypeIcon";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COL_NETWORK_ICON = "networkTypeIcon";
    }

    int getContentDescription();

    int getIconId();

    String getName();

    OplusNetworkTypeTextModel getNetworkTypeTextModel();

    @Override // com.android.systemui.log.table.Diffable
    /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger);

    @Override // com.android.systemui.log.table.Diffable
    /* bridge */ /* synthetic */ default void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultIcon implements NetworkTypeIconModel {
        public final int contentDescription;
        private final SignalIcon$MobileIconGroup iconGroup;
        public final int iconId;
        public final String name;
        private final OplusNetworkTypeTextModel.DefaultNetworkTypeText networkTypeTextModel;

        public DefaultIcon(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
            this.iconGroup = signalIcon$MobileIconGroup;
            this.contentDescription = signalIcon$MobileIconGroup.dataContentDescription;
            this.iconId = signalIcon$MobileIconGroup.dataType;
            this.name = signalIcon$MobileIconGroup.name;
            this.networkTypeTextModel = new OplusNetworkTypeTextModel.DefaultNetworkTypeText(signalIcon$MobileIconGroup);
        }

        public final SignalIcon$MobileIconGroup component1() {
            return this.iconGroup;
        }

        public final DefaultIcon copy(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
            return new DefaultIcon(signalIcon$MobileIconGroup);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DefaultIcon) && Intrinsics.areEqual(this.iconGroup, ((DefaultIcon) obj).iconGroup);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public int getContentDescription() {
            return this.contentDescription;
        }

        public final SignalIcon$MobileIconGroup getIconGroup() {
            return this.iconGroup;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public int getIconId() {
            return this.iconId;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.iconGroup.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel, com.android.systemui.log.table.Diffable
        public void logDiffs(NetworkTypeIconModel networkTypeIconModel, TableRowLogger tableRowLogger) {
            if ((networkTypeIconModel instanceof DefaultIcon) && Intrinsics.areEqual(((DefaultIcon) networkTypeIconModel).getName(), getName())) {
                return;
            }
            tableRowLogger.logChange("networkTypeIcon", getName());
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "DefaultIcon(iconGroup=" + this.iconGroup + ")";
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public OplusNetworkTypeTextModel.DefaultNetworkTypeText getNetworkTypeTextModel() {
            return this.networkTypeTextModel;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverriddenIcon implements NetworkTypeIconModel {
        public final int contentDescription;
        private final SignalIcon$MobileIconGroup iconGroup;
        public final int iconId;
        public final String name;
        private final OplusNetworkTypeTextModel.DefaultNetworkTypeText networkTypeTextModel;

        public OverriddenIcon(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup, int i) {
            this.iconGroup = signalIcon$MobileIconGroup;
            this.iconId = i;
            this.contentDescription = signalIcon$MobileIconGroup.dataContentDescription;
            this.name = signalIcon$MobileIconGroup.name;
            this.networkTypeTextModel = new OplusNetworkTypeTextModel.DefaultNetworkTypeText(signalIcon$MobileIconGroup);
        }

        public final SignalIcon$MobileIconGroup component1() {
            return this.iconGroup;
        }

        public final OverriddenIcon copy(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup, int i) {
            return new OverriddenIcon(signalIcon$MobileIconGroup, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OverriddenIcon)) {
                return false;
            }
            OverriddenIcon overriddenIcon = (OverriddenIcon) obj;
            return Intrinsics.areEqual(this.iconGroup, overriddenIcon.iconGroup) && this.iconId == overriddenIcon.iconId;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public int getContentDescription() {
            return this.contentDescription;
        }

        public final SignalIcon$MobileIconGroup getIconGroup() {
            return this.iconGroup;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public int getIconId() {
            return this.iconId;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            return Integer.hashCode(this.iconId) + (this.iconGroup.hashCode() * 31);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel, com.android.systemui.log.table.Diffable
        public void logDiffs(NetworkTypeIconModel networkTypeIconModel, TableRowLogger tableRowLogger) {
            if (networkTypeIconModel instanceof OverriddenIcon) {
                OverriddenIcon overriddenIcon = (OverriddenIcon) networkTypeIconModel;
                if (Intrinsics.areEqual(overriddenIcon.getName(), getName()) && overriddenIcon.getIconId() == getIconId()) {
                    return;
                }
            }
            tableRowLogger.logChange("networkTypeIcon", "Ovrd(" + getName() + ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "OverriddenIcon(iconGroup=" + this.iconGroup + ", iconId=" + this.iconId + ")";
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel
        public OplusNetworkTypeTextModel.DefaultNetworkTypeText getNetworkTypeTextModel() {
            return this.networkTypeTextModel;
        }
    }
}
