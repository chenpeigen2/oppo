package com.oplus.flashback.provider;

import android.content.Context;
import android.os.Bundle;
import com.oplus.channel.client.provider.ChannelClientProvider;
import com.oplus.flashback.manager.SwiggyZomatoFluidManager;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.seedling.SeedlingDataController;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.pantanal.seedling.SeedlingCardWidgetProvider;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import java.util.List;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashbackCardWidgetProvider extends SeedlingCardWidgetProvider {
    public FlashbackCardWidgetProvider() {
        LogUtils.d(ChannelClientProvider.TAG, "init provider");
    }

    private final void updateDataFromLocalJson(SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "updateDataFromLocalJson SeedlingCard = " + seedlingCard);
        if (!seedlingCard.getServiceId().equals("268439612")) {
            if (seedlingCard.getServiceId().equals("268452869") || seedlingCard.getServiceId().equals("268452868")) {
                JSONObject latestMsgZomato = seedlingCard.getServiceId().equals("268452868") ? SeedlingDataController.Companion.getINSTANCE().getLatestMsgZomato() : SeedlingDataController.Companion.getINSTANCE().getLatestMsgSwiggy();
                LogUtils.d(ChannelClientProvider.TAG, "updateDataFromLocalJson sz jsonObject = " + latestMsgZomato);
                if (latestMsgZomato != null) {
                    SeedlingCardOptions seedlingCardOptions = new SeedlingCardOptions(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, 65535, null);
                    seedlingCardOptions.setGrade(4);
                    seedlingCardOptions.setDataSourcePkgName(latestMsgZomato.getString("dataSourcePackage"));
                    seedlingCardOptions.setMilestone(true);
                    SeedlingTool.INSTANCE.updateAllCardData(seedlingCard, latestMsgZomato, seedlingCardOptions);
                    return;
                }
                return;
            }
            return;
        }
        JSONObject jsonObject = SeedlingDataController.Companion.getINSTANCE().getJsonObject();
        LogUtils.d(ChannelClientProvider.TAG, "updateDataFromLocalJson jsonObject = " + jsonObject);
        if (jsonObject != null) {
            SeedlingCardOptions seedlingCardOptions2 = new SeedlingCardOptions(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, 65535, null);
            seedlingCardOptions2.setGrade(5);
            seedlingCardOptions2.setMilestone(true);
            MonitorManager.getInstance().setLastTimeNaviUpdate(System.currentTimeMillis());
            LogUtils.d(ChannelClientProvider.TAG, "updateDataFromLocalJson auto-navi data: " + jsonObject + " options: " + seedlingCardOptions2);
            SeedlingTool.INSTANCE.updateData(seedlingCard, jsonObject, seedlingCardOptions2);
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onCardCreate(Context context, SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "onCardCreate: SeedlingCard = " + seedlingCard);
        if (seedlingCard.getServiceId().equals("268452868")) {
            SeedlingDataController.Companion companion = SeedlingDataController.Companion;
            companion.getINSTANCE().setStatusZomato(true);
            companion.getINSTANCE().getCardContainerZomato().add(seedlingCard);
        } else if (seedlingCard.getServiceId().equals("268452869")) {
            SeedlingDataController.Companion companion2 = SeedlingDataController.Companion;
            companion2.getINSTANCE().setStatusSwiggy(true);
            companion2.getINSTANCE().getCardContainerSwiggy().add(seedlingCard);
        } else if (seedlingCard.getServiceId().equals("268439612")) {
            SeedlingDataController.Companion companion3 = SeedlingDataController.Companion;
            companion3.getINSTANCE().setCard(seedlingCard);
            companion3.getINSTANCE().setCardId(seedlingCard.getSeedlingCardId());
            companion3.getINSTANCE().setStatus(true);
        }
    }

    @Override // com.oplus.pantanal.seedling.observer.ISeedlingCardObserver
    public void onCardObserve(Context context, String str, List<SeedlingCard> list) {
        LogUtils.d(ChannelClientProvider.TAG, "cards size: " + list.size() + " onCardObserve");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onDestroy(Context context, SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "card " + seedlingCard.getServiceId() + " onDestroy");
        if (seedlingCard.getServiceId().equals("268452868")) {
            SeedlingDataController.Companion companion = SeedlingDataController.Companion;
            LogUtils.d(ChannelClientProvider.TAG, "card " + seedlingCard + " removeSuccess " + companion.getINSTANCE().getCardContainerZomato().remove(seedlingCard));
            if (companion.getINSTANCE().getCardContainerZomato().isEmpty()) {
                LogUtils.d(ChannelClientProvider.TAG, "all entry removed just reset status !");
                companion.getINSTANCE().setStatusZomato(false);
                companion.getINSTANCE().setCardSize(7);
                SwiggyZomatoFluidManager.getInstance().resetStatus(false);
                return;
            }
            return;
        }
        if (!seedlingCard.getServiceId().equals("268452869")) {
            if (seedlingCard.getServiceId().equals("268439612")) {
                SeedlingDataController.Companion companion2 = SeedlingDataController.Companion;
                companion2.getINSTANCE().setCard(null);
                companion2.getINSTANCE().setCardId(null);
                companion2.getINSTANCE().setStatus(false);
                return;
            }
            return;
        }
        SeedlingDataController.Companion companion3 = SeedlingDataController.Companion;
        LogUtils.d(ChannelClientProvider.TAG, "card " + seedlingCard + " removeSuccess " + companion3.getINSTANCE().getCardContainerSwiggy().remove(seedlingCard));
        if (companion3.getINSTANCE().getCardContainerSwiggy().isEmpty()) {
            LogUtils.d(ChannelClientProvider.TAG, "all entry removed just reset status !");
            companion3.getINSTANCE().setStatusSwiggy(false);
            SwiggyZomatoFluidManager.getInstance().resetStatus(true);
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onHide(Context context, SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "onHide: SeedlingCard = " + seedlingCard);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onShow(Context context, SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "onShow: show SeedlingCard = " + seedlingCard);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onSizeChanged(Context context, SeedlingCard seedlingCard, int i, int i2) {
        super.onSizeChanged(context, seedlingCard, i, i2);
        LogUtils.d(ChannelClientProvider.TAG, "onSizeChanged oldSize = " + i + ", newSize = " + i2);
        if (seedlingCard.getServiceId().equals("268452868") && seedlingCard.getHost() == SeedlingHostEnum.StatusBar) {
            SeedlingDataController.Companion.getINSTANCE().setCardSize(i2);
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onSubscribed(Context context, SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "onSubscribed: SeedlingCard = " + seedlingCard);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onUnSubscribed(Context context, SeedlingCard seedlingCard) {
        LogUtils.d(ChannelClientProvider.TAG, "onUnSubscribed: SeedlingCard = " + seedlingCard);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onUpdateData(Context context, SeedlingCard seedlingCard, Bundle bundle) {
        LogUtils.d(ChannelClientProvider.TAG, "onUpdateData: update the message for SeedlingCard = " + seedlingCard + " data = " + bundle);
        updateDataFromLocalJson(seedlingCard);
    }
}
