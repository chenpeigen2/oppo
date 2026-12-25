package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.OplusLockScreenWallpaper;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusWallpaperColorManager {
    private static final String BITMAP_PIXEL_DATA_PREFIX = "pixelsdata_";
    private static final String BITMAP_PIXEL_DATA_SPLIT = "x";
    private static final String ONLINE_LOCK_THUMBNAIL_URI = "online_lock_thumbnail_uri";
    private static final String ONLINE_LOCK_THUMBNAIL_URI_SECONDARY = "online_lock_thumbnail_uri_secondary";
    private static final String ONLINE_VIDEO_LIVE_WALLPAPER_CHOOSER_CLS = "com.android.wallpaper.livepicker.service.video.OnlineVideoWallpaperService";
    private static final String TAG = "WallpaperColorManager";
    private static Job curIoJob;
    public static boolean isLightColor;
    public static boolean isLockscreenWppScaleSettingEnable;
    private static final WakefulnessLifecycle.Observer wakefulnessObserver;
    public static final OplusWallpaperColorManager INSTANCE = new OplusWallpaperColorManager();
    private static final List<WeakReference<OplusWallpaperColorManagerCallback>> callbacks = new ArrayList();
    private static final Lazy kgdIoScope$delegate = LazyKt__LazyJVMKt.lazy(new OplusWallpaperColorManager$$ExternalSyntheticLambda0());
    private static final Matrix matrix = new Matrix();
    public static int wallpaperColor = -1;
    public static boolean startUpCheck = true;
    private static OplusWallpaperCacheEntity wallpaperLargeScreenCache = new OplusWallpaperCacheEntity();
    private static OplusWallpaperCacheEntity wallpaperSmallScreenCache = new OplusWallpaperCacheEntity();
    public static int lastDisplayId = -1;
    private static final OplusWallpaperColorManager$handler$1 handler = new OplusWallpaperColorManager$handler$1(KeyguardThreadUtil.Companion.getIOHandler().getOcdMessageQueue());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WallpaperColorBitmaps {
        private final Bitmap fingerprintWallpaper;
        public final boolean isWallpaperFromCache;
        private final Bitmap wallpaper;

        public WallpaperColorBitmaps(Bitmap bitmap, Bitmap bitmap2, boolean z) {
            this.wallpaper = bitmap;
            this.fingerprintWallpaper = bitmap2;
            this.isWallpaperFromCache = z;
        }

        public final Bitmap component1() {
            return this.wallpaper;
        }

        public final Bitmap component2() {
            return this.fingerprintWallpaper;
        }

        public final WallpaperColorBitmaps copy(Bitmap bitmap, Bitmap bitmap2, boolean z) {
            return new WallpaperColorBitmaps(bitmap, bitmap2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WallpaperColorBitmaps)) {
                return false;
            }
            WallpaperColorBitmaps wallpaperColorBitmaps = (WallpaperColorBitmaps) obj;
            return Intrinsics.areEqual(this.wallpaper, wallpaperColorBitmaps.wallpaper) && Intrinsics.areEqual(this.fingerprintWallpaper, wallpaperColorBitmaps.fingerprintWallpaper) && this.isWallpaperFromCache == wallpaperColorBitmaps.isWallpaperFromCache;
        }

        public final Bitmap getFingerprintWallpaper() {
            return this.fingerprintWallpaper;
        }

        public final Bitmap getWallpaper() {
            return this.wallpaper;
        }

        public final int hashCode() {
            Bitmap bitmap = this.wallpaper;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Bitmap bitmap2 = this.fingerprintWallpaper;
            return Boolean.hashCode(this.isWallpaperFromCache) + ((iHashCode + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31);
        }

        public String toString() {
            Bitmap bitmap = this.wallpaper;
            Bitmap bitmap2 = this.fingerprintWallpaper;
            StringBuilder sb = new StringBuilder("WallpaperColorBitmaps(wallpaper=");
            sb.append(bitmap);
            sb.append(", fingerprintWallpaper=");
            sb.append(bitmap2);
            sb.append(", isWallpaperFromCache=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isWallpaperFromCache);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$calculateCurrentWallpaper$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusWallpaperColorManager.this.calculateCurrentWallpaper(null, 0, 0, false, null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllDefaultWhenColorChange$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusWallpaperColorManager.INSTANCE.getClass();
            for (OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback : OplusWallpaperColorManager.cloneCurCallbacksLock()) {
                OplusWallpaperColorManager oplusWallpaperColorManager = OplusWallpaperColorManager.INSTANCE;
                oplusWallpaperColorManager.getClass();
                oplusWallpaperColorManagerCallback.onColorChanged(oplusWallpaperColorManager.getWallpaperColor(), OplusWallpaperColorManager.isLightColor);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C20821 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C20821(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusWallpaperColorManager.this.notifyAllWallpaperBitmapChange(false, null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isWallpaperFromCache;
        final /* synthetic */ boolean $skipEarlyDelivered;
        final /* synthetic */ Bitmap $wallpaperBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, boolean z2, Bitmap bitmap, Continuation continuation) {
            super(2, continuation);
            this.$skipEarlyDelivered = z;
            this.$isWallpaperFromCache = z2;
            this.$wallpaperBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$skipEarlyDelivered, this.$isWallpaperFromCache, this.$wallpaperBitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusWallpaperColorManager.INSTANCE.getClass();
            List<OplusWallpaperColorManagerCallback> listCloneCurCallbacksLock = OplusWallpaperColorManager.cloneCurCallbacksLock();
            boolean z = this.$skipEarlyDelivered;
            boolean z2 = this.$isWallpaperFromCache;
            Bitmap bitmap = this.$wallpaperBitmap;
            for (OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback : listCloneCurCallbacksLock) {
                if (!z || !oplusWallpaperColorManagerCallback.preferEarlyBitmapDelivery()) {
                    OplusWallpaperColorManager.access$notifyWallpaperBitmapChange(OplusWallpaperColorManager.INSTANCE, z2, oplusWallpaperColorManagerCallback, bitmap);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$onWallpaperChange$3, reason: invalid class name and case insensitive filesystem */
    final class C20833 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isLiveWallpaper;
        final /* synthetic */ OplusLockScreenWallpaper $oplusLockScreenWallpaper;
        final /* synthetic */ int $wallpaperType;
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20833(Context context, int i, boolean z, OplusLockScreenWallpaper oplusLockScreenWallpaper, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$wallpaperType = i;
            this.$isLiveWallpaper = z;
            this.$oplusLockScreenWallpaper = oplusLockScreenWallpaper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C20833 c20833 = new C20833(this.$context, this.$wallpaperType, this.$isLiveWallpaper, this.$oplusLockScreenWallpaper, continuation);
            c20833.L$0 = obj;
            return c20833;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20833) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
        
            if (com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.access$onWallpaperChangeInternal(r7, r8, r9, r10, r11, r13) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ae, code lost:
        
            if (com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.access$onWallpaperChangeInternal(r7, r8, r9, r10, r11, r13) == r1) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.C20833.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$syncDisplayWallpaperCacheFromThumb$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20841 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $displayId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20841(Context context, int i, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C20841 c20841 = new C20841(this.$context, this.$displayId, continuation);
            c20841.L$0 = obj;
            return c20841;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            int i = this.$displayId;
            try {
                OplusWallpaperColorManager oplusWallpaperColorManager = OplusWallpaperColorManager.INSTANCE;
                int userId = SettingsStyleDataUtil.getUserId();
                oplusWallpaperColorManager.getClass();
                Bitmap lockScreenWallpaperPreviewBitmap = OplusWallpaperColorManager.getLockScreenWallpaperPreviewBitmap(i, userId, context);
                if (lockScreenWallpaperPreviewBitmap == null || lockScreenWallpaperPreviewBitmap.isRecycled()) {
                    KgdLogUtil.w(OplusWallpaperColorManager.TAG, "syncDisplayWallpaperCacheFromThumb: thumb null, displayId=" + i);
                } else {
                    OplusWallpaperBitmapUtil.saveBitmap(context, lockScreenWallpaperPreviewBitmap, i, false);
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    OplusWallpaperColorManager$$ExternalSyntheticLambda1 oplusWallpaperColorManager$$ExternalSyntheticLambda1 = new OplusWallpaperColorManager$$ExternalSyntheticLambda1(2);
                    oplusWallpaperColorManager$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    OplusWallpaperBitmapUtil.readBitmap$default(context, i, false, oplusWallpaperColorManager$$ExternalSyntheticLambda1, 108);
                    Bitmap bitmap = (Bitmap) ref$ObjectRef.element;
                    if (bitmap != null) {
                        if (bitmap != lockScreenWallpaperPreviewBitmap) {
                            lockScreenWallpaperPreviewBitmap.recycle();
                        }
                        lockScreenWallpaperPreviewBitmap = bitmap;
                    }
                    try {
                        objM10817constructorimpl2 = Result.m10817constructorimpl(Boxing.boxBoolean(KeyguardUtils.Companion.isLightWallpaper(lockScreenWallpaperPreviewBitmap)));
                    } catch (Throwable th) {
                        objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (objM10817constructorimpl2 instanceof Result.Failure) {
                        objM10817constructorimpl2 = boolBoxBoolean;
                    }
                    boolean zBooleanValue = ((Boolean) objM10817constructorimpl2).booleanValue();
                    if (i == 0) {
                        OplusWallpaperColorManager.wallpaperLargeScreenCache.setElapseTime(SystemClock.elapsedRealtime());
                        OplusWallpaperColorManager.wallpaperLargeScreenCache.setCurWallpaper(lockScreenWallpaperPreviewBitmap);
                        OplusWallpaperColorManager.wallpaperLargeScreenCache.setLightColor(zBooleanValue);
                        OplusWallpaperColorManager.wallpaperLargeScreenCache.setData(lockScreenWallpaperPreviewBitmap, i);
                        OplusWallpaperColorManager.handler.removeMessages(1);
                        OplusWallpaperColorManager.handler.sendEmptyMessageDelayed(1, 8000L);
                    } else {
                        OplusWallpaperColorManager.wallpaperSmallScreenCache.setElapseTime(SystemClock.elapsedRealtime());
                        OplusWallpaperColorManager.wallpaperSmallScreenCache.setCurWallpaper(lockScreenWallpaperPreviewBitmap);
                        OplusWallpaperColorManager.wallpaperSmallScreenCache.setLightColor(zBooleanValue);
                        OplusWallpaperColorManager.wallpaperSmallScreenCache.setData(lockScreenWallpaperPreviewBitmap, i);
                        OplusWallpaperColorManager.handler.removeMessages(2);
                        OplusWallpaperColorManager.handler.sendEmptyMessageDelayed(2, 8000L);
                    }
                    KgdLogUtil.i(OplusWallpaperColorManager.TAG, "syncDisplayWallpaperCacheFromThumb success displayId=" + i);
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("syncDisplayWallpaperCacheFromThumb err=", thM10818exceptionOrNullimpl.getMessage(), OplusWallpaperColorManager.TAG);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        OplusWallpaperColorManager$wakefulnessObserver$1 oplusWallpaperColorManager$wakefulnessObserver$1 = new OplusWallpaperColorManager$wakefulnessObserver$1();
        wakefulnessObserver = oplusWallpaperColorManager$wakefulnessObserver$1;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).mObservers.add(oplusWallpaperColorManager$wakefulnessObserver$1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$notifyLightColorChange(com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager r17, com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback r18, android.graphics.Bitmap r19, android.graphics.Bitmap r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.access$notifyLightColorChange(com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager, com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback, android.graphics.Bitmap, android.graphics.Bitmap, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$notifyWallpaperBitmapChange(OplusWallpaperColorManager oplusWallpaperColorManager, boolean z, OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback, Bitmap bitmap) {
        oplusWallpaperColorManager.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WallpaperColorManager-->".concat("notifyWallpaperBitmapChange callback=" + oplusWallpaperColorManagerCallback));
        }
        oplusWallpaperColorManagerCallback.onColorBitmapChanged(z, bitmap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:0x08e2, code lost:
    
        if (r12.notifyAllWallpaperBitmapChange(r0, r13, true, r9) == r3) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0955, code lost:
    
        if (r1.notifyAllWallpaperBitmapChange(r0, r12, true, r9) == r3) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02f0, code lost:
    
        if (r24.notifyAllWallpaperBitmapChange(false, null, false, r9) != r10) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0455, code lost:
    
        if (r24.notifyAllWallpaperBitmapChange(r0, null, false, r9) != r10) goto L91;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0718 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x085a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x045c  */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v8, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v23, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$onWallpaperChangeInternal(com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager r24, android.content.Context r25, int r26, boolean r27, com.android.keyguard.wallpaper.OplusLockScreenWallpaper r28, kotlin.coroutines.jvm.internal.ContinuationImpl r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.access$onWallpaperChangeInternal(com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager, android.content.Context, int, boolean, com.android.keyguard.wallpaper.OplusLockScreenWallpaper, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static List cloneCurCallbacksLock() {
        ArrayList arrayList = new ArrayList();
        List<WeakReference<OplusWallpaperColorManagerCallback>> list = callbacks;
        synchronized (list) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback = (OplusWallpaperColorManagerCallback) ((WeakReference) it.next()).get();
                if (oplusWallpaperColorManagerCallback != null) {
                    arrayList.add(oplusWallpaperColorManagerCallback);
                }
            }
        }
        return arrayList;
    }

    public static Bitmap compressAndScaleWallpaperIfNeed(Context context, Bitmap bitmap, float f) {
        if (bitmap != null) {
            try {
                int i = context.getResources().getDisplayMetrics().widthPixels;
                int i2 = context.getResources().getDisplayMetrics().heightPixels;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                if (!Intrinsics.areEqual(bitmapCreateScaledBitmap, bitmap)) {
                    bitmap.recycle();
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "WallpaperColorManager-->".concat("compress w=" + bitmapCreateScaledBitmap.getWidth() + " h=" + bitmapCreateScaledBitmap.getHeight() + " sW=" + i + " sH=" + i2));
                }
                if (f == 1.0f) {
                    Bitmap.Config config = bitmapCreateScaledBitmap.getConfig();
                    Bitmap.Config config2 = Bitmap.Config.RGB_565;
                    return config != config2 ? bitmapCreateScaledBitmap.copy(config2, false) : bitmapCreateScaledBitmap;
                }
                Matrix matrix2 = matrix;
                matrix2.reset();
                float f2 = 1.0f - f;
                matrix2.postScale(f, f);
                matrix2.postTranslate((bitmapCreateScaledBitmap.getWidth() * f2) / 2.0f, (bitmapCreateScaledBitmap.getHeight() * f2) / 2.0f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCreateScaledBitmap, matrix2, null);
                if (!bitmapCreateScaledBitmap.equals(bitmapCreateBitmap)) {
                    bitmapCreateScaledBitmap.recycle();
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "WallpaperColorManager-->".concat("scaled w=" + bitmapCreateBitmap.getWidth() + " h=" + bitmapCreateBitmap.getHeight() + " matrix=" + matrix2));
                }
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("compressAndScaleWallpaper err=", thM.getMessage(), TAG);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap getCurrentColorWallpaper(android.content.Context r8, int r9, int r10, boolean r11, com.android.keyguard.wallpaper.OplusLockScreenWallpaper r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.getCurrentColorWallpaper(android.content.Context, int, int, boolean, com.android.keyguard.wallpaper.OplusLockScreenWallpaper, boolean):android.graphics.Bitmap");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDisplayId() {
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isFoldDevice() && SystemFoldModeObserver.Companion.getInstance().isFolding()) ? 1 : 0;
    }

    public static final int getDisplayIdSetting(Context context) {
        return INSTANCE.isFoldDeviceFoldingSetting(context) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope getKgdIoScope() {
        return (CoroutineScope) kgdIoScope$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap getLockScreenWallpaperPreviewBitmap(int r10, int r11, android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.getLockScreenWallpaperPreviewBitmap(int, int, android.content.Context):android.graphics.Bitmap");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.drawable.Drawable getOnlineWallpaperThumbnail(android.content.Context r5, android.app.WallpaperInfo r6) {
        /*
            java.lang.String r0 = r6.getServiceName()
            java.lang.String r1 = "com.android.wallpaper.livepicker.service.video.OnlineVideoWallpaperService"
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "WallpaperColorManager"
            if (r0 != 0) goto L1c
            java.lang.String r0 = "is not OnlineVideoWallpaperService Wallpaper"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            android.graphics.drawable.Drawable r5 = r6.loadThumbnail(r5)
            return r5
        L1c:
            com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager r0 = com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.INSTANCE
            android.content.pm.ServiceInfo r2 = r6.getServiceInfo()
            r0.getClass()
            android.os.Bundle r0 = r2.metaData
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
            r3 = 0
            if (r2 == 0) goto L46
            int r2 = getDisplayIdSetting(r5)
            r4 = 1
            if (r2 != r4) goto L46
            if (r0 == 0) goto L44
            java.lang.String r2 = "online_lock_thumbnail_uri_secondary"
            java.lang.String r0 = r0.getString(r2)
            goto L4f
        L44:
            r0 = r3
            goto L4f
        L46:
            if (r0 == 0) goto L44
            java.lang.String r2 = "online_lock_thumbnail_uri"
            java.lang.String r0 = r0.getString(r2)
        L4f:
            java.lang.String r2 = "getOnlineWallpaperThumbnail thumbnailUri: "
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m(r2, r0, r1)
            if (r0 == 0) goto Ldf
            int r2 = r0.length()
            if (r2 != 0) goto L5e
            goto Ldf
        L5e:
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
            boolean r4 = r2.exists()
            if (r4 == 0) goto L8b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r4 = "getOnlineWallpaperThumbnail is exists: file="
            r6.<init>(r4)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r6)
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeFile(r0)
            if (r6 != 0) goto L81
            return r3
        L81:
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r5 = r5.getResources()
            r0.<init>(r5, r6)
            return r0
        L8b:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.content.ContentResolver r2 = r5.getContentResolver()
            android.content.ContentProviderClient r2 = r2.acquireUnstableContentProviderClient(r0)
            if (r2 == 0) goto Ldf
            java.lang.String r4 = "r"
            android.content.res.AssetFileDescriptor r0 = r2.openAssetFile(r0, r4)     // Catch: java.lang.Throwable -> Lc4
            if (r0 == 0) goto Ld5
            java.io.FileInputStream r6 = r0.createInputStream()     // Catch: java.lang.Throwable -> Lc6
            r6.getClass()     // Catch: java.lang.Throwable -> Lc8
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeStream(r6)     // Catch: java.lang.Throwable -> Lc8
            if (r1 != 0) goto Lb1
            r4 = r3
            goto Lba
        Lb1:
            android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Throwable -> Lc8
            android.content.res.Resources r5 = r5.getResources()     // Catch: java.lang.Throwable -> Lc8
            r4.<init>(r5, r1)     // Catch: java.lang.Throwable -> Lc8
        Lba:
            kotlin.io.CloseableKt.closeFinally(r6, r3)     // Catch: java.lang.Throwable -> Lc6
            kotlin.io.CloseableKt.closeFinally(r0, r3)     // Catch: java.lang.Throwable -> Lc4
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r3)
            return r4
        Lc4:
            r5 = move-exception
            goto Ld9
        Lc6:
            r5 = move-exception
            goto Lcf
        Lc8:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> Lca
        Lca:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r5)     // Catch: java.lang.Throwable -> Lc6
            throw r1     // Catch: java.lang.Throwable -> Lc6
        Lcf:
            throw r5     // Catch: java.lang.Throwable -> Ld0
        Ld0:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r5)     // Catch: java.lang.Throwable -> Lc4
            throw r6     // Catch: java.lang.Throwable -> Lc4
        Ld5:
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r3)
            goto Ldf
        Ld9:
            throw r5     // Catch: java.lang.Throwable -> Lda
        Lda:
            r6 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r2, r5)
            throw r6
        Ldf:
            java.lang.String r0 = "thumbnailUri is null return default"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            android.graphics.drawable.Drawable r5 = r6.loadThumbnail(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.getOnlineWallpaperThumbnail(android.content.Context, android.app.WallpaperInfo):android.graphics.drawable.Drawable");
    }

    public static boolean isWallPaperCacheDisplayValid(int i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return i == 0 ? (wallpaperLargeScreenCache.getElapseTime() == -1 || wallpaperLargeScreenCache.getCurWallpaper() == null || jElapsedRealtime - wallpaperLargeScreenCache.getElapseTime() >= 8000) ? false : true : (wallpaperSmallScreenCache.getElapseTime() == -1 || wallpaperSmallScreenCache.getCurWallpaper() == null || jElapsedRealtime - wallpaperSmallScreenCache.getElapseTime() >= 8000) ? false : true;
    }

    public static Object notifyAllDefaultWhenColorChange(Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("notifyAllDefaultWhenColorChange light=", "WallpaperColorManager-->", "SystemUi--Keyguard", isLightColor);
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass3(2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final void setLightColor(boolean z) {
        isLightColor = z;
        wallpaperColor = z ? -16777216 : -1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("global color light=", "WallpaperColorManager-->", "SystemUi--Keyguard", isLightColor);
        }
    }

    public final void addCallback(Context context, OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WallpaperColorManager-->".concat("registerCallback " + oplusWallpaperColorManagerCallback));
        }
        List<WeakReference<OplusWallpaperColorManagerCallback>> list = callbacks;
        synchronized (list) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == oplusWallpaperColorManagerCallback) {
                    KgdLogUtil.w(TAG, "already add a same listener");
                    return;
                }
            }
            callbacks.add(new WeakReference<>(oplusWallpaperColorManagerCallback));
            OplusWallpaperColorManager oplusWallpaperColorManager = INSTANCE;
            oplusWallpaperColorManager.removeCallback(null);
            BuildersKt.launch$default(oplusWallpaperColorManager.getKgdIoScope(), null, null, new OplusWallpaperColorManager$addCallback$2$2(context, oplusWallpaperColorManagerCallback, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object calculateCurrentWallpaper(android.content.Context r19, int r20, int r21, boolean r22, com.android.keyguard.wallpaper.OplusLockScreenWallpaper r23, boolean r24, kotlin.coroutines.jvm.internal.ContinuationImpl r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.calculateCurrentWallpaper(android.content.Context, int, int, boolean, com.android.keyguard.wallpaper.OplusLockScreenWallpaper, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void dump(PrintWriter printWriter, String[] strArr, Context context) {
        printWriter.println("isLightColor=" + isLightColor + " color=" + wallpaperColor);
    }

    public final Bitmap getDisplayCache(int i) {
        return i == 0 ? wallpaperLargeScreenCache.getCurWallpaper() : wallpaperSmallScreenCache.getCurWallpaper();
    }

    public final boolean getStartUpCheck() {
        return startUpCheck;
    }

    public final int getWallpaperColor() {
        return wallpaperColor;
    }

    public final boolean isFoldDeviceFoldingSetting(Context context) {
        boolean z = AbsSettingsValueProxy.Companion.getGlobalIntValue(context, "oplus_system_folding_mode", -1) == 0;
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isFoldDevice() && z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object notifyAllWallpaperBitmapChange(boolean r5, android.graphics.Bitmap r6, boolean r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.C20821
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$1 r0 = (com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.C20821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$1 r0 = new com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$1
            r0.<init>(r8)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L53
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L34:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$2 r1 = new com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyAllWallpaperBitmapChange$2
            r1.<init>(r7, r5, r6, r2)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.Z$0 = r5
            r0.Z$1 = r7
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r1, r0)
            if (r4 != r8) goto L53
            return r8
        L53:
            com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil r4 = com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil.INSTANCE
            r4.getClass()
            com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil.clearBitmapCache()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager.notifyAllWallpaperBitmapChange(boolean, android.graphics.Bitmap, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void onWallpaperChange(Context context, int i, boolean z, OplusLockScreenWallpaper oplusLockScreenWallpaper) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WallpaperColorManager-->onWallpaperChange start");
        }
        Job job = curIoJob;
        if (job != null && job.isActive()) {
            job.cancel(null);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "WallpaperColorManager-->onWallpaperChange cancel job");
            }
        }
        curIoJob = BuildersKt.launch$default(getKgdIoScope(), null, null, new C20833(context, i, z, oplusLockScreenWallpaper, null), 3);
    }

    public final void removeCallback(final OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WallpaperColorManager-->".concat("removeCallback " + oplusWallpaperColorManagerCallback));
        }
        List<WeakReference<OplusWallpaperColorManagerCallback>> list = callbacks;
        synchronized (list) {
            list.removeIf(new Predicate() { // from class: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$removeCallback$2$1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((WeakReference) obj).get() == oplusWallpaperColorManagerCallback;
                }
            });
        }
    }

    public final void setLockscreenWppScaleSettingEnable(boolean z) {
        isLockscreenWppScaleSettingEnable = z;
    }

    public final void setStartUpCheck(boolean z) {
        startUpCheck = z;
    }

    public final void syncDisplayWallpaperCacheFromThumb(Context context, int i) {
        BuildersKt.launch$default(getKgdIoScope(), null, null, new C20841(context, i, null), 3);
    }
}
