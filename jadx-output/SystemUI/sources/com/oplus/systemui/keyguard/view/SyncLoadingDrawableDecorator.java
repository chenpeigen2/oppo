package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.text.TextUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;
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
/* loaded from: classes4.dex */
public abstract class SyncLoadingDrawableDecorator implements OplusAnimationDrawable.ColorAnimationDrawableDecorator {
    public static final boolean IS_DEBUG_LOG = SystemProperties.getBoolean("debug.systemui.syncloadinganim", false);
    public static final ThreadPoolExecutor sDecodePool = new ThreadPoolExecutor(4, 4, 10, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new AnonymousClass1(), new ThreadPoolExecutor.DiscardPolicy());
    public final OplusAnimationDrawable mAnimationDrawable;
    public final ArrayBlockingQueue mCaches;
    public final Context mContext;
    public volatile boolean mHasStopped;
    public final int mHeight;
    public final boolean mIsNeedDelayStart;
    public final OplusAnimationDrawable.Options mOptions;
    public Paint mPaint;
    public Bitmap mRemainBitmap;
    public final int mWidth;
    public final Object mLock = new Object();
    public final Map mMissMap = new HashMap();
    public final ArrayList mItems = new ArrayList();
    public boolean mFirstPlay = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator$1, reason: invalid class name */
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
        public final String mResName;

        public SyncLoadingDrawableItem(int i, int i2) {
            this.mResId = i;
            this.mIndex = i2;
            this.mResName = SyncLoadingDrawableDecorator.this.mContext.getResources().getResourceName(i);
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
            if (bitmapObjectFindActualIndexBitmap == null) {
                KgdLogUtil.w("SyncLoadingDrawableDecorator", "draw: Not Available! resName = " + this.mResName + ", mIndex = " + this.mIndex);
                SyncLoadingDrawableDecorator.this.updateCache(null, this.mIndex);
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
            SyncLoadingDrawableDecorator syncLoadingDrawableDecorator2 = SyncLoadingDrawableDecorator.this;
            syncLoadingDrawableDecorator2.updateCache(syncLoadingDrawableDecorator2.mRemainBitmap, this.mIndex);
            SyncLoadingDrawableDecorator.this.mRemainBitmap = bitmapObjectFindActualIndexBitmap.bitmap;
            stopAnimationDrawableIfNeeded();
        }

        public final void drawing(Bitmap bitmap, Canvas canvas) {
            if (bitmap == null || bitmap.isRecycled()) {
                if (SyncLoadingDrawableDecorator.IS_DEBUG_LOG) {
                    OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.mIndex, "SyncLoadingDrawableDecorator", new StringBuilder("bitmap not Available, target index = "));
                    return;
                }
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
            if (SyncLoadingDrawableDecorator.this.mItems.indexOf(this) != SyncLoadingDrawableDecorator.this.mItems.size() - 2 || (oplusAnimationDrawable = SyncLoadingDrawableDecorator.this.mAnimationDrawable) == null) {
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
        int identifier;
        int i;
        boolean z;
        BitmapObject bitmapObject;
        Bitmap bitmap;
        Bitmap bitmap2;
        this.mIsNeedDelayStart = false;
        boolean z2 = true;
        this.mContext = context;
        this.mAnimationDrawable = oplusAnimationDrawable;
        this.mOptions = options;
        if (ScrimUtil.isLowGaussianLevel(context, true)) {
            ThreadPoolExecutor threadPoolExecutor = sDecodePool;
            threadPoolExecutor.setCorePoolSize(2);
            threadPoolExecutor.setMaximumPoolSize(2);
        }
        sDecodePool.allowCoreThreadTimeOut(true);
        this.mCaches = new ArrayBlockingQueue(4);
        String name = options.getName();
        int frames = options.getFrames();
        int duration = options.getDuration();
        boolean z3 = options.mIsReverse;
        oplusAnimationDrawable.setOneShot(true);
        if (duration <= 20) {
            skipFrameNum = getSkipFrameNum() + 1;
            duration *= skipFrameNum;
        } else {
            skipFrameNum = 1;
        }
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        int i2 = -1;
        if (TextUtils.isEmpty(name) || !(name.equals(resources.getString(R.string.kgd_osfingerprint_fadein_anim_name)) || name.equals(resources.getString(R.string.kgd_fingerprint_fadein_anim_name)))) {
            identifier = -1;
        } else {
            this.mIsNeedDelayStart = true;
            identifier = resources.getIdentifier("kgd_osfingerprint_fadein_delay", PresentationLockIconView.DRAWABLE_DEF_TYPE, packageName);
        }
        if (!this.mIsNeedDelayStart || identifier <= 0) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (i3 < 5) {
                addDrawableFrame(identifier, duration, i);
                i3++;
                i++;
            }
            i2 = identifier;
        }
        if (z3) {
            z = true;
            for (int i4 = frames - 1; i4 >= 0; i4 -= skipFrameNum) {
                int identifier2 = resources.getIdentifier(name + '_' + i4, PresentationLockIconView.DRAWABLE_DEF_TYPE, packageName);
                if (identifier2 > 0) {
                    addDrawableFrame(identifier2, duration, i);
                    i2 = identifier2;
                    i++;
                } else {
                    KgdLogUtil.i("SyncLoadingDrawableDecorator", "cannot find drawable " + name + '_' + i4);
                }
            }
        } else {
            int i5 = 0;
            while (i5 < frames) {
                boolean z4 = z2;
                int identifier3 = resources.getIdentifier(name + '_' + i5, PresentationLockIconView.DRAWABLE_DEF_TYPE, packageName);
                if (identifier3 > 0) {
                    addDrawableFrame(identifier3, duration, i);
                    i++;
                    i2 = identifier3;
                } else {
                    KgdLogUtil.i("SyncLoadingDrawableDecorator", "cannot find drawable " + name + '_' + i5);
                }
                i5 += skipFrameNum;
                z2 = z4;
            }
            z = z2;
        }
        if (i2 >= 0) {
            addDrawableFrame(i2, duration, i);
        }
        if (this.mItems.size() > 0 && this.mItems.get(0) != null) {
            if (this.mIsNeedDelayStart) {
                synchronized (this.mLock) {
                    decodeBitmap(null, (SyncLoadingDrawableItem) this.mItems.get(5));
                }
                BitmapObject bitmapObject2 = (BitmapObject) this.mCaches.poll();
                if (bitmapObject2 != null && (bitmap2 = bitmapObject2.bitmap) != null) {
                    this.mWidth = bitmap2.getWidth();
                    this.mHeight = bitmapObject2.bitmap.getHeight();
                }
            }
            synchronized (this.mLock) {
                decodeBitmap(null, (SyncLoadingDrawableItem) this.mItems.get(0));
            }
            if (!this.mIsNeedDelayStart && (bitmapObject = (BitmapObject) this.mCaches.peek()) != null && (bitmap = bitmapObject.bitmap) != null) {
                this.mWidth = bitmap.getWidth();
                this.mHeight = bitmapObject.bitmap.getHeight();
            }
        }
        sDecodePool.allowCoreThreadTimeOut(z);
        if (options.mNecessaryScale) {
            this.mOptions.setScaleRate(options.getScaleRate() * (resources.getDisplayMetrics().densityDpi / 480.0f));
        }
    }

    private int getSkipFrameNum() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isHighFramePlatform() ? 0 : 1;
    }

