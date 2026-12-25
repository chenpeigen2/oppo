package com.android.systemui.toast;

import android.app.ITransientNotificationCallback;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.widget.ToastPresenter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToastUI$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ToastUI f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ IBinder f$4;
    public /* synthetic */ CharSequence f$5;
    public /* synthetic */ ITransientNotificationCallback f$6;
    public /* synthetic */ IBinder f$7;
    public /* synthetic */ int f$8;

    @Override // java.lang.Runnable
    public final void run() {
        ToastUI toastUI = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        String str = this.f$3;
        IBinder iBinder = this.f$4;
        CharSequence charSequence = this.f$5;
        ITransientNotificationCallback iTransientNotificationCallback = this.f$6;
        IBinder iBinder2 = this.f$7;
        int i3 = this.f$8;
        ToastLogger toastLogger = toastUI.mToastLogger;
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(i);
        try {
            Context contextCreateContextAsUser = toastUI.mContext.createContextAsUser(userHandleForUid, 0);
            Display display = ((DisplayManager) toastUI.mContext.getSystemService(DisplayManager.class)).getDisplay(i2);
            if (display == null) {
                toastLogger.logOnSkipToastForInvalidDisplay(str, iBinder.toString(), i2);
                return;
            }
            Context contextCreateDisplayContext = contextCreateContextAsUser.createDisplayContext(display);
            SystemUIToast systemUIToastCreateToast = toastUI.mToastFactory.createToast(toastUI.mContext, contextCreateDisplayContext, charSequence, str, userHandleForUid.getIdentifier(), toastUI.mOrientation);
            toastUI.mToast = systemUIToastCreateToast;
            if (systemUIToastCreateToast.getInAnimation() != null) {
                toastUI.mToast.getInAnimation().start();
            }
            toastUI.mCallback = iTransientNotificationCallback;
            ToastPresenter toastPresenter = new ToastPresenter(contextCreateDisplayContext, toastUI.mIAccessibilityManager, toastUI.mNotificationManager, str);
            toastUI.mPresenter = toastPresenter;
            toastPresenter.getLayoutParams().setTrustedOverlay();
            toastLogger.logOnShowToast(i, str, charSequence.toString(), iBinder.toString());
            ToastPresenter toastPresenter2 = toastUI.mPresenter;
            View view = toastUI.mToast.getView();
            int iIntValue = toastUI.mToast.getGravity().intValue();
            int iIntValue2 = toastUI.mToast.getXOffset().intValue();
            int iIntValue3 = toastUI.mToast.getYOffset().intValue();
            float fIntValue = toastUI.mToast.getHorizontalMargin().intValue();
            float fIntValue2 = toastUI.mToast.getVerticalMargin().intValue();
            ITransientNotificationCallback iTransientNotificationCallback2 = toastUI.mCallback;
            SystemUIToast systemUIToast = toastUI.mToast;
            toastPresenter2.show(view, iBinder, iBinder2, i3, iIntValue, iIntValue2, iIntValue3, fIntValue, fIntValue2, iTransientNotificationCallback2, (systemUIToast.getInAnimation() == null && systemUIToast.getOutAnimation() == null) ? false : true);
        } catch (IllegalStateException e) {
            Log.e("ToastUI", "Cannot create toast because cannot create context", e);
        }
    }
}
