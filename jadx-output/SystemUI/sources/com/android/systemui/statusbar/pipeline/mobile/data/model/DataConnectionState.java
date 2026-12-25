package com.android.systemui.statusbar.pipeline.mobile.data.model;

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
public final class DataConnectionState implements EnumDiffable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataConnectionState[] $VALUES;
    public static final DataConnectionState Connected;
    public static final DataConnectionState Connecting;
    public static final DataConnectionState Disconnected;
    public static final DataConnectionState Disconnecting;
    public static final DataConnectionState HandoverInProgress;
    public static final DataConnectionState Invalid;
    public static final DataConnectionState Suspended;
    public static final DataConnectionState Unknown;
    private final String columnName = "connectionState";
    private final Function0 valueFetcher;

    static {
        DataConnectionState dataConnectionState = new DataConnectionState("Connected", 0);
        Connected = dataConnectionState;
        DataConnectionState dataConnectionState2 = new DataConnectionState("Connecting", 1);
        Connecting = dataConnectionState2;
        DataConnectionState dataConnectionState3 = new DataConnectionState("Disconnected", 2);
        Disconnected = dataConnectionState3;
        DataConnectionState dataConnectionState4 = new DataConnectionState("Disconnecting", 3);
        Disconnecting = dataConnectionState4;
        DataConnectionState dataConnectionState5 = new DataConnectionState("Suspended", 4);
        Suspended = dataConnectionState5;
        DataConnectionState dataConnectionState6 = new DataConnectionState("HandoverInProgress", 5);
        HandoverInProgress = dataConnectionState6;
        DataConnectionState dataConnectionState7 = new DataConnectionState("Unknown", 6);
        Unknown = dataConnectionState7;
        DataConnectionState dataConnectionState8 = new DataConnectionState("Invalid", 7);
        Invalid = dataConnectionState8;
        DataConnectionState[] dataConnectionStateArr = {dataConnectionState, dataConnectionState2, dataConnectionState3, dataConnectionState4, dataConnectionState5, dataConnectionState6, dataConnectionState7, dataConnectionState8};
        $VALUES = dataConnectionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataConnectionStateArr);
    }

    public DataConnectionState(String str, int i) {
        DataConnectionState$$ExternalSyntheticLambda0 dataConnectionState$$ExternalSyntheticLambda0 = new DataConnectionState$$ExternalSyntheticLambda0();
        dataConnectionState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.valueFetcher = dataConnectionState$$ExternalSyntheticLambda0;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DataConnectionState valueOf(String str) {
        return (DataConnectionState) Enum.valueOf(DataConnectionState.class, str);
    }

    public static DataConnectionState[] values() {
        return (DataConnectionState[]) $VALUES.clone();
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
