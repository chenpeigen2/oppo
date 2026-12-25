package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SnapchatApp extends AbsQuickApp {
    public static final String CLASSNAME_SNAPCHAT = "com.snapchat.android.LandingPageActivity";
    public static final Companion Companion = new Companion();
    public static final String PACKAGE_NAME_SNAPCHAT = "com.snapchat.android";
    public static final String SYSTEMUI_PACKAGE_NAME = "com.android.systemui";
    public static final String TITLE_SNAPCHAT = "Snapchat";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SnapchatApp(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.AbsQuickApp
    public ItemInfo asItemInfo() {
        ItemInfo itemInfo = new ItemInfo(getViewType(), 0);
        itemInfo.setPackageName(getPkgName());
        itemInfo.setClassName(getClassName());
        String title = getTitle();
        if (!TextUtils.isEmpty(title)) {
            KeyguardUtils.Companion.getClass();
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                title = FileProvider$$ExternalSyntheticOutline0.m("\u200f", title);
            }
        }
        itemInfo.setTitle(title);
        itemInfo.setComponentName(getComponentName());
        itemInfo.setUserId(Process.myUserHandle().getIdentifier());
        itemInfo.setAppIcon(getAppIcon());
        itemInfo.setMayNotInstalled(true);
        return itemInfo;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.AbsQuickApp
    public Drawable getAppIcon() {
        if (getMContext() == null) {
            return null;
        }
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getUxIconDrawable("com.android.systemui", R.drawable.ic_snapchat, false);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.AbsQuickApp
    public String getClassName() {
        return CLASSNAME_SNAPCHAT;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.AbsQuickApp
    public ComponentName getComponentName() {
        return new ComponentName(PACKAGE_NAME_SNAPCHAT, CLASSNAME_SNAPCHAT);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.AbsQuickApp
    public String getPkgName() {
        return PACKAGE_NAME_SNAPCHAT;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.AbsQuickApp
    public String getTitle() {
        return TITLE_SNAPCHAT;
    }
}
