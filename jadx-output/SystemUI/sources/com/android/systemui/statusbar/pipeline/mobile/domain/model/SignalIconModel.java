package com.android.systemui.statusbar.pipeline.mobile.domain.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SignalIconModel extends Diffable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private static final String COL_CARRIER_NETWORK_CHANGE = "carrierNetworkChange";
        private static final String COL_LEVEL = "level";
        private static final String COL_NUM_LEVELS = "numLevels";
        private static final String COL_SHOW_EXCLAMATION = "showExclamation";
        private static final String COL_TYPE = "type";
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final CellularTypeIconModel.Cellular DEFAULT = new CellularTypeIconModel.Cellular(0, MobileConnectionRepository.Companion.getDEFAULT_NUM_LEVELS(), true, 0 == true ? 1 : 0);

        public final CellularTypeIconModel.Cellular getDEFAULT() {
            return DEFAULT;
        }
    }

    int getLevel();

    @Override // com.android.systemui.log.table.Diffable
    default void logFull(TableRowLogger tableRowLogger) {
        logFully(tableRowLogger);
    }

    void logFully(TableRowLogger tableRowLogger);

    void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CellularTypeIconModel extends SignalIconModel {
        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        /* synthetic */ int getLevel();

        int getNumberOfLevels();

        boolean getShowExclamationMark();

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        /* bridge */ /* synthetic */ default void logDiffs(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
            super.logDiffs(signalIconModel, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
        /* bridge */ /* synthetic */ default void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        /* synthetic */ void logFully(TableRowLogger tableRowLogger);

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        /* synthetic */ void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger);

        int toSignalDrawableState();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Cellular implements CellularTypeIconModel {
            public final boolean carrierNetworkChange;
            public final boolean imsRegistered;
            public final int inetCondition;
            public final boolean isCMCCDataPlan;
            public final boolean isInService;
            public final boolean isSoftSimCard;
            public final int level;
            public final int numberOfLevels;
            public final int phoneId;
            public final boolean roaming;
            public final boolean showExclamationMark;

            public Cellular(int i, int i2, boolean z, boolean z2, boolean z3, int i3, boolean z4, boolean z5, boolean z6, int i4, boolean z7) {
                this.level = i;
                this.numberOfLevels = i2;
                this.showExclamationMark = z;
                this.carrierNetworkChange = z2;
                this.isInService = z3;
                this.phoneId = i3;
                this.isSoftSimCard = z4;
                this.roaming = z5;
                this.imsRegistered = z6;
                this.inetCondition = i4;
                this.isCMCCDataPlan = z7;
            }

            public final Cellular copy(int i, int i2, boolean z, boolean z2, boolean z3, int i3, boolean z4, boolean z5, boolean z6, int i4, boolean z7) {
                return new Cellular(i, i2, z, z2, z3, i3, z4, z5, z6, i4, z7);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Cellular)) {
                    return false;
                }
                Cellular cellular = (Cellular) obj;
                return this.level == cellular.level && this.numberOfLevels == cellular.numberOfLevels && this.showExclamationMark == cellular.showExclamationMark && this.carrierNetworkChange == cellular.carrierNetworkChange && this.isInService == cellular.isInService && this.phoneId == cellular.phoneId && this.isSoftSimCard == cellular.isSoftSimCard && this.roaming == cellular.roaming && this.imsRegistered == cellular.imsRegistered && this.inetCondition == cellular.inetCondition && this.isCMCCDataPlan == cellular.isCMCCDataPlan;
            }

            public final boolean getCarrierNetworkChange() {
                return this.carrierNetworkChange;
            }

            public final boolean getImsRegistered() {
                return this.imsRegistered;
            }

            public final int getInetCondition() {
                return this.inetCondition;
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public int getLevel() {
                return this.level;
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel
            public int getNumberOfLevels() {
                return this.numberOfLevels;
            }

            public final int getPhoneId() {
                return this.phoneId;
            }

            public final boolean getRoaming() {
                return this.roaming;
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel
            public boolean getShowExclamationMark() {
                return this.showExclamationMark;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.isCMCCDataPlan) + MonoSpline$$ExternalSyntheticOutline0.m(this.inetCondition, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.phoneId, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.numberOfLevels, Integer.hashCode(this.level) * 31, 31), 31, this.showExclamationMark), 31, this.carrierNetworkChange), 31, this.isInService), 31), 31, this.isSoftSimCard), 31, this.roaming), 31, this.imsRegistered), 31);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public /* bridge */ /* synthetic */ void logDiffs(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
                super.logDiffs(signalIconModel, tableRowLogger);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
            public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
                super.logFull(tableRowLogger);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public void logFully(TableRowLogger tableRowLogger) {
                tableRowLogger.logChange("type", "c");
                tableRowLogger.logChange("level", getLevel());
                tableRowLogger.logChange("numLevels", getNumberOfLevels());
                tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, getShowExclamationMark());
                tableRowLogger.logChange("carrierNetworkChange", this.carrierNetworkChange);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
                if (!(signalIconModel instanceof Cellular)) {
                    logFull(tableRowLogger);
                    return;
                }
                Cellular cellular = (Cellular) signalIconModel;
                if (cellular.getLevel() != getLevel()) {
                    tableRowLogger.logChange("level", getLevel());
                }
                if (cellular.getNumberOfLevels() != getNumberOfLevels()) {
                    tableRowLogger.logChange("numLevels", getNumberOfLevels());
                }
                if (cellular.getShowExclamationMark() != getShowExclamationMark()) {
                    tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, getShowExclamationMark());
                }
                boolean z = cellular.carrierNetworkChange;
                boolean z2 = this.carrierNetworkChange;
                if (z != z2) {
                    tableRowLogger.logChange("carrierNetworkChange", z2);
                }
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel
            public final int toSignalDrawableState() {
                OplusStatusBarDependencyInstance oplusStatusBarDependencyInstance = OplusStatusBarDependencyInstance.INSTANCE;
                if (oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().getCurrentIconId(this.phoneId, getLevel(), this.inetCondition, this.isInService, this.isSoftSimCard, this.roaming, this.imsRegistered, this.isCMCCDataPlan) != -1) {
                    return oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().getCurrentIconId(this.phoneId, getLevel(), this.inetCondition, this.isInService, this.isSoftSimCard, this.roaming, this.imsRegistered, this.isCMCCDataPlan);
                }
                if (!this.carrierNetworkChange) {
                    return SignalDrawable.getState(getLevel(), getNumberOfLevels(), getShowExclamationMark());
                }
                int numberOfLevels = getNumberOfLevels();
                int i = SignalDrawable.$r8$clinit;
                return (numberOfLevels << 8) | 196608;
            }

            public final int toStackedSignalDrawableState(boolean z) {
                return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().getCurrentStackedIconId(z, this.phoneId, getLevel(), this.inetCondition, this.isInService, this.isSoftSimCard, this.roaming, this.imsRegistered, this.isCMCCDataPlan);
            }

            public String toString() {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Cellular(level=", this.level, this.numberOfLevels, ", numberOfLevels=", ", showExclamationMark=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", carrierNetworkChange=", ", isInService=", sbM, this.showExclamationMark, this.carrierNetworkChange);
                PromptIconState$$ExternalSyntheticOutline0.m(this.phoneId, ", phoneId=", ", isSoftSimCard=", sbM, this.isInService);
                KeyguardLogger$$ExternalSyntheticOutline0.m(", roaming=", ", imsRegistered=", sbM, this.isSoftSimCard, this.roaming);
                PromptIconState$$ExternalSyntheticOutline0.m(this.inetCondition, ", inetCondition=", ", isCMCCDataPlan=", sbM, this.imsRegistered);
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.isCMCCDataPlan);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
            public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
                super.logDiffs(obj, tableRowLogger);
            }

            public /* synthetic */ Cellular(int i, int i2, boolean z, boolean z2) {
                this(i, i2, z, z2, false, 0, false, false, false, 0, false);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SatelliteV2 implements CellularTypeIconModel {
            public final int level;
            public final int numberOfLevels;
            public final boolean showExclamationMark;

            public SatelliteV2(int i, int i2, boolean z) {
                this.level = i;
                this.numberOfLevels = i2;
                this.showExclamationMark = z;
            }

            public final SatelliteV2 copy(int i, int i2, boolean z) {
                return new SatelliteV2(i, i2, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SatelliteV2)) {
                    return false;
                }
                SatelliteV2 satelliteV2 = (SatelliteV2) obj;
                return this.level == satelliteV2.level && this.numberOfLevels == satelliteV2.numberOfLevels && this.showExclamationMark == satelliteV2.showExclamationMark;
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public int getLevel() {
                return this.level;
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel
            public int getNumberOfLevels() {
                return this.numberOfLevels;
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel
            public boolean getShowExclamationMark() {
                return this.showExclamationMark;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.showExclamationMark) + MonoSpline$$ExternalSyntheticOutline0.m(this.numberOfLevels, Integer.hashCode(this.level) * 31, 31);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public /* bridge */ /* synthetic */ void logDiffs(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
                super.logDiffs(signalIconModel, tableRowLogger);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
            public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
                super.logFull(tableRowLogger);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public void logFully(TableRowLogger tableRowLogger) {
                tableRowLogger.logChange("type", "s");
                tableRowLogger.logChange("level", getLevel());
                tableRowLogger.logChange("numLevels", getNumberOfLevels());
                tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, getShowExclamationMark());
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
            public void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
                if (!(signalIconModel instanceof SatelliteV2)) {
                    logFull(tableRowLogger);
                    return;
                }
                SatelliteV2 satelliteV2 = (SatelliteV2) signalIconModel;
                if (satelliteV2.getLevel() != getLevel()) {
                    tableRowLogger.logChange("level", getLevel());
                }
                if (satelliteV2.getNumberOfLevels() != getNumberOfLevels()) {
                    tableRowLogger.logChange("numLevels", getNumberOfLevels());
                }
                if (satelliteV2.getShowExclamationMark() != getShowExclamationMark()) {
                    tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, getShowExclamationMark());
                }
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel
            public final int toSignalDrawableState() {
                return SignalDrawable.getState(getLevel(), getNumberOfLevels(), getShowExclamationMark());
            }

            public String toString() {
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", FloatList$$ExternalSyntheticOutline0.m("SatelliteV2(level=", this.level, this.numberOfLevels, ", numberOfLevels=", ", showExclamationMark="), this.showExclamationMark);
            }

            @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel, com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
            public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
                super.logDiffs(obj, tableRowLogger);
            }
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
        /* bridge */ /* synthetic */ default void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Satellite implements SignalIconModel {
        private final Icon.Resource icon;
        public final int level;

        public Satellite(int i, Icon.Resource resource) {
            this.level = i;
            this.icon = resource;
        }

        public final Icon.Resource component2() {
            return this.icon;
        }

        public final Satellite copy(int i, Icon.Resource resource) {
            return new Satellite(i, resource);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Satellite)) {
                return false;
            }
            Satellite satellite = (Satellite) obj;
            return this.level == satellite.level && Intrinsics.areEqual(this.icon, satellite.icon);
        }

        public final Icon.Resource getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public int getLevel() {
            return this.level;
        }

        public final int hashCode() {
            return this.icon.hashCode() + (Integer.hashCode(this.level) * 31);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public /* bridge */ /* synthetic */ void logDiffs(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
            super.logDiffs(signalIconModel, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public void logFully(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("numLevels", "3");
            tableRowLogger.logChange("type", "s");
            tableRowLogger.logChange("level", getLevel());
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
            if (!(signalIconModel instanceof Satellite)) {
                logFull(tableRowLogger);
            } else if (((Satellite) signalIconModel).getLevel() != getLevel()) {
                tableRowLogger.logChange("level", getLevel());
            }
        }

        public String toString() {
            return "Satellite(level=" + this.level + ", icon=" + this.icon + ")";
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
        logPartial(signalIconModel, tableRowLogger);
    }
}
