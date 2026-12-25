package com.oplus.posteffect.image;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.util.LongSparseArray;
import com.oplus.posteffect.util.Log;
import com.oplus.posteffect.util.SystemApiUtilKt;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BlurImageManagerImpl implements BlurImageManager {
    private final ColorSpace colorSpace;
    private final Object lock = new Object();
    private final LongSparseArray<ImageSource> imageSourcesMap = new LongSparseArray<>();
    private final Lazy emptyBitmap$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0() { // from class: com.oplus.posteffect.image.BlurImageManagerImpl$emptyBitmap$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bitmap.createBitmap(0, 0, Bitmap.Config.RGB_565);
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImageCleaner implements Function0 {
        private final WeakReference<ImageSource> sourceRef;

        public ImageCleaner(ImageSource imageSource) {
            this.sourceRef = new WeakReference<>(imageSource);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ImageSource imageSource = this.sourceRef.get();
            if (imageSource == null) {
                Log.e("BlurImageManager", "[ImageCleaner] can't find source of image");
            } else {
                BlurImageManagerImpl.access$releaseBlurImage(BlurImageManagerImpl.this, imageSource);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImageSource {
        private final Bitmap bitmap;
        public final long bufferId;
        private final Object imageLock = new Object();
        public volatile boolean isReleased;
        public int refCount;

        public ImageSource(long j, Bitmap bitmap, HardwareBuffer hardwareBuffer, ColorSpace colorSpace) {
            this.bufferId = j;
            this.bitmap = bitmap;
        }

        public final void decRef() {
            synchronized (this.imageLock) {
                try {
                    int i = this.refCount;
                    if (i == 0) {
                        Log.e("BlurImageManager", "[ImageSource.decRef] id=" + this.bufferId + " no reference already");
                        if (!this.isReleased) {
                            this.isReleased = true;
                            this.bitmap.recycle();
                        }
                    } else {
                        int i2 = i - 1;
                        this.refCount = i2;
                        if (i2 == 0 && !this.isReleased) {
                            this.isReleased = true;
                            this.bitmap.recycle();
                        }
                    }
                } finally {
                }
            }
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final long getBufferId() {
            return this.bufferId;
        }

        public final boolean incRef() {
            boolean z;
            synchronized (this.imageLock) {
                try {
                    if (this.refCount == 0 && this.isReleased) {
                        Log.e("BlurImageManager", "[ImageSource.incRef] id=" + this.bufferId + " reuse a released instance");
                        z = false;
                    } else {
                        this.refCount++;
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public final void setReleased(boolean z) {
            this.isReleased = z;
        }
    }

    public BlurImageManagerImpl(ColorSpace colorSpace) {
        this.colorSpace = colorSpace;
    }

    public static final void access$releaseBlurImage(BlurImageManagerImpl blurImageManagerImpl, ImageSource imageSource) {
        blurImageManagerImpl.getClass();
        imageSource.decRef();
        if (imageSource.isReleased) {
            synchronized (blurImageManagerImpl.lock) {
                LongSparseArray<ImageSource> longSparseArray = blurImageManagerImpl.imageSourcesMap;
                long bufferId = imageSource.getBufferId();
                if (longSparseArray.get(bufferId) == imageSource) {
                    longSparseArray.remove(bufferId);
                }
            }
        }
    }

    private final Bitmap getEmptyBitmap() {
        return (Bitmap) this.emptyBitmap$delegate.getValue();
    }

    public final ContentImage generateBlurImage(HardwareBuffer hardwareBuffer) {
        HardwareBuffer hardwareBuffer2;
        ContentImage contentImage;
        synchronized (this.lock) {
            long id = hardwareBuffer.getId();
            boolean z = this.imageSourcesMap.get(id) == null;
            if (z) {
                Bitmap bitmapCreateBitmapFromHardwareBuffer = SystemApiUtilKt.createBitmapFromHardwareBuffer(hardwareBuffer, null);
                if (bitmapCreateBitmapFromHardwareBuffer == null) {
                    Log.e("BlurImageManager", "[generateBlurImage] fail to create bitmap from buffer");
                    return new ContentImage(getEmptyBitmap(), new Function0() { // from class: com.oplus.posteffect.image.BlurImageManagerImpl$generateBlurImage$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Unit.INSTANCE;
                        }
                    });
                }
                hardwareBuffer2 = hardwareBuffer;
                this.imageSourcesMap.put(id, new ImageSource(id, bitmapCreateBitmapFromHardwareBuffer, hardwareBuffer2, this.colorSpace));
            } else {
                hardwareBuffer2 = hardwareBuffer;
            }
            ImageSource imageSource = this.imageSourcesMap.get(id);
            if (imageSource.incRef()) {
                contentImage = new ContentImage(imageSource.getBitmap(), new ImageCleaner(imageSource));
            } else if (z) {
                Log.e("BlurImageManager", "[generateBlurImage] unexpected error, return empty bitmap");
                contentImage = new ContentImage(getEmptyBitmap(), new Function0() { // from class: com.oplus.posteffect.image.BlurImageManagerImpl$generateBlurImage$1$2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        return Unit.INSTANCE;
                    }
                });
            } else {
                this.imageSourcesMap.remove(id);
                contentImage = generateBlurImage(hardwareBuffer2);
            }
            return contentImage;
        }
    }

    @Override // com.oplus.posteffect.image.BlurImageManager
    public ContentImage getImage(HardwareBuffer hardwareBuffer) {
        if (hardwareBuffer.isClosed()) {
            return null;
        }
        return generateBlurImage(hardwareBuffer);
    }

    @Override // com.oplus.posteffect.image.BlurImageManager
    public ContentImage requireImage(HardwareBuffer hardwareBuffer) {
        if (!hardwareBuffer.isClosed()) {
            return generateBlurImage(hardwareBuffer);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("buffer is already closed");
        return null;
    }
}
