package com.android.wm.shell.appzoomout;

import android.annotation.Nullable;
import android.content.Context;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.WindowContainerToken;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.common.DisplayLayout;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AppZoomOutDisplayAreaOrganizer extends DisplayAreaOrganizer {
    private static final float INVALID_PROGRESS = -1.0f;
    private static final float PUSHBACK_SCALE_FOR_APP = 0.025f;
    private static final float PUSHBACK_SCALE_FOR_LAUNCHER = 0.05f;
    private final Context mContext;
    private final float mCornerRadius;
    private final Map<WindowContainerToken, SurfaceControl> mDisplayAreaTokenMap;
    private final DisplayLayout mDisplayLayout;

    @Nullable
    private Boolean mIsHomeTaskFocused;
    private float mProgress;

    public AppZoomOutDisplayAreaOrganizer(Context context, DisplayLayout displayLayout, Executor executor) {
        super(executor);
        this.mDisplayLayout = new DisplayLayout();
        this.mDisplayAreaTokenMap = new ArrayMap();
        this.mProgress = -1.0f;
        this.mContext = context;
        this.mCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        setDisplayLayout(displayLayout);
    }

    private void apply() {
        if (this.mIsHomeTaskFocused == null || this.mProgress == -1.0f) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        float f = this.mProgress * (this.mIsHomeTaskFocused.booleanValue() ? PUSHBACK_SCALE_FOR_LAUNCHER : PUSHBACK_SCALE_FOR_APP);
        Map<WindowContainerToken, SurfaceControl> map = this.mDisplayAreaTokenMap;
        AppZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0 appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0 = new AppZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0();
        appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$1 = transaction;
        appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$2 = f;
        VarHandle.storeStoreFence();
        map.forEach(appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0);
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$apply$0(SurfaceControl.Transaction transaction, float f, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl) {
        updateSurface(transaction, surfaceControl, f);
    }

    private void reset() {
        setProgress(0.0f);
        this.mProgress = -1.0f;
        this.mIsHomeTaskFocused = null;
    }

    private void updateSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
        if (f == 0.0f) {
            transaction.setCrop(surfaceControl, null).setScale(surfaceControl, 1.0f, 1.0f).setPosition(surfaceControl, 0.0f, 0.0f).setCornerRadius(surfaceControl, 0.0f);
        } else {
            float f2 = 1.0f - f;
            transaction.setCrop(surfaceControl, 0.0f, 0.0f, this.mDisplayLayout.width(), this.mDisplayLayout.height()).setScale(surfaceControl, f2, f2).setPosition(surfaceControl, this.mDisplayLayout.width() * f * 0.5f, f * this.mDisplayLayout.height() * 0.5f).setCornerRadius(surfaceControl, this.mCornerRadius * f2);
        }
    }

    public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("AppZoomOutDisplayAreaOrganizer.onDisplayAreaAppeared");
        this.mDisplayAreaTokenMap.put(displayAreaInfo.token, surfaceControl);
    }

    public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        SurfaceControl surfaceControl = this.mDisplayAreaTokenMap.get(displayAreaInfo.token);
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        this.mDisplayAreaTokenMap.remove(displayAreaInfo.token);
    }

    public void onRotateDisplay(Context context, int i) {
        if (this.mDisplayLayout.rotation() == i) {
            return;
        }
        this.mDisplayLayout.rotateTo(context.getResources(), i);
    }

    public void registerOrganizer() {
        List listRegisterOrganizer = registerOrganizer(10);
        for (int i = 0; i < listRegisterOrganizer.size(); i++) {
            DisplayAreaAppearedInfo displayAreaAppearedInfo = (DisplayAreaAppearedInfo) listRegisterOrganizer.get(i);
            onDisplayAreaAppeared(displayAreaAppearedInfo.getDisplayAreaInfo(), displayAreaAppearedInfo.getLeash());
        }
    }

    public void setDisplayLayout(DisplayLayout displayLayout) {
        this.mDisplayLayout.set(displayLayout);
    }

    public void setIsHomeTaskFocused(boolean z) {
        Boolean bool = this.mIsHomeTaskFocused;
        if (bool == null || bool.booleanValue() != z) {
            this.mIsHomeTaskFocused = Boolean.valueOf(z);
            apply();
        }
    }

    public void setProgress(float f) {
        if (this.mProgress == f) {
            return;
        }
        this.mProgress = f;
        apply();
    }

    public void unregisterOrganizer() {
        super.unregisterOrganizer();
        reset();
    }
}
