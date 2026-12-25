package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AbsQuickFunction {
    public final String TAG = getClass().getSimpleName();
    private Context mContext;

    public AbsQuickFunction(Context context) {
        this.mContext = context;
    }

    public final ItemInfo asItemInfo() {
        if (!TextUtils.isEmpty(getQFPkgName())) {
            FpQLHelper.Companion companion = FpQLHelper.Companion;
            Context context = this.mContext;
            context.getClass();
            if (!companion.getInstance(context).isAppUnavailable(getQFPkgName(), getQFClassName(), false, 0)) {
                if ((this.mContext == null ? false : !r0.getPackageManager().queryIntentActivities(getHandleStartIntent(), PackageManager.ResolveInfoFlags.of(0L)).isEmpty()) || Intrinsics.areEqual(getQFPkgName(), "com.coloros.ocrscanner")) {
                    ItemInfo itemInfo = new ItemInfo(getQKViewType(), 0);
                    itemInfo.setPackageName(getQFPkgName());
                    itemInfo.setClassName(getQFClassName());
                    String qFTitle = getQFTitle();
                    if (!TextUtils.isEmpty(qFTitle)) {
                        KeyguardUtils.Companion.getClass();
                        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                            qFTitle = FileProvider$$ExternalSyntheticOutline0.m("\u200f", qFTitle);
                        }
                    }
                    itemInfo.setTitle(qFTitle);
                    itemInfo.setComponentName(getQFComponentName());
                    itemInfo.setViewAction(0);
                    Context context2 = this.mContext;
                    context2.getClass();
                    itemInfo.setUserId(context2.getUserId());
                    itemInfo.setAppIcon(getQFIcon());
                    itemInfo.setShortcutIcon(getQkFAppIcon());
                    itemInfo.setIntent(getHandleStartIntent());
                    return itemInfo;
                }
            }
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
            return null;
        }
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(this.TAG, LogUtil.SEPARATOR);
        sbM16m.append("asItemInfo is not Available, pkg=" + getQFPkgName());
        Log.d("SystemUi--Keyguard", sbM16m.toString());
        return null;
    }

    public Intent getHandleStartIntent() {
        return new Intent();
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public String getQFClassName() {
        return null;
    }

    public ComponentName getQFComponentName() {
        return null;
    }

    public Drawable getQFIcon() {
        return null;
    }

    public String getQFPkgName() {
        return null;
    }

    public String getQFTitle() {
        return null;
    }

    public int getQKViewType() {
        return 3;
    }

    public Drawable getQkFAppIcon() {
        return null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }
}
