package com.android.wm.shell.transition;

import com.google.android.collect.Sets;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusPhoneQuickAffordanceConfig;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TransitionConstants {
    public static final String KEY_PACKAGE_NAME = "package_name";
    public static final Set<String> SYSTEM_APPS = Sets.newHashSet(new String[]{"com.android.launcher", "com.android.systemui", "com.android.incallui", FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS, "com.android.settings.intelligence", "com.android.browser", OplusKeyguardSimInputViewController.PHONE_PKGNAME, OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME, "com.android.calculator2", "com.android.calendar", OplusPhoneQuickAffordanceConfig.PKG_PHONE, "com.android.mms", "com.android.stk", "com.android.packageinstaller", "com.android.permissioncontroller", "com.finshell.wallet", "com.redteamobile.roaming", "com.android.nfc", "com.market.heydemo"});
    public static final String[] SYSTEM_APP_PREFIXES = {OplusWallpaperAnimControllerImpl.OPLUS_PKG_NAME_PREFIX, "com.oppo.", "com.heytap.", "com.nearme.", "com.coloros", "net.oneplus.", "com.oneplus."};
    public static final Set<String> ADJUST_ANIM_SYSTEM_APPS = Sets.newHashSet(new String[]{"com.android.incallui", "com.oplus.ocar", "com.coloros.weather2"});
    public static final Set<String> SKIP_CUMSTOM_ANIM_LIST = Sets.newHashSet();
    public static final Set<String> SKIP_OPLUS_ANIM_LIST = Sets.newHashSet(new String[]{"com.kwai.videoeditor", "com.adidas.app", "com.whatsapp.w4b", "com.whatsapp", "com.kwai.bulldog"});
}
