package com.oplus.systemui.keyguard.frontcamera.receiver;

import android.content.IntentFilter;
import android.text.TextUtils;
import com.oplus.systemui.keyguard.frontcamera.FrontCameraAnimController;
import com.oplusos.systemui.common.receiver.AbstractReceiver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FrontCameraAnimReceiver extends AbstractReceiver {
    public static volatile FrontCameraAnimReceiver sInstance;
    public boolean mSkipOnce;

    public static FrontCameraAnimReceiver getInstance() {
        if (sInstance == null) {
            synchronized (FrontCameraAnimReceiver.class) {
                try {
                    if (sInstance == null) {
                        FrontCameraAnimReceiver frontCameraAnimReceiver = new FrontCameraAnimReceiver();
                        if (FrontCameraAnimController.isSupportFrontCameraAnim()) {
                            FrontCameraAnimReceiver$$ExternalSyntheticLambda0 frontCameraAnimReceiver$$ExternalSyntheticLambda0 = new FrontCameraAnimReceiver$$ExternalSyntheticLambda0();
                            frontCameraAnimReceiver$$ExternalSyntheticLambda0.f$0 = frontCameraAnimReceiver;
                            VarHandle.storeStoreFence();
                            frontCameraAnimReceiver.addListener(frontCameraAnimReceiver$$ExternalSyntheticLambda0);
                        }
                        sInstance = frontCameraAnimReceiver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public final void beforeRegister(IntentFilter intentFilter) {
        String frontCameraCategory = FrontCameraAnimController.getFrontCameraCategory();
        if (TextUtils.isEmpty(frontCameraCategory)) {
            return;
        }
        intentFilter.addCategory(frontCameraCategory);
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        if (FrontCameraAnimController.isSupportFrontCameraAnim()) {
            String startAnimAction = FrontCameraAnimController.getStartAnimAction();
            String stopAnimAction = FrontCameraAnimController.getStopAnimAction();
            String newAnimAction = FrontCameraAnimController.getNewAnimAction();
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(newAnimAction)) {
                arrayList.add(newAnimAction);
            }
            if (!TextUtils.isEmpty(startAnimAction)) {
                arrayList.add(startAnimAction);
            }
            if (!TextUtils.isEmpty(stopAnimAction)) {
                arrayList.add(stopAnimAction);
            }
            if (arrayList.size() != 0) {
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
        }
        return new String[0];
    }
}
