package com.oplus.systemui.qs.helper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSFontHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSFontHelper";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile OplusQSFontHelper sInstance;
    private final Context mContext;
    private final float[] mFontScaleSizes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusQSFontHelper getInstance(Context context) {
            OplusQSFontHelper oplusQSFontHelper;
            OplusQSFontHelper oplusQSFontHelper2 = OplusQSFontHelper.sInstance;
            if (oplusQSFontHelper2 != null) {
                return oplusQSFontHelper2;
            }
            synchronized (OplusQSFontHelper.class) {
                oplusQSFontHelper = OplusQSFontHelper.sInstance;
                if (oplusQSFontHelper == null) {
                    oplusQSFontHelper = new OplusQSFontHelper(context);
                    OplusQSFontHelper.sInstance = oplusQSFontHelper;
                }
            }
            return oplusQSFontHelper;
        }
    }

    public OplusQSFontHelper(Context context) throws Resources.NotFoundException {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        float[] fArr = null;
        if (applicationContext == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusQSFontHelper-->mContext is null");
            }
            this.mFontScaleSizes = null;
            return;
        }
        String[] stringArray = applicationContext.getResources().getStringArray(R.array.font_size_entry);
        if (stringArray.length != 0) {
            fArr = new float[stringArray.length];
            int length = stringArray.length;
            for (int i = 0; i < length; i++) {
                try {
                    fArr[i] = Float.parseFloat(stringArray[i]);
                } catch (Exception unused) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "OplusQSFontHelper-->parse font size float exception");
                    }
                }
            }
        }
        this.mFontScaleSizes = fArr;
    }

    public static final OplusQSFontHelper getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final float getAdapterTextSizeSp(int i) {
        float[] fArr;
        int[] intArray;
        if (this.mContext != null && (fArr = this.mFontScaleSizes) != null) {
            float f = Resources.getSystem().getConfiguration().fontScale;
            int i2 = 0;
            float fAbs = Math.abs(fArr[0] - f);
            int length = fArr.length;
            for (int i3 = 1; i3 < length; i3++) {
                float fAbs2 = Math.abs(fArr[i3] - f);
                if (fAbs2 <= fAbs) {
                    i2 = i3;
                    fAbs = fAbs2;
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("fontScale: ", f, "OplusQSFontHelper-->", "SystemUi--QuickSettings");
            }
            Context context = this.mContext;
            switch (i) {
                case 0:
                    intArray = context.getResources().getIntArray(R.array.qs_footer_date);
                    break;
                case 1:
                    intArray = context.getResources().getIntArray(R.array.qs_footer_carrier);
                    break;
                case 2:
                    intArray = context.getResources().getIntArray(R.array.qs_oplus_clock_size);
                    break;
                case 3:
                    intArray = context.getResources().getIntArray(R.array.qs_oplus_weather_size);
                    break;
                case 4:
                    intArray = context.getResources().getIntArray(R.array.qs_oplus_security_size);
                    break;
                case 5:
                    intArray = context.getResources().getIntArray(R.array.qs_oplus_date_size);
                    break;
                case 6:
                    intArray = context.getResources().getIntArray(R.array.qs_hl_tile_text_size);
                    break;
                case 7:
                    intArray = context.getResources().getIntArray(R.array.toast_text_size);
                    break;
                default:
                    intArray = context.getResources().getIntArray(R.array.qs_default);
                    break;
            }
            f = intArray.length > i2 ? intArray[i2] : 12.0f;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusQSFontHelper-->".concat("type: " + i + " fontSize: " + f));
            }
        }
        return f;
    }
}
