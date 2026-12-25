package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {
    private boolean waitingForDismissAllowingStateLoss;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BottomSheetDismissCallback extends BottomSheetBehavior.BottomSheetCallback {
        public /* synthetic */ BottomSheetDialogFragment this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View view, int i) {
            if (i == 5) {
                BottomSheetDialogFragment.access$100(this.this$0);
            }
        }
    }

    public static void access$100(BottomSheetDialogFragment bottomSheetDialogFragment) {
        if (bottomSheetDialogFragment.waitingForDismissAllowingStateLoss) {
            bottomSheetDialogFragment.dismissInternal(true, false, false);
        } else {
            bottomSheetDialogFragment.dismissInternal(false, false, false);
        }
    }

    public void dismissAllowingStateLoss() {
        if (tryDismissWithAnimation(true)) {
            return;
        }
        dismissInternal(true, false, false);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(getContext(), getTheme());
    }

    public final boolean tryDismissWithAnimation(boolean z) {
        Dialog dialog = getDialog();
        if (dialog instanceof BottomSheetDialog) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialog;
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
            if (behavior.isHideable() && bottomSheetDialog.getDismissWithAnimation()) {
                this.waitingForDismissAllowingStateLoss = z;
                if (behavior.getState() != 5) {
                    if (getDialog() instanceof BottomSheetDialog) {
                        ((BottomSheetDialog) getDialog()).removeDefaultCallback();
                    }
                    BottomSheetDismissCallback bottomSheetDismissCallback = new BottomSheetDismissCallback();
                    bottomSheetDismissCallback.this$0 = this;
                    VarHandle.storeStoreFence();
                    behavior.addBottomSheetCallback(bottomSheetDismissCallback);
                    behavior.setState(5);
                } else if (this.waitingForDismissAllowingStateLoss) {
                    dismissInternal(true, false, false);
                } else {
                    dismissInternal(false, false, false);
                }
                return true;
            }
        }
        return false;
    }
}
