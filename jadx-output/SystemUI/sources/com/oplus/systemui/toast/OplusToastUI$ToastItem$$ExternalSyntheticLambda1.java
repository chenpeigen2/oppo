package com.oplus.systemui.toast;

import android.app.ITransientNotificationCallback;
import android.os.IBinder;
import android.view.View;
import android.widget.ToastPresenter;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.oplus.systemui.toast.OplusToastUI;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusToastUI$ToastItem$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ OplusToastUI.ToastItem f$0;
    public /* synthetic */ ITransientNotificationCallback f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OplusToastUI.ToastItem toastItem = this.f$0;
        ITransientNotificationCallback iTransientNotificationCallback = this.f$1;
        int i = this.f$2;
        OplusSystemUIToast oplusSystemUIToast = (OplusSystemUIToast) obj;
        int i2 = toastItem.mUid;
        String str = toastItem.mPackageName;
        OplusToastUI oplusToastUI = toastItem.this$0;
        if (oplusSystemUIToast == null) {
            return;
        }
        if (toastItem.mCancelled) {
            MotionLayout$$ExternalSyntheticOutline0.m("toast show cancelled for ", str, "OplusToastUI");
            return;
        }
        oplusToastUI.mToast = oplusSystemUIToast;
        oplusSystemUIToast.startInAnimation();
        oplusToastUI.mCallback = iTransientNotificationCallback;
        ToastPresenter toastPresenter = new ToastPresenter(toastItem.mDisplayContext, oplusToastUI.mIAccessibilityManager, oplusToastUI.mNotificationManager, str);
        oplusToastUI.mPresenter = toastPresenter;
        toastPresenter.getLayoutParams().setTrustedOverlay();
        oplusToastUI.mToastLogger.logOnShowToast(i2, str, toastItem.mText.toString(), toastItem.mToken.toString());
        boolean z = true;
        OplusNotificationLogger.logToastState(SurfaceContainer$$ExternalSyntheticOutline0.m(i2, "", new StringBuilder()), str, toastItem.mToken.toString(), true);
        ToastPresenter toastPresenter2 = oplusToastUI.mPresenter;
        View view = oplusToastUI.mToast.getView();
        IBinder iBinder = toastItem.mToken;
        IBinder iBinder2 = toastItem.mCurrentWindowToken;
        int iIntValue = oplusToastUI.mToast.getGravity().intValue();
        int iIntValue2 = oplusToastUI.mToast.getXOffset().intValue();
        int iIntValue3 = oplusToastUI.mToast.getYOffset().intValue();
        float fIntValue = oplusToastUI.mToast.getHorizontalMargin().intValue();
        float fIntValue2 = oplusToastUI.mToast.getVerticalMargin().intValue();
        ITransientNotificationCallback iTransientNotificationCallback2 = oplusToastUI.mCallback;
        OplusSystemUIToast oplusSystemUIToast2 = oplusToastUI.mToast;
        if (oplusSystemUIToast2.getInAnimation() == null && oplusSystemUIToast2.getOutAnimation() == null) {
            z = false;
        }
        toastPresenter2.show(view, iBinder, iBinder2, i, iIntValue, iIntValue2, iIntValue3, fIntValue, fIntValue2, iTransientNotificationCallback2, z);
    }
}
