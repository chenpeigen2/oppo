package com.oplus.systemui.seedlingservice.tip;

import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.bean.SeedlingIntentFlagEnum;
import com.oplus.pantanal.seedling.intent.IIntentManager;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.systemui.seedlingservice.statemanager.CardStateManager;
import com.oplus.systemui.seedlingservice.utils.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class NormalTip$cancelIntent$cancelRunnable$1 implements Runnable {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $serviceId;
    final /* synthetic */ NormalTip this$0;

    public NormalTip$cancelIntent$cancelRunnable$1(NormalTip normalTip, Context context, String str) {
        this.this$0 = normalTip;
        this.$context = context;
        this.$serviceId = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String run$lambda$0(String str) {
        return FileProvider$$ExternalSyntheticOutline0.m("cancelIntent callingServiceId = ", str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.$serviceId;
        NormalTip$$ExternalSyntheticLambda0 normalTip$$ExternalSyntheticLambda0 = new NormalTip$$ExternalSyntheticLambda0(1);
        normalTip$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        LogUtil.d("NormalTip", normalTip$$ExternalSyntheticLambda0);
        int i = 0;
        this.this$0.setWaitingCreateCard(false);
        IIntentManager.sendSeedling$default(SeedlingTool.INSTANCE, this.$context, new SeedlingIntent(0L, this.this$0.getSeedlingAction(), SeedlingIntentFlagEnum.END, null, null, null, 57, null), null, 4, null);
        Set<SeedlingCard> setKeySet = this.this$0.getCardStateManager().getCardMap().keySet();
        NormalTip normalTip = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (Intrinsics.areEqual(((SeedlingCard) obj).getServiceId(), normalTip.getServiceId())) {
                arrayList.add(obj);
            }
        }
        NormalTip normalTip2 = this.this$0;
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            SeedlingCard seedlingCard = (SeedlingCard) obj2;
            CardStateManager cardStateManager = normalTip2.getCardStateManager();
            seedlingCard.getClass();
            cardStateManager.removeCard(seedlingCard);
        }
        removeMessages(2);
    }
}
