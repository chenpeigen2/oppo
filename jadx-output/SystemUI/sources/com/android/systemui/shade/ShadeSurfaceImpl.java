package com.android.systemui.shade;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.GestureRecorder;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeSurfaceImpl extends ShadeViewControllerEmptyImpl implements ShadeSurface {
    private final MSDLPlayer msdlPlayer;
    private final ShadeInteractor shadeInteractor;

    public ShadeSurfaceImpl(ShadeInteractor shadeInteractor, MSDLPlayer mSDLPlayer) {
        this.shadeInteractor = shadeInteractor;
        this.msdlPlayer = mSDLPlayer;
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void cancelAnimation() {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void cancelPendingCollapse() {
    }

    @Override // com.android.systemui.shade.ShadeViewControllerEmptyImpl, com.android.systemui.shade.ShadeViewController
    public void collapse(boolean z, float f, String str) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void fadeOut(long j, long j2, Runnable runnable) {
    }

    @Override // com.android.systemui.shade.ShadeViewControllerEmptyImpl, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public /* bridge */ /* synthetic */ float getEmptyDragAmount() {
        return super.getEmptyDragAmount();
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public /* bridge */ /* synthetic */ ViewGroup getNpv() {
        return super.getNpv();
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void initDependencies(CentralSurfaces centralSurfaces, GestureRecorder gestureRecorder, Runnable runnable, HeadsUpManager headsUpManager) {
    }

    @Override // com.android.systemui.shade.ShadeViewControllerEmptyImpl, com.android.systemui.shade.ShadeViewController
    @Deprecated
    public void onStatusBarLongPress(MotionEvent motionEvent) {
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
        this.shadeInteractor.expandNotificationsShade("Status bar long-press", null);
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void onThemeChanged() {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void resetAlpha() {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void resetTranslation() {
    }

    @Override // com.android.systemui.shade.ShadeViewControllerEmptyImpl, com.android.systemui.shade.ShadeViewController
    public void setAmbientIndicationBottomPadding(int i) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void setBouncerShowing(boolean z) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void setDozing(boolean z, boolean z2) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void setImportantForAccessibility(int i) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void setTouchAndAnimationDisabled(boolean z) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void updateExpansionAndVisibility(String str) {
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void updateResources() {
    }
}
