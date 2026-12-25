package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.UserHandle;
import android.view.ContextThemeWrapper;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AodUtils {
    public static volatile Context sFixScaleContext;

    public static Context getContextInner(Context context, Configuration configuration) {
        Configuration configuration2 = new Configuration(configuration);
        configuration2.densityDpi = KeyguardUtils.Companion.getInitialDisplayDensity();
        configuration2.fontScale = 1.0f;
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration2);
        if (contextCreateConfigurationContext == null) {
            LogUtil.i(LogUtil.TAG_AOD, "AodUtils", "getContextInner, context is null");
            return context;
        }
        Resources resources = contextCreateConfigurationContext.getResources();
        if (resources == null) {
            LogUtil.i(LogUtil.TAG_AOD, "AodUtils", "getContextInner, resources is null");
            return contextCreateConfigurationContext;
        }
        resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
        return contextCreateConfigurationContext;
    }

    public static Context getFixContext(Context context) {
        if (sFixScaleContext == null) {
            synchronized (AodUtils.class) {
                try {
                    if (sFixScaleContext == null) {
                        sFixScaleContext = getContextInner(context, context.getResources().getConfiguration());
                    }
                } finally {
                }
            }
        }
        return sFixScaleContext;
    }

    public static Context getSubDisplayContext(Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.qs_theme);
        Configuration configuration = new Configuration(contextThemeWrapper.getResources().getConfiguration());
        configuration.densityDpi = 296;
        return contextThemeWrapper.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1).createConfigurationContext(configuration);
    }

    public static boolean isShowAodView() {
        OplusDozeServiceEx oplusDozeService = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService();
        if (oplusDozeService == null) {
            return false;
        }
        return oplusDozeService.isDozing();
    }
}