    public final void addDrawableFrame(int i, int i2, int i3) {
        SyncLoadingDrawableItem syncLoadingDrawableItem = new SyncLoadingDrawableItem(i, i3);
        this.mItems.add(syncLoadingDrawableItem);
        this.mAnimationDrawable.addFrame(syncLoadingDrawableItem, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void decodeBitmap(android.graphics.Bitmap r13, com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator.SyncLoadingDrawableItem r14) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator.decodeBitmap(android.graphics.Bitmap, com.oplus.systemui.keyguard.view.SyncLoadingDrawableDecorator$SyncLoadingDrawableItem):void");
    }

    public final BitmapObject findActualIndexBitmap(int i, int i2) {
        int i3 = i2 - 1;
        if (i2 <= 0) {
            return null;
        }
        BitmapObject bitmapObject = (BitmapObject) this.mCaches.poll();
        if (bitmapObject == null) {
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
        int i4 = bitmapObject.index;
        boolean z = IS_DEBUG_LOG;
        if (z) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("mCaches poll: res = ", i4, i, ", target index = ", ", size = ");
            sbM.append(this.mCaches.size());
            KgdLogUtil.i("SyncLoadingDrawableDecorator", sbM.toString());
        }
        if (i4 == i) {
            return bitmapObject;
        }
        this.mMissMap.put(Integer.valueOf(i4), bitmapObject);
        if (z) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(i4, "mMissMap.put: index = ", "SyncLoadingDrawableDecorator");
        }
        return findActualIndexBitmap(i, i3);
    }

    @Override // com.oplus.systemui.keyguard.view.OplusAnimationDrawable.ColorAnimationDrawableDecorator
    public void onStop() {
        synchronized (this.mLock) {
            try {
                if (IS_DEBUG_LOG) {
                    KgdLogUtil.i("SyncLoadingDrawableDecorator", "onStop = " + this.mOptions.getName());
                }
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
            } catch (Throwable th) {
                throw th;
            }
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
        ThreadPoolExecutor threadPoolExecutor = sDecodePool;
        SyncLoadingDrawableDecorator$$ExternalSyntheticLambda0 syncLoadingDrawableDecorator$$ExternalSyntheticLambda0 = new SyncLoadingDrawableDecorator$$ExternalSyntheticLambda0();
        syncLoadingDrawableDecorator$$ExternalSyntheticLambda0.f$0 = this;
        syncLoadingDrawableDecorator$$ExternalSyntheticLambda0.f$1 = bitmap;
        syncLoadingDrawableDecorator$$ExternalSyntheticLambda0.f$2 = syncLoadingDrawableItem;
        VarHandle.storeStoreFence();
        syncLoadingDrawableItem.mFuture = threadPoolExecutor.submit(syncLoadingDrawableDecorator$$ExternalSyntheticLambda0);
    }

    public abstract void updateCache(Bitmap bitmap, int i);
}
