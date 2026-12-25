package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.aod.plugin.AodApkUtil;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodSettingsObserver extends BaseAodSettingsObserver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodSettingsObserver";
    private final Lazy mSecureKeys$delegate;
    private final Lazy mSystemKeys$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SecureSettingsObserver extends ContentObserver {
        public SecureSettingsObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            String lastPathSegment;
            if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
                return;
            }
            AodSettingsObserver aodSettingsObserver = AodSettingsObserver.this;
            AodApkUtil.getInstance(aodSettingsObserver.getContext()).getClass();
            if (AodApkUtil.mIsAodInstalled) {
                aodSettingsObserver.updateSettings(lastPathSegment);
            } else if (AbsSettingsValueProxy.getSecureIntValue(aodSettingsObserver.getContext(), "Setting_AodSecureEnable_For_Test", 0) == 1) {
                aodSettingsObserver.updateSettings(lastPathSegment);
            } else {
                LogUtil.i$default(LogUtil.TAG_AOD, AodSettingsObserver.TAG, "onChange", null, 8);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SystemSettingsObserver extends ContentObserver {
        public SystemSettingsObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            String lastPathSegment;
            if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
                return;
            }
            AodSettingsObserver.this.updateSystemSettings(lastPathSegment);
        }
    }

    public AodSettingsObserver(Context context) {
        super(context);
        AodSettingsObserver$$ExternalSyntheticLambda0 aodSettingsObserver$$ExternalSyntheticLambda0 = new AodSettingsObserver$$ExternalSyntheticLambda0(0);
        aodSettingsObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSecureKeys$delegate = LazyKt__LazyJVMKt.lazy(aodSettingsObserver$$ExternalSyntheticLambda0);
        AodSettingsObserver$$ExternalSyntheticLambda0 aodSettingsObserver$$ExternalSyntheticLambda02 = new AodSettingsObserver$$ExternalSyntheticLambda0(1);
        aodSettingsObserver$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemKeys$delegate = LazyKt__LazyJVMKt.lazy(aodSettingsObserver$$ExternalSyntheticLambda02);
    }

    private final String[] getMSecureKeys() {
        return (String[]) this.mSecureKeys$delegate.getValue();
    }

    private final String[] getMSystemKeys() {
        return (String[]) this.mSystemKeys$delegate.getValue();
    }

    private final int getUserId() {
        return OsBinderCacheUtils.getCurrentUserId();
    }

    @Override // com.oplus.systemui.aod.utils.BaseAodSettingsObserver
    public String[] getSecureKeys() {
        String[] secureKeys = super.getSecureKeys();
        return (secureKeys == null || secureKeys.length == 0) ? OplusSubDisplayUtils.Companion.getInstance(getContext()).getSupportSubDisplay() ? new String[]{"Setting_AodEnableImmediate", "Setting_AodUserEnergySavingSet", "Setting_AodUserSetTime", "Setting_AodSetTimeBeginHour", "Setting_AodSetTimeBeginMin", "Setting_AodSetTimeEndHour", "Setting_AodSetTimeEndMin", "Setting_Sub_AodEnableImmediate", "Setting_Sub_AodUserEnergySavingSet", "Setting_Sub_AodUserSetTime", "Setting_Sub_AodSetTimeBeginHour", "Setting_Sub_AodSetTimeBeginMin", "Setting_Sub_AodSetTimeEndHour", "Setting_Sub_AodSetTimeEndMin", "Setting_Sub_AodFullScreen", "Setting_AodIsGlobalThemeClock", "Setting_AodSceneInfoSwitchEnable"} : new String[]{"Setting_AodEnableImmediate", "Setting_AodUserEnergySavingSet", "Setting_AodUserSetTime", "Setting_AodSetTimeBeginHour", "Setting_AodSetTimeBeginMin", "Setting_AodSetTimeEndHour", "Setting_AodSetTimeEndMin", "Setting_AodIsGlobalThemeClock", "Setting_AodSceneInfoSwitchEnable"} : secureKeys;
    }

    @Override // com.oplus.systemui.aod.utils.BaseAodSettingsObserver
    public String[] getSystemKeys() {
        String[] systemKeys = super.getSystemKeys();
        return (systemKeys == null || systemKeys.length == 0) ? new String[0] : systemKeys;
    }

    public final void observe() {
        int userId = getUserId();
        String[] mSecureKeys = getMSecureKeys();
        if (mSecureKeys != null && mSecureKeys.length != 0) {
            SecureSettingsObserver secureSettingsObserver = new SecureSettingsObserver();
            for (String str : getMSecureKeys()) {
                getContext().getContentResolver().registerContentObserver(Settings.Secure.getUriFor(str), true, secureSettingsObserver, userId);
            }
        }
        String[] mSystemKeys = getMSystemKeys();
        if (mSystemKeys == null || mSystemKeys.length == 0) {
            return;
        }
        SystemSettingsObserver systemSettingsObserver = new SystemSettingsObserver();
        for (String str2 : getMSystemKeys()) {
            getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor(str2), true, systemSettingsObserver, userId);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01eb  */
    @Override // com.oplus.systemui.aod.utils.BaseAodSettingsObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean updateSettings(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.utils.AodSettingsObserver.updateSettings(java.lang.String):boolean");
    }

    @Override // com.oplus.systemui.aod.utils.BaseAodSettingsObserver
    public boolean updateSystemSettings(String str) {
        boolean z;
        if (super.updateSystemSettings(str)) {
            z = true;
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updateSystemSettings wrong key", null, 8);
            z = false;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updateSystemSettings", null, 8);
        return z;
    }
}
