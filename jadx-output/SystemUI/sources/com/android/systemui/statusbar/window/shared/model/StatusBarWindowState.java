package com.android.systemui.statusbar.window.shared.model;

import com.android.systemui.log.table.EnumDiffable;
import com.android.systemui.log.table.TableRowLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarWindowState implements EnumDiffable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarWindowState[] $VALUES;
    public static final StatusBarWindowState Hidden;
    public static final StatusBarWindowState Hiding;
    public static final StatusBarWindowState Showing;
    private final String columnName = "statusBarWindowState";
    private final Function0 valueFetcher;

    static {
        StatusBarWindowState statusBarWindowState = new StatusBarWindowState("Showing", 0);
        Showing = statusBarWindowState;
        StatusBarWindowState statusBarWindowState2 = new StatusBarWindowState("Hiding", 1);
        Hiding = statusBarWindowState2;
        StatusBarWindowState statusBarWindowState3 = new StatusBarWindowState("Hidden", 2);
        Hidden = statusBarWindowState3;
        StatusBarWindowState[] statusBarWindowStateArr = {statusBarWindowState, statusBarWindowState2, statusBarWindowState3};
        $VALUES = statusBarWindowStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarWindowStateArr);
    }

    public StatusBarWindowState(String str, int i) {
        StatusBarWindowState$$ExternalSyntheticLambda0 statusBarWindowState$$ExternalSyntheticLambda0 = new StatusBarWindowState$$ExternalSyntheticLambda0();
        statusBarWindowState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.valueFetcher = statusBarWindowState$$ExternalSyntheticLambda0;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StatusBarWindowState valueOf(String str) {
        return (StatusBarWindowState) Enum.valueOf(StatusBarWindowState.class, str);
    }

    public static StatusBarWindowState[] values() {
        return (StatusBarWindowState[]) $VALUES.clone();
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
