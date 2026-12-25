package com.oplus.effectengine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.effectengine.annotation.Implementation;
import com.oplus.glcomponent.GlobalConfig;
import com.oplus.glcomponent.gl.texture.Texture;
import com.oplus.glcomponent.gl.texture.texturedata.HwBufferTextureData;
import com.oplus.glcomponent.utils.Debugger;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusEffect implements ImageReader.OnImageAvailableListener {
    public static final Companion Companion = new Companion(null);
    public static final int FORMAT_R5G6B5 = 0;
    public static final int FORMAT_R8G8B8A8 = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_PREPARED = 1;
    public static final String TAG = "OplusEffect";
    private EffectResultCallback callback;
    private Handler callbackHandler;
    private EGLContext context;
    private EGLDisplay display;
    private ImageReader effectReader;
    private EGL10 egl;
    private EGLConfig eglConfig;
    private EGLSurface eglSurface;
    private boolean enableDebug;
    private Bitmap finalBitmap;
    private long glThreadId;
    private Texture originTexture;
    private int resultHeight;
    private int resultWidth;
    private int state;
    private Surface surface;
    private final ArrayList<EffectRenderer> rendererList = new ArrayList<>();
    private boolean highQuality = true;
    private final Object asyncLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ProxyHandler<T> implements InvocationHandler {
        private final long glThread;
        private final T target;

        public ProxyHandler(long j, T t) {
            this.glThread = j;
            this.target = t;
        }

        private final Object getDefaultReturnValue(Method method) {
            Debugger.INSTANCE.d(OplusEffect.TAG, "getDefaultReturnValue: returnType = " + method.getReturnType());
            Class cls = Boolean.TYPE;
            if (!Intrinsics.areEqual(cls, method.getReturnType()) && !Intrinsics.areEqual(cls, method.getReturnType())) {
                Class cls2 = Integer.TYPE;
                if (Intrinsics.areEqual(cls2, method.getReturnType()) || Intrinsics.areEqual(cls2, method.getReturnType())) {
                    return 0;
                }
                if (String.class.equals(method.getReturnType())) {
                    return "";
                }
                return null;
            }
            return Boolean.FALSE;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            try {
                if (this.glThread != Thread.currentThread().getId()) {
                    Debugger debugger = Debugger.INSTANCE;
                    StringBuilder sb = new StringBuilder();
                    T t = this.target;
                    t.getClass();
                    sb.append(Reflection.getOrCreateKotlinClass(t.getClass()).getSimpleName());
                    sb.append(KeyguardQuickAffordanceInteractor.DELIMITER);
                    sb.append(method != null ? method.getName() : null);
                    sb.append(" call in different thread: gl: ");
                    sb.append(this.glThread);
                    sb.append(" , current: ");
                    sb.append(Thread.currentThread().getId());
                    debugger.d(OplusEffect.TAG, sb.toString());
                }
                if (method == null) {
                    return null;
                }
                T t2 = this.target;
                if (objArr == null) {
                    objArr = new Object[0];
                }
                return method.invoke(t2, Arrays.copyOf(objArr, objArr.length));
            } catch (InvocationTargetException e) {
                Debugger debugger2 = Debugger.INSTANCE;
                StringBuilder sb2 = new StringBuilder("error invoke ");
                sb2.append(method != null ? method.getName() : null);
                sb2.append(", ");
                sb2.append(e.getMessage());
                debugger2.e(OplusEffect.TAG, sb2.toString());
                if (method != null) {
                    return this.getDefaultReturnValue(method);
                }
                return null;
            }
        }
    }

    public OplusEffect(Context context) {
        GlobalConfig.INSTANCE.initGlobalConfig(context.getApplicationContext());
    }

    private final void checkThread() {
        if (this.glThreadId == Thread.currentThread().getId()) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("method invoke in different thread");
    }

    private final Bitmap convertImageToBitmap(Image image) {
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int pixelStride = plane.getPixelStride();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((plane.getRowStride() - (image.getWidth() * pixelStride)) / pixelStride) + image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
        buffer.clear();
        return bitmapCreateBitmap;
    }

    private final Bitmap getSoftwareBitmap() {
        int i = this.resultWidth;
        int i2 = this.resultHeight;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i * i2 * 4).order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, byteBufferOrder);
        byteBufferOrder.rewind();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferOrder);
        byteBufferOrder.clear();
        return bitmapCreateBitmap;
    }

    @SuppressLint({"WrongConstant"})
    private final boolean initEGL(int i, int i2, Bitmap.Config config) {
        this.resultWidth = i;
        this.resultHeight = i2;
        this.highQuality = config == Bitmap.Config.ARGB_8888;
        if (i < 0 || i2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m("The result width and height must >= 0");
            return false;
        }
        Debugger debugger = Debugger.INSTANCE;
        debugger.d("initContext: in thread:  " + Thread.currentThread().getId());
        this.glThreadId = Thread.currentThread().getId();
        ImageReader imageReaderNewInstance = ImageReader.newInstance(this.resultWidth, this.resultHeight, 34, 1, 256L);
        this.effectReader = imageReaderNewInstance;
        this.surface = imageReaderNewInstance != null ? imageReaderNewInstance.getSurface() : null;
        ImageReader imageReader = this.effectReader;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(this, this.callbackHandler);
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.display = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            this.display = null;
            debugger.e(TAG, "eglGEtDisplay failed: " + debugger.checkGlError());
            return false;
        }
        if (!egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            debugger.e(TAG, "eglInitialize failed: " + debugger.checkGlError());
            return false;
        }
        EGLConfig[] eGLConfigArr = {null};
        EGLDisplay eGLDisplay = this.display;
        eGLDisplay.getClass();
        egl10.eglChooseConfig(eGLDisplay, new int[]{12352, 64, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12339, 4, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.eglConfig = eGLConfig;
        if (eGLConfig == null) {
            debugger.e(TAG, "can not find request config: " + debugger.checkGlError());
            return false;
        }
        EGLDisplay eGLDisplay2 = this.display;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, 3, 12344});
        this.context = eGLContextEglCreateContext;
        if (eGLContextEglCreateContext == null || Intrinsics.areEqual(eGLContextEglCreateContext, eGLContext)) {
            this.context = null;
            debugger.e(TAG, "create context error: " + debugger.checkGlError());
            return false;
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(this.display, this.eglConfig, this.surface, null);
        this.eglSurface = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface == null || Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL10.EGL_NO_SURFACE)) {
            String strCheckGlError = debugger.checkGlError();
            if (strCheckGlError != null) {
                debugger.e(TAG, "create eglSurface error: ".concat(strCheckGlError));
            }
            return false;
        }
        EGLDisplay eGLDisplay3 = this.display;
        EGLSurface eGLSurface = this.eglSurface;
        if (!egl10.eglMakeCurrent(eGLDisplay3, eGLSurface, eGLSurface, this.context)) {
            debugger.e(TAG, "make current error: " + debugger.checkGlError());
            return false;
        }
        String strCheckGlError2 = debugger.checkGlError();
        if (strCheckGlError2 != null) {
            debugger.e(TAG, "init egl context error: ".concat(strCheckGlError2));
        }
        this.egl = egl10;
        return true;
    }

    private final void printBitmap(Bitmap bitmap) {
        Debugger.INSTANCE.d(TAG, "start: " + bitmap.getWidth() + " x " + bitmap.getHeight());
        int iMin = Math.min(bitmap.getWidth(), 10);
        int iMin2 = Math.min(bitmap.getHeight(), 10);
        StringBuilder sb = new StringBuilder(OplusKeyguardSimInputViewController.LINE_BREAKS);
        for (int i = 0; i < iMin2; i++) {
            for (int i2 = 0; i2 < iMin; i2++) {
                int pixel = bitmap.getPixel(i2, i);
                sb.append("r");
                sb.append(Color.red(pixel));
                sb.append("g");
                sb.append(Color.green(pixel));
                sb.append(HangViewsConstants.JSON_ITEM_BLACK);
                sb.append(Color.blue(pixel));
                sb.append("a");
                sb.append(Color.alpha(pixel));
                sb.append(" , ");
            }
            sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        }
        Debugger.INSTANCE.d(TAG, sb.toString());
    }

    private final void printTexture() {
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode() && this.enableDebug && this.originTexture != null) {
            int[] iArr = {0};
            GLES20.glGenFramebuffers(1, iArr, 0);
            debugger.d(TAG, "tmp fbo = " + iArr[0]);
            GLES20.glBindFramebuffer(36160, iArr[0]);
            Texture texture = this.originTexture;
            texture.getClass();
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, texture.getHandle(), 0);
            Bitmap softwareBitmap = getSoftwareBitmap();
            if (softwareBitmap != null) {
                debugger.d(TAG, "print texture");
                printBitmap(softwareBitmap);
                softwareBitmap.recycle();
            }
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glDeleteFramebuffers(1, iArr, 0);
        }
    }

    private final boolean uploadHwBuffer(HardwareBuffer hardwareBuffer) {
        Texture texture = new Texture(new HwBufferTextureData(hardwareBuffer));
        this.originTexture = texture;
        Texture.TextureWrap textureWrap = Texture.TextureWrap.MirroredRepeat;
        texture.setWrap(textureWrap, textureWrap);
        Debugger debugger = Debugger.INSTANCE;
        String strCheckGlError = debugger.checkGlError();
        if (strCheckGlError != null) {
            debugger.e(TAG, strCheckGlError);
            return false;
        }
        StringBuilder sb = new StringBuilder("upload hw buffer: create texture: ");
        Texture texture2 = this.originTexture;
        sb.append(texture2 != null ? Integer.valueOf(texture2.getHandle()) : null);
        debugger.dd(sb.toString());
        printTexture();
        return true;
    }

    private final boolean uploadNormalBitmap(Bitmap bitmap) {
        Bitmap bitmapCopy;
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            Debugger.INSTANCE.e("OplusEffect:: bitmap config is HARDWARE, use uploadHardwareBuffer API");
            return false;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            Debugger.INSTANCE.dd("uploadNormalBitmap: change config");
            bitmapCopy = bitmap.copy(config2, true);
        } else {
            bitmapCopy = bitmap;
        }
        Texture texture = new Texture(bitmapCopy);
        this.originTexture = texture;
        Texture.TextureWrap textureWrap = Texture.TextureWrap.MirroredRepeat;
        texture.setWrap(textureWrap, textureWrap);
        Debugger debugger = Debugger.INSTANCE;
        String strCheckGlError = debugger.checkGlError();
        if (strCheckGlError != null) {
            debugger.e(TAG, "create texture failed: ".concat(strCheckGlError));
            return false;
        }
        StringBuilder sb = new StringBuilder("uploadNormalBitmap: create texture: ");
        Texture texture2 = this.originTexture;
        sb.append(texture2 != null ? Integer.valueOf(texture2.getHandle()) : null);
        debugger.dd(sb.toString());
        if (!Intrinsics.areEqual(bitmapCopy, bitmap)) {
            bitmapCopy.recycle();
        }
        if (debugger.isDevelopMode()) {
            debugger.d(TAG, "print origin bitmap: " + bitmap.getConfig());
            printBitmap(bitmap);
        }
        printTexture();
        return true;
    }

    public final <T extends EffectRenderer> T createRenderer(Class<T> cls) {
        T t;
        int i;
        synchronized (Integer.valueOf(this.state)) {
            if (this.state != 1) {
                throw new IllegalStateException("need init before create renderer");
            }
            checkThread();
            for (Annotation annotation : cls.getDeclaredAnnotations()) {
                if (annotation instanceof Implementation) {
                    Debugger.INSTANCE.dd("createRenderer: " + ((Implementation) annotation).impClass());
                    t = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ProxyHandler(this.glThreadId, Class.forName(((Implementation) annotation).impClass()).newInstance()));
                    this.rendererList.add(t);
                    t.prepare(this.highQuality ? 1 : 0);
                    int i2 = this.resultWidth;
                    if (i2 > 0 && (i = this.resultHeight) > 0) {
                        t.onSizeChange(i2, i);
                        Texture texture = this.originTexture;
                        texture.getClass();
                        t.setRenderTarget(texture);
                    }
                }
            }
            throw new IllegalArgumentException("can not find renderer: javaClass");
        }
        return t;
    }

    public final void destroy() {
        checkThread();
        Debugger.INSTANCE.d(TAG, "release effect resource...");
        ArrayList<EffectRenderer> arrayList = this.rendererList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            EffectRenderer effectRenderer = arrayList.get(i);
            i++;
            effectRenderer.release();
        }
        this.rendererList.clear();
        Texture texture = this.originTexture;
        if (texture != null) {
            texture.dispose();
        }
        EGL10 egl10 = this.egl;
        if (egl10 != null) {
            EGLDisplay eGLDisplay = this.display;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            egl10.eglDestroySurface(this.display, this.eglSurface);
            egl10.eglDestroyContext(this.display, this.context);
            egl10.eglTerminate(this.display);
        }
        ImageReader imageReader = this.effectReader;
        if (imageReader != null) {
            imageReader.discardFreeBuffers();
            imageReader.close();
        }
        this.finalBitmap = null;
        ImageReader imageReader2 = this.effectReader;
        if (imageReader2 != null) {
            imageReader2.close();
        }
        this.callback = null;
        this.display = null;
        this.eglSurface = null;
        this.context = null;
        this.egl = null;
        this.state = 0;
        this.resultWidth = 0;
        this.resultHeight = 0;
        this.glThreadId = 0L;
    }

    public final boolean getEnableDebug() {
        return this.enableDebug;
    }

    public final int getState() {
        return this.state;
    }

    public final boolean init(Bitmap bitmap) {
        synchronized (Integer.valueOf(this.state)) {
            if (this.state != 0) {
                Debugger.INSTANCE.d(TAG, "already init");
                return false;
            }
            if (!initEGL(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig())) {
                destroy();
                return false;
            }
            this.state = 1;
            return uploadNormalBitmap(bitmap);
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireLatestImage;
        synchronized (this.asyncLock) {
            try {
                Debugger debugger = Debugger.INSTANCE;
                debugger.dd(TAG, "onImageAvailable");
                if (imageReader == null || (imageAcquireLatestImage = imageReader.acquireLatestImage()) == null) {
                    debugger.e(TAG, "Can't acquire latest image.");
                } else {
                    try {
                        debugger.d(TAG, "onImageAvailable: create hw bitmap");
                        HardwareBuffer hardwareBuffer = imageAcquireLatestImage.getHardwareBuffer();
                        Bitmap bitmap = null;
                        if (hardwareBuffer != null) {
                            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, null);
                            if (bitmapWrapHardwareBuffer != null) {
                                this.finalBitmap = bitmapWrapHardwareBuffer;
                                EffectResultCallback effectResultCallback = this.callback;
                                if (effectResultCallback != null) {
                                    effectResultCallback.onEffectDone(bitmapWrapHardwareBuffer);
                                }
                                bitmap = bitmapWrapHardwareBuffer;
                            }
                            if (bitmap == null) {
                                debugger.e(TAG, "onImageAvailable: Can't create a bitmap wrapping the hw buffer.");
                            }
                            hardwareBuffer.close();
                        } else {
                            hardwareBuffer = null;
                        }
                        if (hardwareBuffer == null) {
                            debugger.e(TAG, "onImageAvailable: hw buffer is null.");
                        }
                    } catch (Exception e) {
                        Debugger.INSTANCE.e(TAG, "onImageAvailable: Can't swap hw buffer. e = " + e.getMessage());
                    }
                    imageAcquireLatestImage.close();
                }
                this.asyncLock.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean renderEffect(EffectRenderer effectRenderer) {
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        Bitmap softwareBitmap;
        checkThread();
        if (this.state != 1) {
            Debugger.INSTANCE.e(TAG, "render effect failed: Invalid state.");
            return false;
        }
        Debugger debugger = Debugger.INSTANCE;
        debugger.d(TAG, "render effect...");
        effectRenderer.render(false);
        if (debugger.isDevelopMode() && this.enableDebug && (softwareBitmap = getSoftwareBitmap()) != null) {
            debugger.d(TAG, "print result:");
            printBitmap(softwareBitmap);
            softwareBitmap.recycle();
        }
        EGL10 egl10 = this.egl;
        if (egl10 != null && (eGLDisplay = this.display) != null && (eGLSurface = this.eglSurface) != null) {
            if (egl10 == null || egl10.eglSwapBuffers(eGLDisplay, eGLSurface)) {
                return true;
            }
            debugger.e(TAG, "render effect failed: " + debugger.checkGlError());
            return false;
        }
        debugger.e(TAG, "render effect failed: egl = " + this.egl + ", display = " + this.display + ", eglSurface = " + this.eglSurface);
        return false;
    }

    public final Bitmap renderEffectAsync(EffectRenderer effectRenderer) {
        synchronized (this.asyncLock) {
            if (this.state != 1) {
                Debugger.INSTANCE.e(TAG, "render effect async failed: Invalid state.");
                return null;
            }
            if (renderEffect(effectRenderer)) {
                this.asyncLock.wait();
            }
            return this.finalBitmap;
        }
    }

    public final void setEnableDebug(boolean z) {
        this.enableDebug = z;
    }

    public final void setResultCallback(EffectResultCallback effectResultCallback, Handler handler) {
        this.callbackHandler = handler;
        this.callback = effectResultCallback;
    }

    public final void setState(int i) {
        this.state = i;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final boolean init(HardwareBuffer hardwareBuffer) {
        synchronized (Integer.valueOf(this.state)) {
            if (this.state != 0) {
                Debugger.INSTANCE.d(TAG, "already init");
                return false;
            }
            if (!initEGL(hardwareBuffer.getWidth(), hardwareBuffer.getHeight(), Bitmap.Config.ARGB_8888)) {
                destroy();
                return false;
            }
            this.state = 1;
            return uploadHwBuffer(hardwareBuffer);
        }
    }
}
