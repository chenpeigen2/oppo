package com.oplus.systemui.navigationbar.eximpl;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.navigationbar.NavigationBarGestureGearEx;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.observer.NavGestureProcessObserver;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavigationBarGestureGearExImpl extends NavigationBarGestureGearEx {
    public static final Companion Companion = new Companion();
    private static final int[] DEFAULT_GESTURE_SIDE_WIDTH = {12, 19, 24, 32, 40};
    private static final int[] DEFAULT_GESTURE_SIDE_WIDTH_GEAR = {2, 2, 2, 2};
    private static final String DEFAULT_GESTURE_SIDE_WIDTH_GEAR_STR = "2,2,2,2";
    public static final String NAV_PROGRESS_DIRECTION_IN_LEFT = "inLeft";
    public static final String NAV_PROGRESS_DIRECTION_IN_RIGHT = "inRight";
    public static final String NAV_PROGRESS_DIRECTION_OUT_LEFT = "outLeft";
    public static final String NAV_PROGRESS_DIRECTION_OUT_RIGHT = "outRight";
    private static final String NAV_PROGRESS_GESTURE_GEAR_DEFAULT_VALUE = "12,19,24,32,40";
    private static final String OPLUS_NAV_BAR_GESTURE_GEAR = "oplus_nav_bar_gesture_gear";
    private static final String OPLUS_NAV_BAR_GESTURE_GEAR_VALUE = "oplus_nav_bar_gesture_gear_value";
    private static final String SEPARATE = ",";
    private static final String TAG = "NavigationBarGestureGearExImpl";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        private static /* synthetic */ void getDEFAULT_GESTURE_SIDE_WIDTH$annotations() {
        }

        private static /* synthetic */ void getDEFAULT_GESTURE_SIDE_WIDTH_GEAR$annotations() {
        }
    }

    public NavigationBarGestureGearExImpl(Context context) {
        super(context);
        this.context = context;
    }

    public static boolean gearIsLegal(String str) throws NumberFormatException {
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
        if (listSplit$default.size() == 4) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                try {
                    int i = Integer.parseInt((String) it.next());
                    if (i < 0 || i >= 5) {
                    }
                } catch (NumberFormatException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] getNavGestureProgressValueArray(android.content.Context r14, java.lang.String r15) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.eximpl.NavigationBarGestureGearExImpl.getNavGestureProgressValueArray(android.content.Context, java.lang.String):int[]");
    }

    public static int[] parseGearStr(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArr = (String[]) StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6).toArray(new String[0]);
        int[] iArr = new int[4];
        if (strArr.length != 4) {
            return null;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            try {
                int i2 = Integer.parseInt(strArr[i]);
                if (i2 >= 0 && i2 < 5) {
                    iArr[i] = i2;
                }
                return null;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return iArr;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureGearEx
    public String getNavGestureGear() throws Resources.NotFoundException {
        String string;
        String navGestureProgressGearUserState = NavBarSettingsValueProxy.Companion.getNavGestureProgressGearUserState(this.context);
        if (navGestureProgressGearUserState != null && gearIsLegal(navGestureProgressGearUserState)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                KeyguardSettingProvider$$ExternalSyntheticOutline0.m("userGear =  ", navGestureProgressGearUserState, "NavigationBarGestureGearExImpl-->", "SystemUi--NavBar");
            }
            return navGestureProgressGearUserState;
        }
        Context context = this.context;
        try {
            string = context.getResources().getString(context.getResources().getIdentifier(OPLUS_NAV_BAR_GESTURE_GEAR, "string", "oplus"));
        } catch (Resources.NotFoundException unused) {
            string = DEFAULT_GESTURE_SIDE_WIDTH_GEAR_STR;
        }
        string.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            KeyguardSettingProvider$$ExternalSyntheticOutline0.m("strFromConfig =  ", string, "NavigationBarGestureGearExImpl-->", "SystemUi--NavBar");
        }
        if (gearIsLegal(string)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                KeyguardSettingProvider$$ExternalSyntheticOutline0.m("config Str =  ", string, "NavigationBarGestureGearExImpl-->", "SystemUi--NavBar");
            }
            return string;
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            return DEFAULT_GESTURE_SIDE_WIDTH_GEAR_STR;
        }
        Log.d("SystemUi--NavBar", "NavigationBarGestureGearExImpl-->default Str =  2,2,2,2");
        return DEFAULT_GESTURE_SIDE_WIDTH_GEAR_STR;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureGearEx
    public int getNavGestureLeftGearValue() throws NumberFormatException {
        int[] gearStr = parseGearStr(NavGestureProcessObserver.Companion.getInstance().getNavGestureProgressState());
        if (gearStr == null) {
            gearStr = DEFAULT_GESTURE_SIDE_WIDTH_GEAR;
        }
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isFoldDevice() && DeviceUtil.shouldUseLargeFoldConfig(this.context.getResources())) ? getNavGestureProgressValueArray(this.context, NAV_PROGRESS_DIRECTION_IN_LEFT)[gearStr[2]] : getNavGestureProgressValueArray(this.context, NAV_PROGRESS_DIRECTION_OUT_LEFT)[gearStr[0]];
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureGearEx
    public int getNavGestureRightGearValue() throws NumberFormatException {
        int[] gearStr = parseGearStr(NavGestureProcessObserver.Companion.getInstance().getNavGestureProgressState());
        if (gearStr == null) {
            gearStr = DEFAULT_GESTURE_SIDE_WIDTH_GEAR;
        }
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isFoldDevice() && DeviceUtil.shouldUseLargeFoldConfig(this.context.getResources())) ? getNavGestureProgressValueArray(this.context, NAV_PROGRESS_DIRECTION_IN_RIGHT)[gearStr[3]] : getNavGestureProgressValueArray(this.context, NAV_PROGRESS_DIRECTION_OUT_RIGHT)[gearStr[1]];
    }
}
