package com.android.wm.shell.appzoomout;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.WindowContainerToken;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.common.DisplayLayout;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TopLevelZoomOutDisplayAreaOrganizer extends DisplayAreaOrganizer {
    private final Context context;
    private float cornerRadius;
    private final InteractionJankMonitor interactionJankMonitor;
    private boolean isCujOnSuccessPath;
    private final Map<WindowContainerToken, SurfaceControl> mDisplayAreaTokenMap;
    private final DisplayLayout mDisplayLayout;
    private float mProgress;

    public TopLevelZoomOutDisplayAreaOrganizer(DisplayLayout displayLayout, Context context, Executor executor, InteractionJankMonitor interactionJankMonitor) {
        super(executor);
        this.context = context;
        this.interactionJankMonitor = interactionJankMonitor;
        this.mDisplayAreaTokenMap = new ArrayMap();
        this.mDisplayLayout = new DisplayLayout();
        this.cornerRadius = 1.0f;
        setDisplayLayout(displayLayout);
    }

    private final void apply(long j) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        Iterator<T> it = this.mDisplayAreaTokenMap.values().iterator();
        while (it.hasNext()) {
            updateSurface(transaction, (SurfaceControl) it.next(), this.mProgress, j);
        }
        transaction.apply();
    }

    private final void reset() {
        setProgress(0.0f, 0L, null);
    }

    private final void updateCuj(float f, float f2, Handler handler) {
        SurfaceControl surfaceControl;
        if (f2 == 1.0f) {
            this.isCujOnSuccessPath = true;
        }
        if (f == 0.0f && f2 > 0.0f && (surfaceControl = (SurfaceControl) CollectionsKt___CollectionsKt.firstOrNull(this.mDisplayAreaTokenMap.values())) != null) {
            this.interactionJankMonitor.begin(surfaceControl, this.context, handler, 132);
        }
        if (f <= 0.0f || f2 != 0.0f) {
            return;
        }
        boolean z = this.isCujOnSuccessPath;
        InteractionJankMonitor interactionJankMonitor = this.interactionJankMonitor;
        if (z) {
            interactionJankMonitor.end(132);
        } else {
            interactionJankMonitor.cancel(132);
        }
        this.isCujOnSuccessPath = false;
    }

    private final void updateSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f, long j) {
        if (f == 0.0f) {
            transaction.setCrop(surfaceControl, null).setScale(surfaceControl, 1.0f, 1.0f).setPosition(surfaceControl, 0.0f, 0.0f).setCornerRadius(surfaceControl, 0.0f);
            return;
        }
        int iWidth = this.mDisplayLayout.width();
        float f2 = iWidth;
        float fHeight = this.mDisplayLayout.height();
        float fDpToPx = this.mDisplayLayout.dpToPx(16);
        float fDpToPx2 = 1.0f - ((((fDpToPx - this.mDisplayLayout.dpToPx(4)) * 2.0f) * f) / Math.max(iWidth, r1));
        float f3 = fDpToPx * f;
        float f4 = 1.0f - fDpToPx2;
        float f5 = f4 * f2 * 0.5f;
        float f6 = f4 * fHeight * 0.5f;
        float f7 = f3 - f5;
        float f8 = f3 - f6;
        transaction.setCrop(surfaceControl, f7, f8, f2 - f7, fHeight - f8).setCornerRadius(surfaceControl, this.cornerRadius * fDpToPx2).setScale(surfaceControl, fDpToPx2, fDpToPx2).setPosition(surfaceControl, f5, f6).setFrameTimelineVsync(j);
    }

    public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("TopLevelZoomDisplayAreaOrganizer.onDisplayAreaAppeared");
        if (displayAreaInfo.displayId == 0) {
            this.mDisplayAreaTokenMap.put(displayAreaInfo.token, surfaceControl);
        }
    }

    public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        SurfaceControl surfaceControl = this.mDisplayAreaTokenMap.get(displayAreaInfo.token);
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        this.mDisplayAreaTokenMap.remove(displayAreaInfo.token);
    }

    public final void onRotateDisplay(Context context, int i) {
        if (this.mDisplayLayout.rotation() == i) {
            return;
        }
        this.mDisplayLayout.rotateTo(context.getResources(), i);
    }

    public final void registerOrganizer() {
        List listRegisterOrganizer = registerOrganizer(4);
        int size = listRegisterOrganizer.size();
        for (int i = 0; i < size; i++) {
            DisplayAreaAppearedInfo displayAreaAppearedInfo = (DisplayAreaAppearedInfo) listRegisterOrganizer.get(i);
            onDisplayAreaAppeared(displayAreaAppearedInfo.getDisplayAreaInfo(), displayAreaAppearedInfo.getLeash());
        }
    }

    public final void setDisplayLayout(DisplayLayout displayLayout) {
        this.mDisplayLayout.set(displayLayout);
        this.cornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(this.context);
    }

    public final void setProgress(float f, long j, Handler handler) {
        float f2 = this.mProgress;
        if (f2 == f) {
            return;
        }
        updateCuj(f2, f, handler);
        this.mProgress = f;
        apply(j);
    }

    public void unregisterOrganizer() {
        super.unregisterOrganizer();
        reset();
    }
}
