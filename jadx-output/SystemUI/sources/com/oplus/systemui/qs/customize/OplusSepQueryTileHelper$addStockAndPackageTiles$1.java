package com.oplus.systemui.qs.customize;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.OplusPackageManager;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.qs.external.CustomTile;
import com.oplus.systemui.qs.customize.OplusSepQueryTileHelper;
import com.oplus.systemui.qs.external.OplusCustomTileStub;
import com.oplus.systemui.qs.helper.QSTileHostHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSepQueryTileHelper$addStockAndPackageTiles$1 implements Runnable {
    public /* synthetic */ OplusSepQueryTileHelper this$0;

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        List<ResolveInfo> listQueryIntentServicesAsUser;
        Icon iconCreateWithResource;
        Object objM10817constructorimpl;
        Drawable drawableCompoundBitmap;
        Object objM10817constructorimpl2;
        Object objM10817constructorimpl3;
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", "addStockAndPackageTiles bg start ", null, 8);
        PackageManager packageManager = this.this$0.context.getPackageManager();
        OplusPackageManager oplusPackageManager = new OplusPackageManager(this.this$0.context);
        FeatureOption.INSTANCE.getClass();
        int i = 0;
        if (FeatureOption.isSupportAppFrozen()) {
            listQueryIntentServicesAsUser = packageManager.queryIntentServicesAsUser(new Intent("android.service.quicksettings.action.QS_TILE"), 1073741824, this.this$0.userTracker.getUserId());
            listQueryIntentServicesAsUser.getClass();
        } else {
            listQueryIntentServicesAsUser = packageManager.queryIntentServicesAsUser(new Intent("android.service.quicksettings.action.QS_TILE"), 0, this.this$0.userTracker.getUserId());
            listQueryIntentServicesAsUser.getClass();
        }
        for (ResolveInfo resolveInfo : listQueryIntentServicesAsUser) {
            String str = resolveInfo.serviceInfo.packageName;
            OplusSepQueryTileHelper.Companion companion = OplusSepQueryTileHelper.Companion;
            Context context = this.this$0.context;
            str.getClass();
            companion.getClass();
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isSupportAppFrozen()) {
                int userId = context.getUserId();
                try {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(Integer.valueOf(oplusPackageManager.getOplusFreezePackageState(str, userId)));
                } catch (Throwable th) {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.w$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", FileProvider$$ExternalSyntheticOutline0.m("getOplusFreezePackageState has exception: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
                }
                Integer numValueOf = Integer.valueOf(i);
                if (objM10817constructorimpl2 instanceof Result.Failure) {
                    objM10817constructorimpl2 = numValueOf;
                }
                if (((Number) objM10817constructorimpl2).intValue() == 2) {
                    LogUtil.i$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", "unfreeze Package:".concat(str), null, 8);
                    try {
                        objM10817constructorimpl3 = Result.m10817constructorimpl(Integer.valueOf(oplusPackageManager.oplusUnFreezePackage(str, userId, 1, 0, context.getPackageName())));
                    } catch (Throwable th2) {
                        objM10817constructorimpl3 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl3);
                    if (thM10818exceptionOrNullimpl2 != null) {
                        LogUtil.w$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", FileProvider$$ExternalSyntheticOutline0.m("oplusUnFreezePackage has exception: ", thM10818exceptionOrNullimpl2.getMessage()), null, 8);
                    }
                }
            }
            ComponentName componentName = new ComponentName(str, resolveInfo.serviceInfo.name);
            boolean zIsComponentAvailable = QSTileHostHelper.isComponentAvailable(this.this$0.context, componentName);
            String spec = CustomTile.toSpec(componentName);
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Query Spec ====", spec, ", system=", resolveInfo.system, " componentAvailable: ");
            sbM.append(zIsComponentAvailable);
            LogUtil.i$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", sbM.toString(), null, 8);
            if (!OplusSepQueryTileHelper.access$shouldSkipTile(this.this$0, resolveInfo.serviceInfo, componentName, spec)) {
                Context context2 = this.this$0.context;
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                String str2 = serviceInfo.packageName;
                int i2 = serviceInfo.icon;
                if (i2 != 0) {
                    iconCreateWithResource = Icon.createWithResource(str2, i2);
                    iconCreateWithResource.getClass();
                } else {
                    iconCreateWithResource = Icon.createWithResource(str2, serviceInfo.applicationInfo.icon);
                    iconCreateWithResource.getClass();
                }
                try {
                    objM10817constructorimpl = Result.m10817constructorimpl(iconCreateWithResource.loadDrawable(context2));
                } catch (Throwable th3) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                    LogUtil.w$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", "failed to load drawable", null, 8);
                }
                if (objM10817constructorimpl instanceof Result.Failure) {
                    objM10817constructorimpl = null;
                }
                Drawable drawable = (Drawable) objM10817constructorimpl;
                if (drawable == null) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "OplusSepQueryTileHelper-->".concat("icon is null, info = " + resolveInfo.serviceInfo));
                    }
                    drawableCompoundBitmap = null;
                } else {
                    OplusCustomTileStub oplusCustomTileStub = OplusCustomTileStub.INSTANCE;
                    int customTileIconSize = oplusCustomTileStub.getCustomTileIconSize(context2, resolveInfo.serviceInfo.getComponentName());
                    drawableCompoundBitmap = oplusCustomTileStub.compoundBitmap(drawable, customTileIconSize, customTileIconSize, oplusCustomTileStub.getCustomTileIconRealSize(context2), null, null);
                }
                if (drawableCompoundBitmap != null) {
                    drawableCompoundBitmap.setTint(this.this$0.context.getResources().getColor(R.color.status_bar_qs_tile_icon_color_inactive, null));
                    CharSequence charSequenceLoadLabel = resolveInfo.serviceInfo.applicationInfo.loadLabel(packageManager);
                    CharSequence charSequenceLoadLabel2 = resolveInfo.serviceInfo.loadLabel(packageManager);
                    OplusSepQueryTileHelper oplusSepQueryTileHelper = this.this$0;
                    String string = charSequenceLoadLabel2.toString();
                    if (string == null) {
                        string = "null";
                    }
                    OplusSepQueryTileHelper.access$createStateAndAddTile(oplusSepQueryTileHelper, spec, drawableCompoundBitmap, string, charSequenceLoadLabel, resolveInfo.system);
                }
            }
            i = 0;
        }
        OplusSepQueryTileHelper.access$notifyTilesChanged(this.this$0);
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSepQueryTileHelper", "addStockAndPackageTiles bg end ", null, 8);
    }
}
