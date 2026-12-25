package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.IndentingPrintWriter;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplusos.systemui.common.BaseViewBinder;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusExpandableViewEx extends BaseViewBinder {
    @Override // com.oplusos.systemui.common.BaseViewBinder
    /* bridge */ /* synthetic */ default void bind(View view) {
        super.bind(view);
    }

    default boolean childNeedsClipping(View view) {
        return false;
    }

    default void dump(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
    }

    default void executeRunnableAnimationFinish(Runnable runnable) {
    }

    int getActualClipHeight();

    StateFlow getActualHeight();

    float getAnimationCornerRadius();

    float getBlurRadio();

    default int getCachedIntrinsicHeight() {
        return -1;
    }

    float getCapsuleProgress();

    int getClipWidth();

    float getColorTransitionProgress();

    Object getCurrentClipWidthSource();

    default Drawable getCustomBackground(Context context) {
        return context.getDrawable(R.drawable.notification_material_bg);
    }

    float getGroupExpandContentAlpha();

    float getGroupExpandHeaderAlpha();

    float getGroupExpansionProgress();

    float getImmersiveProgress();

    MaterialColorMode getMaterialColorMode();

    default NotificationBackgroundView getNotificationBackgroundView() {
        return null;
    }

    NotificationBlurMode getNotificationBlurMode();

    boolean getOplusStyle();

    OplusExpandableViewProxy getProxy();

    int getTargetClipHeight();

    int getTargetClipWidth();

    int getTargetShowHeight();

    @Override // com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ View getView();

    default void onDispatchTouchEvent(MotionEvent motionEvent) {
    }

    default void resetTouchScaleImmediately(String str) {
    }

    default void resetViewState(ExpandableViewState expandableViewState) {
    }

    default void setActualHeight(int i) {
    }

    default void setAlpha(float f) {
    }

    void setAnimationCornerRadius(float f);

    void setBlurRadio(float f);

    void setCapsuleProgress(float f);

    void setClipWidth(int i);

    void setColorTransitionProgress(float f);

    void setCurrentClipWidthSource(Object obj);

    void setGroupExpandContentAlpha(float f);

    void setGroupExpandHeaderAlpha(float f);

    void setGroupExpansionProgress(float f);

    void setHasMetaBall(boolean z);

    void setImmersiveProgress(float f);

    void setMaterialColorMode(MaterialColorMode materialColorMode);

    void setNotificationBlurMode(NotificationBlurMode notificationBlurMode);

    void setProxy(OplusExpandableViewProxy oplusExpandableViewProxy);

    void setTargetClipHeight(int i);

    void setTargetClipWidth(int i);

    void setTargetShowHeight(int i);

    default void setTranslationY(float f) {
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ void setView(View view);

    void updateClipping();
}
