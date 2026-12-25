package com.android.wm.shell.pip.tv;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.pip.tv.TvPipKeepClearAlgorithm;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipBoundsController {

    @VisibleForTesting
    static final long POSITION_DEBOUNCE_TIMEOUT_MILLIS = 300;
    private static final String TAG = "TvPipBoundsController";
    private final Runnable mApplyPendingPlacementRunnable;
    private final Supplier<Long> mClock;
    private final Context mContext;
    private Rect mCurrentPlacementBounds;

    @Nullable
    private PipBoundsListener mListener;
    private final Handler mMainHandler;
    private TvPipKeepClearAlgorithm.Placement mPendingPlacement;
    private int mPendingPlacementAnimationDuration;
    private boolean mPendingStash;
    private Rect mPipTargetBounds;
    private int mResizeAnimationDuration;
    private int mStashDurationMs;
    private final TvPipBoundsAlgorithm mTvPipBoundsAlgorithm;
    private final TvPipBoundsState mTvPipBoundsState;
    private Runnable mUnstashRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PipBoundsListener {
        void onPipTargetBoundsChange(Rect rect, int i);
    }

    public TvPipBoundsController(Context context, Supplier<Long> supplier, Handler handler, TvPipBoundsState tvPipBoundsState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm) {
        TvPipBoundsController$$ExternalSyntheticLambda1 tvPipBoundsController$$ExternalSyntheticLambda1 = new TvPipBoundsController$$ExternalSyntheticLambda1();
        tvPipBoundsController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mApplyPendingPlacementRunnable = tvPipBoundsController$$ExternalSyntheticLambda1;
        this.mContext = context;
        this.mClock = supplier;
        this.mMainHandler = handler;
        this.mTvPipBoundsState = tvPipBoundsState;
        this.mTvPipBoundsAlgorithm = tvPipBoundsAlgorithm;
        loadConfigurations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyPendingPlacement() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4682088578089733785L, 0L, TAG);
        }
        TvPipKeepClearAlgorithm.Placement placement = this.mPendingPlacement;
        if (placement != null) {
            applyPlacement(placement, this.mPendingStash, this.mPendingPlacementAnimationDuration);
            this.mPendingStash = false;
            this.mPendingPlacement = null;
        }
    }

    private void applyPlacement(@NonNull TvPipKeepClearAlgorithm.Placement placement, boolean z, int i) {
        if (placement.getStashType() != 0 && z) {
            scheduleUnstashIfNeeded(placement);
        }
        applyPlacementBounds(this.mUnstashRunnable != null ? placement.getBounds() : placement.getUnstashedBounds(), i);
    }

    private void applyPlacementBounds(Rect rect, int i) {
        if (rect == null) {
            return;
        }
        this.mCurrentPlacementBounds = rect;
        movePipTo(this.mTvPipBoundsAlgorithm.adjustBoundsForTemporaryDecor(rect), i);
    }

    private void cancelScheduledPlacement() {
        this.mMainHandler.removeCallbacks(this.mApplyPendingPlacementRunnable);
        this.mPendingPlacement = null;
        Runnable runnable = this.mUnstashRunnable;
        if (runnable != null) {
            this.mMainHandler.removeCallbacks(runnable);
            this.mUnstashRunnable = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleUnstashIfNeeded$0(TvPipKeepClearAlgorithm.Placement placement) {
        applyPlacementBounds(placement.getUnstashDestinationBounds(), this.mResizeAnimationDuration);
        this.mUnstashRunnable = null;
    }

    private void loadConfigurations() {
        Resources resources = this.mContext.getResources();
        this.mResizeAnimationDuration = resources.getInteger(R.integer.config_pipResizeAnimationDuration);
        this.mStashDurationMs = resources.getInteger(R.integer.config_pipStashDuration);
    }

    private void movePipTo(Rect rect, int i) {
        if (Objects.equals(this.mPipTargetBounds, rect)) {
            return;
        }
        this.mPipTargetBounds = rect;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 911513302990075850L, 0L, TAG, String.valueOf(rect.toShortString()));
        }
        PipBoundsListener pipBoundsListener = this.mListener;
        if (pipBoundsListener != null) {
            pipBoundsListener.onPipTargetBoundsChange(rect, i);
        }
    }

    private void schedulePinnedStackPlacement(@NonNull TvPipKeepClearAlgorithm.Placement placement, int i) {
        boolean z = true;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8265080399186704742L, 0L, TAG, String.valueOf(placement.getBounds().toShortString()));
        }
        TvPipKeepClearAlgorithm.Placement placement2 = this.mPendingPlacement;
        if (placement2 != null && Objects.equals(placement2.getBounds(), placement.getBounds())) {
            if (!this.mPendingStash && !placement.getTriggerStash()) {
                z = false;
            }
            this.mPendingStash = z;
            return;
        }
        if (placement.getStashType() == 0 || (!this.mPendingStash && !placement.getTriggerStash())) {
            z = false;
        }
        this.mPendingStash = z;
        this.mMainHandler.removeCallbacks(this.mApplyPendingPlacementRunnable);
        this.mPendingPlacement = placement;
        this.mPendingPlacementAnimationDuration = i;
        this.mMainHandler.postAtTime(this.mApplyPendingPlacementRunnable, this.mClock.get().longValue() + 300);
    }

    private void scheduleUnstashIfNeeded(TvPipKeepClearAlgorithm.Placement placement) {
        Runnable runnable = this.mUnstashRunnable;
        if (runnable != null) {
            this.mMainHandler.removeCallbacks(runnable);
            this.mUnstashRunnable = null;
        }
        if (placement.getUnstashDestinationBounds() != null) {
            TvPipBoundsController$$ExternalSyntheticLambda0 tvPipBoundsController$$ExternalSyntheticLambda0 = new TvPipBoundsController$$ExternalSyntheticLambda0();
            tvPipBoundsController$$ExternalSyntheticLambda0.f$0 = this;
            tvPipBoundsController$$ExternalSyntheticLambda0.f$1 = placement;
            VarHandle.storeStoreFence();
            this.mUnstashRunnable = tvPipBoundsController$$ExternalSyntheticLambda0;
            this.mMainHandler.postAtTime(tvPipBoundsController$$ExternalSyntheticLambda0, this.mClock.get().longValue() + this.mStashDurationMs);
        }
    }

    @VisibleForTesting
    public void recalculatePipBounds(boolean z, boolean z2, int i, boolean z3) {
        TvPipKeepClearAlgorithm.Placement tvPipPlacement = this.mTvPipBoundsAlgorithm.getTvPipPlacement();
        this.mTvPipBoundsState.setStashed(z2 ? 0 : tvPipPlacement.getStashType());
        if (z) {
            cancelScheduledPlacement();
            applyPlacementBounds(tvPipPlacement.getAnchorBounds(), i);
            return;
        }
        if (z2) {
            cancelScheduledPlacement();
            applyPlacementBounds(tvPipPlacement.getUnstashedBounds(), i);
        } else if (z3) {
            boolean z4 = this.mUnstashRunnable != null || tvPipPlacement.getTriggerStash();
            cancelScheduledPlacement();
            applyPlacement(tvPipPlacement, z4, i);
        } else {
            Rect rect = this.mCurrentPlacementBounds;
            if (rect != null) {
                applyPlacementBounds(rect, i);
            }
            schedulePinnedStackPlacement(tvPipPlacement, i);
        }
    }

    public void reset() {
        this.mCurrentPlacementBounds = null;
        this.mPipTargetBounds = null;
        cancelScheduledPlacement();
    }

    public void setListener(PipBoundsListener pipBoundsListener) {
        this.mListener = pipBoundsListener;
    }
}
