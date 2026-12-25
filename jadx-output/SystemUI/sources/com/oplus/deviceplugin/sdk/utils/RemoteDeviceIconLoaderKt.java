package com.oplus.deviceplugin.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.oplus.deviceplugin.sdk.entity.DeviceType;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RemoteDeviceIconLoaderKt {
    private static final String MY_DEVICES_PACKAGE_NAME = "com.heytap.mydevices";
    private static final String TAG = "RemoteDeviceIconLoader";
    private static final LruCache<Long, Drawable.ConstantState> remoteIconCache = new LruCache<>(16);

    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[PHI: r15
  0x0072: PHI (r15v9 java.lang.Integer) = (r15v8 java.lang.Integer), (r15v16 java.lang.Integer) binds: [B:30:0x0070, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean bindRemoteDeviceIcon$default(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r8, com.oplus.deviceplugin.sdk.entity.PanelDevice r9, boolean r10, int r11, boolean r12, boolean r13, java.lang.Boolean r14, int r15) throws android.content.res.Resources.NotFoundException {
        /*
            r0 = r15 & 16
            r1 = 0
            if (r0 == 0) goto L6
            r13 = r1
        L6:
            r15 = r15 & 64
            r0 = 1
            if (r15 == 0) goto Ld
            r15 = r1
            goto Le
        Ld:
            r15 = r0
        Le:
            android.content.Context r2 = r8.getContext()
            android.graphics.drawable.Drawable r2 = loadMyDevicesDrawable(r2, r11, r14)
            if (r2 != 0) goto L21
            r8 = r9
            r9 = r10
            r10 = r11
            java.lang.String r11 = "local"
            logIconSource(r8, r9, r10, r11, r12, r13, r14)
            return r1
        L21:
            r7 = r11
            r11 = r8
            r8 = r9
            r9 = r10
            r10 = r7
            int r3 = r8.getDeviceState()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r4)
            r5 = 3
            r6 = 2
            if (r4 == 0) goto L36
            r1 = r0
            goto L43
        L36:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r4)
            if (r4 == 0) goto L40
            r1 = r6
            goto L43
        L40:
            if (r14 != 0) goto Lab
            r1 = r5
        L43:
            int r4 = r10 * 31
            int r4 = r4 + r1
            int r4 = r4 * 31
            int r4 = r4 + r3
            r1 = 0
            if (r15 == 0) goto L99
            int r15 = r8.getDeviceState()
            android.widget.ImageView r3 = r11.f
            r3.setColorFilter(r1)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r15 == r6) goto L67
            if (r15 == r5) goto L67
            java.lang.String r15 = "status_bar_qs_tile_icon_color_active"
            java.lang.Integer r15 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getSystemUIColor(r15, r3)
            r11.o = r15
            if (r15 == 0) goto L7d
            goto L72
        L67:
            java.lang.String r15 = "status_bar_qs_tile_icon_color_inactive"
            java.lang.Integer r15 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getSystemUIColor(r15, r3)
            r11.p = r15
            if (r15 == 0) goto L7d
        L72:
            int r15 = r15.intValue()
            android.widget.ImageView r3 = r11.f
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.setColorFilter(r15, r5)
        L7d:
            boolean r15 = r11.c()
            if (r15 == 0) goto L91
            com.oplus.deviceplugin.sdk.utils.PluginLog r15 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.String r3 = "BatteryCircularProgressLayout"
            java.lang.String r5 = "setDeviceIconDrawableTheme isDarkMode "
            r15.d(r3, r5)
            android.widget.ImageView r15 = r11.f
            r15.setColorFilter(r1)
        L91:
            android.widget.ImageView r15 = r11.f
            r15.setImageDrawable(r2)
            r11.g = r4
            goto La5
        L99:
            android.widget.ImageView r15 = r11.f
            r15.setColorFilter(r1)
            android.widget.ImageView r15 = r11.f
            r15.setImageDrawable(r2)
            r11.g = r4
        La5:
            java.lang.String r11 = "remote"
            logIconSource(r8, r9, r10, r11, r12, r13, r14)
            return r0
        Lab:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.utils.RemoteDeviceIconLoaderKt.bindRemoteDeviceIcon$default(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout, com.oplus.deviceplugin.sdk.entity.PanelDevice, boolean, int, boolean, boolean, java.lang.Boolean, int):boolean");
    }

    public static final long buildRemoteIconCacheKey(int i, Boolean bool) {
        long j;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            j = 1;
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            j = 2;
        } else {
            if (bool != null) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
            }
            j = 3;
        }
        return (i << 2) | j;
    }

    public static final Pair getRemoteIconResId(PanelDevice panelDevice, boolean z, boolean z2, boolean z3) {
        Integer numValueOf;
        Boolean boolValueOf;
        boolean z4 = !(panelDevice.getDeviceState() == 3 || panelDevice.getDeviceState() == 2) || (z3 && !z2);
        int squareIconResId = z ? panelDevice.getSquareIconResId() : panelDevice.getRectangleIconResId();
        if (squareIconResId != 0) {
            numValueOf = Integer.valueOf(squareIconResId);
            boolValueOf = Boolean.valueOf(z4);
        } else {
            numValueOf = Integer.valueOf(z ? z4 ? panelDevice.getSquareIconInUseResId() : panelDevice.getSquareIconNotInUseResId() : z4 ? panelDevice.getRectangleIconInUseResId() : panelDevice.getRectangleIconNotInUseResId());
            boolValueOf = null;
        }
        return TuplesKt.to(numValueOf, boolValueOf);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static final Drawable loadMyDevicesDrawable(Context context, int i, Boolean bool) {
        PluginLog pluginLog;
        String str;
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        Drawable drawableMutate2;
        if (i == 0) {
            return null;
        }
        long jBuildRemoteIconCacheKey = buildRemoteIconCacheKey(i, bool);
        try {
            Context contextCreatePackageContext = context.createPackageContext(MY_DEVICES_PACKAGE_NAME, 0);
            if (bool != null) {
                Configuration configuration = new Configuration(contextCreatePackageContext.getResources().getConfiguration());
                configuration.uiMode = (bool.booleanValue() ? 16 : 32) | (configuration.uiMode & (-49));
                contextCreatePackageContext = contextCreatePackageContext.createConfigurationContext(configuration);
            }
            LruCache<Long, Drawable.ConstantState> lruCache = remoteIconCache;
            Drawable.ConstantState constantState = lruCache.get(Long.valueOf(jBuildRemoteIconCacheKey));
            if (constantState != null && (drawableNewDrawable = constantState.newDrawable(contextCreatePackageContext.getResources())) != null && (drawableMutate2 = drawableNewDrawable.mutate()) != null) {
                return drawableMutate2;
            }
            Drawable drawable = contextCreatePackageContext.getDrawable(i);
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                return null;
            }
            Drawable.ConstantState constantState2 = drawableMutate.getConstantState();
            if (constantState2 != null) {
                lruCache.put(Long.valueOf(jBuildRemoteIconCacheKey), constantState2);
            }
            return drawableMutate;
        } catch (PackageManager.NameNotFoundException unused) {
            pluginLog = PluginLog.INSTANCE;
            str = "loadMyDevicesDrawable package not found";
            pluginLog.d(TAG, str);
            return null;
        } catch (Resources.NotFoundException unused2) {
            pluginLog = PluginLog.INSTANCE;
            str = "loadMyDevicesDrawable resource not found, resId=" + i;
            pluginLog.d(TAG, str);
            return null;
        }
    }

    public static final void logIconSource(PanelDevice panelDevice, boolean z, int i, String str, boolean z2, boolean z3, Boolean bool) {
        String str2 = z ? "square" : "rectangle";
        PluginLog pluginLog = PluginLog.INSTANCE;
        DeviceType deviceType = panelDevice.getDeviceType();
        Integer secondaryDeviceType = panelDevice.getSecondaryDeviceType();
        int deviceState = panelDevice.getDeviceState();
        long jBuildRemoteIconCacheKey = buildRemoteIconCacheKey(i, bool);
        StringBuilder sb = new StringBuilder("bind separate icon source=");
        sb.append(str);
        sb.append(", deviceType=");
        sb.append(deviceType);
        sb.append(", secondaryDeviceType=");
        sb.append(secondaryDeviceType);
        sb.append(", deviceState=");
        sb.append(deviceState);
        sb.append(", cardType=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, ", isBlurDisable=", ", isDark=", sb, z2);
        sb.append(z3);
        sb.append(", useLight=");
        sb.append(bool);
        sb.append(", resId=");
        sb.append(i);
        sb.append(", cacheKey=");
        sb.append(jBuildRemoteIconCacheKey);
        pluginLog.d(TAG, sb.toString());
    }

    public static final boolean tryBindRemoteDeviceIcon(BatteryCircularProgressLayout batteryCircularProgressLayout, PanelDevice panelDevice, boolean z) {
        Pair remoteIconResId = getRemoteIconResId(panelDevice, z, false, false);
        return bindRemoteDeviceIcon$default(batteryCircularProgressLayout, panelDevice, z, ((Number) remoteIconResId.component1()).intValue(), false, false, (Boolean) remoteIconResId.component2(), 80);
    }

    public static final boolean tryBindRemoteDeviceIconBlurDisable(BatteryCircularProgressLayout batteryCircularProgressLayout, PanelDevice panelDevice, boolean z) {
        boolean zIsDarkMode = PlatformUtils.isDarkMode(batteryCircularProgressLayout.getContext());
        Pair remoteIconResId = getRemoteIconResId(panelDevice, z, zIsDarkMode, true);
        return bindRemoteDeviceIcon$default(batteryCircularProgressLayout, panelDevice, z, ((Number) remoteIconResId.component1()).intValue(), true, zIsDarkMode, (Boolean) remoteIconResId.component2(), 64);
    }

    public static final boolean tryBindRemoteDeviceIconTheme(BatteryCircularProgressLayout batteryCircularProgressLayout, PanelDevice panelDevice, boolean z) {
        Pair remoteIconResId = getRemoteIconResId(panelDevice, z, false, false);
        return bindRemoteDeviceIcon$default(batteryCircularProgressLayout, panelDevice, z, ((Number) remoteIconResId.component1()).intValue(), false, false, (Boolean) remoteIconResId.component2(), 16);
    }
}
