package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.utils.AodContinueUsingWhenFoldedObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodContinueUsingWhenFoldedObserver$handleSettingChange$1 implements Runnable {
    public /* synthetic */ Uri $uri;
    public /* synthetic */ AodContinueUsingWhenFoldedObserver this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.this$0.context;
        Uri uri = this.$uri;
        AodContinueUsingWhenFoldedObserver aodContinueUsingWhenFoldedObserver = this.this$0;
        if (uri != null && uri.equals(aodContinueUsingWhenFoldedObserver.continueUsingUri)) {
            AodContinueUsingWhenFoldedObserver.Companion.setContinueUsingAppsWhenFolded(AbsSettingsValueProxy.getSystemIntValue(context, "continue_using_apps_when_folded", 0));
        } else if (uri != null && uri.equals(aodContinueUsingWhenFoldedObserver.hintMaskUri)) {
            AodContinueUsingWhenFoldedObserver.Companion.setHintState(AbsSettingsValueProxy.getSystemIntValue(context, "hintmask_showing", 0));
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            AodContinueUsingWhenFoldedObserver.Companion companion = AodContinueUsingWhenFoldedObserver.Companion;
            Log.d("SystemUi--Aod", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("ContinueUsingAppsWhenFolded changed to: ", companion.getContinueUsingAppsWhenFolded(), companion.getHintState(), ", HintMaskWhenFolded changed to: ", "AodContinueUsingWhenFoldedObserver-->"));
        }
    }
}
