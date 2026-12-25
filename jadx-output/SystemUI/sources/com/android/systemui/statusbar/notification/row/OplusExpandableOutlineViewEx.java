package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.IndentingPrintWriter;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusExpandableOutlineViewEx extends OplusExpandableViewEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SourceType forceUpdateSource = SourceType.Companion.from("forceUpdateSource");

        public final SourceType getForceUpdateSource() {
            return forceUpdateSource;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* bridge */ /* synthetic */ default void bind(View view) {
        super.bind(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default boolean childNeedsClipping(View view) {
        return super.childNeedsClipping(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void dump(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dump(indentingPrintWriter, strArr);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void executeRunnableAnimationFinish(Runnable runnable) {
        super.executeRunnableAnimationFinish(runnable);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getActualClipHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ StateFlow getActualHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getAnimationCornerRadius();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getBlurRadio();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default int getCachedIntrinsicHeight() {
        return super.getCachedIntrinsicHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getCapsuleProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getClipWidth();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getColorTransitionProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ Object getCurrentClipWidthSource();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default Drawable getCustomBackground(Context context) {
        return super.getCustomBackground(context);
    }

    default Path getExtButtonClipPath(View view) {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpandContentAlpha();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpandHeaderAlpha();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpansionProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getImmersiveProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ MaterialColorMode getMaterialColorMode();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ NotificationBlurMode getNotificationBlurMode();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ boolean getOplusStyle();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ OplusExpandableViewProxy getProxy();

    default void getRoundedRectPath(int i, int i2, int i3, int i4, float[] fArr, Path path, boolean z) {
        path.addRoundRect(i, i2, i3, i4, fArr, Path.Direction.CW);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetClipHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetClipWidth();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetShowHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ View getView();

    default boolean noChangeClipPath(View view, ExpandableOutlineView expandableOutlineView) {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void onDispatchTouchEvent(MotionEvent motionEvent) {
        super.onDispatchTouchEvent(motionEvent);
    }

    default boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        View view = getView();
        view.getClass();
        return ((ExpandableOutlineView) view).requestBottomRoundness(f, sourceType, z);
    }

    default boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        View view = getView();
        view.getClass();
        return ((ExpandableOutlineView) view).requestTopRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void resetTouchScaleImmediately(String str) {
        super.resetTouchScaleImmediately(str);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void resetViewState(ExpandableViewState expandableViewState) {
        super.resetViewState(expandableViewState);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setActualHeight(int i) {
        super.setActualHeight(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setAlpha(float f) {
        super.setAlpha(f);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setAnimationCornerRadius(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setBlurRadio(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setCapsuleProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setClipWidth(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setColorTransitionProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setCurrentClipWidthSource(Object obj);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpandContentAlpha(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpandHeaderAlpha(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpansionProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setHasMetaBall(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setImmersiveProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setMaterialColorMode(MaterialColorMode materialColorMode);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setNotificationBlurMode(NotificationBlurMode notificationBlurMode);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setProxy(OplusExpandableViewProxy oplusExpandableViewProxy);

    void setSkipClipForCapture(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetClipHeight(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetClipWidth(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetShowHeight(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ void setView(View view);

    default boolean shouldClipBackgroundView(View view) {
        if (getView() != null && (view instanceof NotificationBackgroundView)) {
            View view2 = getView();
            view2.getClass();
            if (((ExpandableOutlineView) view2).isClippingNeeded()) {
                return true;
            }
        }
        return false;
    }

    default boolean shouldUseSmoothClip() {
        View view = getView();
        ExpandableOutlineView expandableOutlineView = view instanceof ExpandableOutlineView ? (ExpandableOutlineView) view : null;
        if (expandableOutlineView != null) {
            return (expandableOutlineView.isSummaryWithChildren() && expandableOutlineView.isGroupExpanded()) || expandableOutlineView.getClipTopAmount() > 0 || expandableOutlineView.getClipBottomAmount() > 0 || expandableOutlineView.getTranslation() != 0.0f;
        }
        return false;
    }

    default void syncClipCanvasToBgView(float f, int i, int i2, float f2, int i3, int i4) {
    }
}
