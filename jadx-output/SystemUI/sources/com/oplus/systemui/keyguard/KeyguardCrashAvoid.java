package com.oplus.systemui.keyguard;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.avoidcrash.SysUiCrashAvoid;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardCrashAvoid implements SysUiCrashAvoid {
    private static final String CRASH_KEY_NAME = "do_crash_avoid";
    public static final Companion Companion = new Companion();
    private static final String SP_FILE_NAME = "keyguard_crash";
    private static final String TAG = "KeyguardCrashAvoid";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public void avoidEffective(Context context, int i) {
        LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "avoidEffective", null, 8);
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public void avoidIneffective(Context context, int i) {
        if (context.getSharedPreferences(SP_FILE_NAME, 0).getBoolean(CRASH_KEY_NAME, false)) {
            KeyguardUtils.Companion.getKeyguardUtils(context).recoverToCustomKeyguardSettings(context);
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(SP_FILE_NAME, 0).edit();
        editorEdit.putBoolean(CRASH_KEY_NAME, false);
        editorEdit.apply();
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public void doAvoid(Context context) {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        if (companion.isDefaultKeyguardInSettings(context)) {
            return;
        }
        companion.getKeyguardUtils(context).recoverToDefaultKeyguardSettings(context);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(SP_FILE_NAME, 0).edit();
        editorEdit.putBoolean(CRASH_KEY_NAME, true);
        editorEdit.apply();
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public boolean getEnable(Context context) {
        boolean z = !KeyguardUtils.Companion.isDefaultKeyguardInSettings(context);
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("KeyguardCrashAvoid enable: ", z), null, 8);
        return z;
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public String getName() {
        return TAG;
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public int getPriority() {
        return 9;
    }

    @Override // com.oplus.systemui.avoidcrash.SysUiCrashAvoid
    public /* bridge */ /* synthetic */ void onSystemUIRestart(Context context, long j) {
        super.onSystemUIRestart(context, j);
    }
}
