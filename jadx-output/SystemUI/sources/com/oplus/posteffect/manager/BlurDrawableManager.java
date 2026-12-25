package com.oplus.posteffect.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.SparseArray;
import android.view.SurfaceControl;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.oplus.blur.session.IBlurConnection;
import com.oplus.blur.session.IBlurService;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.posteffect.BlurParam;
import com.oplus.posteffect.contract.BlurBufferContract;
import com.oplus.posteffect.contract.BlurConnectionContract;
import com.oplus.posteffect.image.BlurImageManager;
import com.oplus.posteffect.image.BlurImageManagerImpl;
import com.oplus.posteffect.image.ContentImage;
import com.oplus.posteffect.manager.BlurDrawableManager;
import com.oplus.posteffect.manager.BlurDrawableManager.BlurConnectionImpl;
import com.oplus.posteffect.manager.ServiceConnector;
import com.oplus.posteffect.util.Log;
import com.oplus.posteffect.util.OsdkUtilsKt;
import com.oplus.posteffect.util.TraceUtilsKt;
import com.oplus.posteffect.util.UIFirstUtil;
import com.oplus.wrapper.app.WindowConfiguration;
import com.oplus.wrapper.content.res.Configuration;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BlurDrawableManager {
    private static final String BLUR_SERVICE_ACTION = "com.oplus.BlurService";
    private static final String BLUR_SERVICE_PKG = "com.oplus.blur";
    private static final String KEY_SETTING_SYSTEM_BLEND_TYPE = "PostEffect_blend_switch_type";
    private static final String SYSTEMUI_PKG = "com.android.systemui";
    private static final String TAG = "BlurDrawableManager";
    public static boolean sEnableAsyncBinderUx;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile BlurDrawableManager sInstance;
    public volatile boolean connected;
    private final Context context;
    private final Handler mainThreadHandler;
    public long nextCaptureTargetOperationId;
    public boolean windowBlurPaused;
    public boolean windowBlurPreemptive;
    public static final Companion Companion = new Companion();
    public static final int API_VERSION = SystemProperties.getInt("ro.build.version.oplus.api", 0);
    private static final ArrayList<String> ENABLE_ASYNC_BINDER_UX_PKG_LIST = CollectionsKt__CollectionsKt.arrayListOf("com.android.systemui");
    public static int sBlendTypeValue = -1;
    private final Object dataLock = new Object();
    private final SparseArray<BlurDrawableInfo> blurDrawableInfoMap = new SparseArray<>();
    private final LinkedHashMap<String, SetCaptureTarget> captureTargets = new LinkedHashMap<>();
    private final LinkedHashMap<String, Long> pendingCaptureTargetNullRequests = new LinkedHashMap<>();
    private final HashMap<FloatArrayWrapper, BlurBufferInfo> bufferInfoMap = new HashMap<>();
    private final HashMap<FloatArrayWrapper, Integer> drawableParamsCountMap = new HashMap<>();
    private final Lazy blurConnection$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$blurConnection$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurDrawableManager.BlurConnectionImpl invoke() {
            return this.this$0.new BlurConnectionImpl();
        }
    });
    private final Lazy blurImageManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$blurImageManager$2
        @Override // kotlin.jvm.functions.Function0
        public final BlurImageManagerImpl invoke() {
            return new BlurImageManagerImpl(null);
        }
    });
    private final Lazy serviceConnector$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$serviceConnector$2

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.posteffect.manager.BlurDrawableManager$serviceConnector$2$2, reason: invalid class name */
        final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            public AnonymousClass2() {
                super(1, IBlurService.Stub.class, "asInterface", "asInterface(Landroid/os/IBinder;)Lcom/oplus/blur/session/IBlurService;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IBlurService.Stub.asInterface((IBinder) obj);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.posteffect.manager.BlurDrawableManager$serviceConnector$2$3, reason: invalid class name */
        final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                BlurDrawableManager.access$onConnectionStateChanged((BlurDrawableManager) this.receiver, ((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.posteffect.manager.BlurDrawableManager$serviceConnector$2$4, reason: invalid class name */
        /* loaded from: classes3.dex */
        final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(BlurDrawableManager.access$onReconnect((BlurDrawableManager) this.receiver));
            }
        }

        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ServiceConnector invoke() {
            return new ServiceConnector(this.this$0.context, UtilsKt$$ExternalSyntheticOutline0.m("com.oplus.BlurService", "com.oplus.blur"), this.this$0.getBlurConnection(), this.this$0.mainThreadHandler, AnonymousClass2.INSTANCE, new AnonymousClass3(1, this.this$0, BlurDrawableManager.class, "onConnectionStateChanged", "onConnectionStateChanged(Z)V", 0), new AnonymousClass4(0, this.this$0, BlurDrawableManager.class, "onReconnect", "onReconnect()Z", 0));
        }
    });
    public volatile int windowBlurFrequency = 2;
    private final Lazy connectedListener$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$connectedListener$2
        @Override // kotlin.jvm.functions.Function0
        public final List<Runnable> invoke() {
            return new ArrayList();
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AddBlurDrawable extends BlurRequest {
        private final FloatArrayWrapper blurParams;
        private final SurfaceControl blurSurface;
        public final int frequency;
        public final boolean isExclusive;
        private final Rect screenSize;

        public AddBlurDrawable(int i, int i2, Rect rect, FloatArrayWrapper floatArrayWrapper, boolean z, SurfaceControl surfaceControl) {
            super(i);
            this.frequency = i2;
            this.screenSize = rect;
            this.blurParams = floatArrayWrapper;
            this.isExclusive = z;
            this.blurSurface = surfaceControl;
        }

        public final FloatArrayWrapper getBlurParams() {
            return this.blurParams;
        }

        public final SurfaceControl getBlurSurface() {
            return this.blurSurface;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final Rect getScreenSize() {
            return this.screenSize;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            if (!this.blurSurface.isValid()) {
                Log.e(BlurDrawableManager.TAG, "[addBlurDrawable] drawable=" + getDrawableId() + " with invalid layer");
                return;
            }
            UIFirstUtil.setAsyncBinderUx(true);
            iBlurService.addBlurDrawable(getDrawableId(), this.frequency, this.screenSize, this.blurParams.getArray(), this.isExclusive, this.blurSurface, iBlurConnection);
            UIFirstUtil.setAsyncBinderUx(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class BlurBufferInfo {
        private final HardwareBuffer buffer;
        private final Rect captureRegion;
        public final int rotation;
        public final float scale;

        public BlurBufferInfo(HardwareBuffer hardwareBuffer, int i, float f, Rect rect) {
            this.buffer = hardwareBuffer;
            this.rotation = i;
            this.scale = f;
            this.captureRegion = new Rect(rect);
        }

        public final HardwareBuffer getBuffer() {
            return this.buffer;
        }

        public final Rect getCaptureRegion() {
            return this.captureRegion;
        }

        public final int getRotation() {
            return this.rotation;
        }

        public final float getScale() {
            return this.scale;
        }

        public final void release() {
            Companion companion = BlurDrawableManager.Companion;
            HardwareBuffer hardwareBuffer = this.buffer;
            companion.getClass();
            try {
                hardwareBuffer.close();
            } catch (Exception e) {
                Log.e(BlurDrawableManager.TAG, "[closeSafely] close hardware buffer failed", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class BlurBuffers implements ServiceConnector.BlockingRequest {
        private final List<HardwareBuffer> buffers;
        private final float[] radius;

        public BlurBuffers(List<HardwareBuffer> list, float[] fArr) {
            this.buffers = list;
            this.radius = fArr;
        }

        public List<HardwareBuffer> defaultValue() {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        public List<HardwareBuffer> process(IBlurService iBlurService) {
            Bundle bundle = new Bundle();
            BlurBufferContract.putBlurBufferRequests(bundle, this.buffers, this.radius);
            Bundle bundleBlurBuffers = iBlurService.blurBuffers(bundle);
            if (bundleBlurBuffers == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            int blurBufferResultCode = BlurBufferContract.getBlurBufferResultCode(bundleBlurBuffers, -1);
            if (blurBufferResultCode != 1) {
                Log.e(BlurDrawableManager.TAG, "[BlurBuffers.process] code " + blurBufferResultCode);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            List<HardwareBuffer> blurBuffers = BlurBufferContract.getBlurBuffers(bundleBlurBuffers);
            if (Log.DEBUG) {
                Log.d(BlurDrawableManager.TAG, "[BlurBuffers.process] blur successfully, input " + this.buffers.size() + " output " + blurBuffers.size());
            }
            return blurBuffers;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class BlurConnectionImpl extends IBlurConnection.Stub {
        private final AtomicInteger pendingBundleCounter = new AtomicInteger();

        public BlurConnectionImpl() {
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onBlurComplete(List<Object> list, final HardwareBuffer hardwareBuffer) {
            Log.w(BlurDrawableManager.TAG, "[onBlurComplete] calling from old version service");
            final ArrayList arrayList = null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    if (num != null) {
                        arrayList2.add(num);
                    }
                }
                arrayList = arrayList2;
            }
            if (arrayList == null || !(!arrayList.isEmpty()) || hardwareBuffer == null) {
                return;
            }
            BlurDrawableManager blurDrawableManager = BlurDrawableManager.this;
            Companion companion = BlurDrawableManager.Companion;
            blurDrawableManager.getClass();
            final int i = (!hardwareBuffer.isClosed() && hardwareBuffer.getWidth() > hardwareBuffer.getHeight()) ? 1 : 0;
            final BlurDrawableManager blurDrawableManager2 = BlurDrawableManager.this;
            blurDrawableManager2.runInMainThread(new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$BlurConnectionImpl$onBlurComplete$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    BlurDrawableManager blurDrawableManager3 = blurDrawableManager2;
                    List<Integer> list2 = arrayList;
                    HardwareBuffer hardwareBuffer2 = hardwareBuffer;
                    int i2 = i;
                    Rect rect = new Rect();
                    BlurDrawableManager.Companion companion2 = BlurDrawableManager.Companion;
                    blurDrawableManager3.onBlurReady(list2, hardwareBuffer2, i2, 0.25f, rect);
                    return Unit.INSTANCE;
                }
            }, true);
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onBlurReady(Bundle bundle) {
            if (bundle == null) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            BlurDrawableManager blurDrawableManager = BlurDrawableManager.this;
            Companion companion = BlurDrawableManager.Companion;
            blurDrawableManager.getClass();
            int blurReadyBufferSize = BlurConnectionContract.getBlurReadyBufferSize(bundle);
            if (blurReadyBufferSize <= 0) {
                Log.e(BlurDrawableManager.TAG, "[onBlurReady] illegal buffer size " + blurReadyBufferSize);
            } else {
                for (int i = 0; i < blurReadyBufferSize; i++) {
                    ArrayList<Integer> blurReadyDrawables = BlurConnectionContract.getBlurReadyDrawables(bundle, i);
                    HardwareBuffer blurReadyBuffer = BlurConnectionContract.getBlurReadyBuffer(bundle, i);
                    if (blurReadyDrawables.isEmpty() || blurReadyBuffer == null || blurReadyBuffer.isClosed()) {
                        Log.e(BlurDrawableManager.TAG, "[onBlurReady] illegal param drawables=" + blurReadyDrawables + " buffer=" + blurReadyBuffer);
                        if (blurReadyBuffer != null && !blurReadyBuffer.isClosed()) {
                            blurReadyBuffer.close();
                        }
                    } else {
                        arrayList.add(blurReadyDrawables);
                        arrayList2.add(blurReadyBuffer);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            int blurReadyBufferRotation = BlurConnectionContract.getBlurReadyBufferRotation(bundle);
            BlurDrawableManager.this.getClass();
            if (blurReadyBufferRotation < 0 || blurReadyBufferRotation > 3) {
                Log.e(BlurDrawableManager.TAG, "[onBlurReady] illegal rotation " + blurReadyBufferRotation + ", get rotation by buffer");
                BlurDrawableManager blurDrawableManager2 = BlurDrawableManager.this;
                HardwareBuffer hardwareBuffer = (HardwareBuffer) arrayList2.get(0);
                blurDrawableManager2.getClass();
                blurReadyBufferRotation = (!hardwareBuffer.isClosed() && hardwareBuffer.getWidth() > hardwareBuffer.getHeight()) ? 1 : 0;
            }
            final float blurReadyBufferScale = BlurConnectionContract.getBlurReadyBufferScale(bundle);
            final Rect blurReadyCaptureRegion = BlurConnectionContract.getBlurReadyCaptureRegion(bundle);
            BlurDrawableManager blurDrawableManager3 = BlurDrawableManager.this;
            boolean z = this.pendingBundleCounter.incrementAndGet() == 1;
            final int i2 = blurReadyBufferRotation;
            final BlurDrawableManager blurDrawableManager4 = BlurDrawableManager.this;
            blurDrawableManager3.runInMainThread(new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$BlurConnectionImpl$onBlurReady$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.this$0.pendingBundleCounter.decrementAndGet();
                    BlurDrawableManager blurDrawableManager5 = blurDrawableManager4;
                    List<ArrayList<Integer>> list = arrayList;
                    List<HardwareBuffer> list2 = arrayList2;
                    int i3 = i2;
                    float f = blurReadyBufferScale;
                    Rect rect = blurReadyCaptureRegion;
                    BlurDrawableManager.Companion companion2 = BlurDrawableManager.Companion;
                    blurDrawableManager5.getClass();
                    int size = list2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        blurDrawableManager5.onBlurReady(list.get(i4), list2.get(i4), i3, f, rect);
                    }
                    return Unit.INSTANCE;
                }
            }, z);
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onCaptureTargetStopped(long j) {
            Object obj = BlurDrawableManager.this.dataLock;
            BlurDrawableManager blurDrawableManager = BlurDrawableManager.this;
            synchronized (obj) {
                String strAccess$confirmCaptureTargetNullLocked = BlurDrawableManager.access$confirmCaptureTargetNullLocked(blurDrawableManager, j);
                if (strAccess$confirmCaptureTargetNullLocked != null) {
                    Log.i(BlurDrawableManager.TAG, "[setCaptureTarget] target=null confirmed window=" + strAccess$confirmCaptureTargetNullLocked + " request=" + j);
                    return;
                }
                String strAccess$removeCaptureTargetStateLocked = BlurDrawableManager.access$removeCaptureTargetStateLocked(blurDrawableManager, j);
                if (strAccess$removeCaptureTargetStateLocked == null) {
                    return;
                }
                Log.i(BlurDrawableManager.TAG, "[captureTargetFallback] window=" + strAccess$removeCaptureTargetStateLocked + " request=" + j + "; cleared SDK target, using BlurShot");
            }
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onDrawableRemoved(final List<Object> list) {
            if (list == null) {
                return;
            }
            final BlurDrawableManager blurDrawableManager = BlurDrawableManager.this;
            Function0 function0 = new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$BlurConnectionImpl$onDrawableRemoved$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ArrayList arrayList;
                    Object obj = blurDrawableManager.dataLock;
                    List<Object> list2 = list;
                    BlurDrawableManager blurDrawableManager2 = blurDrawableManager;
                    synchronized (obj) {
                        try {
                            arrayList = new ArrayList();
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                BlurDrawableManager.BlurDrawableInfo blurDrawableInfoRemoveBlurDrawableInfo = next != null ? blurDrawableManager2.removeBlurDrawableInfo(((Integer) next).intValue()) : null;
                                if (blurDrawableInfoRemoveBlurDrawableInfo != null) {
                                    arrayList.add(blurDrawableInfoRemoveBlurDrawableInfo);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ((BlurDrawableManager.BlurDrawableInfo) obj2).notifyDrawableRemoved();
                    }
                    return Unit.INSTANCE;
                }
            };
            Companion companion = BlurDrawableManager.Companion;
            blurDrawableManager.runInMainThread(function0, false);
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onDrawableResourcesReleased(final List<Object> list) {
            if (list == null) {
                return;
            }
            final BlurDrawableManager blurDrawableManager = BlurDrawableManager.this;
            Function0 function0 = new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager$BlurConnectionImpl$onDrawableResourcesReleased$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ArrayList arrayList;
                    BlurDrawableManager.BlurDrawableInfo blurDrawableInfo;
                    Object obj = blurDrawableManager.dataLock;
                    List<Object> list2 = list;
                    BlurDrawableManager blurDrawableManager2 = blurDrawableManager;
                    synchronized (obj) {
                        try {
                            arrayList = new ArrayList();
                            for (Object obj2 : list2) {
                                BlurDrawableManager.BlurDrawableInfo blurDrawableInfo2 = null;
                                if (obj2 != null && (blurDrawableInfo = (BlurDrawableManager.BlurDrawableInfo) blurDrawableManager2.blurDrawableInfoMap.get(((Integer) obj2).intValue())) != null) {
                                    blurDrawableManager2.decrementParamCountInMapLocked(blurDrawableInfo);
                                    blurDrawableInfo2 = blurDrawableInfo;
                                }
                                if (blurDrawableInfo2 != null) {
                                    arrayList.add(blurDrawableInfo2);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        ((BlurDrawableManager.BlurDrawableInfo) obj3).notifyResourceReleased();
                    }
                    return Unit.INSTANCE;
                }
            };
            Companion companion = BlurDrawableManager.Companion;
            blurDrawableManager.runInMainThread(function0, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class BlurDrawableInfo {
        private FloatArrayWrapper blurParams;
        private final SurfaceControl blurSurface;
        public final int drawableId;
        public boolean isExclusive;
        private final BlurStateListener listener;

        public BlurDrawableInfo(int i, FloatArrayWrapper floatArrayWrapper, boolean z, BlurStateListener blurStateListener, SurfaceControl surfaceControl) {
            this.drawableId = i;
            this.blurParams = floatArrayWrapper;
            this.isExclusive = z;
            this.listener = blurStateListener;
            this.blurSurface = surfaceControl;
        }

        public final FloatArrayWrapper getBlurParams() {
            return this.blurParams;
        }

        public final SurfaceControl getBlurSurface() {
            return this.blurSurface;
        }

        public final int getDrawableId() {
            return this.drawableId;
        }

        public final BlurStateListener getListener() {
            return this.listener;
        }

        public final void notifyBlurComplete(ContentImage contentImage, int i, float f, Rect rect) {
            this.listener.onBlurComplete(this.drawableId, contentImage, i, f, new Rect(rect));
        }

        public final void notifyDrawableRemoved() {
            this.listener.onBlurRemoved(this.drawableId);
        }

        public final void notifyResourceReleased() {
            this.listener.onBlurReleased();
        }

        public final void setBlurParams(FloatArrayWrapper floatArrayWrapper) {
            this.blurParams = floatArrayWrapper;
        }

        public final void setExclusive(boolean z) {
            this.isExclusive = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class BlurRequest implements ServiceConnector.Request {
        public final int drawableId;

        public BlurRequest(int i) {
            this.drawableId = i;
        }

        public final int getDrawableId() {
            return this.drawableId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getBlendType(Context context) {
            return Settings.System.getInt(context.getContentResolver(), BlurDrawableManager.KEY_SETTING_SYSTEM_BLEND_TYPE, -1);
        }

        public final BlurDrawableManager getInstance(Context context) {
            BlurDrawableManager blurDrawableManager;
            setSEnableAsyncBinderUx(BlurDrawableManager.ENABLE_ASYNC_BINDER_UX_PKG_LIST.contains(context.getApplicationContext().getPackageName()));
            BlurDrawableManager blurDrawableManager2 = BlurDrawableManager.sInstance;
            if (blurDrawableManager2 != null) {
                return blurDrawableManager2;
            }
            synchronized (this) {
                Companion companion = BlurDrawableManager.Companion;
                companion.setSBlendTypeValue(companion.getBlendType(context));
                blurDrawableManager = BlurDrawableManager.sInstance;
                if (blurDrawableManager == null) {
                    blurDrawableManager = new BlurDrawableManager(context.getApplicationContext());
                    BlurDrawableManager.sInstance = blurDrawableManager;
                }
            }
            return blurDrawableManager;
        }

        public final int getSBlendTypeValue() {
            return BlurDrawableManager.sBlendTypeValue;
        }

        public final boolean getSEnableAsyncBinderUx() {
            return BlurDrawableManager.sEnableAsyncBinderUx;
        }

        public final void setSBlendTypeValue(int i) {
            BlurDrawableManager.sBlendTypeValue = i;
        }

        public final void setSEnableAsyncBinderUx(boolean z) {
            BlurDrawableManager.sEnableAsyncBinderUx = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FloatArrayWrapper {
        private final float[] array;

        public FloatArrayWrapper(float[] fArr) {
            this.array = fArr;
        }

        public boolean equals(Object obj) {
            return (obj instanceof FloatArrayWrapper) && Arrays.equals(this.array, ((FloatArrayWrapper) obj).array);
        }

        public final float[] getArray() {
            return this.array;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.array);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ResumeBlurDrawable extends BlurRequest {
        private SurfaceControl surfaceControl;

        public ResumeBlurDrawable(int i, SurfaceControl surfaceControl) {
            super(i);
            this.surfaceControl = surfaceControl;
        }

        public final SurfaceControl getSurfaceControl() {
            return this.surfaceControl;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            if (this.surfaceControl.isValid()) {
                UIFirstUtil.setAsyncBinderUx(true);
                iBlurService.resumeBlurDrawable(iBlurConnection, getDrawableId(), this.surfaceControl);
                UIFirstUtil.setAsyncBinderUx(false);
            } else {
                Log.e(BlurDrawableManager.TAG, "[resumeBlurDrawable] drawable=" + getDrawableId() + " with invalid layer");
            }
        }

        public final void setSurfaceControl(SurfaceControl surfaceControl) {
            this.surfaceControl = surfaceControl;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetBlurPreemptive extends BlurRequest {
        public final boolean isPreemptive;

        public SetBlurPreemptive(boolean z) {
            super(-1);
            this.isPreemptive = z;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            boolean z = this.isPreemptive;
            if (z) {
                UIFirstUtil.setAsyncBinderUx(true);
            }
            iBlurService.setBlurPreemptive(iBlurConnection, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SetCaptureTarget extends BlurRequest {
        public final int captureFrequency;
        public final boolean childrenOnly;
        public final long requestId;
        private final Rect sourceCrop;
        private final SurfaceControl target;
        private final String windowName;

        public SetCaptureTarget(String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i, long j) {
            super(-1);
            this.windowName = str;
            this.childrenOnly = z;
            this.captureFrequency = i;
            this.requestId = j;
            this.target = surfaceControl != null ? new SurfaceControl(surfaceControl, "SDK.captureTarget") : null;
            this.sourceCrop = new Rect(rect);
        }

        public final long getRequestId() {
            return this.requestId;
        }

        public final boolean matches(SurfaceControl surfaceControl, Rect rect, boolean z, int i) {
            SurfaceControl surfaceControl2 = this.target;
            return surfaceControl2 != null && surfaceControl2.isValid() && this.target.isSameSurface(surfaceControl) && Intrinsics.areEqual(this.sourceCrop, rect) && this.childrenOnly == z && this.captureFrequency == i;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            SurfaceControl surfaceControl = this.target;
            if (surfaceControl == null || surfaceControl.isValid()) {
                iBlurService.setCaptureTarget(iBlurConnection, this.windowName, this.target, this.sourceCrop, this.childrenOnly, this.captureFrequency, this.requestId);
            }
        }

        public final void release() {
            SurfaceControl surfaceControl = this.target;
            if (surfaceControl != null) {
                surfaceControl.release();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class UpdateDrawableParams extends BlurRequest {
        private final FloatArrayWrapper blurParams;
        public final boolean isExclusive;
        public final boolean isSyncBinder;

        public UpdateDrawableParams(int i, FloatArrayWrapper floatArrayWrapper, boolean z, boolean z2) {
            super(i);
            this.blurParams = floatArrayWrapper;
            this.isExclusive = z;
            this.isSyncBinder = z2;
        }

        public final void applyUpdateParams(BlurDrawableInfo blurDrawableInfo) {
            if (getDrawableId() == blurDrawableInfo.getDrawableId()) {
                blurDrawableInfo.setBlurParams(this.blurParams);
                blurDrawableInfo.setExclusive(this.isExclusive);
            }
        }

        public final FloatArrayWrapper getBlurParams() {
            return this.blurParams;
        }

        public final boolean hasUpdate(BlurDrawableInfo blurDrawableInfo) {
            return (Intrinsics.areEqual(this.blurParams, blurDrawableInfo.getBlurParams()) && this.isExclusive == blurDrawableInfo.isExclusive) ? false : true;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            boolean z = this.isSyncBinder;
            boolean z2 = this.isExclusive;
            if (z) {
                iBlurService.setBlurParamsSync(iBlurConnection, getDrawableId(), this.blurParams.getArray(), z2);
            } else {
                iBlurService.setBlurParams(iBlurConnection, getDrawableId(), this.blurParams.getArray(), z2);
            }
        }
    }

    public BlurDrawableManager(Context context) {
        this.context = context;
        this.mainThreadHandler = OsdkUtilsKt.getMainThreadHandlerByOSDK(context);
    }

    public static final String access$confirmCaptureTargetNullLocked(BlurDrawableManager blurDrawableManager, long j) {
        Object next;
        Iterator<T> it = blurDrawableManager.pendingCaptureTargetNullRequests.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Long l = (Long) ((Map.Entry) next).getValue();
            if (l != null && l.longValue() == j) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        blurDrawableManager.pendingCaptureTargetNullRequests.remove(entry.getKey());
        return (String) entry.getKey();
    }

    public static final void access$onConnectionStateChanged(BlurDrawableManager blurDrawableManager, boolean z) {
        List<BlurDrawableInfo> blurDrawablesLocked;
        List list;
        blurDrawableManager.getClass();
        if (Log.DEBUG) {
            Log.d(TAG, "[onConnectionStateChanged] isConnected=" + z);
        }
        Object obj = blurDrawableManager.dataLock;
        if (z) {
            synchronized (obj) {
                List<BlurRequest> pendingRequestsLocked = blurDrawableManager.getPendingRequestsLocked();
                if (!pendingRequestsLocked.isEmpty()) {
                    blurDrawableManager.getServiceConnector().sendRequests(pendingRequestsLocked);
                }
            }
        } else {
            synchronized (obj) {
                blurDrawablesLocked = blurDrawableManager.getBlurDrawablesLocked();
                list = CollectionsKt___CollectionsKt.toList(blurDrawableManager.bufferInfoMap.values());
                blurDrawableManager.bufferInfoMap.clear();
            }
            Iterator<T> it = blurDrawablesLocked.iterator();
            while (it.hasNext()) {
                ((BlurDrawableInfo) it.next()).notifyResourceReleased();
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((BlurBufferInfo) it2.next()).release();
            }
        }
        synchronized (blurDrawableManager.dataLock) {
            try {
                if (blurDrawableManager.connected != z) {
                    blurDrawableManager.connected = z;
                    if (blurDrawableManager.connected) {
                        Iterator<T> it3 = blurDrawableManager.getConnectedListener().iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                        blurDrawableManager.getConnectedListener().clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean access$onReconnect(com.oplus.posteffect.manager.BlurDrawableManager r4) {
        /*
            java.lang.Object r0 = r4.dataLock
            monitor-enter(r0)
            android.util.SparseArray<com.oplus.posteffect.manager.BlurDrawableManager$BlurDrawableInfo> r1 = r4.blurDrawableInfoMap     // Catch: java.lang.Throwable -> L1b
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto Lf
            r1 = r3
            goto L10
        Lf:
            r1 = r2
        L10:
            if (r1 != 0) goto L1d
            java.util.LinkedHashMap<java.lang.String, java.lang.Long> r4 = r4.pendingCaptureTargetNullRequests     // Catch: java.lang.Throwable -> L1b
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r4 != 0) goto L1e
            goto L1d
        L1b:
            r4 = move-exception
            goto L20
        L1d:
            r2 = r3
        L1e:
            monitor-exit(r0)
            return r2
        L20:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.posteffect.manager.BlurDrawableManager.access$onReconnect(com.oplus.posteffect.manager.BlurDrawableManager):boolean");
    }

    public static final String access$removeCaptureTargetStateLocked(BlurDrawableManager blurDrawableManager, long j) {
        Object next;
        Iterator<T> it = blurDrawableManager.captureTargets.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SetCaptureTarget) ((Map.Entry) next).getValue()).getRequestId() == j) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        String str = (String) entry.getKey();
        SetCaptureTarget setCaptureTargetRemove = blurDrawableManager.captureTargets.remove(str);
        if (setCaptureTargetRemove != null) {
            setCaptureTargetRemove.release();
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IBlurConnection.Stub getBlurConnection() {
        return (IBlurConnection.Stub) this.blurConnection$delegate.getValue();
    }

    private final BlurImageManager getBlurImageManager() {
        return (BlurImageManager) this.blurImageManager$delegate.getValue();
    }

    private final List<Runnable> getConnectedListener() {
        return (List) this.connectedListener$delegate.getValue();
    }

    public static String getLayerName(SurfaceControl surfaceControl) {
        int iIndexOf$default;
        String string = surfaceControl.toString();
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, ')', 0, false, 6);
        if (iIndexOf$default2 > 13) {
            String strSubstring = string.substring(13, iIndexOf$default2);
            return (API_VERSION < 40 || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '#', 0, false, 6)) < 0) ? strSubstring : strSubstring.substring(0, iIndexOf$default);
        }
        Log.w(TAG, "[getLayerName] unexpected sfc=" + string);
        return string;
    }

    private final List<BlurRequest> getPendingRequestsLocked() {
        SparseArray<BlurDrawableInfo> sparseArray;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Long> entry : this.pendingCaptureTargetNullRequests.entrySet()) {
            arrayList.add(new SetCaptureTarget(entry.getKey(), null, new Rect(), false, 2, entry.getValue().longValue()));
        }
        if (this.blurDrawableInfoMap.size() != 0) {
            Rect screenSize = getScreenSize();
            int size = this.blurDrawableInfoMap.size();
            int i = 0;
            while (true) {
                sparseArray = this.blurDrawableInfoMap;
                if (i >= size) {
                    break;
                }
                BlurDrawableInfo blurDrawableInfoValueAt = sparseArray.valueAt(i);
                arrayList.add(new AddBlurDrawable(blurDrawableInfoValueAt.getDrawableId(), this.windowBlurFrequency, screenSize, blurDrawableInfoValueAt.getBlurParams(), blurDrawableInfoValueAt.isExclusive, blurDrawableInfoValueAt.getBlurSurface()));
                i++;
            }
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, sparseArray.size());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList2.add(getLayerName(this.blurDrawableInfoMap.valueAt(it.nextInt()).getBlurSurface()));
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            LinkedHashMap<String, SetCaptureTarget> linkedHashMap = this.captureTargets;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, SetCaptureTarget> entry2 : linkedHashMap.entrySet()) {
                String key = entry2.getKey();
                Set set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it2 = set2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (StringsKt__StringsKt.contains((CharSequence) it2.next(), (CharSequence) key, true)) {
                            if (!this.pendingCaptureTargetNullRequests.containsKey(key)) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                    }
                }
            }
            Iterator it3 = linkedHashMap2.values().iterator();
            while (it3.hasNext()) {
                arrayList.add((BlurRequest) it3.next());
            }
            if (this.windowBlurPaused) {
                arrayList.add(PauseBlur.INSTANCE);
            }
            if (this.windowBlurPreemptive) {
                arrayList.add(new SetBlurPreemptive(true));
            }
        }
        return arrayList;
    }

    private final Rect getScreenSize() {
        Rect rect = new Rect();
        WindowConfiguration windowConfiguration = new Configuration(this.context.getResources().getConfiguration()).getWindowConfiguration();
        Rect bounds = windowConfiguration != null ? windowConfiguration.getBounds() : null;
        if (bounds != null) {
            rect.set(bounds);
        }
        return rect;
    }

    private final ServiceConnector getServiceConnector() {
        return (ServiceConnector) this.serviceConnector$delegate.getValue();
    }

    private static /* synthetic */ void getWindowBlurFrequency$annotations() {
    }

    private final boolean setWindowBlurPaused(boolean z) {
        if (z == this.windowBlurPaused) {
            return false;
        }
        this.windowBlurPaused = z;
        return true;
    }

    public final void addBlurDrawable(SurfaceControl surfaceControl, int i, BlurParam blurParam, boolean z, BlurStateListener blurStateListener, boolean z2) {
        Object obj;
        SetCaptureTarget setCaptureTarget;
        Long l;
        synchronized (this.dataLock) {
            try {
                if (this.blurDrawableInfoMap.size() == 0 && StringsKt__StringsKt.contains((CharSequence) getLayerName(surfaceControl), (CharSequence) KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME, false)) {
                    boolean z3 = Log.DEBUG;
                    Log.DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
                    sBlendTypeValue = Companion.getBlendType(this.context);
                }
                FloatArrayWrapper floatArrayWrapper = new FloatArrayWrapper(blurParam.toFloatArray(z2));
                if (this.blurDrawableInfoMap.get(i) != null) {
                    Log.w(TAG, "[addBlurDrawable] try to add a duplicate drawable=" + i);
                    updateDrawableParams(i, floatArrayWrapper, z, false);
                    return;
                }
                boolean z4 = !(this.blurDrawableInfoMap.size() > 0) && this.windowBlurPaused;
                boolean z5 = !(this.blurDrawableInfoMap.size() > 0) && this.windowBlurPreemptive;
                String layerName = getLayerName(surfaceControl);
                Iterator it = SetsKt___SetsKt.plus((Set) this.captureTargets.keySet(), (Iterable) this.pendingCaptureTargetNullRequests.keySet()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsKt.contains((CharSequence) layerName, (CharSequence) next, true)) {
                        obj = next;
                        break;
                    }
                }
                String str = (String) obj;
                boolean z6 = (str == null || hasCaptureTargetDrawableLocked(str)) ? false : true;
                BlurDrawableInfo blurDrawableInfo = new BlurDrawableInfo(i, floatArrayWrapper, z, blurStateListener, surfaceControl);
                this.blurDrawableInfoMap.put(i, blurDrawableInfo);
                FloatArrayWrapper blurParams = blurDrawableInfo.getBlurParams();
                if (blurParams != null) {
                    HashMap<FloatArrayWrapper, Integer> map = this.drawableParamsCountMap;
                    BlurDrawableManager$accumulateParameterCountLocked$1$1 blurDrawableManager$accumulateParameterCountLocked$1$1 = BlurDrawableManager$accumulateParameterCountLocked$1$1.INSTANCE;
                    BlurDrawableManager$$ExternalSyntheticLambda2 blurDrawableManager$$ExternalSyntheticLambda2 = new BlurDrawableManager$$ExternalSyntheticLambda2();
                    blurDrawableManager$$ExternalSyntheticLambda2.f$0 = blurDrawableManager$accumulateParameterCountLocked$1$1;
                    VarHandle.storeStoreFence();
                    map.merge(blurParams, 1, blurDrawableManager$$ExternalSyntheticLambda2);
                }
                if (str == null || !z6) {
                    str = null;
                }
                if (str != null && (l = this.pendingCaptureTargetNullRequests.get(str)) != null) {
                    getServiceConnector().sendRequest(new SetCaptureTarget(str, null, new Rect(), false, 2, l.longValue()));
                }
                if (z4 || z5) {
                    ServiceConnector serviceConnector = getServiceConnector();
                    List<? extends ServiceConnector.Request> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AddBlurDrawable(blurDrawableInfo.getDrawableId(), this.windowBlurFrequency, getScreenSize(), blurDrawableInfo.getBlurParams(), blurDrawableInfo.isExclusive, blurDrawableInfo.getBlurSurface()));
                    if (z4) {
                        listMutableListOf.add(PauseBlur.INSTANCE);
                    }
                    if (z5) {
                        listMutableListOf.add(new SetBlurPreemptive(true));
                    }
                    serviceConnector.sendRequests(listMutableListOf);
                } else {
                    getServiceConnector().sendRequest(new AddBlurDrawable(blurDrawableInfo.getDrawableId(), this.windowBlurFrequency, getScreenSize(), blurDrawableInfo.getBlurParams(), blurDrawableInfo.isExclusive, blurDrawableInfo.getBlurSurface()));
                }
                if (str != null && !this.pendingCaptureTargetNullRequests.containsKey(str) && (setCaptureTarget = this.captureTargets.get(str)) != null) {
                    getServiceConnector().sendRequest(setCaptureTarget);
                }
                BlurBufferInfo blurBufferInfo = this.bufferInfoMap.get(floatArrayWrapper);
                ContentImage image = blurBufferInfo != null ? getBlurImageManager().getImage(blurBufferInfo.getBuffer()) : null;
                if (Log.DEBUG) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("[addBlurDrawable] ");
                    sb.append(i);
                    sb.append(" needPause=");
                    sb.append(z4);
                    sb.append(" needPreemptive=");
                    sb.append(z5);
                    sb.append(" hasCache=");
                    sb.append(image != null);
                    Log.d(TAG, sb.toString());
                }
                if (blurBufferInfo == null || image == null) {
                    return;
                }
                BlurBufferInfo blurBufferInfo2 = blurBufferInfo;
                blurDrawableInfo.notifyBlurComplete(image, blurBufferInfo2.getRotation(), blurBufferInfo2.getScale(), blurBufferInfo2.getCaptureRegion());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<HardwareBuffer> blurBuffers(List<HardwareBuffer> list, float[] fArr) {
        if (list.isEmpty()) {
            Log.e(TAG, "[blurBuffers] empty input buffers");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (list.size() == fArr.length) {
            return (List) getServiceConnector().sendBlockingRequest(new BlurBuffers(list, fArr));
        }
        Log.e(TAG, "[blurBuffers] missing blur radius param");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void decrementParamCountInMapLocked(BlurDrawableInfo blurDrawableInfo) {
        FloatArrayWrapper blurParams = blurDrawableInfo.getBlurParams();
        int iIntValue = this.drawableParamsCountMap.getOrDefault(blurParams, 0).intValue();
        if (iIntValue > 1) {
            this.drawableParamsCountMap.put(blurParams, Integer.valueOf(iIntValue - 1));
            return;
        }
        if (iIntValue == 1) {
            this.drawableParamsCountMap.remove(blurParams);
            BlurBufferInfo blurBufferInfo = this.bufferInfoMap.get(blurParams);
            if (blurBufferInfo != null) {
                blurBufferInfo.release();
            }
            this.bufferInfoMap.remove(blurParams);
        }
    }

    public final List getBlurDrawablesLocked(List list) {
        if (this.blurDrawableInfoMap.size() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BlurDrawableInfo blurDrawableInfo = this.blurDrawableInfoMap.get(((Number) it.next()).intValue());
            if (blurDrawableInfo != null) {
                arrayList.add(blurDrawableInfo);
            }
        }
        return arrayList;
    }

    public final int getBlurFrequency() {
        return this.windowBlurFrequency;
    }

    public final boolean hasCaptureTargetDrawableLocked(String str) {
        Iterable iterableUntil = RangesKt___RangesKt.until(0, this.blurDrawableInfoMap.size());
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            IntIterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains((CharSequence) getLayerName(this.blurDrawableInfoMap.valueAt(it.nextInt()).getBlurSurface()), (CharSequence) str, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void init() {
        if (Log.DEBUG) {
            Log.d(TAG, "[init]");
        }
        ServiceConnector serviceConnector = getServiceConnector();
        serviceConnector.getClass();
        ServiceConnector$$ExternalSyntheticLambda0 serviceConnector$$ExternalSyntheticLambda0 = new ServiceConnector$$ExternalSyntheticLambda0(1);
        serviceConnector$$ExternalSyntheticLambda0.f$0 = serviceConnector;
        VarHandle.storeStoreFence();
        serviceConnector.runInWorkThread(serviceConnector$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, java.util.List] */
    public final void onBlurReady(List list, HardwareBuffer hardwareBuffer, final int i, final float f, final Rect rect) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        synchronized (this.dataLock) {
            try {
                ?? blurDrawablesLocked = getBlurDrawablesLocked(list);
                ref$ObjectRef.element = blurDrawablesLocked;
                if (((Collection) blurDrawablesLocked).isEmpty()) {
                    ref$ObjectRef2.element = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    updateBlurBuffer(((BlurDrawableInfo) CollectionsKt___CollectionsKt.first((List) ref$ObjectRef.element)).getBlurParams(), new BlurBufferInfo(hardwareBuffer, i, f, rect));
                    int size = ((List) ref$ObjectRef.element).size();
                    ?? arrayList = new ArrayList(size);
                    for (int i2 = 0; i2 < size; i2++) {
                        arrayList.add(getBlurImageManager().requireImage(hardwareBuffer));
                    }
                    ref$ObjectRef2.element = arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((List) ref$ObjectRef.element).isEmpty()) {
            Companion.getClass();
            try {
                hardwareBuffer.close();
                return;
            } catch (Exception e) {
                Log.e(TAG, "[closeSafely] close hardware buffer failed", e);
                return;
            }
        }
        StringBuilder sb = new StringBuilder("onBlurReady: drawableIds=");
        Iterable iterable = (Iterable) ref$ObjectRef.element;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((BlurDrawableInfo) it.next()).getDrawableId()));
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ",", null, null, null, 62));
        TraceUtilsKt.addDebugTrace(8L, sb.toString(), new Function0() { // from class: com.oplus.posteffect.manager.BlurDrawableManager.onBlurReady.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<BlurDrawableInfo> list2 = ref$ObjectRef.element;
                Ref$ObjectRef<List<ContentImage>> ref$ObjectRef3 = ref$ObjectRef2;
                int i3 = i;
                float f2 = f;
                Rect rect2 = rect;
                int i4 = 0;
                for (Object obj : list2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    ((BlurDrawableInfo) obj).notifyBlurComplete(ref$ObjectRef3.element.get(i4), i3, f2, rect2);
                    i4 = i5;
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void pauseWindowBlur() {
        synchronized (this.dataLock) {
            try {
                if (setWindowBlurPaused(true)) {
                    if (Log.DEBUG) {
                        Log.d(TAG, "[pauseWindowBlur]");
                    }
                    getServiceConnector().sendRequest(PauseBlur.INSTANCE);
                } else {
                    Log.w(TAG, "[pauseBlur] blur already paused");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeBlurDrawable(int i) {
        synchronized (this.dataLock) {
            try {
                if (removeBlurDrawableInfo(i) == null) {
                    Log.w(TAG, "[removeBlurDrawable] try to remove a non-existent drawable=" + i);
                } else {
                    getServiceConnector().sendRequest(new RemoveBlurDrawable(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final BlurDrawableInfo removeBlurDrawableInfo(int i) {
        SetCaptureTarget setCaptureTargetRemove;
        BlurDrawableInfo blurDrawableInfo = (BlurDrawableInfo) OsdkUtilsKt.removeReturnOldByOSDK(this.blurDrawableInfoMap, i);
        if (Log.DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "[removeBlurDrawableInfo] ", " exist=");
            sbM.append(blurDrawableInfo != null);
            sbM.append(" remain=");
            sbM.append(this.blurDrawableInfoMap.size());
            Log.d(TAG, sbM.toString());
        }
        if (blurDrawableInfo != null) {
            decrementParamCountInMapLocked(blurDrawableInfo);
            String layerName = getLayerName(blurDrawableInfo.getBlurSurface());
            Set<String> setKeySet = this.captureTargets.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (StringsKt__StringsKt.contains((CharSequence) layerName, (CharSequence) obj, true)) {
                    arrayList.add(obj);
                }
            }
            for (String str : CollectionsKt___CollectionsKt.toList(arrayList)) {
                if (!hasCaptureTargetDrawableLocked(str) && (setCaptureTargetRemove = this.captureTargets.remove(str)) != null) {
                    setCaptureTargetRemove.release();
                }
            }
        }
        return blurDrawableInfo;
    }

    public final void requestCaptureTargetNullLocked(String str) {
        boolean z;
        long j = this.nextCaptureTargetOperationId + 1;
        this.nextCaptureTargetOperationId = j;
        SetCaptureTarget setCaptureTargetRemove = this.captureTargets.remove(str);
        if (setCaptureTargetRemove != null) {
            setCaptureTargetRemove.release();
            z = true;
        } else {
            z = false;
        }
        this.pendingCaptureTargetNullRequests.put(str, Long.valueOf(j));
        StringBuilder sb = new StringBuilder("[setCaptureTarget] requested window=");
        sb.append(str);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, " target=null request=", j, " reused=false hadLocalTarget=");
        sb.append(z);
        Log.i(TAG, sb.toString());
        getServiceConnector().sendRequest(new SetCaptureTarget(str, null, new Rect(), false, 2, j));
    }

    public final void resumeBlurDrawable(int i, SurfaceControl surfaceControl) {
        synchronized (this.dataLock) {
            try {
                if (this.blurDrawableInfoMap.get(i) == null) {
                    Log.w(TAG, "[resumeBlurDrawable] try to update a non-existent drawable=" + i);
                } else {
                    Log.w(TAG, "[resumeBlurDrawable] drawable=" + i);
                    getServiceConnector().sendRequest(new ResumeBlurDrawable(i, surfaceControl));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void resumeWindowBlur() {
        synchronized (this.dataLock) {
            try {
                if (setWindowBlurPaused(false)) {
                    if (Log.DEBUG) {
                        Log.d(TAG, "[resumeWindowBlur]");
                    }
                    getServiceConnector().sendRequest(ResumeBlur.INSTANCE);
                } else {
                    Log.w(TAG, "[resumeBlur] resume without pausing");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void runInMainThread(Function0 function0, boolean z) {
        if (this.mainThreadHandler.getLooper() == Looper.myLooper()) {
            function0.invoke();
            return;
        }
        Handler handler = this.mainThreadHandler;
        if (z) {
            BlurDrawableManager$$ExternalSyntheticLambda0 blurDrawableManager$$ExternalSyntheticLambda0 = new BlurDrawableManager$$ExternalSyntheticLambda0(0);
            blurDrawableManager$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(blurDrawableManager$$ExternalSyntheticLambda0);
            return;
        }
        BlurDrawableManager$$ExternalSyntheticLambda0 blurDrawableManager$$ExternalSyntheticLambda02 = new BlurDrawableManager$$ExternalSyntheticLambda0(1);
        blurDrawableManager$$ExternalSyntheticLambda02.f$0 = function0;
        VarHandle.storeStoreFence();
        handler.post(blurDrawableManager$$ExternalSyntheticLambda02);
    }

    public final void setBlurFrequency(int i) {
        synchronized (this.dataLock) {
            try {
                if (this.windowBlurFrequency != i) {
                    if (Log.DEBUG) {
                        Log.d(TAG, "[setBlurFrequency] " + this.windowBlurFrequency + " -> " + i);
                    }
                    this.windowBlurFrequency = i;
                    ServiceConnector serviceConnector = getServiceConnector();
                    UpdateBlurFrequency updateBlurFrequency = new UpdateBlurFrequency(-1);
                    updateBlurFrequency.blurFrequency = i;
                    VarHandle.storeStoreFence();
                    serviceConnector.sendRequest(updateBlurFrequency);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setCaptureTarget(String str, SurfaceControl surfaceControl, Rect rect, boolean z, int i) {
        int iIndexOf$default;
        String strSubstring = str;
        if (API_VERSION >= 40 && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '#', 0, false, 6)) >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf$default);
        }
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        if (StringsKt__StringsKt.isBlank(lowerCase)) {
            Path$$ExternalSyntheticBUOutline0.m("Capture target window name must not be blank");
            return;
        }
        if (surfaceControl != null && !surfaceControl.isValid()) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid capture target");
            return;
        }
        if (surfaceControl != null && i != 1 && i != 2 && i != 4 && i != 6) {
            Path$$ExternalSyntheticBUOutline0.m("Capture frequency must be a continuous BLUR_FREQUENCY_* tier (120/60/30/20FPS)");
            return;
        }
        if (surfaceControl != null && (rect.width() < 4 || rect.height() < 4)) {
            Path$$ExternalSyntheticBUOutline0.m("Target source crop must be at least 4 x 4");
            return;
        }
        Rect rect2 = new Rect(rect);
        synchronized (this.dataLock) {
            if (surfaceControl == null) {
                requestCaptureTargetNullLocked(lowerCase);
                return;
            }
            SetCaptureTarget setCaptureTarget = this.captureTargets.get(lowerCase);
            if (setCaptureTarget == null || !setCaptureTarget.matches(surfaceControl, rect2, z, i)) {
                setCaptureTarget = null;
            }
            long requestId = setCaptureTarget != null ? setCaptureTarget.getRequestId() : this.nextCaptureTargetOperationId + 1;
            StringBuilder sb = new StringBuilder("[setCaptureTarget] requested window=");
            sb.append(lowerCase);
            sb.append(" target=");
            sb.append(surfaceControl.getLayerId());
            sb.append(" sourceCrop=");
            sb.append(rect2);
            sb.append(" childrenOnly=");
            sb.append(z);
            sb.append(" frequency=");
            sb.append(i);
            sb.append(" request=");
            sb.append(requestId);
            sb.append(" reused=");
            sb.append(setCaptureTarget != null);
            Log.i(TAG, sb.toString());
            if (setCaptureTarget != null) {
                this.pendingCaptureTargetNullRequests.remove(lowerCase);
                if (hasCaptureTargetDrawableLocked(lowerCase)) {
                    getServiceConnector().sendRequest(setCaptureTarget);
                }
                return;
            }
            long j = this.nextCaptureTargetOperationId + 1;
            this.nextCaptureTargetOperationId = j;
            SetCaptureTarget setCaptureTarget2 = new SetCaptureTarget(lowerCase, surfaceControl, rect2, z, i, j);
            SetCaptureTarget setCaptureTargetRemove = this.captureTargets.remove(lowerCase);
            if (setCaptureTargetRemove != null) {
                setCaptureTargetRemove.release();
            }
            this.pendingCaptureTargetNullRequests.remove(lowerCase);
            this.captureTargets.put(lowerCase, setCaptureTarget2);
            if (hasCaptureTargetDrawableLocked(lowerCase)) {
                getServiceConnector().sendRequest(setCaptureTarget2);
            }
        }
    }

    public final void setPreemptive(boolean z) {
        synchronized (this.dataLock) {
            try {
                if (this.windowBlurPreemptive != z) {
                    if (Log.DEBUG) {
                        Log.d(TAG, "[setPreemptive] " + z);
                    }
                    this.windowBlurPreemptive = z;
                    getServiceConnector().sendRequest(new SetBlurPreemptive(z));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateBlurBuffer(FloatArrayWrapper floatArrayWrapper, BlurBufferInfo blurBufferInfo) {
        int size = this.bufferInfoMap.size();
        BlurBufferInfo blurBufferInfo2 = this.bufferInfoMap.get(floatArrayWrapper);
        if ((blurBufferInfo2 != null ? blurBufferInfo2.getBuffer() : null) != blurBufferInfo.getBuffer()) {
            BlurBufferInfo blurBufferInfo3 = this.bufferInfoMap.get(floatArrayWrapper);
            if (blurBufferInfo3 != null) {
                blurBufferInfo3.release();
            }
            this.bufferInfoMap.put(floatArrayWrapper, blurBufferInfo);
        }
        if (size == this.bufferInfoMap.size() || !Log.DEBUG) {
            return;
        }
        Log.d(TAG, "[updateBlurBuffer] update buffer count: " + this.bufferInfoMap.size());
    }

    public final void updateCapture(SurfaceControl surfaceControl) {
        synchronized (this.dataLock) {
            try {
                if (this.windowBlurPaused || !surfaceControl.isValid()) {
                    Log.e(TAG, "[updateCapture] failed to update capture, paused=" + this.windowBlurPaused);
                } else {
                    if (Log.DEBUG) {
                        Log.d(TAG, "[updateCapture] surfaceControl=" + surfaceControl);
                    }
                    getServiceConnector().sendRequest(new UpdateCapture(surfaceControl));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateDrawableParams(int i, FloatArrayWrapper floatArrayWrapper, boolean z, boolean z2) {
        synchronized (this.dataLock) {
            BlurDrawableInfo blurDrawableInfo = this.blurDrawableInfoMap.get(i);
            if (blurDrawableInfo == null) {
                Log.w(TAG, "[updateBlurParams] try to update a non-existent drawable=" + i);
                return;
            }
            UpdateDrawableParams updateDrawableParams = new UpdateDrawableParams(i, floatArrayWrapper, z, z2);
            if (updateDrawableParams.hasUpdate(blurDrawableInfo)) {
                decrementParamCountInMapLocked(blurDrawableInfo);
                if (floatArrayWrapper != null) {
                    HashMap<FloatArrayWrapper, Integer> map = this.drawableParamsCountMap;
                    BlurDrawableManager$accumulateParameterCountLocked$1$1 blurDrawableManager$accumulateParameterCountLocked$1$1 = BlurDrawableManager$accumulateParameterCountLocked$1$1.INSTANCE;
                    BlurDrawableManager$$ExternalSyntheticLambda2 blurDrawableManager$$ExternalSyntheticLambda2 = new BlurDrawableManager$$ExternalSyntheticLambda2();
                    blurDrawableManager$$ExternalSyntheticLambda2.f$0 = blurDrawableManager$accumulateParameterCountLocked$1$1;
                    VarHandle.storeStoreFence();
                    map.merge(floatArrayWrapper, 1, blurDrawableManager$$ExternalSyntheticLambda2);
                }
                updateDrawableParams.applyUpdateParams(blurDrawableInfo);
                getServiceConnector().sendRequest(updateDrawableParams);
            } else {
                Log.w(TAG, "[updateDrawableParams] ignore same params for drawable=" + blurDrawableInfo.getDrawableId());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PauseBlur extends BlurRequest {
        public static final PauseBlur INSTANCE = new PauseBlur(-1);

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            iBlurService.pauseBlur(iBlurConnection);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class RemoveBlurDrawable extends BlurRequest {
        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            iBlurService.removeBlurDrawable(iBlurConnection, getDrawableId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ResumeBlur extends BlurRequest {
        public static final ResumeBlur INSTANCE = new ResumeBlur(-1);

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            iBlurService.resumeBlur(iBlurConnection);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class UpdateBlurFrequency extends BlurRequest {
        public int blurFrequency;

        public final int getBlurFrequency() {
            return this.blurFrequency;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            iBlurService.setBlurFrequency(iBlurConnection, this.blurFrequency);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class UpdateCapture extends BlurRequest {
        private final SurfaceControl surfaceControl;

        public UpdateCapture(SurfaceControl surfaceControl) {
            super(-1);
            this.surfaceControl = surfaceControl;
        }

        public final SurfaceControl getSurfaceControl() {
            return this.surfaceControl;
        }

        @Override // com.oplus.posteffect.manager.ServiceConnector.Request
        public void process(IBlurService iBlurService, IBlurConnection iBlurConnection) {
            iBlurService.updateCapture(iBlurConnection, this.surfaceControl);
        }
    }

    private final List<BlurDrawableInfo> getBlurDrawablesLocked() {
        if (this.blurDrawableInfoMap.size() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int size = this.blurDrawableInfoMap.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(this.blurDrawableInfoMap.valueAt(i));
        }
        return arrayList;
    }
}
