package com.oplus.systemui.separate;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.notification.utlils.DeviceStateUtils;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ColumnWidthUtil {
    public static final ColumnWidthUtil INSTANCE = new ColumnWidthUtil();
    public static final String TAG = "ColumnWidthUtil";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ScreenType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScreenType[] $VALUES;
        public static final ScreenType LARGE;
        public static final ScreenType MIDDLE;
        public static final ScreenType SMALL;

        static {
            ScreenType screenType = new ScreenType(FlashlightLiveAlertCard.SIZE_SMALL, 0);
            SMALL = screenType;
            ScreenType screenType2 = new ScreenType("MIDDLE", 1);
            MIDDLE = screenType2;
            ScreenType screenType3 = new ScreenType("LARGE", 2);
            LARGE = screenType3;
            ScreenType[] screenTypeArr = {screenType, screenType2, screenType3};
            $VALUES = screenTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(screenTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ScreenType valueOf(String str) {
            return (ScreenType) Enum.valueOf(ScreenType.class, str);
        }

        public static ScreenType[] values() {
            return (ScreenType[]) $VALUES.clone();
        }
    }

    public static final int dp2px(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        int i = (int) ((f * f2) + 0.5f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "ColumnWidthUtil-->".concat("dp2px, scale: " + f2 + " px: " + i));
        }
        return i;
    }

    public static final int getPanelWidth(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.notification_panel_width);
        if (DeviceStateUtils.isPortraitInSmallScreen(context, !DeviceUtil.isLandscape(context)) || dimensionPixelSize == -1) {
            int i = context.getResources().getDisplayMetrics().widthPixels;
            int iPx2dp = px2dp(context, i);
            ScreenType screenType = getScreenType(iPx2dp);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("isPortraitInSmallScreen, screenWidth: ", i, iPx2dp, ", ,screenWidthDp: ", ", screenType: ");
                sbM.append(screenType);
                sbM.append(", dimenPanelWidth: ");
                sbM.append(dimensionPixelSize);
                Log.d("SystemUi--Notification", "ColumnWidthUtil-->".concat(sbM.toString()));
            }
            if (screenType == ScreenType.SMALL) {
                return i - (context.getResources().getDimensionPixelSize(R.dimen.quick_setting_container_horizontal_margin) << 1);
            }
        }
        return dimensionPixelSize - (context.getResources().getDimensionPixelSize(R.dimen.notification_side_paddings) << 1);
    }

    public static final ScreenType getScreenType(int i) {
        return i < 600 ? ScreenType.SMALL : i < 840 ? ScreenType.MIDDLE : ScreenType.LARGE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getTipMaxWidthPx(android.content.Context r7) {
        /*
            android.content.res.Resources r0 = r7.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            float r1 = (float) r0
            int r1 = px2dp(r7, r1)
            com.oplus.systemui.separate.ColumnWidthUtil$ScreenType r2 = getScreenType(r1)
            int r3 = r2.ordinal()
            r4 = 1082130432(0x40800000, float:4.0)
            r5 = 1090519040(0x41000000, float:8.0)
            r6 = 1
            if (r3 == 0) goto L2c
            if (r3 == r6) goto L27
            int r1 = r1 + (-184)
            float r1 = (float) r1
            r3 = 1094713344(0x41400000, float:12.0)
            float r1 = r1 / r3
            goto L30
        L27:
            int r1 = r1 + (-104)
            float r1 = (float) r1
            float r1 = r1 / r5
            goto L30
        L2c:
            int r1 = r1 + (-56)
            float r1 = (float) r1
            float r1 = r1 / r4
        L30:
            int r2 = r2.ordinal()
            r3 = 1103101952(0x41c00000, float:24.0)
            if (r2 == 0) goto L47
            if (r2 == r6) goto L3f
            float r5 = r5 * r1
            r0 = 1113587712(0x42600000, float:56.0)
            float r5 = r5 + r0
            goto L52
        L3f:
            com.oplus.systemui.separate.ColumnWidthUtil$ScreenType r0 = getScreenType(r0)
            com.oplus.systemui.separate.ColumnWidthUtil$ScreenType r2 = com.oplus.systemui.separate.ColumnWidthUtil.ScreenType.SMALL
            if (r0 != r2) goto L4b
        L47:
            float r4 = r4 * r1
            float r5 = r4 + r3
            goto L52
        L4b:
            r0 = 1086324736(0x40c00000, float:6.0)
            float r0 = r0 * r1
            r1 = 1109393408(0x42200000, float:40.0)
            float r5 = r0 + r1
        L52:
            int r7 = dp2px(r7, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.ColumnWidthUtil.getTipMaxWidthPx(android.content.Context):int");
    }

    public static final int px2dp(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        int i = (int) ((f / f2) + 0.5f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "ColumnWidthUtil-->".concat("px2dp, scale: " + f2 + " dp: " + i));
        }
        return i;
    }
}
