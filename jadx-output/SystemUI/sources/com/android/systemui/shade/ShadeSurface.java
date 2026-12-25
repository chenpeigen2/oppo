package com.android.systemui.shade;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.GestureRecorder;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import kotlin.Deprecated;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeSurface extends ShadeViewController, ShadeBackActionInteractor, ShadeLockscreenInteractor, PanelExpansionInteractor {
    void cancelAnimation();

    void cancelPendingCollapse();

    @Override // com.android.systemui.shade.ShadeViewController
    /* bridge */ /* synthetic */ default void collapse(boolean z, float f, String str) {
        super.collapse(z, f, str);
    }

    void fadeOut(long j, long j2, Runnable runnable);

    /* synthetic */ int getBarState();

    /* bridge */ /* synthetic */ default float getEmptyDragAmount() {
        return super.getEmptyDragAmount();
    }

    default ViewGroup getNpv() {
        return null;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    /* synthetic */ ShadeFoldAnimator getShadeFoldAnimator();

    @Override // com.android.systemui.shade.ShadeViewController
    /* synthetic */ ShadeHeadsUpTracker getShadeHeadsUpTracker();

    /* synthetic */ StateFlow getUdfpsTransitionToFullShadeProgress();

    @Override // com.android.systemui.shade.ShadeViewController
    /* synthetic */ boolean handleExternalInterceptTouch(MotionEvent motionEvent);

    @Override // com.android.systemui.shade.ShadeViewController
    /* synthetic */ boolean handleExternalTouch(MotionEvent motionEvent);

    void initDependencies(CentralSurfaces centralSurfaces, GestureRecorder gestureRecorder, Runnable runnable, HeadsUpManager headsUpManager);

    @Override // com.android.systemui.shade.ShadeViewController
    @Deprecated
    /* synthetic */ void onStatusBarLongPress(MotionEvent motionEvent);

    void onThemeChanged();

    void resetAlpha();

    void resetTranslation();

    @Override // com.android.systemui.shade.ShadeViewController
    @Deprecated
    /* synthetic */ void setAlphaChangeAnimationEndAction(Runnable runnable);

    @Override // com.android.systemui.shade.ShadeViewController
    /* synthetic */ void setAmbientIndicationBottomPadding(int i);

    /* synthetic */ void setBlockClockDragFlag(boolean z);

    void setBouncerShowing(boolean z);

    void setDozing(boolean z, boolean z2);

    /* synthetic */ void setEmptyDragAmount(float f);

    void setImportantForAccessibility(int i);

    @Deprecated
    /* synthetic */ void setKeyguardStatusBarAlpha(float f);

    @Deprecated
    /* synthetic */ void setOverStretchAmount(float f);

    @Deprecated
    /* synthetic */ void setPulsing(boolean z);

    @Override // com.android.systemui.shade.ShadeViewController
    @Deprecated
    /* synthetic */ void setQsScrimEnabled(boolean z);

    void setTouchAndAnimationDisabled(boolean z);

    void updateExpansionAndVisibility(String str);

    void updateResources();
}
