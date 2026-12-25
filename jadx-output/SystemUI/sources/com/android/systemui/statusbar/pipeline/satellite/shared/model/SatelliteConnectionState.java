package com.android.systemui.statusbar.pipeline.satellite.shared.model;

import com.android.systemui.log.table.EnumDiffable;
import com.android.systemui.log.table.TableRowLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SatelliteConnectionState implements EnumDiffable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SatelliteConnectionState[] $VALUES;
    public static final Companion Companion;
    public static final SatelliteConnectionState Connected;
    public static final SatelliteConnectionState Off;
    public static final SatelliteConnectionState On;
    public static final SatelliteConnectionState Unknown;
    private final String columnName = "connState";
    private final Function0 valueFetcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SatelliteConnectionState fromModemState(int i) {
            switch (i) {
                case -1:
                    return SatelliteConnectionState.Unknown;
                case 0:
                case 1:
                case 6:
                    return SatelliteConnectionState.On;
                case 2:
                case 3:
                case 7:
                    return SatelliteConnectionState.Connected;
                case 4:
                case 5:
                    return SatelliteConnectionState.Off;
                default:
                    return SatelliteConnectionState.Unknown;
            }
        }
    }

    static {
        SatelliteConnectionState satelliteConnectionState = new SatelliteConnectionState("Unknown", 0);
        Unknown = satelliteConnectionState;
        SatelliteConnectionState satelliteConnectionState2 = new SatelliteConnectionState("Off", 1);
        Off = satelliteConnectionState2;
        SatelliteConnectionState satelliteConnectionState3 = new SatelliteConnectionState("On", 2);
        On = satelliteConnectionState3;
        SatelliteConnectionState satelliteConnectionState4 = new SatelliteConnectionState("Connected", 3);
        Connected = satelliteConnectionState4;
        SatelliteConnectionState[] satelliteConnectionStateArr = {satelliteConnectionState, satelliteConnectionState2, satelliteConnectionState3, satelliteConnectionState4};
        $VALUES = satelliteConnectionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(satelliteConnectionStateArr);
        Companion = new Companion();
    }

    public SatelliteConnectionState(String str, int i) {
        SatelliteConnectionState$$ExternalSyntheticLambda0 satelliteConnectionState$$ExternalSyntheticLambda0 = new SatelliteConnectionState$$ExternalSyntheticLambda0();
        satelliteConnectionState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.valueFetcher = satelliteConnectionState$$ExternalSyntheticLambda0;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SatelliteConnectionState valueOf(String str) {
        return (SatelliteConnectionState) Enum.valueOf(SatelliteConnectionState.class, str);
    }

    public static SatelliteConnectionState[] values() {
        return (SatelliteConnectionState[]) $VALUES.clone();
    }

    @Override // com.android.systemui.log.table.EnumDiffable
    public String getColumnName() {
        return this.columnName;
    }

    @Override // com.android.systemui.log.table.EnumDiffable
    public Function0 getValueFetcher() {
        return this.valueFetcher;
    }

    @Override // com.android.systemui.log.table.EnumDiffable, com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
        super.logDiffs(obj, tableRowLogger);
    }

    @Override // com.android.systemui.log.table.EnumDiffable, com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }
}
