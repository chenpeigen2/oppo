package com.android.systemui.statusbar.notification.row;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.IndentingPrintWriter;
import android.view.MotionEvent;
import android.view.View;
import com.android.settingslib.Utils;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusActivatableNotificationViewEx extends OplusExpandableOutlineViewEx {
    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* bridge */ /* synthetic */ default void bind(View view) {
        super.bind(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default boolean childNeedsClipping(View view) {
        return super.childNeedsClipping(view);
    }

    default void drawNotificationSpotLightIfInstalled(ActivatableNotificationView activatableNotificationView, Canvas canvas) {
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void dump(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dump(indentingPrintWriter, strArr);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void executeRunnableAnimationFinish(Runnable runnable) {
        super.executeRunnableAnimationFinish(runnable);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getActualClipHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ StateFlow getActualHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getAnimationCornerRadius();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getBlurRadio();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default int getCachedIntrinsicHeight() {
        return super.getCachedIntrinsicHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getCapsuleProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getClipWidth();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getColorTransitionProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ Object getCurrentClipWidthSource();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default Drawable getCustomBackground(Context context) {
        return super.getCustomBackground(context);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default Path getExtButtonClipPath(View view) {
        return super.getExtButtonClipPath(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpandContentAlpha();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpandHeaderAlpha();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpansionProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getImmersiveProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ MaterialColorMode getMaterialColorMode();

    default int getNormalColor(Context context) {
        return Utils.getColorAttrDefaultColor(R.^attr-private.colorPopupBackground, 0, context);
    }

    NotificationBackgroundView getNotiBgView();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ NotificationBlurMode getNotificationBlurMode();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ boolean getOplusStyle();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ OplusExpandableViewProxy getProxy();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default void getRoundedRectPath(int i, int i2, int i3, int i4, float[] fArr, Path path, boolean z) {
        super.getRoundedRectPath(i, i2, i3, i4, fArr, path, z);
    }

    boolean getSkipNotificationSpotLightForCapture();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetClipHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetClipWidth();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetShowHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ View getView();

    default void initRowBg(NotificationBackgroundView notificationBackgroundView) {
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean noChangeClipPath(View view, ExpandableOutlineView expandableOutlineView) {
        return super.noChangeClipPath(view, expandableOutlineView);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void onDispatchTouchEvent(MotionEvent motionEvent) {
        super.onDispatchTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void resetTouchScaleImmediately(String str) {
        super.resetTouchScaleImmediately(str);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void resetViewState(ExpandableViewState expandableViewState) {
        super.resetViewState(expandableViewState);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setActualHeight(int i) {
        super.setActualHeight(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setAlpha(float f) {
        super.setAlpha(f);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setAnimationCornerRadius(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setBlurRadio(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setCapsuleProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setClipWidth(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setColorTransitionProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setCurrentClipWidthSource(Object obj);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpandContentAlpha(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpandHeaderAlpha(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpansionProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setHasMetaBall(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setImmersiveProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setMaterialColorMode(MaterialColorMode materialColorMode);

    void setNotiBgView(NotificationBackgroundView notificationBackgroundView);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setNotificationBlurMode(NotificationBlurMode notificationBlurMode);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setProxy(OplusExpandableViewProxy oplusExpandableViewProxy);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* synthetic */ void setSkipClipForCapture(boolean z);

    void setSkipNotificationSpotLightForCapture(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetClipHeight(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetClipWidth(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetShowHeight(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ void setView(View view);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean shouldClipBackgroundView(View view) {
        return super.shouldClipBackgroundView(view);
    }
}
