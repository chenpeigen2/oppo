package com.android.systemui.globalactions.shared.model;

import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.qs.tiles.ScreenshotTile;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurChainLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlobalActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GlobalActionType[] $VALUES;
    public static final GlobalActionType AIRPLANE;
    public static final GlobalActionType BUGREPORT;
    public static final Companion Companion;
    private static final Map<String, GlobalActionType> KEY_MAP;
    public static final GlobalActionType LOCK;
    public static final GlobalActionType LOCKDOWN;
    public static final GlobalActionType LOGOUT;
    public static final GlobalActionType POWER;
    public static final GlobalActionType RESTART;
    public static final GlobalActionType SCREENSHOT;
    public static final GlobalActionType SILENT;
    public static final GlobalActionType SYSTEM_UPDATE;
    public static final GlobalActionType USERS;
    private final String configKey;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final GlobalActionType fromConfigKey(String str) {
            return (GlobalActionType) GlobalActionType.KEY_MAP.get(str);
        }
    }

    static {
        GlobalActionType globalActionType = new GlobalActionType("POWER", 0, "power");
        POWER = globalActionType;
        GlobalActionType globalActionType2 = new GlobalActionType("AIRPLANE", 1, "airplane");
        AIRPLANE = globalActionType2;
        GlobalActionType globalActionType3 = new GlobalActionType("BUGREPORT", 2, "bugreport");
        BUGREPORT = globalActionType3;
        GlobalActionType globalActionType4 = new GlobalActionType("FEEDBACK", 3, "feedback");
        GlobalActionType globalActionType5 = new GlobalActionType("SILENT", 4, "silent");
        SILENT = globalActionType5;
        GlobalActionType globalActionType6 = new GlobalActionType("USERS", 5, "users");
        USERS = globalActionType6;
        GlobalActionType globalActionType7 = new GlobalActionType(VolumeBgBlurChainLog.SURFACE_SETTINGS, 6, ClockSecondsStatisticsUtil.SOURCE_SETTINGS);
        GlobalActionType globalActionType8 = new GlobalActionType("LOCKDOWN", 7, "lockdown");
        LOCKDOWN = globalActionType8;
        GlobalActionType globalActionType9 = new GlobalActionType("LOCK", 8, "lock");
        LOCK = globalActionType9;
        GlobalActionType globalActionType10 = new GlobalActionType("VOICEASSIST", 9, "voiceassist");
        GlobalActionType globalActionType11 = new GlobalActionType("ASSIST", 10, SystemDialogReceiver.REASON_ASSIST);
        GlobalActionType globalActionType12 = new GlobalActionType("RESTART", 11, "restart");
        RESTART = globalActionType12;
        GlobalActionType globalActionType13 = new GlobalActionType("LOGOUT", 12, "logout");
        LOGOUT = globalActionType13;
        GlobalActionType globalActionType14 = new GlobalActionType("EMERGENCY", 13, "emergency");
        GlobalActionType globalActionType15 = new GlobalActionType("SCREENSHOT", 14, ScreenshotTile.TILE_SPEC);
        SCREENSHOT = globalActionType15;
        GlobalActionType globalActionType16 = new GlobalActionType("SYSTEM_UPDATE", 15, "system_update");
        SYSTEM_UPDATE = globalActionType16;
        GlobalActionType[] globalActionTypeArr = {globalActionType, globalActionType2, globalActionType3, globalActionType4, globalActionType5, globalActionType6, globalActionType7, globalActionType8, globalActionType9, globalActionType10, globalActionType11, globalActionType12, globalActionType13, globalActionType14, globalActionType15, globalActionType16, new GlobalActionType("STANDBY", 16, "standby")};
        $VALUES = globalActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(globalActionTypeArr);
        Companion = new Companion();
        EnumEntries entries = getEntries();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : entries) {
            linkedHashMap.put(((GlobalActionType) obj).configKey, obj);
        }
        KEY_MAP = linkedHashMap;
    }

    public GlobalActionType(String str, int i, String str2) {
        this.configKey = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GlobalActionType valueOf(String str) {
        return (GlobalActionType) Enum.valueOf(GlobalActionType.class, str);
    }

    public static GlobalActionType[] values() {
        return (GlobalActionType[]) $VALUES.clone();
    }

    public final String getConfigKey() {
        return this.configKey;
    }
}
