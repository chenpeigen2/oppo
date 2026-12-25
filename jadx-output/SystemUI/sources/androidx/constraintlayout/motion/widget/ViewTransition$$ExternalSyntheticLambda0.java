package androidx.constraintlayout.motion.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ViewTransition$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ViewTransition f$0;
    public /* synthetic */ View[] f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ViewTransition viewTransition = this.f$0;
        View[] viewArr = this.f$1;
        if (viewTransition.mSetsTag != -1) {
            for (View view : viewArr) {
                view.setTag(viewTransition.mSetsTag, Long.valueOf(System.nanoTime()));
            }
        }
        if (viewTransition.mClearsTag != -1) {
            for (View view2 : viewArr) {
                view2.setTag(viewTransition.mClearsTag, null);
            }
        }
    }
}
