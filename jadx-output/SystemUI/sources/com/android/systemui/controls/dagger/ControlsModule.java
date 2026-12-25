package com.android.systemui.controls.dagger;

import android.content.pm.PackageManager;
import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ControlsModule {
    public static final Companion Companion = new Companion();
    public static final String DEVICE_CONTROLS_SPEC = "controls";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final QSTileConfig provideDeviceControlsTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("controls"), new QSTileUIConfig.Resource(R.drawable.controls_icon, R.string.quick_controls_title), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final boolean providesControlsFeatureEnabled(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.software.controls");
        }
    }

    public static final boolean providesControlsFeatureEnabled(PackageManager packageManager) {
        return Companion.providesControlsFeatureEnabled(packageManager);
    }
}
