package com.oplus.charge.view.decorator;

import android.graphics.Bitmap;
import com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LoopAnimationDrawableDecorator extends SyncLoadingDrawableDecorator {
    public int mSize;

    @Override // com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator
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

    @Override // com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator
    public final void updateCache(Bitmap bitmap, int i) {
        boolean zIsRunning = this.mAnimationDrawable.isRunning();
        if (bitmap != null || zIsRunning) {
            update(bitmap, (SyncLoadingDrawableDecorator.SyncLoadingDrawableItem) this.mItems.get((i + 3) % this.mSize));
            return;
        }
        for (int i2 = 1; i2 < 3 && i2 < this.mSize; i2++) {
            update(null, (SyncLoadingDrawableDecorator.SyncLoadingDrawableItem) this.mItems.get(i2));
        }
    }
}
