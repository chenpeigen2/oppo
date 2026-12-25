package com.android.personalcontext.ace.client.prototype;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrototypeInsightId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrototypeInsightId[] $VALUES;
    public static final PrototypeInsightId CardInsightId;
    public static final PrototypeInsightId ClientActionInsightId;
    public static final PrototypeInsightId ClientSignalInsightId;
    public static final PrototypeInsightId EmbeddedScrollInsightId;
    public static final PrototypeInsightId EmptyRenderInsightId;
    public static final PrototypeInsightId ExampleEmbeddedInsightId;
    public static final PrototypeInsightId InsightGridId;
    public static final PrototypeInsightId RenderTokenInsightId;
    public static final PrototypeInsightId ServerSideCloseInsightId;
    public static final PrototypeInsightId WeatherInsightId;
    private final String typeName;
    private final int uid;

    static {
        PrototypeInsightId prototypeInsightId = new PrototypeInsightId("ExampleEmbeddedInsightId", 0, 1, "ExampleEmbeddedInsight");
        ExampleEmbeddedInsightId = prototypeInsightId;
        PrototypeInsightId prototypeInsightId2 = new PrototypeInsightId("EmbeddedScrollInsightId", 1, 2, "EmbeddedScrollInsight");
        EmbeddedScrollInsightId = prototypeInsightId2;
        PrototypeInsightId prototypeInsightId3 = new PrototypeInsightId("ClientActionInsightId", 2, 3, "ClientActionInsight");
        ClientActionInsightId = prototypeInsightId3;
        PrototypeInsightId prototypeInsightId4 = new PrototypeInsightId("WeatherInsightId", 3, 4, "WeatherInsight");
        WeatherInsightId = prototypeInsightId4;
        PrototypeInsightId prototypeInsightId5 = new PrototypeInsightId("EmptyRenderInsightId", 4, 5, "EmptyRenderInsight");
        EmptyRenderInsightId = prototypeInsightId5;
        PrototypeInsightId prototypeInsightId6 = new PrototypeInsightId("CardInsightId", 5, 7, "CardInsight");
        CardInsightId = prototypeInsightId6;
        PrototypeInsightId prototypeInsightId7 = new PrototypeInsightId("InsightGridId", 6, 8, "InsightGrid");
        InsightGridId = prototypeInsightId7;
        PrototypeInsightId prototypeInsightId8 = new PrototypeInsightId("ServerSideCloseInsightId", 7, 9, "ServerSideCloseInsight");
        ServerSideCloseInsightId = prototypeInsightId8;
        PrototypeInsightId prototypeInsightId9 = new PrototypeInsightId("RenderTokenInsightId", 8, 10, "RenderTokenInsight");
        RenderTokenInsightId = prototypeInsightId9;
        PrototypeInsightId prototypeInsightId10 = new PrototypeInsightId("ClientSignalInsightId", 9, 11, "ClientSignalInsight");
        ClientSignalInsightId = prototypeInsightId10;
        PrototypeInsightId[] prototypeInsightIdArr = {prototypeInsightId, prototypeInsightId2, prototypeInsightId3, prototypeInsightId4, prototypeInsightId5, prototypeInsightId6, prototypeInsightId7, prototypeInsightId8, prototypeInsightId9, prototypeInsightId10};
        $VALUES = prototypeInsightIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prototypeInsightIdArr);
    }

    public PrototypeInsightId(String str, int i, int i2, String str2) {
        this.uid = i2;
        this.typeName = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PrototypeInsightId valueOf(String str) {
        return (PrototypeInsightId) Enum.valueOf(PrototypeInsightId.class, str);
    }

    public static PrototypeInsightId[] values() {
        return (PrototypeInsightId[]) $VALUES.clone();
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final int getUid() {
        return this.uid;
    }
}
