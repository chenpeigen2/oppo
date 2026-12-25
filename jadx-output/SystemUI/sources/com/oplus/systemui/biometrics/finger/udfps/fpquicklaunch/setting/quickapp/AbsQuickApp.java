package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AbsQuickApp {
    private Context mContext;
    private final String mTag = getClass().getSimpleName();

    public AbsQuickApp(Context context) {
        this.mContext = context;
    }

    public ItemInfo asItemInfo() {
        if (!TextUtils.isEmpty(getPkgName())) {
            FpQLHelper.Companion companion = FpQLHelper.Companion;
            Context context = this.mContext;
            context.getClass();
            if (!companion.getInstance(context).isAppUnavailable(getPkgName(), getClassName(), false, 0) && this.mContext != null) {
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
                itemInfo.setViewAction(0);
                Context context2 = this.mContext;
                if (context2 != null) {
                    itemInfo.setUserId(context2.getUserId());
                }
                itemInfo.setAppIcon(getAppIcon());
                itemInfo.setIntent(getHandleStartIntent());
                return itemInfo;
            }
        }
        String str = this.mTag;
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
            return null;
        }
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
        sbM16m.append("asItemInfo is not Available, pkg=" + getPkgName());
        Log.d("SystemUi--Keyguard", sbM16m.toString());
        return null;
    }

    public Drawable getAppIcon() {
        return null;
    }

    public String getClassName() {
        return null;
    }

    public ComponentName getComponentName() {
        return null;
    }

    public Intent getHandleStartIntent() {
        return new Intent();
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final String getMTag() {
        return this.mTag;
    }

    public String getPkgName() {
        return null;
    }

    public String getTitle() {
        return null;
    }

    public int getViewType() {
        return 1;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }
}
