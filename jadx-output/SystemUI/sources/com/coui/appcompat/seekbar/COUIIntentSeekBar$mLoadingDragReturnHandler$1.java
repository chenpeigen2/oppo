package com.coui.appcompat.seekbar;

import com.coui.appcompat.seekbar.animation.LoadingDragReturnHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIIntentSeekBar$mLoadingDragReturnHandler$1 implements LoadingDragReturnHandler.Callback {
    public /* synthetic */ COUIIntentSeekBar this$0;

    @Override // com.coui.appcompat.seekbar.animation.LoadingDragReturnHandler.Callback
    public int getCurrentProgress() {
        return this.this$0.getState().getProgress();
    }

    @Override // com.coui.appcompat.seekbar.animation.LoadingDragReturnHandler.Callback
    public int getMax() {
        return this.this$0.getMax();
    }

    @Override // com.coui.appcompat.seekbar.animation.LoadingDragReturnHandler.Callback
    public int getMin() {
        return this.this$0.getMin();
    }

    @Override // com.coui.appcompat.seekbar.animation.LoadingDragReturnHandler.Callback
    public void setProgress(int i) {
        this.this$0.setProgress(i);
    }
}
