package com.oplus.systemui.utils;

import android.content.Context;
import android.util.Log;
import com.android.systemui.OplusUtilsEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusUtilsExImpl extends OplusUtilsEx {
    private final Context context;
    public boolean isOplusLogic;

    public OplusUtilsExImpl(Context context) {
        super(context);
        this.context = context;
        this.isOplusLogic = true;
    }

    @Override // com.android.systemui.OplusUtilsEx
    public final boolean isOplusLogic() {
        return this.isOplusLogic;
    }

    public void setOplusLogic(boolean z) {
        this.isOplusLogic = z;
    }

    @Override // com.android.systemui.OplusUtilsEx
    public final boolean useMediaResumption() {
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            return false;
        }
        Log.d("SystemUi--Common", "Media-->useMediaResumption  false");
        return false;
    }
}
