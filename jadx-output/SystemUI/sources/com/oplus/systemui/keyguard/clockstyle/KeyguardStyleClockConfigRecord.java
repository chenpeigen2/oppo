package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.os.Bundle;
import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.config.AffordanceConfig;
import com.oplus.keyguard.config.BaseUiStyleConfig;
import com.oplus.keyguard.config.ClockStyle;
import com.oplus.keyguard.config.ClockStyleConfig;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.observer.LunarSwitchObserver;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleClockConfigRecord implements Dumpable {
    private static final String AFFORDANCE_DELIMITER = ",";
    private static final String FALL_BACK_DEFAULT_CLOCK_STYLE_CONFIG = "{\"clockStyle\":0,\"extraMessageType\":0,\"primaryColor\":0,\"coloringType\":1,\"primaryColorDepthHSL\":[0.0,0.0,1.0],\"timeFamilyName\":\"fonts/tunable/OPPOSans4.0.ttf\",\"timeFontWeight\":703,\"timeFontWeightRate\":67,\"portTimeFontHeight\":20,\"landTimeFontHeight\":20,\"darkWallpaperColor\":-13549726,\"lightWallpaperColor\":-3155201,\"versionCode\":0,\"showColon\":true}";
    private static final String GET_DEFAULT_DIGITAL_CLCOK_STYLE_CONFIG = "getDefaultClockStyleConfig";
    public static final KeyguardStyleClockConfigRecord INSTANCE = new KeyguardStyleClockConfigRecord();
    private static final String LOW_MACHINE_DEFAULT_FONT_FAMILY = "OPPOSans4.0No.ttf";
    private static final String SLOT_AFFORDANCES_DELIMITER = ":";
    private static final String TAG = "KeyguardStyleClockConfigRecord";
    private static volatile BaseUiStyleConfig baseUiStyleConfig;
    private static volatile ClockStyleConfig clockStyleConfig;
    public static volatile boolean isApplied;
    private static volatile KeyguardStyleConfig keyguardStyleConfig;
    public static volatile boolean pendingDefaultClockConfigRefresh;
    private static volatile PersonalityData personalityData;
    private static String personalityDataStr;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$updateAffordanceConfig$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ String $endAffordanceId;
        public /* synthetic */ boolean $needUpdateEnd;
        public /* synthetic */ boolean $needUpdateStart;
        public /* synthetic */ String $startAffordanceId;
        public /* synthetic */ UserFileManager $userFileManager;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord = KeyguardStyleClockConfigRecord.INSTANCE;
            keyguardStyleClockConfigRecord.realUpdateAffordanceConfig(this.$context, this.$startAffordanceId, this.$endAffordanceId, this.$needUpdateStart, this.$needUpdateEnd, false, SettingsStyleDataUtil.loadStyleDataFile(this.$userFileManager, false), this.$userFileManager);
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLargeScreenFolding()) {
                keyguardStyleClockConfigRecord.realUpdateAffordanceConfig(this.$context, this.$startAffordanceId, this.$endAffordanceId, this.$needUpdateStart, this.$needUpdateEnd, true, SettingsStyleDataUtil.loadStyleDataFile(this.$userFileManager, true), this.$userFileManager);
            }
        }
    }

    public static void resetBaseUiStyleConfig() {
        baseUiStyleConfig = null;
    }

    public static void resetRecord() {
        keyguardStyleConfig = null;
        clockStyleConfig = null;
        isApplied = false;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("KeyguardStyleClockConfigRecord:");
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.println("personalityData=" + personalityData);
        indentingPrintWriterAsIndenting.println("keyguardStyleConfig=" + keyguardStyleConfig);
        indentingPrintWriterAsIndenting.println("clockStyleConfig=" + clockStyleConfig);
        indentingPrintWriterAsIndenting.println("baseUiStyleConfig=" + baseUiStyleConfig);
    }

    public final BaseUiStyleConfig getBaseUiStyleConfig() {
        return baseUiStyleConfig;
    }

    public final ClockStyleConfig getClockStyleConfig() {
        return clockStyleConfig;
    }

    public final String getDefaultClockStyleConfig(Context context, KeyguardPlugin keyguardPlugin) {
        Object objM10817constructorimpl;
        Object obj = FALL_BACK_DEFAULT_CLOCK_STYLE_CONFIG;
        boolean zAreEqual = Intrinsics.areEqual(LunarSwitchObserver.Companion.getLunarSwitchState(context), "true");
        Bundle bundle = new Bundle();
        bundle.putInt("extraMessageType", zAreEqual ? 1 : 0);
        boolean zIsLowPerformanceMachine = false;
        bundle.putBoolean("isCacheCommand", false);
        Bundle bundleOnCall = keyguardPlugin.onCall(GET_DEFAULT_DIGITAL_CLCOK_STYLE_CONFIG, bundle);
        String string = bundleOnCall != null ? bundleOnCall.getString(CommonConstants.STYLE_DATA) : null;
        if (string != null && string.length() != 0) {
            pendingDefaultClockConfigRefresh = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardSettingProvider$$ExternalSyntheticOutline0.m("getDefaultClockStyleConfig from plugin: ", string, "KeyguardStyleClockConfigRecord-->", "SystemUi--Keyguard");
            }
            return string;
        }
        pendingDefaultClockConfigRefresh = true;
        try {
            JSONObject jSONObject = new JSONObject(FALL_BACK_DEFAULT_CLOCK_STYLE_CONFIG);
            jSONObject.put("extraMessageType", zAreEqual ? 1 : 0);
            Boolean boolIsShowStartHorizontalSingleClock = FeatureOption.isShowStartHorizontalSingleClock();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolIsShowStartHorizontalSingleClock, bool)) {
                zIsLowPerformanceMachine = com.oplus.keyguard.util.FeatureOption.isLowPerformanceMachine();
            }
            if (zIsLowPerformanceMachine) {
                jSONObject.put("timeFamilyName", LOW_MACHINE_DEFAULT_FONT_FAMILY);
            }
            if (Intrinsics.areEqual(FeatureOption.isShowStartHorizontalSingleClock(), bool)) {
                jSONObject.put("clockStyle", ClockStyle.START_HORIZONTAL_SINGLE_CLOCK.getIndex());
                jSONObject.put(CommonConstants.COLORING_TYPE, 2);
                jSONObject.put(CommonConstants.PORT_TIME_FONT_HEIGHT, 500);
                jSONObject.put(CommonConstants.LAND_TIME_FONT_HEIGHT, 500);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(jSONObject.toString());
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.e(TAG, "update fallback clock style config failed", thM10818exceptionOrNullimpl);
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) == null) {
            obj = objM10817constructorimpl;
        }
        String str = (String) obj;
        KgdLogUtil.w(TAG, "getDefaultClockStyleConfig plugin unavailable, fallback=" + str);
        return str;
    }

    public final KeyguardStyleConfig getKeyguardStyleConfig() {
        return keyguardStyleConfig;
    }

    public final PersonalityData getPersonalityData() {
        return personalityData;
    }

    public final Pair<String, String> getStartEndAffordanceId() {
        String str;
        String affordanceId;
        BaseUiStyleConfig baseUiStyleConfig2 = baseUiStyleConfig;
        str = "";
        if (baseUiStyleConfig2 != null) {
            AffordanceConfig slotStartAffordanceConfig = baseUiStyleConfig2.getSlotStartAffordanceConfig();
            String affordanceId2 = slotStartAffordanceConfig != null ? slotStartAffordanceConfig.getAffordanceId() : "";
            AffordanceConfig slotEndAffordanceConfig = baseUiStyleConfig2.getSlotEndAffordanceConfig();
            affordanceId = slotEndAffordanceConfig != null ? slotEndAffordanceConfig.getAffordanceId() : "";
            str = affordanceId2;
        } else {
            affordanceId = "";
        }
        return new Pair<>(str, affordanceId);
    }

    public final boolean hasSetAffordanceId(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("hasSetAffordanceId: affordanceId=", str, ", personalityDataStr=", personalityDataStr, "KeyguardStyleClockConfigRecord-->"));
        }
        BaseUiStyleConfig baseUiStyleConfig2 = baseUiStyleConfig;
        if (baseUiStyleConfig2 == null) {
            return false;
        }
        AffordanceConfig slotStartAffordanceConfig = baseUiStyleConfig2.getSlotStartAffordanceConfig();
        if (slotStartAffordanceConfig != null && Intrinsics.areEqual(str, slotStartAffordanceConfig.getAffordanceId())) {
            return true;
        }
        AffordanceConfig slotEndAffordanceConfig = baseUiStyleConfig2.getSlotEndAffordanceConfig();
        return slotEndAffordanceConfig != null && Intrinsics.areEqual(str, slotEndAffordanceConfig.getAffordanceId());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realUpdateAffordanceConfig(android.content.Context r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30, boolean r31, java.lang.String r32, com.android.systemui.settings.UserFileManager r33) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.realUpdateAffordanceConfig(android.content.Context, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, com.android.systemui.settings.UserFileManager):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0127 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recordDefaultPersonalityData(com.oplus.systemui.keyguard.data.personalise.PersonalityData r25, android.content.Context r26, com.android.systemui.settings.UserFileManager r27, com.oplus.keyguard.plugin.KeyguardPlugin r28) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.recordDefaultPersonalityData(com.oplus.systemui.keyguard.data.personalise.PersonalityData, android.content.Context, com.android.systemui.settings.UserFileManager, com.oplus.keyguard.plugin.KeyguardPlugin):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recordKeyguardClockStyleData(java.lang.String r3) {
        /*
            r2 = this;
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L18
            java.lang.String r2 = "Keyguard"
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L18
            java.lang.String r2 = "recordKeyguardClockStyleData styleData:"
            java.lang.String r0 = "KeyguardStyleClockConfigRecord-->"
            java.lang.String r1 = "SystemUi--Keyguard"
            com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r2, r3, r0, r1)
        L18:
            r2 = 0
            if (r3 == 0) goto L34
            int r0 = r3.length()
            if (r0 <= 0) goto L22
            goto L23
        L22:
            r3 = r2
        L23:
            if (r3 == 0) goto L34
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0
            r1 = 7
            r0.<init>(r1)
            java.lang.Class<com.oplus.keyguard.config.KeyguardStyleConfig> r1 = com.oplus.keyguard.config.KeyguardStyleConfig.class
            com.oplus.keyguard.config.Config r3 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r1, r3, r0)
            com.oplus.keyguard.config.KeyguardStyleConfig r3 = (com.oplus.keyguard.config.KeyguardStyleConfig) r3
            goto L35
        L34:
            r3 = r2
        L35:
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.keyguardStyleConfig = r3
            com.oplus.keyguard.config.KeyguardStyleConfig r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.keyguardStyleConfig
            boolean r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardMagazineFusionMaterialState.shouldEnablePersonalityMaterial(r3)
            if (r3 == 0) goto L4f
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData
            r0 = 5
            if (r3 == 0) goto L47
            r3.setMaterialState(r0)
        L47:
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData
            if (r3 == 0) goto L5e
            r3.setLandMaterialState(r0)
            goto L5e
        L4f:
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData
            r0 = 4
            if (r3 == 0) goto L57
            r3.setMaterialState(r0)
        L57:
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData
            if (r3 == 0) goto L5e
            r3.setLandMaterialState(r0)
        L5e:
            com.oplus.keyguard.config.KeyguardStyleConfig r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.keyguardStyleConfig
            if (r3 == 0) goto L76
            java.lang.String r3 = r3.getClockStyleConfig()
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0
            r1 = 8
            r0.<init>(r1)
            java.lang.Class<com.oplus.keyguard.config.ClockStyleConfig> r1 = com.oplus.keyguard.config.ClockStyleConfig.class
            com.oplus.keyguard.config.Config r3 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r1, r3, r0)
            com.oplus.keyguard.config.ClockStyleConfig r3 = (com.oplus.keyguard.config.ClockStyleConfig) r3
            goto L77
        L76:
            r3 = r2
        L77:
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.clockStyleConfig = r3
            com.oplus.keyguard.config.KeyguardStyleConfig r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.keyguardStyleConfig
            if (r3 == 0) goto L90
            java.lang.String r2 = r3.getBaseUiStyleConfig()
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 r3 = new com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0
            r0 = 9
            r3.<init>(r0)
            java.lang.Class<com.oplus.keyguard.config.BaseUiStyleConfig> r0 = com.oplus.keyguard.config.BaseUiStyleConfig.class
            com.oplus.keyguard.config.Config r2 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r0, r2, r3)
            com.oplus.keyguard.config.BaseUiStyleConfig r2 = (com.oplus.keyguard.config.BaseUiStyleConfig) r2
        L90:
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.baseUiStyleConfig = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.recordKeyguardClockStyleData(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recordPersonalityData(java.lang.String r14, android.content.Context r15, com.android.systemui.settings.UserFileManager r16, com.oplus.keyguard.plugin.KeyguardPlugin r17) {
        /*
            r13 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L18
            java.lang.String r0 = "Keyguard"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L18
            java.lang.String r0 = "recordPersonalityData data:"
            java.lang.String r1 = "KeyguardStyleClockConfigRecord-->"
            java.lang.String r2 = "SystemUi--Keyguard"
            com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r0, r14, r1, r2)
        L18:
            r0 = 0
            if (r14 == 0) goto L36
            int r1 = r14.length()
            if (r1 <= 0) goto L23
            r1 = r14
            goto L24
        L23:
            r1 = r0
        L24:
            if (r1 == 0) goto L36
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 r2 = new com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0
            r3 = 10
            r2.<init>(r3)
            java.lang.Class<com.oplus.systemui.keyguard.data.personalise.PersonalityData> r3 = com.oplus.systemui.keyguard.data.personalise.PersonalityData.class
            com.oplus.keyguard.config.Config r1 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r3, r1, r2)
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r1 = (com.oplus.systemui.keyguard.data.personalise.PersonalityData) r1
            goto L37
        L36:
            r1 = r0
        L37:
            if (r14 != 0) goto L41
            r3 = r16
            r4 = r17
            r13.recordDefaultPersonalityData(r0, r15, r3, r4)
            return
        L41:
            java.lang.String r13 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityDataStr
            boolean r13 = android.text.TextUtils.equals(r14, r13)
            if (r13 != 0) goto Lab
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.keyguardStyleConfig = r0
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.clockStyleConfig = r0
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.baseUiStyleConfig = r0
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityDataStr = r14
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData = r1
            int r13 = r14.length()
            if (r13 != 0) goto L5a
            goto L68
        L5a:
            if (r1 == 0) goto L68
            java.lang.String r13 = r1.getStyleData()
            if (r13 == 0) goto L68
            int r13 = r13.length()
            if (r13 != 0) goto La8
        L68:
            com.oplus.keyguard.config.KeyguardStyleConfig r0 = new com.oplus.keyguard.config.KeyguardStyleConfig
            r5 = 12
            r6 = 0
            java.lang.String r1 = "com.oplus.keyguard.clock.base"
            java.lang.String r2 = ""
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 r13 = new com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0
            r14 = 3
            r13.<init>(r14)
            java.lang.String r13 = com.oplus.keyguard.config.ConfigKt.toJsonString(r0, r13)
            if (r13 != 0) goto L85
            java.lang.String r13 = "{\"pkg\":\"com.oplus.keyguard.clock.base\",\"clockStyleConfig\":\"\"}"
        L85:
            r1 = r13
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r0 = new com.oplus.systemui.keyguard.data.personalise.PersonalityData
            r11 = 0
            r12 = 65532(0xfffc, float:9.183E-41)
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData = r0
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r13 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityData
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0 r14 = new com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord$$ExternalSyntheticLambda0
            r0 = 4
            r14.<init>(r0)
            java.lang.String r13 = com.oplus.keyguard.config.ConfigKt.toJsonString(r13, r14)
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.personalityDataStr = r13
        La8:
            r13 = 0
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.isApplied = r13
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.recordPersonalityData(java.lang.String, android.content.Context, com.android.systemui.settings.UserFileManager, com.oplus.keyguard.plugin.KeyguardPlugin):void");
    }

    public final boolean refreshDefaultClockConfigIfNeeded(Context context, UserFileManager userFileManager, KeyguardPlugin keyguardPlugin) {
        if (!pendingDefaultClockConfigRefresh) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockConfigRecord-->refreshDefaultClockConfigIfNeeded after clock plugin loaded");
        }
        recordDefaultPersonalityData(personalityData, context, userFileManager, keyguardPlugin);
        return !pendingDefaultClockConfigRefresh;
    }

    public final void setPersonalityData(PersonalityData personalityData2) {
        personalityData = personalityData2;
    }

    public final void tryApplyRecord(Function0 function0) {
        if (isApplied || !((Boolean) function0.invoke()).booleanValue()) {
            return;
        }
        isApplied = true;
    }

    public final void updateAffordanceConfig(Context context, String str, String str2, boolean z, boolean z2, UserFileManager userFileManager) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockConfigRecord-->updateAffordanceConfig");
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$context = context;
        anonymousClass2.$startAffordanceId = str;
        anonymousClass2.$endAffordanceId = str2;
        anonymousClass2.$needUpdateStart = z;
        anonymousClass2.$needUpdateEnd = z2;
        anonymousClass2.$userFileManager = userFileManager;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass2);
    }
}
