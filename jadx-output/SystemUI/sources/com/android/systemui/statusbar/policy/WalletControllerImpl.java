package com.android.systemui.statusbar.policy;

import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.util.Log;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WalletControllerImpl implements WalletController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WalletControllerImpl";
    private final QuickAccessWalletClient quickAccessWalletClient;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WalletControllerImpl(QuickAccessWalletClient quickAccessWalletClient) {
        this.quickAccessWalletClient = quickAccessWalletClient;
    }

    @Override // com.android.systemui.statusbar.policy.WalletController
    public Integer getWalletPosition() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            Log.i(TAG, "Setting WalletTile position: null for domestic region");
            return null;
        }
        if (this.quickAccessWalletClient.isWalletServiceAvailable()) {
            Log.i(TAG, "Setting WalletTile position: 3");
            return 3;
        }
        Log.i(TAG, "Setting WalletTile position: null");
        return null;
    }
}
