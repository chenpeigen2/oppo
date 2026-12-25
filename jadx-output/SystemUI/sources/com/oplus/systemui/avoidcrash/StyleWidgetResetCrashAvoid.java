package com.oplus.systemui.avoidcrash;

import android.content.Context;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.settings.UserFileManager;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StyleWidgetResetCrashAvoid implements SysUiCrashAvoid {
    private static final String AVOID_EFFECTIVE = "avoid_effective";
    private static final String AVOID_NAME = "avoid_name";
    private static final String CRASH_AVOID_NAME = "StyleWidgetResetCrashAvoid";
    private static final String CRASH_TIMES = "crash_times";
    public static final Companion Companion = new Companion();
    private static final String EVENT_SYSTEMUI_CRASH_AVOID = "systemui_crash_avoid";
    private static final String SETTING_KEYGUARD_STYLE_PERSONALITY_DATA = "keyguard_style_personality_data";
    private static final String TAG = "StyleWidgetResetCrashAvoid";
    private final UserFileManager userFileManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public StyleWidgetResetCrashAvoid(UserFileManager userFileManager) {
        this.userFileManager = userFileManager;
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public void avoidEffective(Context context, int i) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(AVOID_NAME, "StyleWidgetResetCrashAvoid", AVOID_EFFECTIVE, "true");
        mapM.put(CRASH_TIMES, String.valueOf(i));
        KeyguardStatistic.sendEventData(context, EVENT_SYSTEMUI_CRASH_AVOID, mapM);
        LogUtil.i$default(LogUtil.TAG_COMMON, "StyleWidgetResetCrashAvoid", "StyleWidgetResetCrashAvoid avoidEffective.", null, 8);
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public void avoidIneffective(Context context, int i) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(AVOID_NAME, "StyleWidgetResetCrashAvoid", AVOID_EFFECTIVE, "false");
        mapM.put(CRASH_TIMES, String.valueOf(i));
        KeyguardStatistic.sendEventData(context, EVENT_SYSTEMUI_CRASH_AVOID, mapM);
        LogUtil.i$default(LogUtil.TAG_COMMON, "StyleWidgetResetCrashAvoid", "StyleWidgetResetCrashAvoid avoidIneffective!!!", null, 8);
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public void doAvoid(Context context) {
        ((OplusSystemUiCrashAvoidDependencyEx) DependencyEx.sDependency.getDependency(OplusSystemUiCrashAvoidDependencyEx.class)).getSysUiCrashHandler().setMResetFlag(true);
        LogUtil.i$default(LogUtil.TAG_COMMON, "StyleWidgetResetCrashAvoid", "Reset style widget configuration, set mResetFlag is true", null, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getEnable(android.content.Context r5) {
        /*
            r4 = this;
            com.android.systemui.settings.UserFileManager r4 = r4.userFileManager
            r5 = 0
            java.lang.String r4 = com.oplus.systemui.util.SettingsStyleDataUtil.loadStyleDataFile(r4, r5)
            r5 = 0
            if (r4 == 0) goto L22
            int r0 = r4.length()
            if (r0 <= 0) goto L11
            goto L12
        L11:
            r4 = r5
        L12:
            if (r4 == 0) goto L22
            com.oplus.systemui.avoidcrash.StyleWidgetResetCrashAvoid$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.avoidcrash.StyleWidgetResetCrashAvoid$$ExternalSyntheticLambda0
            r0.<init>()
            java.lang.Class<com.oplus.systemui.keyguard.data.personalise.PersonalityData> r1 = com.oplus.systemui.keyguard.data.personalise.PersonalityData.class
            com.oplus.keyguard.config.Config r4 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r1, r4, r0)
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r4 = (com.oplus.systemui.keyguard.data.personalise.PersonalityData) r4
            goto L23
        L22:
            r4 = r5
        L23:
            if (r4 == 0) goto L2a
            java.lang.String r4 = r4.getStyleData()
            goto L2b
        L2a:
            r4 = r5
        L2b:
            boolean r4 = com.oplus.systemui.keyguard.data.personalise.PersonalityDataKt.isThereStyleWidgetInStyleData(r4)
            java.lang.String r0 = "StyleWidgetResetCrashAvoid enable: "
            java.lang.String r0 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r0, r4)
            r1 = 8
            java.lang.String r2 = "Common"
            java.lang.String r3 = "StyleWidgetResetCrashAvoid"
            com.oplusos.systemui.common.util.LogUtil.i$default(r2, r3, r0, r5, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.avoidcrash.StyleWidgetResetCrashAvoid.getEnable(android.content.Context):boolean");
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public String getName() {
        return "StyleWidgetResetCrashAvoid";
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public int getPriority() {
        return 10;
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public /* bridge */ /* synthetic */ void onSystemUIRestart(Context context, long j) {
        super.onSystemUIRestart(context, j);
    }
}
