package com.oplus.systemui.qs.base.util;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSFontHelper {
    public static volatile OplusQSFontHelper sInstance;
    public Context mContext;
    public float[] mFontScaleSizes;

    private float[] getFontScaleSize() throws Resources.NotFoundException {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.font_size_entry);
        if (stringArray.length <= 0) {
            return null;
        }
        float[] fArr = new float[stringArray.length];
        for (int i = 0; i != stringArray.length; i++) {
            try {
                fArr[i] = Float.parseFloat(stringArray[i]);
            } catch (Exception unused) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusQSFontHelper", "parse font size float exception");
                }
            }
        }
        return fArr;
    }

    public static OplusQSFontHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (OplusQSFontHelper.class) {
                try {
                    if (sInstance == null) {
                        OplusQSFontHelper oplusQSFontHelper = new OplusQSFontHelper();
                        Context applicationContext = context.getApplicationContext();
                        oplusQSFontHelper.mContext = applicationContext;
                        if (applicationContext != null) {
                            oplusQSFontHelper.mFontScaleSizes = oplusQSFontHelper.getFontScaleSize();
                        } else if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_QS, "OplusQSFontHelper", "mContext is null");
                        }
                        sInstance = oplusQSFontHelper;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }
}
