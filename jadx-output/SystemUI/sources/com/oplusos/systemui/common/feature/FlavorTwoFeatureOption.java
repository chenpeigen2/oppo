package com.oplusos.systemui.common.feature;

import android.content.Context;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplusos.systemui.common.util.BrandUtils;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlavorTwoFeatureOption {
    public static boolean sIsSupportPacMan;
    public static final FlavorTwoFeatureOption INSTANCE = new FlavorTwoFeatureOption();
    private static final String IS_SUPPORT_PACMAN = "com.android.systemui.support_pmf";
    private static final List<String> appFeatureList = CollectionsKt__CollectionsJVMKt.listOf(IS_SUPPORT_PACMAN);
    private static final Set<String> OPAQUE_PLATE_ICON_PACKAGES = SetsKt__SetsJVMKt.setOf("com.yatra.base");
    private static final Lazy isFlavorTwoDeviceExpLessThanC$delegate = LazyKt__LazyJVMKt.lazy(new FlavorTwoFeatureOption$$ExternalSyntheticLambda0());

    public static boolean isFlavorTwoDevice() {
        BrandUtils.INSTANCE.getClass();
        return BrandUtils.isOneplus;
    }

    public static boolean isFlavorTwoDeviceCN() {
        if (!isFlavorTwoDevice()) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return !FeatureOption.isExpRegion();
    }

    public static boolean isFlavorTwoDeviceExp() {
        if (!isFlavorTwoDevice()) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isExpRegion();
    }

    public static boolean isFlavorTwoDeviceExpLessThanC() {
        return ((Boolean) isFlavorTwoDeviceExpLessThanC$delegate.getValue()).booleanValue();
    }

    public final List<String> getAppFeatureCacheList() {
        return isFlavorTwoDevice() ? appFeatureList : CollectionsKt__CollectionsKt.emptyList();
    }

    public final void loadAppFeature(Context context) {
        sIsSupportPacMan = AppFeatureProviderUtils.isFeatureSupport(context.getContentResolver(), AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT, IS_SUPPORT_PACMAN);
    }

    public final boolean shouldUseOpaquePlateIcon(String str) {
        return isFlavorTwoDeviceExpLessThanC() && str != null && OPAQUE_PLATE_ICON_PACKAGES.contains(str);
    }
}
