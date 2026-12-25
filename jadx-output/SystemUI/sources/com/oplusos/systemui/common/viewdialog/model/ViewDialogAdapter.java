package com.oplusos.systemui.common.viewdialog.model;

import android.content.Context;
import android.view.View;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ViewDialogAdapter extends ViewDialogAnimationManager.AnimationCallBack {
    default ViewDialogAnimationManager createAnimationManager(View view) {
        return null;
    }

    View createDialogView(Context context);

    default int getContentViewId() {
        return -1;
    }

    default View getExpandableView() {
        return null;
    }

    default int getHideContentViewId() {
        return getContentViewId();
    }

    String getViewTag();

    default boolean needInterceptShadeTouchOnShow() {
        return true;
    }

    default boolean onBackAction() {
        return false;
    }

    void onDismiss();

    default void onIntercept() {
    }

    void onShow();

    default void setExpandableView(View view) {
    }

    default boolean windowInsetsEnabled() {
        return true;
    }
}
