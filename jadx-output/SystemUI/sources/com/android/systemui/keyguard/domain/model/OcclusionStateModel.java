package com.android.systemui.keyguard.domain.model;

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
public final class OcclusionStateModel implements EnumDiffable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OcclusionStateModel[] $VALUES;
    public static final OcclusionStateModel LEGACY_OCCLUDED_GENERIC;
    public static final OcclusionStateModel NONE;
    private final String columnName = "occlusionState";
    private final Function0 valueFetcher;

    static {
        OcclusionStateModel occlusionStateModel = new OcclusionStateModel("NONE", 0);
        NONE = occlusionStateModel;
        OcclusionStateModel occlusionStateModel2 = new OcclusionStateModel("DREAM", 1);
        OcclusionStateModel occlusionStateModel3 = new OcclusionStateModel("APP", 2);
        OcclusionStateModel occlusionStateModel4 = new OcclusionStateModel("LEGACY_OCCLUDED_GENERIC", 3);
        LEGACY_OCCLUDED_GENERIC = occlusionStateModel4;
        OcclusionStateModel[] occlusionStateModelArr = {occlusionStateModel, occlusionStateModel2, occlusionStateModel3, occlusionStateModel4};
        $VALUES = occlusionStateModelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(occlusionStateModelArr);
    }

    public OcclusionStateModel(String str, int i) {
        OcclusionStateModel$$ExternalSyntheticLambda0 occlusionStateModel$$ExternalSyntheticLambda0 = new OcclusionStateModel$$ExternalSyntheticLambda0();
        occlusionStateModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.valueFetcher = occlusionStateModel$$ExternalSyntheticLambda0;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OcclusionStateModel valueOf(String str) {
        return (OcclusionStateModel) Enum.valueOf(OcclusionStateModel.class, str);
    }

    public static OcclusionStateModel[] values() {
        return (OcclusionStateModel[]) $VALUES.clone();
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
