package com.oplus.pantanal.seedling.bean;

import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.utrace.lib.PackageNames;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingHostEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeedlingHostEnum[] $VALUES;
    public static final Companion Companion;
    private final String desc;
    private final int hostId;
    private final String pkg;
    public static final SeedlingHostEnum Unknown = new SeedlingHostEnum("Unknown", 0, -1, "未知的，无效的入口", "");
    public static final SeedlingHostEnum Assistant = new SeedlingHostEnum("Assistant", 1, 1, "负一屏", "com.coloros.assistantscreen");
    public static final SeedlingHostEnum Launcher = new SeedlingHostEnum("Launcher", 2, 2, "桌面", "com.android.launcher");
    public static final SeedlingHostEnum AOD = new SeedlingHostEnum("AOD", 3, 4, "息屏显示", "com.oplus.aod");
    public static final SeedlingHostEnum StatusBar = new SeedlingHostEnum(StatusBarVisibilityInteractor.TRACK_GROUP, 4, 8, "状态栏", "com.android.systemui");
    public static final SeedlingHostEnum Notification = new SeedlingHostEnum(LogUtil.TAG_NOTIFICATION, 5, 16, "通知中心", "com.android.systemui");
    public static final SeedlingHostEnum LockScreen = new SeedlingHostEnum("LockScreen", 6, 64, "锁屏", "com.android.systemui");
    public static final SeedlingHostEnum Voice = new SeedlingHostEnum("Voice", 7, 128, "语音播报", "com.oplus.pantanal.ums");
    public static final SeedlingHostEnum SecondaryLockScreen = new SeedlingHostEnum("SecondaryLockScreen", 8, 256, "副屏-锁屏", PackageNames.SECONDARY_HOME);
    public static final SeedlingHostEnum SecondaryNotification = new SeedlingHostEnum("SecondaryNotification", 9, 512, "副屏-通知中心", PackageNames.SECONDARY_HOME);
    public static final SeedlingHostEnum SecondaryLauncher = new SeedlingHostEnum("SecondaryLauncher", 10, 1024, "副屏-桌面", PackageNames.SECONDARY_HOME);
    public static final SeedlingHostEnum Watch = new SeedlingHostEnum("Watch", 11, 2048, "手表", "com.heytap.health");
    public static final SeedlingHostEnum CarLauncher = new SeedlingHostEnum("CarLauncher", 12, 4096, "车机桌面", "com.oplus.ocar");
    public static final SeedlingHostEnum Calendar = new SeedlingHostEnum("Calendar", 13, 8192, "日历", "com.coloros.calendar");
    public static final SeedlingHostEnum SpeechAssistant = new SeedlingHostEnum("SpeechAssistant", 14, FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, "小布助手", "com.heytap.speechassist");
    public static final SeedlingHostEnum FullSearch = new SeedlingHostEnum("FullSearch", 15, 32768, "全局搜索", "com.heytap.quicksearchbox");
    public static final SeedlingHostEnum AIFlow = new SeedlingHostEnum("AIFlow", 16, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, "AI简报", "com.oplus.pantanal.ums");
    public static final SeedlingHostEnum SeedlingHostAPP = new SeedlingHostEnum("SeedlingHostAPP", 17, Integer.MIN_VALUE, "模拟入口", Constants.PKG_NAME_SEEDLING_HOST_APP);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SeedlingHostEnum.values().length];
            try {
                iArr[SeedlingHostEnum.AOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SeedlingHostEnum.StatusBar.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SeedlingHostEnum.Notification.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SeedlingHostEnum.LockScreen.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SeedlingHostEnum.Assistant.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SeedlingHostEnum.Launcher.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SeedlingHostEnum.SecondaryLockScreen.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SeedlingHostEnum.SecondaryNotification.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SeedlingHostEnum.FullSearch.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SeedlingHostEnum.AIFlow.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SeedlingHostEnum.SeedlingHostAPP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ SeedlingHostEnum[] $values() {
        return new SeedlingHostEnum[]{Unknown, Assistant, Launcher, AOD, StatusBar, Notification, LockScreen, Voice, SecondaryLockScreen, SecondaryNotification, SecondaryLauncher, Watch, CarLauncher, Calendar, SpeechAssistant, FullSearch, AIFlow, SeedlingHostAPP};
    }

    static {
        SeedlingHostEnum[] seedlingHostEnumArr$values = $values();
        $VALUES = seedlingHostEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seedlingHostEnumArr$values);
        Companion = new Companion(null);
    }

    private SeedlingHostEnum(String str, int i, int i2, String str2, String str3) {
        this.hostId = i2;
        this.desc = str2;
        this.pkg = str3;
    }

    public static final SeedlingHostEnum create(int i) {
        return Companion.create(i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SeedlingHostEnum valueOf(String str) {
        return (SeedlingHostEnum) Enum.valueOf(SeedlingHostEnum.class, str);
    }

    public static SeedlingHostEnum[] values() {
        return (SeedlingHostEnum[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getHostId() {
        return this.hostId;
    }

    public final String getHostPkgName$seedling_support_manualRelease() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
        }
        return "com.android.systemui";
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getProviderAuthority$seedling_support_manualRelease() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return Constants.PROVIDER_AUTHORITY_SYSTEM_UI;
            case 5:
                return Constants.PROVIDER_AUTHORITY_ASSISTANT_SCREEN;
            case 6:
                return Constants.PROVIDER_AUTHORITY_LAUNCHER;
            case 7:
            case 8:
                return Constants.PROVIDER_AUTHORITY_SECONDARY_HOME;
            case 9:
                return Constants.PROVIDER_AUTHORITY_FULL_SEARCH;
            case 10:
                return Constants.PROVIDER_AUTHORITY_AI_FLOW;
            case 11:
                return Constants.PROVIDER_AUTHORITY_SEEDLING_HOST_APP;
            default:
                return "";
        }
    }

    public final boolean isSupportHost() {
        return Unknown != this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SeedlingHostEnum create(int i) {
            SeedlingHostEnum seedlingHostEnum = SeedlingHostEnum.Assistant;
            if (i == seedlingHostEnum.getHostId()) {
                return seedlingHostEnum;
            }
            SeedlingHostEnum seedlingHostEnum2 = SeedlingHostEnum.Launcher;
            if (i == seedlingHostEnum2.getHostId()) {
                return seedlingHostEnum2;
            }
            SeedlingHostEnum seedlingHostEnum3 = SeedlingHostEnum.AOD;
            if (i == seedlingHostEnum3.getHostId()) {
                return seedlingHostEnum3;
            }
            SeedlingHostEnum seedlingHostEnum4 = SeedlingHostEnum.Notification;
            if (i == seedlingHostEnum4.getHostId()) {
                return seedlingHostEnum4;
            }
            SeedlingHostEnum seedlingHostEnum5 = SeedlingHostEnum.StatusBar;
            if (i == seedlingHostEnum5.getHostId()) {
                return seedlingHostEnum5;
            }
            SeedlingHostEnum seedlingHostEnum6 = SeedlingHostEnum.LockScreen;
            if (i == seedlingHostEnum6.getHostId()) {
                return seedlingHostEnum6;
            }
            SeedlingHostEnum seedlingHostEnum7 = SeedlingHostEnum.Voice;
            if (i == seedlingHostEnum7.getHostId()) {
                return seedlingHostEnum7;
            }
            SeedlingHostEnum seedlingHostEnum8 = SeedlingHostEnum.SecondaryLockScreen;
            if (i == seedlingHostEnum8.getHostId()) {
                return seedlingHostEnum8;
            }
            SeedlingHostEnum seedlingHostEnum9 = SeedlingHostEnum.SecondaryNotification;
            if (i == seedlingHostEnum9.getHostId()) {
                return seedlingHostEnum9;
            }
            SeedlingHostEnum seedlingHostEnum10 = SeedlingHostEnum.SecondaryLauncher;
            if (i == seedlingHostEnum10.getHostId()) {
                return seedlingHostEnum10;
            }
            SeedlingHostEnum seedlingHostEnum11 = SeedlingHostEnum.Watch;
            if (i == seedlingHostEnum11.getHostId()) {
                return seedlingHostEnum11;
            }
            SeedlingHostEnum seedlingHostEnum12 = SeedlingHostEnum.CarLauncher;
            if (i == seedlingHostEnum12.getHostId()) {
                return seedlingHostEnum12;
            }
            SeedlingHostEnum seedlingHostEnum13 = SeedlingHostEnum.Calendar;
            if (i == seedlingHostEnum13.getHostId()) {
                return seedlingHostEnum13;
            }
            SeedlingHostEnum seedlingHostEnum14 = SeedlingHostEnum.SpeechAssistant;
            if (i == seedlingHostEnum14.getHostId()) {
                return seedlingHostEnum14;
            }
            SeedlingHostEnum seedlingHostEnum15 = SeedlingHostEnum.FullSearch;
            if (i == seedlingHostEnum15.getHostId()) {
                return seedlingHostEnum15;
            }
            SeedlingHostEnum seedlingHostEnum16 = SeedlingHostEnum.AIFlow;
            if (i == seedlingHostEnum16.getHostId()) {
                return seedlingHostEnum16;
            }
            SeedlingHostEnum seedlingHostEnum17 = SeedlingHostEnum.SeedlingHostAPP;
            return i == seedlingHostEnum17.getHostId() ? seedlingHostEnum17 : SeedlingHostEnum.Unknown;
        }

        private Companion() {
        }
    }
}
