package com.oplus.systemui.keyguard.view;

import android.graphics.Bitmap;
import com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OneshotDrawableDecorator extends SyncLoadingDrawableDecorator {
    public int mSize;

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.ColorAnimationDrawableDecorator
    public final void onStart() {
        this.mHasStopped = false;
        this.mSize = this.mItems.size();
        synchronized (this.mLock) {
            try {
                if (!this.mFirstPlay) {
                    decodeBitmap(null, (SyncLoadingDrawableDecorator.SyncLoadingDrawableItem) this.mItems.get(0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        updateCache(null, 0);
    }

    @Override // com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator
    public final void updateCache(Bitmap bitmap, int i) {
        boolean zIsRunning = this.mAnimationDrawable.isRunning();
        if (bitmap != null || zIsRunning) {
            int i2 = i + 3;
            if (i2 < this.mSize) {
                update(bitmap, (SyncLoadingDrawableDecorator.SyncLoadingDrawableItem) this.mItems.get(i2));
                return;
            }
            return;
        }
        for (int i3 = 1; i3 < 3 && i3 < this.mSize; i3++) {
            update(null, (SyncLoadingDrawableDecorator.SyncLoadingDrawableItem) this.mItems.get(i3));
        }
    }
}
