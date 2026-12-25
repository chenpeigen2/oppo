package com.oplus.systemui.navigationbar.gesture.otherbusiness;

import android.content.Context;
import com.oplus.systemui.navigationbar.ocrscreen.OplusOcrScreenBusiness;
import com.oplus.systemui.navigationbar.utils.OcrScreenCompatVersion;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OtherBusinessManager {
    private IOtherBusiness business;
    private final Context context;

    public OtherBusinessManager(Context context) {
        this.context = context;
    }

    public final IOtherBusiness createBusinessInstance() {
        OcrScreenCompatVersion.INSTANCE.getClass();
        return (OcrScreenCompatVersion.isMetaDataSupport && OplusNavBarUtils.isSupportOcrScreen()) ? new OplusOcrScreenBusiness(this.context) : new SpeedChassistMainBusiness(this.context);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void initOtherBusinessManager() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            return;
        }
        IOtherBusiness iOtherBusinessCreateBusinessInstance = createBusinessInstance();
        this.business = iOtherBusinessCreateBusinessInstance;
        iOtherBusinessCreateBusinessInstance.init();
        if (OplusNavBarUtils.isSupportOcrScreen()) {
            OtherBusinessManager$setupMetaDataListener$1 otherBusinessManager$setupMetaDataListener$1 = new OtherBusinessManager$setupMetaDataListener$1();
            otherBusinessManager$setupMetaDataListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            OcrScreenCompatVersion.INSTANCE.addMetaDataChangeListener(otherBusinessManager$setupMetaDataListener$1);
        }
    }
}
