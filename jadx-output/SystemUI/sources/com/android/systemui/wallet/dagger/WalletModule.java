package com.android.systemui.wallet.dagger;

import android.content.Context;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WalletModule {
    public static QuickAccessWalletClient provideQuickAccessWalletClient(Context context, Executor executor) {
        return QuickAccessWalletClient.create(context, executor);
    }

    public static QSTileConfig provideQuickAccessWalletTileConfig(QsEventLogger qsEventLogger) {
        TileSpec tileSpecCreate = TileSpec.create("wallet");
        return new QSTileConfig(tileSpecCreate, new QSTileUIConfig.Resource(R.drawable.ic_wallet_lockscreen, R.string.wallet_title), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, tileSpecCreate.getSpec(), QSTilePolicy.NoRestrictions.INSTANCE);
    }
}
