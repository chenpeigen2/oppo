package com.oplus.systemui.media.seedling.client.browser.spotify;

import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SpotifyMediaBrowserClient$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FeatureOption.INSTANCE.getClass();
        return Integer.valueOf((FeatureOption.isTablet() || FeatureOption.isLargeScreenFolding()) ? 6 : 4);
    }
}
