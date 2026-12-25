package com.oplus.systemui.keyguard.helper;

import android.content.Context;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScreenResolutionHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScreenResolutionHelper";
    private static volatile ScreenResolutionHelper instance;
    private final Context context;
    public int stableScreenWidth = -1;
    public int baseScreenWidth = -1;
    public int baseScreenHeight = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScreenResolutionHelper getInstance(Context context) {
            ScreenResolutionHelper screenResolutionHelper;
            ScreenResolutionHelper screenResolutionHelper2 = ScreenResolutionHelper.instance;
            if (screenResolutionHelper2 != null) {
                return screenResolutionHelper2;
            }
            synchronized (ScreenResolutionHelper.class) {
                screenResolutionHelper = ScreenResolutionHelper.instance;
                if (screenResolutionHelper == null) {
                    screenResolutionHelper = new ScreenResolutionHelper(context);
                    ScreenResolutionHelper.instance = screenResolutionHelper;
                }
            }
            return screenResolutionHelper;
        }
    }

    public ScreenResolutionHelper(Context context) {
        this.context = context;
    }

    public final int getBaseDisplayHeight() {
        return ScreenSizeHelper.Companion.getInstance(this.context).getBaseDisplayHeightSize();
    }

    public final int getBaseDisplayWidth() {
        return ScreenSizeHelper.Companion.getInstance(this.context).getBaseDisplayWidthSize();
    }

    public final float getDisplayChangeProportion() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportResolutionSwitch() && !KeyguardFeatureOption.isScreenResolutionSwitchSupport()) {
            return 1.0f;
        }
        if (this.baseScreenWidth == -1) {
            ScreenSizeHelper companion = ScreenSizeHelper.Companion.getInstance(this.context);
            companion.getClass();
            companion.getBaseDisplaySizePoint();
            this.baseScreenWidth = getBaseDisplayWidth();
            this.baseScreenHeight = getBaseDisplayHeight();
        }
        if (this.stableScreenWidth == -1) {
            ScreenSizeHelper companion2 = ScreenSizeHelper.Companion.getInstance(this.context);
            companion2.getClass();
            companion2.updateStableDisplaySize(this.context);
            this.stableScreenWidth = getStableDisplayWidth();
            getStableDisplayHeight();
        }
        return this.baseScreenWidth / this.stableScreenWidth;
    }

    public final int getStableDisplayHeight() {
        return ScreenSizeHelper.Companion.getInstance(this.context).getStableDisplayHeightSize(this.context);
    }

    public final int getStableDisplayWidth() {
        return ScreenSizeHelper.Companion.getInstance(this.context).getStableDisplayWidthSize(this.context);
    }

    public final void updateDisplaySize() {
        ScreenSizeHelper.Companion companion = ScreenSizeHelper.Companion;
        ScreenSizeHelper companion2 = companion.getInstance(this.context);
        companion2.getClass();
        companion2.getBaseDisplaySizePoint();
        this.baseScreenWidth = getBaseDisplayWidth();
        this.baseScreenHeight = getBaseDisplayHeight();
        ScreenSizeHelper companion3 = companion.getInstance(this.context);
        companion3.getClass();
        companion3.updateStableDisplaySize(this.context);
        this.stableScreenWidth = getStableDisplayWidth();
        int stableDisplayHeight = getStableDisplayHeight();
        int i = this.baseScreenWidth;
        int i2 = this.baseScreenHeight;
        int i3 = this.stableScreenWidth;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateDisplaySize, baseScreenWidth=", i, i2, ", baseScreenHeight=", ", stableScreenWidth=");
        sbM.append(i3);
        sbM.append(", stableScreenHeight=");
        sbM.append(stableDisplayHeight);
        KgdLogUtil.i(TAG, sbM.toString());
    }
}
