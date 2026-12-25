package com.oplus.systemui.aod.receiver;

import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplusos.systemui.common.receiver.AbstractReceiver;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodUpdateReceiver extends AbstractReceiver {
    public static volatile AodUpdateReceiver sInstance;
    public ArrayList mListenersList;

    public static AodUpdateReceiver getInstance() {
        if (sInstance == null) {
            synchronized (AodUpdateReceiver.class) {
                try {
                    if (sInstance == null) {
                        AodUpdateReceiver aodUpdateReceiver = new AodUpdateReceiver();
                        aodUpdateReceiver.mListenersList = new ArrayList();
                        VarHandle.storeStoreFence();
                        sInstance = aodUpdateReceiver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public final void addListener(IReceiverListener iReceiverListener) {
        if (iReceiverListener instanceof BaseAodController.AodControllerUpdateReceiver) {
            ArrayList arrayList = this.mListenersList;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                IReceiverListener iReceiverListener2 = (IReceiverListener) obj;
                if (iReceiverListener2 instanceof BaseAodController.AodControllerUpdateReceiver) {
                    LogUtil.w(LogUtil.TAG_AOD, "AodUpdateReceiver", "duplicate AodClockUpdateReceiver!");
                    super.removeListener(iReceiverListener2);
                    this.mListenersList.remove(iReceiverListener2);
                }
            }
        }
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateReceiver", "addListener:" + iReceiverListener);
        super.addListener(iReceiverListener);
        this.mListenersList.add(iReceiverListener);
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"com.android.systemui.aod.UPDATE_TIME"};
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public final void removeListener(IReceiverListener iReceiverListener) {
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateReceiver", "removeListener:" + iReceiverListener);
        super.removeListener(iReceiverListener);
        this.mListenersList.remove(iReceiverListener);
    }
}
