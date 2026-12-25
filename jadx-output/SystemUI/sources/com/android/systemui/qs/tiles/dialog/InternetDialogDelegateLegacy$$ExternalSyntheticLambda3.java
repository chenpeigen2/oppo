package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
                int i = this.f$1;
                TextView textView = (TextView) this.f$2;
                String mobileNetworkSummary = internetDialogDelegateLegacy.mInternetDetailsContentController.getMobileNetworkSummary(i);
                Handler handler = internetDialogDelegateLegacy.mHandler;
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda19 internetDialogDelegateLegacy$$ExternalSyntheticLambda19 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda19(2);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda19.f$0 = mobileNetworkSummary;
                internetDialogDelegateLegacy$$ExternalSyntheticLambda19.f$1 = textView;
                VarHandle.storeStoreFence();
                handler.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda19);
                break;
            default:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy2 = this.f$0;
                int i2 = this.f$1;
                ImageView imageView = (ImageView) this.f$2;
                Drawable signalStrengthDrawable$1 = internetDialogDelegateLegacy2.mInternetDetailsContentController.getSignalStrengthDrawable$1(i2);
                Handler handler2 = internetDialogDelegateLegacy2.mHandler;
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda19 internetDialogDelegateLegacy$$ExternalSyntheticLambda192 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda19(0);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda192.f$0 = imageView;
                internetDialogDelegateLegacy$$ExternalSyntheticLambda192.f$1 = signalStrengthDrawable$1;
                VarHandle.storeStoreFence();
                handler2.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda192);
                break;
        }
    }
}
