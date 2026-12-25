package androidx.core.view;

import android.R;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SoftwareKeyboardControllerCompat {
    public Impl30 mImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Impl30 {
        public View mView;
        public final View mView$1;
        public WindowInsetsController mWindowInsetsController;

        public Impl30(View view) {
            this.mView$1 = view;
        }
    }

    public SoftwareKeyboardControllerCompat(View view) {
        Impl30 impl30 = new Impl30(view);
        impl30.mView = view;
        this.mImpl = impl30;
    }

    public final void hide() {
        View view;
        Impl30 impl30 = this.mImpl;
        WindowInsetsController windowInsetsController = impl30.mWindowInsetsController;
        if (windowInsetsController == null) {
            View view2 = impl30.mView;
            windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
        }
        if (windowInsetsController == null) {
            View view3 = impl30.mView$1;
            if (view3 != null) {
                ((InputMethodManager) view3.getContext().getSystemService("input_method")).hideSoftInputFromWindow(impl30.mView$1.getWindowToken(), 0);
                return;
            }
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0 softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0 = new SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0();
        softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0.f$0 = atomicBoolean;
        VarHandle.storeStoreFence();
        windowInsetsController.addOnControllableInsetsChangedListener(softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0);
        if (!atomicBoolean.get() && (view = impl30.mView) != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(impl30.mView.getWindowToken(), 0);
        }
        windowInsetsController.removeOnControllableInsetsChangedListener(softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0);
        windowInsetsController.hide(WindowInsets.Type.ime());
    }

    public final void show() {
        Impl30 impl30 = this.mImpl;
        WindowInsetsController windowInsetsController = impl30.mWindowInsetsController;
        if (windowInsetsController == null) {
            View view = impl30.mView;
            windowInsetsController = view != null ? view.getWindowInsetsController() : null;
        }
        if (windowInsetsController != null) {
            windowInsetsController.show(WindowInsets.Type.ime());
        }
        View viewFindViewById = impl30.mView$1;
        if (viewFindViewById == null) {
            return;
        }
        if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
            viewFindViewById.requestFocus();
        } else {
            viewFindViewById = viewFindViewById.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = impl30.mView$1.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0 softwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0 = new SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0();
        softwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0.f$0 = viewFindViewById;
        VarHandle.storeStoreFence();
        viewFindViewById.post(softwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0);
    }
}
