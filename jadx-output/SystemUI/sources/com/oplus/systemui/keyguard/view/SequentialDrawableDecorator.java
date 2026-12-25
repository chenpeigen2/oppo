package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Handler;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SequentialDrawableDecorator implements OplusAnimationDrawable.ColorAnimationDrawableDecorator {
    public OplusAnimationDrawable mAnimationDrawable;
    public Context mContext;
    public int mFirstBitmapHeight;
    public int mFirstBitmapWidth;
    public boolean mIsNeedDecodeOnUxThread;
    public ArrayList mItems;
    public Paint mPaint;
    public SequentialDrawableItem mPreviousDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SequentialDrawableItem extends Drawable {
        public Bitmap mBitmap;
        public AnonymousClass2 mLoadingTask;
        public final AnonymousClass1 mLoadingTaskForLowSpecUdfps;
        public final int mResId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.view.SequentialDrawableDecorator$SequentialDrawableItem$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ SequentialDrawableItem this$1;

            @Override // java.lang.Runnable
            public final void run() {
                SequentialDrawableItem sequentialDrawableItem = this.this$1;
                sequentialDrawableItem.mBitmap = BitmapFactory.decodeResource(SequentialDrawableDecorator.this.mContext.getResources(), this.this$1.mResId);
            }
        }

        public SequentialDrawableItem(int i) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            this.mLoadingTaskForLowSpecUdfps = anonymousClass1;
            this.mResId = i;
        }

        public final void cancelAsyncTask() {
            if (SequentialDrawableDecorator.this.mIsNeedDecodeOnUxThread) {
                Handler workerHandler = KeyguardFingerprintUtils.getWorkerHandler();
                if (workerHandler != null) {
                    workerHandler.removeCallbacks(this.mLoadingTaskForLowSpecUdfps);
                    return;
                }
                return;
            }
            AnonymousClass2 anonymousClass2 = this.mLoadingTask;
            if (anonymousClass2 != null) {
                anonymousClass2.cancel(true);
                this.mLoadingTask = null;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            OplusAnimationDrawable oplusAnimationDrawable;
            OplusAnimationDrawable.OnAnimationDrawableListener onAnimationDrawableListener;
            OplusAnimationDrawable oplusAnimationDrawable2;
            cancelAsyncTask();
            Bitmap bitmap = this.mBitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                this.mBitmap = BitmapFactory.decodeResource(SequentialDrawableDecorator.this.mContext.getResources(), this.mResId);
            }
            if (this.mBitmap == null) {
                return;
            }
            SequentialDrawableDecorator sequentialDrawableDecorator = SequentialDrawableDecorator.this;
            if (sequentialDrawableDecorator.mPaint != null && (oplusAnimationDrawable2 = sequentialDrawableDecorator.mAnimationDrawable) != null) {
                SequentialDrawableDecorator.this.mPaint.setColorFilter(oplusAnimationDrawable2.getColorFilter());
            }
            int i = SequentialDrawableDecorator.this.mFirstBitmapWidth;
            int width = i != this.mBitmap.getWidth() ? (i - this.mBitmap.getWidth()) / 2 : 0;
            int i2 = SequentialDrawableDecorator.this.mFirstBitmapHeight;
            int width2 = i2 != this.mBitmap.getHeight() ? (i2 - this.mBitmap.getWidth()) / 2 : 0;
            Bitmap bitmap2 = this.mBitmap;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                canvas.drawBitmap(this.mBitmap, width, width2, SequentialDrawableDecorator.this.mPaint);
            }
            SequentialDrawableDecorator.this.updateCache(this);
            if (SequentialDrawableDecorator.this.mItems.indexOf(this) != SequentialDrawableDecorator.this.mItems.size() - 1 || (oplusAnimationDrawable = SequentialDrawableDecorator.this.mAnimationDrawable) == null || (onAnimationDrawableListener = oplusAnimationDrawable.mOnAnimationDrawableListener) == null) {
                return;
            }
            onAnimationDrawableListener.onAnimationDrawableEnd();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return SequentialDrawableDecorator.this.mFirstBitmapHeight;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return SequentialDrawableDecorator.this.mFirstBitmapWidth;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.ColorAnimationDrawableDecorator
    public final void onStart() {
        updateCache(null);
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.ColorAnimationDrawableDecorator
    public final void onStop() {
        ArrayList arrayList = this.mItems;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            SequentialDrawableItem sequentialDrawableItem = (SequentialDrawableItem) obj;
            if (sequentialDrawableItem != null) {
                sequentialDrawableItem.cancelAsyncTask();
                Bitmap bitmap = sequentialDrawableItem.mBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                    sequentialDrawableItem.mBitmap = null;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [android.os.AsyncTask, com.oplus.systemui.keyguard.view.SequentialDrawableDecorator$SequentialDrawableItem$2] */
    public final void updateCache(SequentialDrawableItem sequentialDrawableItem) {
        SequentialDrawableItem sequentialDrawableItem2 = this.mPreviousDrawable;
        if (sequentialDrawableItem2 != null) {
            sequentialDrawableItem2.cancelAsyncTask();
            Bitmap bitmap = sequentialDrawableItem2.mBitmap;
            if (bitmap != null) {
                bitmap.recycle();
                sequentialDrawableItem2.mBitmap = null;
            }
        }
        this.mPreviousDrawable = sequentialDrawableItem;
        boolean zIsRunning = this.mAnimationDrawable.isRunning();
        int size = this.mItems.size();
        int i = 0;
        for (int iIndexOf = zIsRunning ? this.mItems.indexOf(sequentialDrawableItem) + 1 : 0; iIndexOf < size && i < 3; iIndexOf++) {
            final SequentialDrawableItem sequentialDrawableItem3 = (SequentialDrawableItem) this.mItems.get(iIndexOf);
            Bitmap bitmap2 = sequentialDrawableItem3.mBitmap;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                SequentialDrawableDecorator sequentialDrawableDecorator = SequentialDrawableDecorator.this;
                if (!zIsRunning) {
                    sequentialDrawableItem3.mBitmap = BitmapFactory.decodeResource(sequentialDrawableDecorator.mContext.getResources(), sequentialDrawableItem3.mResId);
                } else if (sequentialDrawableDecorator.mIsNeedDecodeOnUxThread) {
                    Handler workerHandler = KeyguardFingerprintUtils.getWorkerHandler();
                    if (workerHandler != null) {
                        workerHandler.post(sequentialDrawableItem3.mLoadingTaskForLowSpecUdfps);
                    }
                } else {
                    ?? r5 = new AsyncTask() { // from class: com.oplus.systemui.keyguard.view.SequentialDrawableDecorator.SequentialDrawableItem.2
                        @Override // android.os.AsyncTask
                        public final Object doInBackground(Object[] objArr) {
                            SequentialDrawableItem sequentialDrawableItem4 = SequentialDrawableItem.this;
                            sequentialDrawableItem4.mBitmap = BitmapFactory.decodeResource(SequentialDrawableDecorator.this.mContext.getResources(), SequentialDrawableItem.this.mResId);
                            return null;
                        }
                    };
                    sequentialDrawableItem3.mLoadingTask = r5;
                    r5.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                }
            }
            i++;
        }
    }
}
