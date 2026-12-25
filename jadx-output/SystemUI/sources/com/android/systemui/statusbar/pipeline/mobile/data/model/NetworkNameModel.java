package com.android.systemui.statusbar.pipeline.mobile.data.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NetworkNameModel extends Diffable {
    public static final String COL_NETWORK_NAME = "networkName";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COL_NETWORK_NAME = "networkName";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Default implements NetworkNameModel {
        private final String name;

        public Default(String str) {
            this.name = str;
        }

        public final String component1() {
            return this.name;
        }

        public final Default copy(String str) {
            return new Default(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Default) && Intrinsics.areEqual(this.name, ((Default) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logDiffs(NetworkNameModel networkNameModel, TableRowLogger tableRowLogger) {
            if ((networkNameModel instanceof Default) && Intrinsics.areEqual(((Default) networkNameModel).getName(), getName())) {
                return;
            }
            tableRowLogger.logChange("networkName", "Default(" + getName() + ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "Default(" + getName() + ")");
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Default(name=", this.name, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IntentDerived implements NetworkNameModel {
        private final String name;

        public IntentDerived(String str) {
            this.name = str;
        }

        public final String component1() {
            return this.name;
        }

        public final IntentDerived copy(String str) {
            return new IntentDerived(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IntentDerived) && Intrinsics.areEqual(this.name, ((IntentDerived) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logDiffs(NetworkNameModel networkNameModel, TableRowLogger tableRowLogger) {
            if ((networkNameModel instanceof IntentDerived) && Intrinsics.areEqual(((IntentDerived) networkNameModel).getName(), getName())) {
                return;
            }
            tableRowLogger.logChange("networkName", "IntentDerived(" + getName() + ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "IntentDerived(" + getName() + ")");
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("IntentDerived(name=", this.name, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SimDerived implements NetworkNameModel {
        private final String name;

        public SimDerived(String str) {
            this.name = str;
        }

        public final String component1() {
            return this.name;
        }

        public final SimDerived copy(String str) {
            return new SimDerived(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SimDerived) && Intrinsics.areEqual(this.name, ((SimDerived) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logDiffs(NetworkNameModel networkNameModel, TableRowLogger tableRowLogger) {
            if ((networkNameModel instanceof SimDerived) && Intrinsics.areEqual(((SimDerived) networkNameModel).getName(), getName())) {
                return;
            }
            tableRowLogger.logChange("networkName", "SimDerived(" + getName() + ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "SimDerived(" + getName() + ")");
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("SimDerived(name=", this.name, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SubscriptionDerived implements NetworkNameModel {
        private final String name;

        public SubscriptionDerived(String str) {
            this.name = str;
        }

        public final String component1() {
            return this.name;
        }

        public final SubscriptionDerived copy(String str) {
            return new SubscriptionDerived(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SubscriptionDerived) && Intrinsics.areEqual(this.name, ((SubscriptionDerived) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logDiffs(NetworkNameModel networkNameModel, TableRowLogger tableRowLogger) {
            if ((networkNameModel instanceof SubscriptionDerived) && Intrinsics.areEqual(((SubscriptionDerived) networkNameModel).getName(), getName())) {
                return;
            }
            tableRowLogger.logChange("networkName", "SubscriptionDerived(" + getName() + ")");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "SubscriptionDerived(" + getName() + ")");
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("SubscriptionDerived(name=", this.name, ")");
        }
    }

    String getName();

    @Override // com.android.systemui.log.table.Diffable
    /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger);

    @Override // com.android.systemui.log.table.Diffable
    /* bridge */ /* synthetic */ default void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }
}
