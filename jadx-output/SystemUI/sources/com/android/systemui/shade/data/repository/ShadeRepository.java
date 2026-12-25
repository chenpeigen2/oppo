package com.android.systemui.shade.data.repository;

import android.graphics.Rect;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import kotlin.Deprecated;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeRepository {
    @Deprecated
    static /* synthetic */ void getLegacyExpandImmediate$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyExpandedOrAwaitingInputTransfer$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyExpandedOrAwaitingInputTransferForQS$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyIsClosing$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyIsQsExpanded$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyLockscreenShadeTracking$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyQsFullscreen$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyQsTracking$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyShadeExpansion$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getLegacyShadeTracking$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getQsExpansion$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getQsShadeTracking$annotations() {
    }

    void addShadeBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener);

    SharedFlow getCurrentFling();

    StateFlow getLegacyExpandImmediate();

    StateFlow getLegacyExpandedOrAwaitingInputTransfer();

    StateFlow getLegacyExpandedOrAwaitingInputTransferForQS();

    StateFlow getLegacyIsClosing();

    StateFlow getLegacyIsQsExpanded();

    MutableStateFlow getLegacyLockscreenShadeTracking();

    StateFlow getLegacyQsFullscreen();

    StateFlow getLegacyQsTracking();

    StateFlow getLegacyShadeExpansion();

    StateFlow getLegacyShadeTracking();

    StateFlow getLockscreenShadeExpansion();

    StateFlow getQsExpansion();

    StateFlow getQsShadeTracking();

    StateFlow getSeparateQsExpansion();

    StateFlow getUdfpsTransitionToFullShadeProgress();

    void removeShadeBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener);

    void setCurrentFling(FlingInfo flingInfo);

    @Deprecated
    void setLegacyExpandImmediate(boolean z);

    @Deprecated
    void setLegacyExpandedOrAwaitingInputTransfer(boolean z);

    @Deprecated
    void setLegacyExpandedOrAwaitingInputTransferForQS(boolean z);

    @Deprecated
    void setLegacyIsClosing(boolean z);

    @Deprecated
    void setLegacyIsQsExpanded(boolean z);

    @Deprecated
    void setLegacyLockscreenShadeTracking(boolean z);

    @Deprecated
    void setLegacyQsFullscreen(boolean z);

    @Deprecated
    void setLegacyQsTracking(boolean z);

    @Deprecated
    void setLegacyShadeExpansion(float f);

    @Deprecated
    void setLegacyShadeTracking(boolean z);

    void setLockscreenShadeExpansion(float f);

    void setQsExpansion(float f);

    @Deprecated
    void setQsShadeTracking(boolean z);

    void setSeparateQsExpansion(float f);

    void setShadeOverlayBounds(Rect rect);

    void setUdfpsTransitionToFullShadeProgress(float f);
}
