package com.android.wm.shell.activityembedding;

import android.graphics.Rect;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationRunner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda2 implements ActivityEmbeddingAnimationRunner.AnimationProvider {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityEmbeddingAnimationSpec f$0;

    @Override // com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationRunner.AnimationProvider
    public final Animation get(TransitionInfo transitionInfo, TransitionInfo.Change change, Rect rect) {
        int i = this.$r8$classId;
        ActivityEmbeddingAnimationSpec activityEmbeddingAnimationSpec = this.f$0;
        switch (i) {
            case 0:
                return activityEmbeddingAnimationSpec.loadOpenAnimation(transitionInfo, change, rect);
            default:
                return activityEmbeddingAnimationSpec.loadCloseAnimation(transitionInfo, change, rect);
        }
    }
}
