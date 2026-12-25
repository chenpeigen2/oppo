package com.oplus.charge.view.decorator;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.view.OplusAnimationDrawable;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SyncLoadingDrawableDecorator {
    public static final ThreadPoolExecutor DECODE_POOL = new ThreadPoolExecutor(8, 8, 10, TimeUnit.SECONDS, new ArrayBlockingQueue(8), new AnonymousClass1(), new ThreadPoolExecutor.DiscardPolicy());
    public final OplusAnimationDrawable mAnimationDrawable;
    public final ArrayBlockingQueue mCaches;
    public final Context mContext;
    public volatile boolean mHasStopped;
    public final int mHeight;
    public final OplusAnimationDrawable.Options mOptions;
    public Paint mPaint;
    public Bitmap mRemainBitmap;
    public final int mWidth;
    public final Object mLock = new Object();
    public final Map mMissMap = new HashMap();
    public final ArrayList mItems = new ArrayList();
    public boolean mFirstPlay = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$1, reason: invalid class name */
    public final class AnonymousClass1 implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            return thread;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BitmapObject {
        public Bitmap bitmap;
        public final int index;

        public BitmapObject(Bitmap bitmap, int i) {
            this.bitmap = bitmap;
            this.index = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SyncLoadingDrawableItem extends Drawable {
        public Future mFuture;
        public final int mIndex;
        public final int mResId;

        public SyncLoadingDrawableItem(int i, int i2) throws Resources.NotFoundException {
            this.mResId = i;
            this.mIndex = i2;
            SyncLoadingDrawableDecorator.this.mContext.getResources().getResourceName(i);
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            BitmapObject bitmapObjectFindActualIndexBitmap;
            SyncLoadingDrawableDecorator syncLoadingDrawableDecorator = SyncLoadingDrawableDecorator.this;
            if (syncLoadingDrawableDecorator.mPaint == null) {
                syncLoadingDrawableDecorator.mPaint = new Paint();
                SyncLoadingDrawableDecorator.this.mPaint.setAntiAlias(true);
            }
            SyncLoadingDrawableDecorator.this.mPaint.setColorFilter(SyncLoadingDrawableDecorator.this.mAnimationDrawable.getColorFilter());
            synchronized (SyncLoadingDrawableDecorator.this.mMissMap) {
                bitmapObjectFindActualIndexBitmap = SyncLoadingDrawableDecorator.this.findActualIndexBitmap(this.mIndex, 4);
            }
            SyncLoadingDrawableDecorator syncLoadingDrawableDecorator2 = SyncLoadingDrawableDecorator.this;
            if (bitmapObjectFindActualIndexBitmap == null) {
                syncLoadingDrawableDecorator2.updateCache(null, this.mIndex);
                drawing(SyncLoadingDrawableDecorator.this.mRemainBitmap, canvas);
                stopAnimationDrawableIfNeeded();
                return;
            }
            Bitmap bitmap = bitmapObjectFindActualIndexBitmap.bitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                SyncLoadingDrawableDecorator.this.updateCache(null, this.mIndex);
                stopAnimationDrawableIfNeeded();
                return;
            }
            drawing(bitmapObjectFindActualIndexBitmap.bitmap, canvas);
            SyncLoadingDrawableDecorator syncLoadingDrawableDecorator3 = SyncLoadingDrawableDecorator.this;
            syncLoadingDrawableDecorator3.updateCache(syncLoadingDrawableDecorator3.mRemainBitmap, this.mIndex);
            SyncLoadingDrawableDecorator.this.mRemainBitmap = bitmapObjectFindActualIndexBitmap.bitmap;
            stopAnimationDrawableIfNeeded();
        }

        public final void drawing(Bitmap bitmap, Canvas canvas) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            float scaleRate = SyncLoadingDrawableDecorator.this.mOptions.getScaleRate();
            if (scaleRate != 1.0f) {
                canvas.save();
                SyncLoadingDrawableDecorator syncLoadingDrawableDecorator = SyncLoadingDrawableDecorator.this;
                canvas.scale(scaleRate, scaleRate, syncLoadingDrawableDecorator.mWidth * 0.5f, syncLoadingDrawableDecorator.mHeight * 0.5f);
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, SyncLoadingDrawableDecorator.this.mPaint);
            if (scaleRate != 1.0f) {
                canvas.restore();
            }
        }

        public int getIndex() {
            return this.mIndex;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return SyncLoadingDrawableDecorator.this.mHeight;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return SyncLoadingDrawableDecorator.this.mWidth;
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
        public final void setBounds(int i, int i2, int i3, int i4) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z) {
        }

        public final void stopAnimationDrawableIfNeeded() {
            OplusAnimationDrawable oplusAnimationDrawable;
            if (SyncLoadingDrawableDecorator.this.mItems.indexOf(this) != SyncLoadingDrawableDecorator.this.mItems.size() - 1 || (oplusAnimationDrawable = SyncLoadingDrawableDecorator.this.mAnimationDrawable) == null) {
                return;
            }
            OplusAnimationDrawable.OnAnimationDrawableListener onAnimationDrawableListener = oplusAnimationDrawable.mOnAnimationDrawableListener;
            if (onAnimationDrawableListener != null) {
                onAnimationDrawableListener.onAnimationDrawableEnd();
            }
            SyncLoadingDrawableDecorator syncLoadingDrawableDecorator = SyncLoadingDrawableDecorator.this;
            if (syncLoadingDrawableDecorator instanceof OneshotDrawableDecorator) {
                syncLoadingDrawableDecorator.mAnimationDrawable.stop();
            }
        }
    }

    public SyncLoadingDrawableDecorator(Context context, OplusAnimationDrawable.Options options, OplusAnimationDrawable oplusAnimationDrawable) {
        int skipFrameNum;
        Bitmap bitmap;
        this.mContext = context;
        this.mAnimationDrawable = oplusAnimationDrawable;
        this.mOptions = options;
        DECODE_POOL.allowCoreThreadTimeOut(true);
        this.mCaches = new ArrayBlockingQueue(4);
        String name = options.getName();
        int frames = options.getFrames();
        int duration = options.getDuration();
        oplusAnimationDrawable.setOneShot(options.mOneshot);
        if (duration <= 20) {
            skipFrameNum = getSkipFrameNum() + 1;
            duration *= skipFrameNum;
        } else {
            skipFrameNum = 1;
        }
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        int i = 0;
        for (int i2 = 0; i2 < frames; i2 += skipFrameNum) {
            int identifier = resources.getIdentifier(name + '_' + i2, PresentationLockIconView.DRAWABLE_DEF_TYPE, packageName);
            if (identifier > 0) {
                SyncLoadingDrawableItem syncLoadingDrawableItem = new SyncLoadingDrawableItem(identifier, i);
                this.mItems.add(syncLoadingDrawableItem);
                this.mAnimationDrawable.addFrame(syncLoadingDrawableItem, duration);
                i++;
            } else {
                ChargeLogUtil.i("SyncLoadingDrawableDecorator", "cannot find drawable " + name + '_' + i2);
            }
        }
        if (this.mItems.size() > 0 && this.mItems.get(0) != null) {
            decodeBitmap(null, (SyncLoadingDrawableItem) this.mItems.get(0));
            BitmapObject bitmapObject = (BitmapObject) this.mCaches.peek();
            if (bitmapObject != null && (bitmap = bitmapObject.bitmap) != null) {
                this.mWidth = bitmap.getWidth();
                this.mHeight = bitmapObject.bitmap.getHeight();
            }
        }
        DECODE_POOL.allowCoreThreadTimeOut(true);
        if (options.mNecessaryScale) {
            this.mOptions.setScaleRate(options.getScaleRate() * (resources.getDisplayMetrics().densityDpi / 480.0f));
        }
    }

    private int getSkipFrameNum() {
        return ChargeUtil.getIsHighFramePlatform() ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void decodeBitmap(android.graphics.Bitmap r5, com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator.SyncLoadingDrawableItem r6) {
        /*
            r4 = this;
            int r0 = r6.mResId
            int r6 = r6.mIndex
            android.content.Context r1 = r4.mContext
            android.content.res.Resources r1 = r1.getResources()
            java.io.InputStream r0 = r1.openRawResource(r0)
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            r2 = 1
            if (r5 == 0) goto L20
            boolean r3 = r5.isRecycled()
            if (r3 != 0) goto L20
            r1.inBitmap = r5
            r1.inSampleSize = r2
        L20:
            r1.inMutable = r2
            r5 = 0
            android.content.Context r2 = r4.mContext     // Catch: java.lang.Throwable -> L50 java.lang.IllegalArgumentException -> L54
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Throwable -> L50 java.lang.IllegalArgumentException -> L54
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeResourceStream(r2, r5, r0, r5, r1)     // Catch: java.lang.Throwable -> L50 java.lang.IllegalArgumentException -> L54
            r1.inBitmap = r5     // Catch: java.lang.Throwable -> L4e java.lang.IllegalArgumentException -> L55
            java.lang.Object r5 = r4.mLock
            monitor-enter(r5)
            if (r2 == 0) goto L45
            boolean r1 = r4.mHasStopped     // Catch: java.lang.Throwable -> L43
            if (r1 != 0) goto L45
            java.util.concurrent.ArrayBlockingQueue r4 = r4.mCaches     // Catch: java.lang.Throwable -> L43
            com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$BitmapObject r1 = new com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$BitmapObject     // Catch: java.lang.Throwable -> L43
            r1.<init>(r2, r6)     // Catch: java.lang.Throwable -> L43
            r4.offer(r1)     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            r4 = move-exception
            goto L4c
        L45:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L7d
            r0.close()     // Catch: java.io.IOException -> L7d
            return
        L4c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L43
            throw r4
        L4e:
            r5 = move-exception
            goto L80
        L50:
            r1 = move-exception
            r2 = r5
            r5 = r1
            goto L80
        L54:
            r2 = r5
        L55:
            r1.inBitmap = r5     // Catch: java.lang.Throwable -> L4e
            android.content.Context r3 = r4.mContext     // Catch: java.lang.Throwable -> L4e
            android.content.res.Resources r3 = r3.getResources()     // Catch: java.lang.Throwable -> L4e
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeResourceStream(r3, r5, r0, r5, r1)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r1 = r4.mLock
            monitor-enter(r1)
            if (r5 == 0) goto L77
            boolean r2 = r4.mHasStopped     // Catch: java.lang.Throwable -> L75
            if (r2 != 0) goto L77
            java.util.concurrent.ArrayBlockingQueue r4 = r4.mCaches     // Catch: java.lang.Throwable -> L75
            com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$BitmapObject r2 = new com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$BitmapObject     // Catch: java.lang.Throwable -> L75
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L75
            r4.offer(r2)     // Catch: java.lang.Throwable -> L75
            goto L77
        L75:
            r4 = move-exception
            goto L7e
        L77:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L7d
            r0.close()     // Catch: java.io.IOException -> L7d
        L7d:
            return
        L7e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L75
            throw r4
        L80:
            java.lang.Object r1 = r4.mLock
            monitor-enter(r1)
            if (r2 == 0) goto L96
            boolean r3 = r4.mHasStopped     // Catch: java.lang.Throwable -> L94
            if (r3 != 0) goto L96
            java.util.concurrent.ArrayBlockingQueue r4 = r4.mCaches     // Catch: java.lang.Throwable -> L94
            com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$BitmapObject r3 = new com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$BitmapObject     // Catch: java.lang.Throwable -> L94
            r3.<init>(r2, r6)     // Catch: java.lang.Throwable -> L94
            r4.offer(r3)     // Catch: java.lang.Throwable -> L94
            goto L96
        L94:
            r4 = move-exception
            goto L9d
        L96:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L9c
            r0.close()     // Catch: java.io.IOException -> L9c
        L9c:
            throw r5
        L9d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L94
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator.decodeBitmap(android.graphics.Bitmap, com.oplus.charge.view.decorator.SyncLoadingDrawableDecorator$SyncLoadingDrawableItem):void");
    }

    public final BitmapObject findActualIndexBitmap(int i, int i2) {
        int i3 = i2 - 1;
        if (i2 <= 0) {
            return null;
        }
        BitmapObject bitmapObject = (BitmapObject) this.mCaches.poll();
        if (bitmapObject != null) {
            int i4 = bitmapObject.index;
            if (i4 == i) {
                return bitmapObject;
            }
            this.mMissMap.put(Integer.valueOf(i4), bitmapObject);
            return findActualIndexBitmap(i, i3);
        }
        BitmapObject bitmapObject2 = (BitmapObject) this.mMissMap.get(Integer.valueOf(i));
        if (bitmapObject2 != null) {
            this.mMissMap.remove(Integer.valueOf(i));
            return bitmapObject2;
        }
        if (i >= 3) {
            return findActualIndexBitmap(i - 1, i3);
        }
        return null;
    }

    public abstract void onStart();

    public void onStop() {
        synchronized (this.mLock) {
            this.mHasStopped = true;
            this.mFirstPlay = false;
            for (int size = this.mItems.size() - 1; size >= 0; size--) {
                SyncLoadingDrawableItem syncLoadingDrawableItem = (SyncLoadingDrawableItem) this.mItems.get(size);
                syncLoadingDrawableItem.getClass();
                try {
                    Future future = syncLoadingDrawableItem.mFuture;
                    if (future != null && !future.isDone()) {
                        syncLoadingDrawableItem.mFuture.cancel(true);
                        syncLoadingDrawableItem.mFuture = null;
                    }
                } catch (Exception unused) {
                }
            }
            releaseBitmaps();
        }
    }

    public final void releaseBitmaps() {
        Bitmap bitmap;
        Bitmap bitmap2;
        synchronized (this.mCaches) {
            while (!this.mCaches.isEmpty()) {
                try {
                    BitmapObject bitmapObject = (BitmapObject) this.mCaches.poll();
                    if (bitmapObject != null && (bitmap2 = bitmapObject.bitmap) != null) {
                        bitmap2.recycle();
                        bitmapObject.bitmap = null;
                    }
                } finally {
                }
            }
        }
        synchronized (this.mMissMap) {
            try {
                Iterator it = ((HashMap) this.mMissMap).entrySet().iterator();
                while (it.hasNext()) {
                    BitmapObject bitmapObject2 = (BitmapObject) ((Map.Entry) it.next()).getValue();
                    if (bitmapObject2 != null && (bitmap = bitmapObject2.bitmap) != null) {
                        bitmap.recycle();
                    }
                }
                this.mMissMap.clear();
            } finally {
            }
        }
        Bitmap bitmap3 = this.mRemainBitmap;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        this.mRemainBitmap.recycle();
        this.mRemainBitmap = null;
    }

    public final void update(Bitmap bitmap, SyncLoadingDrawableItem syncLoadingDrawableItem) {
        syncLoadingDrawableItem.getClass();
        try {
            Future future = syncLoadingDrawableItem.mFuture;
            if (future != null && !future.isDone()) {
                syncLoadingDrawableItem.mFuture.cancel(true);
                syncLoadingDrawableItem.mFuture = null;
            }
        } catch (Exception unused) {
        }
        ThreadPoolExecutor threadPoolExecutor = DECODE_POOL;
        SyncLoadingDrawableDecorator$$ExternalSyntheticLambda0 syncLoadingDrawableDecorator$$ExternalSyntheticLambda0 = new SyncLoadingDrawableDecorator$$ExternalSyntheticLambda0();
        syncLoadingDrawableDecorator$$ExternalSyntheticLambda0.f$0 = this;
        syncLoadingDrawableDecorator$$ExternalSyntheticLambda0.f$1 = bitmap;
        syncLoadingDrawableDecorator$$ExternalSyntheticLambda0.f$2 = syncLoadingDrawableItem;
        VarHandle.storeStoreFence();
        syncLoadingDrawableItem.mFuture = threadPoolExecutor.submit(syncLoadingDrawableDecorator$$ExternalSyntheticLambda0);
    }

    public abstract void updateCache(Bitmap bitmap, int i);
}
