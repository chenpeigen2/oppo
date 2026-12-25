package com.android.systemui.wallet.ui;

import android.graphics.drawable.Icon;
import android.service.quickaccesswallet.WalletCard;
import com.android.systemui.wallet.ui.WalletScreenController;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WalletScreenController$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ WalletScreenController f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        WalletCard walletCard = (WalletCard) obj;
        WalletActivity walletActivity = this.f$0.mContext;
        WalletScreenController.QAWalletCardViewInfo qAWalletCardViewInfo = new WalletScreenController.QAWalletCardViewInfo();
        qAWalletCardViewInfo.mWalletCard = walletCard;
        Icon cardImage = walletCard.getCardImage();
        if (cardImage.getType() == 1 || cardImage.getType() == 5) {
            qAWalletCardViewInfo.mCardDrawable = walletCard.getCardImage().loadDrawable(walletActivity);
        } else {
            qAWalletCardViewInfo.mCardDrawable = null;
        }
        Icon cardIcon = walletCard.getCardIcon();
        if (cardIcon == null || !(cardIcon.getType() == 1 || cardIcon.getType() == 5)) {
            qAWalletCardViewInfo.mIconDrawable = null;
        } else {
            qAWalletCardViewInfo.mIconDrawable = cardIcon.loadDrawable(walletActivity);
        }
        VarHandle.storeStoreFence();
        return qAWalletCardViewInfo;
    }
}
