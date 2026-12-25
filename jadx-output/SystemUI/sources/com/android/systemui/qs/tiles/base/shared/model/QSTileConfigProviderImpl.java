package com.android.systemui.qs.tiles.base.shared.model;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.heytap.accessory.constant.AFConstants;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSTileConfigProviderImpl implements QSTileConfigProvider {
    private final Map<String, QSTileConfig> configs;
    private final QsEventLogger qsEventLogger;

    public QSTileConfigProviderImpl(Map<String, QSTileConfig> map, QsEventLogger qsEventLogger) {
        this.configs = map;
        this.qsEventLogger = qsEventLogger;
        for (Map.Entry<String, QSTileConfig> entry : map.entrySet()) {
            String spec = entry.getValue().getTileSpec().getSpec();
            String key = entry.getKey();
            Preconditions.checkArgument(Intrinsics.areEqual(spec, key), CursorUtil$$ExternalSyntheticOutline0.m("A wrong config is injected keySpec=", key, " configSpec=", spec), new Object[0]);
        }
    }

    @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider
    public QSTileConfig getConfig(String str) {
        TileSpec tileSpecCreate = TileSpec.Companion.create(str);
        if (tileSpecCreate instanceof TileSpec.PlatformTileSpec) {
            QSTileConfig qSTileConfig = this.configs.get(str);
            if (qSTileConfig != null) {
                return qSTileConfig;
            }
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("There is no config for spec=", str));
            return null;
        }
        if (tileSpecCreate instanceof TileSpec.CustomTileSpec) {
            return new QSTileConfig(tileSpecCreate, QSTileUIConfig.Empty.INSTANCE, this.qsEventLogger.getNewInstanceId(), TileCategory.PROVIDED_BY_APP, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }
        if (tileSpecCreate instanceof TileSpec.Invalid) {
            Path$$ExternalSyntheticBUOutline0.m("TileSpec.Invalid doesn't support configs");
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider
    public boolean hasConfig(String str) {
        TileSpec tileSpecCreate = TileSpec.Companion.create(str);
        if (tileSpecCreate instanceof TileSpec.PlatformTileSpec) {
            return this.configs.containsKey(str);
        }
        if (tileSpecCreate instanceof TileSpec.CustomTileSpec) {
            return true;
        }
        if (tileSpecCreate instanceof TileSpec.Invalid) {
            return false;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }
}
