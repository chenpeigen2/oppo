package com.oplus.pantanal.seedling.lifecycle;

import com.oplus.channel.client.data.Action;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingLifecycleEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeedlingLifecycleEnum[] $VALUES;
    public static final Companion Companion;
    public static final SeedlingLifecycleEnum ON_CARD_CREATE;
    public static final SeedlingLifecycleEnum ON_DESTROY;
    public static final SeedlingLifecycleEnum ON_HIDE;
    public static final SeedlingLifecycleEnum ON_HOST_CHANGED;
    public static final SeedlingLifecycleEnum ON_SHOW;
    public static final SeedlingLifecycleEnum ON_SIZE_CHANGED;
    public static final SeedlingLifecycleEnum ON_SUBSCRIBED;
    public static final SeedlingLifecycleEnum ON_UNSUBSCRIBED;
    public static final SeedlingLifecycleEnum ON_UPDATE_DATA;
    private final String desc;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SeedlingLifecycleEnum byName(String str) {
            SeedlingLifecycleEnum seedlingLifecycleEnum = SeedlingLifecycleEnum.ON_CARD_CREATE;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum.getDesc())) {
                return seedlingLifecycleEnum;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum2 = SeedlingLifecycleEnum.ON_SHOW;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum2.getDesc())) {
                return seedlingLifecycleEnum2;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum3 = SeedlingLifecycleEnum.ON_HIDE;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum3.getDesc())) {
                return seedlingLifecycleEnum3;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum4 = SeedlingLifecycleEnum.ON_DESTROY;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum4.getDesc())) {
                return seedlingLifecycleEnum4;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum5 = SeedlingLifecycleEnum.ON_UPDATE_DATA;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum5.getDesc())) {
                return seedlingLifecycleEnum5;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum6 = SeedlingLifecycleEnum.ON_SUBSCRIBED;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum6.getDesc())) {
                return seedlingLifecycleEnum6;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum7 = SeedlingLifecycleEnum.ON_UNSUBSCRIBED;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum7.getDesc())) {
                return seedlingLifecycleEnum7;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum8 = SeedlingLifecycleEnum.ON_SIZE_CHANGED;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum8.getDesc())) {
                return seedlingLifecycleEnum8;
            }
            SeedlingLifecycleEnum seedlingLifecycleEnum9 = SeedlingLifecycleEnum.ON_HOST_CHANGED;
            if (Intrinsics.areEqual(str, seedlingLifecycleEnum9.getDesc())) {
                return seedlingLifecycleEnum9;
            }
            return null;
        }
    }

    static {
        SeedlingLifecycleEnum seedlingLifecycleEnum = new SeedlingLifecycleEnum("ON_CARD_CREATE", 0, Action.LIFE_CIRCLE_VALUE_CREATE);
        ON_CARD_CREATE = seedlingLifecycleEnum;
        SeedlingLifecycleEnum seedlingLifecycleEnum2 = new SeedlingLifecycleEnum("ON_SHOW", 1, "show");
        ON_SHOW = seedlingLifecycleEnum2;
        SeedlingLifecycleEnum seedlingLifecycleEnum3 = new SeedlingLifecycleEnum("ON_HIDE", 2, "hide");
        ON_HIDE = seedlingLifecycleEnum3;
        SeedlingLifecycleEnum seedlingLifecycleEnum4 = new SeedlingLifecycleEnum("ON_DESTROY", 3, "destroy");
        ON_DESTROY = seedlingLifecycleEnum4;
        SeedlingLifecycleEnum seedlingLifecycleEnum5 = new SeedlingLifecycleEnum("ON_UPDATE_DATA", 4, "update_data");
        ON_UPDATE_DATA = seedlingLifecycleEnum5;
        SeedlingLifecycleEnum seedlingLifecycleEnum6 = new SeedlingLifecycleEnum("ON_SUBSCRIBED", 5, "subscribed");
        ON_SUBSCRIBED = seedlingLifecycleEnum6;
        SeedlingLifecycleEnum seedlingLifecycleEnum7 = new SeedlingLifecycleEnum("ON_UNSUBSCRIBED", 6, "unsubscribed");
        ON_UNSUBSCRIBED = seedlingLifecycleEnum7;
        SeedlingLifecycleEnum seedlingLifecycleEnum8 = new SeedlingLifecycleEnum("ON_SIZE_CHANGED", 7, "size_change");
        ON_SIZE_CHANGED = seedlingLifecycleEnum8;
        SeedlingLifecycleEnum seedlingLifecycleEnum9 = new SeedlingLifecycleEnum("ON_HOST_CHANGED", 8, "host_change");
        ON_HOST_CHANGED = seedlingLifecycleEnum9;
        SeedlingLifecycleEnum[] seedlingLifecycleEnumArr = {seedlingLifecycleEnum, seedlingLifecycleEnum2, seedlingLifecycleEnum3, seedlingLifecycleEnum4, seedlingLifecycleEnum5, seedlingLifecycleEnum6, seedlingLifecycleEnum7, seedlingLifecycleEnum8, seedlingLifecycleEnum9};
        $VALUES = seedlingLifecycleEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seedlingLifecycleEnumArr);
        Companion = new Companion();
    }

    public SeedlingLifecycleEnum(String str, int i, String str2) {
        this.desc = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SeedlingLifecycleEnum valueOf(String str) {
        return (SeedlingLifecycleEnum) Enum.valueOf(SeedlingLifecycleEnum.class, str);
    }

    public static SeedlingLifecycleEnum[] values() {
        return (SeedlingLifecycleEnum[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }
}
