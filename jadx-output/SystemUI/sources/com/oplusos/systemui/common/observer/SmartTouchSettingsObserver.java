package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SmartTouchSettingsObserver extends AbstractObserver {
    private static final String TAG = "SmartTouchSettingsObserver";
    public boolean mSmartTouchOpened;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SmartTouchSettingsObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SmartTouchSettingsObserver getInstance() {
            return (SmartTouchSettingsObserver) SmartTouchSettingsObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.SETTINGS_SMART_TOUCH_SWITCH;
    }

    public final boolean getMSmartTouchOpened() {
        return this.mSmartTouchOpened;
    }

    public boolean getSmartTouchModeState() {
        return this.mSmartTouchOpened;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context != null) {
            String systemStringValueForCurUser = AbsSettingsValueProxy.Companion.getSystemStringValueForCurUser(context, CommonSettingsValueProxy.SETTINGS_SMART_TOUCH_SWITCH);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onChange smartTouchModeValue: ", systemStringValueForCurUser, "SmartTouchSettingsObserver-->", "SystemUi--Common");
            }
            if (systemStringValueForCurUser != null) {
                setSmartTouchModeState(systemStringValueForCurUser);
            }
        }
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        String systemStringValueForCurUser = AbsSettingsValueProxy.Companion.getSystemStringValueForCurUser(context, CommonSettingsValueProxy.SETTINGS_SMART_TOUCH_SWITCH);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onRegister smartTouchModeValue: ", systemStringValueForCurUser, "SmartTouchSettingsObserver-->", "SystemUi--Common");
        }
        if (systemStringValueForCurUser != null) {
            setSmartTouchModeState(systemStringValueForCurUser);
        }
    }

    public void setSmartTouchModeState(String str) {
        boolean zEquals = false;
        if (!TextUtils.isEmpty(str) && str.length() == 2) {
            zEquals = str.substring(0, 1).equals("1");
        }
        this.mSmartTouchOpened = zEquals;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setSmartTouchModeState mSmartTouchOpened: ", "SmartTouchSettingsObserver-->", "SystemUi--Common", this.mSmartTouchOpened);
        }
    }
}
