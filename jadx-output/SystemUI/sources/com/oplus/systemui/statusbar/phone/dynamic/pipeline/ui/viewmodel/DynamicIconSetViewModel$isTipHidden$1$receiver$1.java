package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.graphics.Rect;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Map;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DynamicIconSetViewModel$isTipHidden$1$receiver$1 implements HiddenIconDispatcher.HiddenReceiver {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ DynamicIconSetViewModel this$0;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("DynamicIconSetViewModel");
        DynamicIconSetViewModel dynamicIconSetViewModel = this.this$0;
        printWriter.println("isTipHidden=" + dynamicIconSetViewModel.isTipHidden().getValue());
        printWriter.println("activeModelFlow=" + dynamicIconSetViewModel.activeModelFlow.getValue());
        printWriter.println("tipFlow=" + dynamicIconSetViewModel.getTipFlow().getValue());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("iconFlow=", ((Map) dynamicIconSetViewModel.getIconMapFlow().getValue()).size(), printWriter);
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public final void onHiddenChanged(ArrayList arrayList, boolean z) {
        boolean z2 = false;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                Rect rect = (Rect) obj;
                if (rect.right > rect.left) {
                    z2 = true;
                    break;
                }
            }
        }
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z2));
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public /* bridge */ /* synthetic */ void setHiddenIconListChanged(boolean z, ArrayList arrayList) {
        super.setHiddenIconListChanged(z, arrayList);
    }
}
