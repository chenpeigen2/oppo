package com.android.systemui.wallet.util;

import android.service.quickaccesswallet.WalletCard;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class WalletCardUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final List<WalletCard> getPaymentCards(List<WalletCard> list) {
        List<WalletCard> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return list;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((WalletCard) it.next()).getCardType() != 0) {
                list = new ArrayList<>();
                for (Object obj : list2) {
                    if (((WalletCard) obj).getCardType() == 1) {
                        list.add(obj);
                    }
                }
            }
        }
        return list;
    }
}
