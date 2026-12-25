package com.android.systemui.statusbar.pipeline.mobile.data.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ResolvedNetworkType extends Diffable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String COL_NETWORK_TYPE = "networkType";
    }

    String getLookupKey();

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(ResolvedNetworkType resolvedNetworkType, TableRowLogger tableRowLogger) {
        if (Intrinsics.areEqual(resolvedNetworkType, this)) {
            return;
        }
        tableRowLogger.logChange("networkType", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    /* bridge */ /* synthetic */ default void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CarrierMergedNetworkType implements ResolvedNetworkType {
        public static final CarrierMergedNetworkType INSTANCE = new CarrierMergedNetworkType();
        private static final SignalIcon$MobileIconGroup iconGroupOverride = TelephonyIcons.CARRIER_MERGED_WIFI;
        private static final String lookupKey = "cwf";

        public final SignalIcon$MobileIconGroup getIconGroupOverride() {
            return iconGroupOverride;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public String getLookupKey() {
            return lookupKey;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public /* bridge */ /* synthetic */ void logDiffs(ResolvedNetworkType resolvedNetworkType, TableRowLogger tableRowLogger) {
            super.logDiffs(resolvedNetworkType, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_CARRIER_MERGED;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DefaultNetworkType implements ResolvedNetworkType {
        private final String lookupKey;

        public DefaultNetworkType(String str) {
            this.lookupKey = str;
        }

        public final String component1() {
            return this.lookupKey;
        }

        public final DefaultNetworkType copy(String str) {
            return new DefaultNetworkType(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DefaultNetworkType) && Intrinsics.areEqual(this.lookupKey, ((DefaultNetworkType) obj).lookupKey);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public String getLookupKey() {
            return this.lookupKey;
        }

        public final int hashCode() {
            return this.lookupKey.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public /* bridge */ /* synthetic */ void logDiffs(ResolvedNetworkType resolvedNetworkType, TableRowLogger tableRowLogger) {
            super.logDiffs(resolvedNetworkType, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("DefaultNetworkType(lookupKey=", this.lookupKey, ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class OverrideNetworkType implements ResolvedNetworkType {
        private final String lookupKey;

        public OverrideNetworkType(String str) {
            this.lookupKey = str;
        }

        public final String component1() {
            return this.lookupKey;
        }

        public final OverrideNetworkType copy(String str) {
            return new OverrideNetworkType(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OverrideNetworkType) && Intrinsics.areEqual(this.lookupKey, ((OverrideNetworkType) obj).lookupKey);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public String getLookupKey() {
            return this.lookupKey;
        }

        public final int hashCode() {
            return this.lookupKey.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public /* bridge */ /* synthetic */ void logDiffs(ResolvedNetworkType resolvedNetworkType, TableRowLogger tableRowLogger) {
            super.logDiffs(resolvedNetworkType, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("OverrideNetworkType(lookupKey=", this.lookupKey, ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnknownNetworkType implements ResolvedNetworkType {
        public static final UnknownNetworkType INSTANCE = new UnknownNetworkType();
        private static final String lookupKey = Integer.toString(0);

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public String getLookupKey() {
            return lookupKey;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType
        public /* bridge */ /* synthetic */ void logDiffs(ResolvedNetworkType resolvedNetworkType, TableRowLogger tableRowLogger) {
            super.logDiffs(resolvedNetworkType, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Unknown";
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }
}
