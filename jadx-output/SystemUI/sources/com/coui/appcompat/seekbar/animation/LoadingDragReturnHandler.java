package com.coui.appcompat.seekbar.animation;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.coui.appcompat.seekbar.COUIIntentSeekBar$mLoadingDragReturnHandler$1;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LoadingDragReturnHandler {
    public static final Companion Companion = new Companion();
    private final Callback callback;
    public boolean isDraggingDuringLoading;
    public boolean isEnabled;
    public boolean isReturning;
    private COUISpringAnimation returnAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface Callback {
        int getCurrentProgress();

        int getMax();

        int getMin();

        void setProgress(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public static void $r8$lambda$lFUNi4OPII1Z3yAaV4gZVQa5o9g(LoadingDragReturnHandler loadingDragReturnHandler, boolean z) {
        if (z) {
            return;
        }
        COUIIntentSeekBar$mLoadingDragReturnHandler$1 cOUIIntentSeekBar$mLoadingDragReturnHandler$1 = (COUIIntentSeekBar$mLoadingDragReturnHandler$1) loadingDragReturnHandler.callback;
        cOUIIntentSeekBar$mLoadingDragReturnHandler$1.setProgress(cOUIIntentSeekBar$mLoadingDragReturnHandler$1.getMin());
        loadingDragReturnHandler.isReturning = false;
        COUIIntentSeekBar cOUIIntentSeekBar = ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) loadingDragReturnHandler.callback).this$0;
        COUIIntentSeekBar.Companion companion = COUIIntentSeekBar.Companion;
        cOUIIntentSeekBar.applyVisualState();
        cOUIIntentSeekBar.invalidate();
    }

    public LoadingDragReturnHandler(Callback callback) {
        this.callback = callback;
    }

    public final void cancel() {
        COUISpringAnimation cOUISpringAnimation = this.returnAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        if (this.isReturning) {
            this.isReturning = false;
        }
        this.isDraggingDuringLoading = false;
    }

    public final void setDraggingDuringLoading(boolean z) {
        this.isDraggingDuringLoading = z;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final void setReturning(boolean z) {
        this.isReturning = z;
    }

    public final void startReturnAnimation() {
        ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) this.callback).this$0.stopPhysicsMove();
        COUISpringAnimation cOUISpringAnimation = this.returnAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.isReturning = true;
        int currentProgress = ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) this.callback).getCurrentProgress();
        int min = ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) this.callback).getMin();
        if (currentProgress <= min) {
            this.isReturning = false;
            COUIIntentSeekBar cOUIIntentSeekBar = ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) this.callback).this$0;
            COUIIntentSeekBar.Companion companion = COUIIntentSeekBar.Companion;
            cOUIIntentSeekBar.applyVisualState();
            cOUIIntentSeekBar.invalidate();
            return;
        }
        if (this.returnAnim == null) {
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder(0.0f));
            LoadingDragReturnHandler$$ExternalSyntheticLambda0 loadingDragReturnHandler$$ExternalSyntheticLambda0 = new LoadingDragReturnHandler$$ExternalSyntheticLambda0();
            loadingDragReturnHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(loadingDragReturnHandler$$ExternalSyntheticLambda0);
            LoadingDragReturnHandler$$ExternalSyntheticLambda1 loadingDragReturnHandler$$ExternalSyntheticLambda1 = new LoadingDragReturnHandler$$ExternalSyntheticLambda1();
            loadingDragReturnHandler$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addEndListener(loadingDragReturnHandler$$ExternalSyntheticLambda1);
            this.returnAnim = cOUISpringAnimation2;
        }
        COUISpringAnimation cOUISpringAnimation3 = this.returnAnim;
        if (cOUISpringAnimation3 == null) {
            return;
        }
        float f = min;
        cOUISpringAnimation3.setSpring(new COUISpringForce(f).setBounce(0.0f).setResponse(0.3f));
        cOUISpringAnimation3.setStartValue(currentProgress);
        cOUISpringAnimation3.animateToFinalPosition(f);
    }
}
