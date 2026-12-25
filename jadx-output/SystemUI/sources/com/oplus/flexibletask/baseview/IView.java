package com.oplus.flexibletask.baseview;

import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IView {
    public static final String FLOAT_HANDLE_VIEW_TITLE = "OplusOSZoomFloatHandleView";

    default void animAdd(AnimatorListenerAdapter animatorListenerAdapter) {
    }

    default void animRemove(AnimatorListenerAdapter animatorListenerAdapter) {
    }

    View getView();

    WindowManager.LayoutParams getWindowParams();

    default void onCreate() {
    }

    default void setHook(ViewHook viewHook) {
    }
}
