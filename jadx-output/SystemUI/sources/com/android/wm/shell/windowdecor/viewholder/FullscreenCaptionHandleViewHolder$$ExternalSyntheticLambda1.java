package com.android.wm.shell.windowdecor.viewholder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenCaptionHandleViewHolder f$0;

    public /* synthetic */ FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.f$0;
        switch (i) {
            case 0:
                fullscreenCaptionHandleViewHolder.lambda$showSplitHintAnim$4();
                break;
            case 1:
                fullscreenCaptionHandleViewHolder.lambda$new$3();
                break;
            case 2:
                fullscreenCaptionHandleViewHolder.lambda$startRotateAnimForIvy$6();
                break;
            default:
                fullscreenCaptionHandleViewHolder.endSplitHintAnim();
                break;
        }
    }
}
