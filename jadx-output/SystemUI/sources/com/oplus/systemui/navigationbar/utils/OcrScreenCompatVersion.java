package com.oplus.systemui.navigationbar.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.util.Log;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OcrScreenCompatVersion {
    private static final String KEY_OCR_SCREEN_METADATA = "com.direct.home_navigation.enable";
    private static final String PACKAGENAME_DIRECT = "com.coloros.colordirectservice";
    private static final String TAG = "OcrScreenCompatVersion";
    public static boolean isLastMetaDataSupport;
    public static boolean isMetaDataSupport;
    public static final OcrScreenCompatVersion INSTANCE = new OcrScreenCompatVersion();
    private static final Lazy changeListeners$delegate = LazyKt__LazyJVMKt.lazy(new OcrScreenCompatVersion$$ExternalSyntheticLambda0());
    private static final OcrScreenCompatVersion$appChangeReceiver$1 appChangeReceiver = new OcrScreenCompatVersion$appChangeReceiver$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IMetaDataChange {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CopyOnWriteArraySet<IMetaDataChange> getChangeListeners() {
        return (CopyOnWriteArraySet) changeListeners$delegate.getValue();
    }

    public static boolean getOcrScreenMetaDataEnable(Context context) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(PACKAGENAME_DIRECT, 128);
            boolean z = (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? false : bundle.getBoolean(KEY_OCR_SCREEN_METADATA, false);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "OcrScreenCompatVersion-->".concat("getOcrScreenEnable isSupport " + z));
            }
            return z;
        } catch (Throwable th) {
            if (ApplicationUtil$$ExternalSyntheticOutline0.m(th) != null) {
                LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, "failed to get ocrScreen metadata", null, 8);
            }
            return false;
        }
    }

    public final void addMetaDataChangeListener(IMetaDataChange iMetaDataChange) {
        if (getChangeListeners().contains(iMetaDataChange)) {
            return;
        }
        getChangeListeners().add(iMetaDataChange);
    }

    public final void init(Context context) {
        boolean ocrScreenMetaDataEnable = getOcrScreenMetaDataEnable(context);
        isMetaDataSupport = ocrScreenMetaDataEnable;
        isLastMetaDataSupport = ocrScreenMetaDataEnable;
        if (OplusNavBarUtils.isSupportOcrScreen()) {
            OpUtils.addListener(appChangeReceiver);
        }
    }

    public final void removeMetaDataChangeListener(IMetaDataChange iMetaDataChange) {
        if (getChangeListeners().contains(iMetaDataChange)) {
            getChangeListeners().remove(iMetaDataChange);
        }
    }

    public final void setMetaDataSupport(boolean z) {
        isMetaDataSupport = z;
    }
}
