package com.oplus.systemui.aod.plugin;

import android.content.Context;
import android.text.TextUtils;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.pluginer.ForeignPackage;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AODPluginManager {
    public Class mAODManagerClass;
    public Object mAodManager;
    public ForeignPackage mForeignPackage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SingletonHelper {
        public static final AODPluginManager INSTANCE = new AODPluginManager();
    }

    public static AODPluginManager getInstance() {
        return SingletonHelper.INSTANCE;
    }

    public Object getAODManager() {
        Object obj = this.mAodManager;
        if (obj != null) {
            return obj;
        }
        try {
            this.mAodManager = this.mAODManagerClass.getConstructor(Context.class).newInstance(this.mForeignPackage.getContext());
        } catch (Exception e) {
            LogUtil.w(LogUtil.TAG_AOD, "AODPluginManager", "get AODManager wrong " + e.getMessage());
        }
        return this.mAodManager;
    }

    public Context getContext() {
        return this.mForeignPackage.getContext();
    }

    public final void initForeignPackage(Context context) {
        boolean z;
        if (TextUtils.isEmpty(KeyguardUtils.OPLUS_UIENGINE_UNLOCK_CHANGE_PKG) || TextUtils.isEmpty("com.oplus.aodimpl.AodManager")) {
            LogUtil.w(LogUtil.TAG_AOD, "AODPluginManager", "initForeignPackage, packageName or className is null, return false");
            return;
        }
        try {
            ForeignPackage foreignPackage = new ForeignPackage(context, KeyguardUtils.OPLUS_UIENGINE_UNLOCK_CHANGE_PKG);
            this.mForeignPackage = foreignPackage;
            foreignPackage.mForeignCtx.getClassLoader();
            this.mAODManagerClass = this.mForeignPackage.getContext().getClassLoader().loadClass("com.oplus.aodimpl.AodManager");
            z = true;
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_AOD, "AODPluginManager", "init foreignPackage wrong " + e.getMessage());
            z = false;
        }
        TaskbarDelegate$1$$ExternalSyntheticOutline0.m("init foreignPackage result ", LogUtil.TAG_AOD, "AODPluginManager", z);
    }
}
