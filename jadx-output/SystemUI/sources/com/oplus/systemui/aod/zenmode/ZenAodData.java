package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenAodData {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ZenAodData";
    private static volatile ZenAodData sInstance;
    public final int aodTopRegionFive;
    public final int aodTopRegionFour;
    public final int aodTopRegionOne;
    public final int aodTopRegionThree;
    public final int aodTopRegionTwo;
    public final int aodTopRegionZero;
    private final Context mContext;
    public boolean mIsZenAodInShow;
    public final int mTopOffset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ZenAodData getInstance(Context context) {
            if (ZenAodData.sInstance == null) {
                synchronized (ZenAodData.class) {
                    if (ZenAodData.sInstance == null) {
                        ZenAodData.sInstance = new ZenAodData(context);
                    }
                }
            }
            return ZenAodData.sInstance;
        }
    }

    public ZenAodData(Context context) throws Resources.NotFoundException {
        int i = 100;
        this.aodTopRegionZero = 100;
        this.aodTopRegionOne = 200;
        this.aodTopRegionTwo = 300;
        this.aodTopRegionThree = 400;
        this.aodTopRegionFour = 500;
        int iDip2pixel = 600;
        this.aodTopRegionFive = 600;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        this.mContext = applicationContext;
        if (applicationContext != null) {
            WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                KeyguardService$$ExternalSyntheticOutline0.m(iMax, "initAodRegion : screenHeight is ", "ZenAodData-->", "SystemUi--Aod");
            }
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isSupportMotorHardware()) {
                int dimensionPixelSize = applicationContext.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_height);
                int statusBarHeight = SystemBarUtils.getStatusBarHeight(applicationContext);
                this.mTopOffset = dimensionPixelSize + statusBarHeight;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MobileInputLogger$$ExternalSyntheticOutline0.m(this.mTopOffset, "ZenAodData-->", "SystemUi--Aod", FloatList$$ExternalSyntheticOutline0.m("mLockIconHeight-->", dimensionPixelSize, statusBarHeight, " mStatusBarHeight-->", " mTopOffset-->"));
                }
            }
            String str = SystemProperties.get("ro.oplus.lcd.display.screen.underlightsensor.region");
            if (!TextUtils.isEmpty(str) && str.length() >= 2) {
                i = Integer.parseInt(((String[]) StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6).toArray(new String[0]))[3]) + 70;
            }
            int i2 = this.mTopOffset;
            i = i < i2 ? i2 : i;
            int iRoundToInt = SystemProperties.getInt("persist.vendor.fingerprint.optical.iconsize", 0);
            int iRoundToInt2 = SystemProperties.getInt("persist.vendor.fingerprint.optical.iconlocation", 0);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("initZenAodRegion ", iRoundToInt, iRoundToInt2, " ", "ZenAodData-->"));
            }
            if (iRoundToInt != 0 || iRoundToInt2 != 0) {
                ScreenSizeHelper.Companion companion = ScreenSizeHelper.Companion;
                int baseDisplayWidthSize = companion.getInstance(applicationContext).getBaseDisplayWidthSize();
                int stableDisplayWidthSize = companion.getInstance(applicationContext).getStableDisplayWidthSize(applicationContext);
                if (baseDisplayWidthSize > 0 && stableDisplayWidthSize > 0) {
                    float f = stableDisplayWidthSize;
                    iRoundToInt = MathKt.roundToInt((iRoundToInt * baseDisplayWidthSize) / f);
                    iRoundToInt2 = MathKt.roundToInt((iRoundToInt2 * baseDisplayWidthSize) / f);
                }
                iDip2pixel = ((iMax - (iRoundToInt / 2)) - iRoundToInt2) - ZenAodUtils.dip2pixel(applicationContext, 420.0f);
            }
            int i3 = (iDip2pixel - i) / 5;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", NotificationPanelViewController$$ExternalSyntheticOutline0.m(iDip2pixel, i3, " average-->", "ZenAodData-->", FloatList$$ExternalSyntheticOutline0.m("initZenAodRegion: mTopOffset-->", this.mTopOffset, i, " topRegion-->", " bottomRegion-->")));
            }
            this.aodTopRegionZero = i;
            int i4 = i + i3;
            this.aodTopRegionOne = i4;
            int i5 = i4 + i3;
            this.aodTopRegionTwo = i5;
            int i6 = i5 + i3;
            this.aodTopRegionThree = i6;
            this.aodTopRegionFour = i6 + i3;
            this.aodTopRegionFive = iDip2pixel;
        }
    }

    public static final ZenAodData getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final int getAodTopRegionFive() {
        return this.aodTopRegionFive;
    }

    public final int getAodTopRegionFour() {
        return this.aodTopRegionFour;
    }

    public final int getAodTopRegionOne() {
        return this.aodTopRegionOne;
    }

    public final int getAodTopRegionThree() {
        return this.aodTopRegionThree;
    }

    public final int getAodTopRegionTwo() {
        return this.aodTopRegionTwo;
    }

    public final int getAodTopRegionZero() {
        return this.aodTopRegionZero;
    }

    public final void setZenAodInShow(boolean z) {
        if (this.mIsZenAodInShow != z) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("setZenAodInShow: ", TAG, z);
        }
        this.mIsZenAodInShow = z;
    }
}
