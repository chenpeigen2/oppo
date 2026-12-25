package com.android.systemui.shade.carrier;

import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.CarrierTextManager;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ ShadeCarrierGroupController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        CarrierTextManager.CarrierTextCallbackInfo carrierTextCallbackInfo = (CarrierTextManager.CarrierTextCallbackInfo) obj;
        CellSignalState[] cellSignalStateArr = shadeCarrierGroupController.mInfos;
        ShadeCarrier[] shadeCarrierArr = shadeCarrierGroupController.mCarrierGroups;
        ShadeCarrierGroupControllerLogger shadeCarrierGroupControllerLogger = shadeCarrierGroupController.mLogger;
        ShadeCarrierGroupController.H h = shadeCarrierGroupController.mMainHandler;
        if (!h.getLooper().isCurrentThread()) {
            h.mCarrierInfo = carrierTextCallbackInfo;
            if (h.hasMessages(0)) {
                return;
            }
            h.obtainMessage(0, carrierTextCallbackInfo).sendToTarget();
            return;
        }
        shadeCarrierGroupControllerLogger.logHandleUpdateCarrierInfo(carrierTextCallbackInfo);
        shadeCarrierGroupController.mNoSimTextView.setVisibility(8);
        carrierTextCallbackInfo.getClass();
        int[] iArr = carrierTextCallbackInfo.subscriptionIds;
        if (carrierTextCallbackInfo.airplaneMode || !carrierTextCallbackInfo.anySimReady) {
            shadeCarrierGroupControllerLogger.logUsingNoSimView(carrierTextCallbackInfo.carrierText);
            CharSequence charSequence = carrierTextCallbackInfo.carrierText;
            ShadeCarrier[] shadeCarrierArr2 = shadeCarrierGroupController.mCarrierGroups;
            for (int i = 0; i < 3; i++) {
                CellSignalState[] cellSignalStateArr2 = shadeCarrierGroupController.mInfos;
                cellSignalStateArr2[i] = cellSignalStateArr2[i].changeVisibility(false);
                shadeCarrierArr2[i].setCarrierText("");
                shadeCarrierArr2[i].setVisibility(8);
            }
            shadeCarrierGroupController.mNoSimTextView.setText(charSequence);
            if (!TextUtils.isEmpty(charSequence)) {
                shadeCarrierGroupController.mNoSimTextView.setVisibility(0);
            }
        } else {
            boolean[] zArr = new boolean[3];
            CharSequence[] charSequenceArr = carrierTextCallbackInfo.listOfCarriers;
            if (charSequenceArr.length == iArr.length) {
                shadeCarrierGroupControllerLogger.logUsingSimViews();
                for (int i2 = 0; i2 < 3 && i2 < carrierTextCallbackInfo.listOfCarriers.length; i2++) {
                    int slotIndex = shadeCarrierGroupController.getSlotIndex(iArr[i2]);
                    if (slotIndex >= 3) {
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(slotIndex, "updateInfoCarrier - slot: ", "ShadeCarrierGroup");
                    } else if (slotIndex == -1) {
                        ListPopupWindow$$ExternalSyntheticOutline0.m(iArr[i2], "ShadeCarrierGroup", new StringBuilder("Invalid SIM slot index for subscription: "));
                    } else {
                        String strTrim = carrierTextCallbackInfo.listOfCarriers[i2].toString().trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            cellSignalStateArr[slotIndex] = cellSignalStateArr[slotIndex].changeVisibility(true);
                            zArr[slotIndex] = true;
                            shadeCarrierArr[slotIndex].setCarrierText(strTrim);
                            shadeCarrierArr[slotIndex].setVisibility(0);
                        }
                    }
                }
                for (int i3 = 0; i3 < 3; i3++) {
                    if (!zArr[i3]) {
                        cellSignalStateArr[i3] = cellSignalStateArr[i3].changeVisibility(false);
                        shadeCarrierArr[i3].setVisibility(8);
                    }
                }
            } else {
                shadeCarrierGroupControllerLogger.logInvalidArrayLengths(charSequenceArr.length, iArr.length);
            }
        }
        shadeCarrierGroupController.handleUpdateState();
    }
}
