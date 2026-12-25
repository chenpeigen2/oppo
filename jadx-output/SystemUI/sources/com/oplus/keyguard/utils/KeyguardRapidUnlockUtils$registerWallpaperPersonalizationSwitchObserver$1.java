package com.oplus.keyguard.utils;

import android.content.Context;
import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1 implements Runnable {
    public /* synthetic */ Context $context;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardRapidUnlockUtils this$0;

    public /* synthetic */ KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                OplusAppSwitchConfig oplusAppSwitchConfig = new OplusAppSwitchConfig();
                oplusAppSwitchConfig.addAppConfig(1, CollectionsKt__CollectionsKt.arrayListOf("com.oplus.wallpapers.themes.edit.ThemeEditActivity", "com.oplus.wallpapers.personal.PersonalActivity"));
                boolean zRegisterAppSwitchObserver = OplusAppSwitchManager.getInstance().registerAppSwitchObserver(this.$context, this.this$0.wallpaperPersonalizationSwitchObserver, oplusAppSwitchConfig);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("register wallpaper personalization switch observer result:", "KeyguardRapidUnlockUtils-->", "SystemUi--Keyguard", zRegisterAppSwitchObserver);
                }
                if (!zRegisterAppSwitchObserver) {
                    KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.this$0;
                    if (keyguardRapidUnlockUtils.appSwitchRegisterRetryCount < 10) {
                        Runnable runnable = keyguardRapidUnlockUtils.appSwitchRegisterRunnable;
                        if (runnable != null) {
                            Handler.getMain().removeCallbacks(runnable);
                        }
                        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.this$0;
                        Context context = this.$context;
                        KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1 keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1 = new KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1(i);
                        keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1.this$0 = keyguardRapidUnlockUtils2;
                        keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1.$context = context;
                        VarHandle.storeStoreFence();
                        keyguardRapidUnlockUtils2.appSwitchRegisterRunnable = keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1;
                        Runnable runnable2 = this.this$0.appSwitchRegisterRunnable;
                        if (runnable2 != null) {
                            Handler.getMain().postDelayed(runnable2, 500L);
                            break;
                        }
                    }
                }
                break;
            default:
                this.this$0.appSwitchRegisterRetryCount++;
                OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(this.$context, this.this$0.wallpaperPersonalizationSwitchObserver);
                KeyguardRapidUnlockUtils keyguardRapidUnlockUtils3 = this.this$0;
                Context context2 = this.$context;
                KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1 keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$12 = new KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1(0);
                keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$12.$context = context2;
                keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$12.this$0 = keyguardRapidUnlockUtils3;
                VarHandle.storeStoreFence();
                ThreadUtils.postOnBackgroundThread(keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$12);
                break;
        }
    }
}
