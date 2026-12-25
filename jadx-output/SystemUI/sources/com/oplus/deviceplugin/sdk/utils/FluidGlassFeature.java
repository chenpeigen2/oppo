package com.oplus.deviceplugin.sdk.utils;

import android.content.Context;
import android.os.Process;
import android.provider.Settings;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.stream.Stream;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FluidGlassFeature {
    private static final String BLUR_DISABLED_FEATURE = "com.android.systemui.wallpaper_blur_disabled";
    private static final String ENABLE_LIGHT_FEATURE = "com.oplus.systemui.enable_lightfeature_notificationshade";
    private static final String FLUID_GLASS_SUPPORT = "com.realme.systemui.low_mem_glass_mode_on";
    private static final String KEY_FLUID_GLASS_SETTINGS = "qs_settings_fluid_glass_switch";
    private static final String PROC_MEMINFO_PATH = "/proc/meminfo";
    private static final String TAG = "FluidGlassFeature";
    public static boolean isFluidGlassSupport;
    public static final FluidGlassFeature INSTANCE = new FluidGlassFeature();
    private static final List<Integer> DEF_RAM_SIZE = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4, 6, 8, 12, 16, 24});
    public static int sTotalProcMemInfoGB = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.deviceplugin.sdk.utils.FluidGlassFeature$getTotalProcMemInfoGB$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends Lambda implements Function1 {
        final /* synthetic */ double $tempValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(double d) {
            super(1);
            this.$tempValue = d;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Integer num) {
            return Boolean.valueOf((num != null ? Double.valueOf((double) num.intValue()) : null).doubleValue() >= this.$tempValue);
        }
    }

    private final int getTotalProcMemInfoGB() {
        if (sTotalProcMemInfoGB == -1) {
            Process.readProcLines(PROC_MEMINFO_PATH, new String[]{"MemTotal:"}, new long[1]);
            List<Integer> list = DEF_RAM_SIZE;
            Stream<Integer> stream = list.stream();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((r1[0] * 1.0d) / 1048576.0d);
            FluidGlassFeature$$ExternalSyntheticLambda0 fluidGlassFeature$$ExternalSyntheticLambda0 = new FluidGlassFeature$$ExternalSyntheticLambda0();
            fluidGlassFeature$$ExternalSyntheticLambda0.f$0 = anonymousClass1;
            VarHandle.storeStoreFence();
            Stream<Integer> streamFilter = stream.filter(fluidGlassFeature$$ExternalSyntheticLambda0);
            AnonymousClass2 anonymousClass2 = new Function2() { // from class: com.oplus.deviceplugin.sdk.utils.FluidGlassFeature.getTotalProcMemInfoGB.2
                @Override // kotlin.jvm.functions.Function2
                public final Integer invoke(Integer num, Integer num2) {
                    int iIntValue = num.intValue();
                    num2.getClass();
                    return Integer.valueOf(Intrinsics.compare(iIntValue, num2.intValue()));
                }
            };
            FluidGlassFeature$$ExternalSyntheticLambda1 fluidGlassFeature$$ExternalSyntheticLambda1 = new FluidGlassFeature$$ExternalSyntheticLambda1();
            fluidGlassFeature$$ExternalSyntheticLambda1.f$0 = anonymousClass2;
            VarHandle.storeStoreFence();
            sTotalProcMemInfoGB = streamFilter.min(fluidGlassFeature$$ExternalSyntheticLambda1).orElse(list.get(list.size() - 1)).intValue();
        }
        return sTotalProcMemInfoGB;
    }

    public final boolean isClassicQsFluidGlassEnabled(Context context) {
        if (!SystemPropertiesUtils.INSTANCE.isBrandRealMe() ? false : getTotalProcMemInfoGB() == 4 ? isFluidGlassSupport : true) {
            int intForUser = Settings.Secure.getIntForUser(context.getContentResolver(), KEY_FLUID_GLASS_SETTINGS, 0, -2);
            PluginLog.INSTANCE.d(TAG, "value:" + intForUser);
            if (intForUser == 1 || intForUser == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean isLightBlurDisabledFeature(Context context) {
        boolean z = AppFeatureProviderUtils.getBoolean(PluginUtils.createCurrentUserContext(context).getContentResolver(), BLUR_DISABLED_FEATURE, false);
        return PlatformUtils.isSystemUiUnnecessary4gFeatureSupported(context) ? z : z && getTotalProcMemInfoGB() <= 4;
    }

    public final boolean isSeparateQsFluidGlassEnabled(Context context) {
        if (!SystemPropertiesUtils.INSTANCE.isBrandRealMe() ? false : getTotalProcMemInfoGB() == 4 ? isFluidGlassSupport : true) {
            int intForUser = Settings.Secure.getIntForUser(context.getContentResolver(), KEY_FLUID_GLASS_SETTINGS, 0, -2);
            PluginLog.INSTANCE.d(TAG, "value:" + intForUser);
            if (intForUser == 2 || intForUser == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean isSpotLightDisabledFeature(Context context) {
        boolean z = AppFeatureProviderUtils.getBoolean(PluginUtils.createCurrentUserContext(context).getContentResolver(), ENABLE_LIGHT_FEATURE, false);
        PluginLog.INSTANCE.d(TAG, "isSpotLightDisabled:" + z);
        return z;
    }

    public final void loadAppFeature(Context context) {
        if (SystemPropertiesUtils.INSTANCE.isBrandRealMe()) {
            isFluidGlassSupport = AppFeatureProviderUtils.isFeatureSupport(context.getContentResolver(), AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT, FLUID_GLASS_SUPPORT);
        }
    }
}
