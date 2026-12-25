package com.android.systemui.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Trace;
import android.util.Log;
import android.util.Size;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.graphics.ImageLoader;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ImageLoaderImpl implements ImageLoader {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ImageLoader";
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context defaultContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final void access$configureDecoderForMaximumSize(Companion companion, ImageDecoder imageDecoder, Size size, int i, int i2) throws ImageLoader.OversizedImageException {
            companion.getClass();
            int width = size.getWidth();
            int height = size.getHeight();
            if (width > 4096 || height > 4096) {
                Log.e(ImageLoaderImpl.TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Image dimensions (", width, height, SurfaceAnimValueHolder.PROPERTY_X, ") exceed the maximum 4096x4096"));
                throw new ImageLoader.OversizedImageException(MutableVectorKt$$ExternalSyntheticOutline0.m("Image dimensions (", width, height, SurfaceAnimValueHolder.PROPERTY_X, ") exceed the maximum allowed size."));
            }
            if (i == 0 && i2 == 0) {
                return;
            }
            if (width > i || height > i2) {
                float fMin = Math.min(i <= 0 ? 1.0f : i / size.getWidth(), i2 <= 0 ? 1.0f : i2 / size.getHeight());
                if (fMin < 1.0f) {
                    int i3 = (int) (width * fMin);
                    int i4 = (int) (height * fMin);
                    if (Log.isLoggable(ImageLoaderImpl.TAG, 3)) {
                        ExifInterface$$ExternalSyntheticOutline1.m("Configured image size to ", i3, i4, " x ", ImageLoaderImpl.TAG);
                    }
                    imageDecoder.setTargetSize(i3, i4);
                }
            }
        }

        public static final Resources access$resolveResourcesForIcon(Companion companion, Context context, Icon icon) {
            companion.getClass();
            if (icon.getType() != 2) {
                return null;
            }
            Resources resources = icon.getResources();
            if (resources != null) {
                return resources;
            }
            String resPackage = icon.getResPackage();
            if (resPackage.length() == 0 || context.getPackageName().equals(resPackage)) {
                return context.getResources();
            }
            if ("android".equals(resPackage)) {
                return Resources.getSystem();
            }
            PackageManager packageManager = context.getPackageManager();
            try {
                return packageManager.getResourcesForApplication(packageManager.getApplicationInfo(resPackage, 9216));
            } catch (PackageManager.NameNotFoundException e) {
                Log.w(ImageLoaderImpl.TAG, "Failed to resolve resource package", e);
                return null;
            }
        }

        public static final ImageDecoder.Source access$toImageDecoderSource(Companion companion, ImageLoader.Source source, Context context) {
            ImageDecoder.Source sourceCreateSource;
            companion.getClass();
            if (source instanceof ImageLoader.Res) {
                ImageLoader.Res res = (ImageLoader.Res) source;
                Context context2 = res.getContext();
                if (context2 != null) {
                    context = context2;
                }
                sourceCreateSource = ImageDecoder.createSource(context.getResources(), res.getResId());
            } else if (source instanceof ImageLoader.File) {
                sourceCreateSource = ImageDecoder.createSource(((ImageLoader.File) source).getFile());
            } else if (source instanceof ImageLoader.Uri) {
                ImageLoader.Uri uri = (ImageLoader.Uri) source;
                Context context3 = uri.getContext();
                if (context3 != null) {
                    context = context3;
                }
                sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uri.getUri());
            } else {
                if (!(source instanceof ImageLoader.InputStream)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ImageLoader.InputStream inputStream = (ImageLoader.InputStream) source;
                Context context4 = inputStream.getContext();
                if (context4 != null) {
                    context = context4;
                }
                sourceCreateSource = ImageDecoder.createSource(context.getResources(), inputStream.getInputStream());
            }
            sourceCreateSource.getClass();
            return sourceCreateSource;
        }

        public static /* synthetic */ void getDO_NOT_RESIZE$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.graphics.ImageLoaderImpl$loadBitmap$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $allocator;
        final /* synthetic */ int $maxHeight;
        final /* synthetic */ int $maxWidth;
        final /* synthetic */ ImageLoader.Source $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ImageLoader.Source source, int i, int i2, int i3, Continuation continuation) {
            super(2, continuation);
            this.$source = source;
            this.$maxWidth = i;
            this.$maxHeight = i2;
            this.$allocator = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImageLoaderImpl.this.new AnonymousClass2(this.$source, this.$maxWidth, this.$maxHeight, this.$allocator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return ImageLoaderImpl.this.loadBitmapSync(this.$source, this.$maxWidth, this.$maxHeight, this.$allocator);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.graphics.ImageLoaderImpl$loadDrawable$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13342 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $allocator;
        final /* synthetic */ int $maxHeight;
        final /* synthetic */ int $maxWidth;
        final /* synthetic */ ImageLoader.Source $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13342(ImageLoader.Source source, int i, int i2, int i3, Continuation continuation) {
            super(2, continuation);
            this.$source = source;
            this.$maxWidth = i;
            this.$maxHeight = i2;
            this.$allocator = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImageLoaderImpl.this.new C13342(this.$source, this.$maxWidth, this.$maxHeight, this.$allocator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13342) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return ImageLoaderImpl.this.loadDrawableSync(this.$source, this.$maxWidth, this.$maxHeight, this.$allocator);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.graphics.ImageLoaderImpl$loadDrawable$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $allocator;
        final /* synthetic */ Context $context;
        final /* synthetic */ Icon $icon;
        final /* synthetic */ int $maxHeight;
        final /* synthetic */ int $maxWidth;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Icon icon, Context context, int i, int i2, int i3, Continuation continuation) {
            super(2, continuation);
            this.$icon = icon;
            this.$context = context;
            this.$maxWidth = i;
            this.$maxHeight = i2;
            this.$allocator = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImageLoaderImpl.this.new AnonymousClass4(this.$icon, this.$context, this.$maxWidth, this.$maxHeight, this.$allocator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return ImageLoaderImpl.this.loadDrawableSync(this.$icon, this.$context, this.$maxWidth, this.$maxHeight, this.$allocator);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.graphics.ImageLoaderImpl$loadSize$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13352 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Icon $icon;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13352(Icon icon, Context context, Continuation continuation) {
            super(2, continuation);
            this.$icon = icon;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImageLoaderImpl.this.new C13352(this.$icon, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13352) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return ImageLoaderImpl.this.loadSizeSync(this.$icon, this.$context);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public ImageLoaderImpl(Context context, CoroutineDispatcher coroutineDispatcher) {
        this.defaultContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    private static /* synthetic */ void getDefaultContext$annotations() {
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Object loadBitmap(ImageLoader.Source source, int i, int i2, int i3, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(source, i, i2, i3, null), continuation);
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Bitmap loadBitmapSync(ImageDecoder.Source source, int i, int i2, int i3) {
        String str = Trace.isTagEnabled(4096L) ? "ImageLoader#loadBitmap" : null;
        int i4 = 0;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            try {
                ImageLoaderImpl$loadBitmapSync$1$1 imageLoaderImpl$loadBitmapSync$1$1 = new ImageLoaderImpl$loadBitmapSync$1$1(i4);
                imageLoaderImpl$loadBitmapSync$1$1.$maxWidth = i;
                imageLoaderImpl$loadBitmapSync$1$1.$maxHeight = i2;
                imageLoaderImpl$loadBitmapSync$1$1.$allocator = i3;
                VarHandle.storeStoreFence();
                Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, imageLoaderImpl$loadBitmapSync$1$1);
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return bitmapDecodeBitmap;
            } catch (Exception e) {
                Log.w(TAG, "Failed to load source " + source, e);
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return null;
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Object loadDrawable(Icon icon, Context context, int i, int i2, int i3, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass4(icon, context, i, i2, i3, null), continuation);
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Drawable loadDrawableSync(Icon icon, Context context, int i, int i2, int i3) {
        Drawable bitmapDrawable;
        Drawable drawableLoadDrawableSync;
        Drawable drawable = null;
        String str = Trace.isTagEnabled(4096L) ? "ImageLoader#loadDrawable" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            switch (icon.getType()) {
                case 1:
                    bitmapDrawable = new BitmapDrawable(context.getResources(), icon.getBitmap());
                    break;
                case 2:
                    Resources resourcesAccess$resolveResourcesForIcon = Companion.access$resolveResourcesForIcon(Companion, context, icon);
                    if (resourcesAccess$resolveResourcesForIcon != null && (drawableLoadDrawableSync = loadDrawableSync(ImageDecoder.createSource(resourcesAccess$resolveResourcesForIcon, icon.getResId()), i, i2, i3)) != null) {
                        bitmapDrawable = drawableLoadDrawableSync;
                        break;
                    } else {
                        bitmapDrawable = loadIconDrawable(icon, context);
                        break;
                    }
                    break;
                case 3:
                    bitmapDrawable = loadDrawableSync(ImageDecoder.createSource(icon.getDataBytes(), icon.getDataOffset(), icon.getDataLength()), i, i2, i3);
                    break;
                case 4:
                case 6:
                    bitmapDrawable = loadDrawableSync(ImageDecoder.createSource(context.getContentResolver(), icon.getUri()), i, i2, i3);
                    break;
                case 5:
                    bitmapDrawable = new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), icon.getBitmap()));
                    break;
                default:
                    bitmapDrawable = loadIconDrawable(icon, context);
                    break;
            }
            if (bitmapDrawable != null) {
                Companion.getClass();
                if (icon.hasTint()) {
                    bitmapDrawable.mutate();
                    bitmapDrawable.setTintList(icon.getTintList());
                    bitmapDrawable.setTintBlendMode(icon.getTintBlendMode());
                }
                drawable = bitmapDrawable;
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
            return drawable;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Drawable loadIconDrawable(Icon icon, Context context) {
        Drawable drawableLoadDrawable = icon.loadDrawable(context);
        if (drawableLoadDrawable != null) {
            return drawableLoadDrawable;
        }
        Log.w(TAG, "Failed to load drawable for " + icon);
        return null;
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Object loadSize(Icon icon, Context context, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C13352(icon, context, null), continuation);
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Size loadSizeSync(ImageDecoder.Source source) {
        try {
            return ImageDecoder.decodeHeader(source).getSize();
        } catch (Exception e) {
            Log.w(TAG, "Failed to load source " + source, e);
            return null;
        }
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Object loadDrawable(ImageLoader.Source source, int i, int i2, int i3, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C13342(source, i, i2, i3, null), continuation);
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Size loadSizeSync(Icon icon, Context context) {
        int type = icon.getType();
        if (type == 4 || type == 6) {
            return loadSizeSync(ImageDecoder.createSource(context.getContentResolver(), icon.getUri()));
        }
        return null;
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Bitmap loadBitmapSync(ImageLoader.Source source, int i, int i2, int i3) {
        try {
            return loadBitmapSync(Companion.access$toImageDecoderSource(Companion, source, this.defaultContext), i, i2, i3);
        } catch (Resources.NotFoundException e) {
            Log.w(TAG, "Couldn't load resource " + source, e);
            return null;
        }
    }

    @Override // com.android.systemui.graphics.ImageLoader
    public Drawable loadDrawableSync(ImageDecoder.Source source, int i, int i2, int i3) {
        String str = Trace.isTagEnabled(4096L) ? "ImageLoader#loadDrawable" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            try {
                ImageLoaderImpl$loadBitmapSync$1$1 imageLoaderImpl$loadBitmapSync$1$1 = new ImageLoaderImpl$loadBitmapSync$1$1(2);
                imageLoaderImpl$loadBitmapSync$1$1.$maxWidth = i;
                imageLoaderImpl$loadBitmapSync$1$1.$maxHeight = i2;
                imageLoaderImpl$loadBitmapSync$1$1.$allocator = i3;
                VarHandle.storeStoreFence();
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, imageLoaderImpl$loadBitmapSync$1$1);
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return drawableDecodeDrawable;
            } catch (Exception e) {
                Log.w(TAG, "Failed to load source " + source, e);
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return null;
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.graphics.ImageLoader
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public Drawable loadDrawableSync(ImageLoader.Source source, int i, int i2, int i3) throws IOException {
        Drawable drawable = null;
        String str = Trace.isTagEnabled(4096L) ? "ImageLoader#loadDrawable" : null;
        int i4 = 1;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            try {
                ImageDecoder.Source sourceAccess$toImageDecoderSource = Companion.access$toImageDecoderSource(Companion, source, this.defaultContext);
                ImageLoaderImpl$loadBitmapSync$1$1 imageLoaderImpl$loadBitmapSync$1$1 = new ImageLoaderImpl$loadBitmapSync$1$1(i4);
                imageLoaderImpl$loadBitmapSync$1$1.$maxWidth = i;
                imageLoaderImpl$loadBitmapSync$1$1.$maxHeight = i2;
                imageLoaderImpl$loadBitmapSync$1$1.$allocator = i3;
                VarHandle.storeStoreFence();
                drawable = ImageDecoder.decodeDrawable(sourceAccess$toImageDecoderSource, imageLoaderImpl$loadBitmapSync$1$1);
            } catch (Exception e) {
                try {
                    if (!(e instanceof ImageLoader.OversizedImageException) && (source instanceof ImageLoader.Res)) {
                        Context context = ((ImageLoader.Res) source).getContext();
                        if (context == null) {
                            context = this.defaultContext;
                        }
                        Resources resources = context.getResources();
                        int resId = ((ImageLoader.Res) source).getResId();
                        Resources.Theme theme = context.getTheme();
                        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                        drawable = resources.getDrawable(resId, theme);
                    }
                } catch (Resources.NotFoundException e2) {
                    Log.w(TAG, "Couldn't load resource " + source, e2);
                }
            }
            return drawable;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
