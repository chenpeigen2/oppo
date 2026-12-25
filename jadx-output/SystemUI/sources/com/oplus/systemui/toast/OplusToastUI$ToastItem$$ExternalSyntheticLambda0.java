package com.oplus.systemui.toast;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.UserHandle;
import android.util.Log;
import android.view.Display;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.toast.OplusToastUI;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusToastUI$ToastItem$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ OplusToastUI.ToastItem f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        OplusToastUI.ToastItem toastItem = this.f$0;
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(toastItem.mUid);
        OplusToastUI oplusToastUI = toastItem.this$0;
        Context contextCreateContextAsUser = oplusToastUI.mContext.createContextAsUser(userHandleForUid, 1);
        DisplayManager displayManager = (DisplayManager) oplusToastUI.mContext.getSystemService(DisplayManager.class);
        int i = toastItem.mDisplayId;
        Display display = displayManager.getDisplay(i);
        if (display != null || (display = displayManager.getDisplay(0)) != null) {
            Context contextCreateDisplayContext = contextCreateContextAsUser.createDisplayContext(display);
            toastItem.mDisplayContext = contextCreateDisplayContext;
            return oplusToastUI.mToastFactory.createToast(contextCreateDisplayContext, toastItem.mText, toastItem.mPackageName, userHandleForUid.getIdentifier(), oplusToastUI.mOrientation, oplusToastUI.mUiModeHelper);
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "showToast error display is null displayId:", " for ");
        sbM.append(toastItem.mPackageName);
        Log.e("OplusToastUI", sbM.toString());
        return null;
    }
}
