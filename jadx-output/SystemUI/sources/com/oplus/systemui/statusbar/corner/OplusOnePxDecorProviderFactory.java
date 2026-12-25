package com.oplus.systemui.statusbar.corner;

import android.os.SystemProperties;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.DecorProviderFactory;
import com.android.systemui.decor.RoundedCornerResDelegate;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusOnePxDecorProviderFactory implements DecorProviderFactory {
    private final RoundedCornerResDelegate roundedCornerResDelegate;
    public final boolean sDebugEdges = SystemProperties.getBoolean("debug.screen_decorations.edges.enable", false);

    public OplusOnePxDecorProviderFactory(RoundedCornerResDelegate roundedCornerResDelegate) {
        this.roundedCornerResDelegate = roundedCornerResDelegate;
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public boolean getHasProviders() {
        boolean normalDebug = LogUtil.getNormalDebug();
        boolean z = this.sDebugEdges;
        if (normalDebug && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            FeatureOption.INSTANCE.getClass();
            boolean zIsFoldDevice = FeatureOption.isFoldDevice();
            StatusBarFeatureOption.INSTANCE.getClass();
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusOnePxDecorProviderFactory-->", "SystemUi--Common", TextFieldImplKt$$ExternalSyntheticOutline0.m("OnePx will be visible: isFoldDevice=", ", sDebugEdges=", ", isOnePxOptSupport=", zIsFoldDevice, z), StatusBarFeatureOption.isOnePxOptSupport);
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFoldDevice() && !z) {
            return false;
        }
        StatusBarFeatureOption.INSTANCE.getClass();
        return StatusBarFeatureOption.isOnePxOptSupport && StatusBarFeatureOption.isRoundCornerSupport();
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public List<DecorProvider> getProviders() {
        if (getHasProviders()) {
            return (this.roundedCornerResDelegate.getHasTop() && this.roundedCornerResDelegate.getHasBottom()) ? CollectionsKt__CollectionsKt.listOf((Object[]) new OplusOnePxDecorProviderImpl[]{new OplusOnePxDecorProviderImpl(R.id.one_px_top, 1), new OplusOnePxDecorProviderImpl(R.id.one_px_bottom, 3)}) : this.roundedCornerResDelegate.getHasTop() ? CollectionsKt__CollectionsJVMKt.listOf(new OplusOnePxDecorProviderImpl(R.id.one_px_top, 1)) : this.roundedCornerResDelegate.getHasBottom() ? CollectionsKt__CollectionsJVMKt.listOf(new OplusOnePxDecorProviderImpl(R.id.one_px_bottom, 3)) : CollectionsKt__CollectionsKt.emptyList();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusOnePxDecorProviderFactory-->OnePx will be not visible");
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
