package com.oplusos.systemui.common.blurability.screenshot;

import android.common.OplusFeatureCache;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import android.util.Pair;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.shutdown.ShutdownBlurManager$$ExternalSyntheticLambda4;
import com.oplus.uifirst.IOplusUIFirstManager;
import com.oplusos.systemui.common.blurability.ext.BitmapExtKt;
import com.oplusos.systemui.common.blurability.staticblur.StaticBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StaticBlurManager {
    private static final String TAG = "StaticBlurManager";
    private Job blurJob;
    private final Context context;
    private Pair<Float, Float> scalePair;
    private Bitmap screenBlurredBitmap;
    private final StaticBlurParams staticBlurParams;
    private final Lazy windowManager$delegate;
    public volatile int workThreadId;
    public static final Companion Companion = new Companion();
    private static final Lazy workDispatcher$delegate = LazyKt__LazyJVMKt.lazy(new StaticBlurManager$$ExternalSyntheticLambda0(1));
    private final Lazy blurScope$delegate = LazyKt__LazyJVMKt.lazy(new StaticBlurManager$$ExternalSyntheticLambda0(0));
    private final CopyOnWriteArraySet<BlurStepsObserver> blurStepObservers = new CopyOnWriteArraySet<>();
    private final HashSet<WeakReference<StaticBlurDrawable>> staticBlurDrawables = new HashSet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface BlurStepsObserver {
        default void onBlurredFinish(Bitmap bitmap, Pair<Float, Float> pair) {
        }

        default void onCompressedFinish(Bitmap bitmap) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final ExecutorCoroutineDispatcher getWorkDispatcher$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon() {
            return (ExecutorCoroutineDispatcher) StaticBlurManager.workDispatcher$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class StaticBlurParams {
        public int blurRadius;
        public float compressRatioOfScreenSize;

        public StaticBlurParams(float f, int i) {
            this.blurRadius = i;
            this.compressRatioOfScreenSize = f;
        }

        public final StaticBlurParams copy(int i, float f) {
            return new StaticBlurParams(f, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StaticBlurParams)) {
                return false;
            }
            StaticBlurParams staticBlurParams = (StaticBlurParams) obj;
            return this.blurRadius == staticBlurParams.blurRadius && Float.compare(this.compressRatioOfScreenSize, staticBlurParams.compressRatioOfScreenSize) == 0;
        }

        public final int getBlurRadius() {
            return this.blurRadius;
        }

        public final float getCompressRatioOfScreenSize() {
            return this.compressRatioOfScreenSize;
        }

        public final int hashCode() {
            return Float.hashCode(this.compressRatioOfScreenSize) + (Integer.hashCode(this.blurRadius) * 31);
        }

        public final void setBlurRadius(int i) {
            this.blurRadius = i;
        }

        public final void setCompressRatioOfScreenSize(float f) {
            this.compressRatioOfScreenSize = f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("StaticBlurParams(blurRadius=");
            sb.append(this.blurRadius);
            sb.append(", compressRatioOfScreenSize=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.compressRatioOfScreenSize, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$blurAndSetBackground$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            StaticBlurManager staticBlurManager = StaticBlurManager.this;
            Companion companion = StaticBlurManager.Companion;
            return staticBlurManager.blurAndSetBackground(null, 0.0f, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$blurAndSetBackground$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ StaticBlurManager this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    StaticBlurManager staticBlurManager = this.this$0;
                    Companion companion = StaticBlurManager.Companion;
                    staticBlurManager.onCompressedFinish(null);
                    StaticBlurManager staticBlurManager2 = this.this$0;
                    Float fValueOf = Float.valueOf(0.0f);
                    staticBlurManager2.scalePair = new Pair(fValueOf, fValueOf);
                    this.this$0.setScreenBlurredBitmap(null);
                    break;
                default:
                    this.this$0.setTempDegree(null);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$blurAndSetBackground$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<Bitmap> $blurredBitmap;
        final /* synthetic */ float $compressRatio;
        final /* synthetic */ Ref$ObjectRef<Pair<Float, Float>> $scalePair;
        final /* synthetic */ Bitmap $srcBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Bitmap bitmap, Ref$ObjectRef ref$ObjectRef, float f, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
            super(2, continuation);
            this.$srcBitmap = bitmap;
            this.$blurredBitmap = ref$ObjectRef;
            this.$compressRatio = f;
            this.$scalePair = ref$ObjectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StaticBlurManager.this.new AnonymousClass3(this.$srcBitmap, this.$blurredBitmap, this.$compressRatio, this.$scalePair, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v5, types: [T, android.util.Pair] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapCompressAsBitmap;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.$srcBitmap;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "StaticBlurManager-->".concat("[blurAndSetBackground] " + bitmap));
            }
            WindowMetrics currentWindowMetrics = StaticBlurManager.this.getWindowManager().getCurrentWindowMetrics();
            if (this.$srcBitmap.getWidth() >= currentWindowMetrics.getBounds().width() || this.$srcBitmap.getHeight() >= currentWindowMetrics.getBounds().width()) {
                Bitmap bitmap2 = this.$srcBitmap;
                float f = this.$compressRatio;
                bitmapCompressAsBitmap = BitmapExtKt.compressAsBitmap(bitmap2, (int) (bitmap2.getWidth() * f), (int) (bitmap2.getHeight() * f));
            } else {
                bitmapCompressAsBitmap = this.$srcBitmap;
            }
            StaticBlurManager.this.onCompressedFinish(bitmapCompressAsBitmap);
            this.$blurredBitmap.element = bitmapCompressAsBitmap != null ? BitmapExtKt.blur(bitmapCompressAsBitmap, (int) (this.$compressRatio * 0.5f * StaticBlurManager.this.getStaticBlurParams().getBlurRadius())) : 0;
            this.$scalePair.element = StaticBlurManager.access$convertBitmapSizeToScreenSize(StaticBlurManager.this, this.$blurredBitmap.element);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$blurAndSetBackground$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ Ref$ObjectRef $blurredBitmap;
        public /* synthetic */ Ref$ObjectRef $scalePair;
        public /* synthetic */ StaticBlurManager this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.scalePair = (Pair) this.$scalePair.element;
            this.this$0.setScreenBlurredBitmap((Bitmap) this.$blurredBitmap.element);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$copyViewAndBlur$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23223 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Function1 $onBlurredFinish;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ StaticBlurManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23223(Function1 function1, Bitmap bitmap, StaticBlurManager staticBlurManager, Continuation continuation) {
            super(2, continuation);
            this.$onBlurredFinish = function1;
            this.$bitmap = bitmap;
            this.this$0 = staticBlurManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23223 c23223 = new C23223(this.$onBlurredFinish, this.$bitmap, this.this$0, continuation);
            c23223.L$0 = obj;
            return c23223;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23223) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a1, code lost:
        
            if (com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.runOnMainImmediately(r5, r9) == r1) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 0
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L31
                if (r2 == r5) goto L23
                if (r2 != r4) goto L1d
                java.lang.Object r9 = r9.L$1
                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto La4
            L1d:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L23:
                java.lang.Object r2 = r9.L$2
                android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
                java.lang.Object r2 = r9.L$1
                kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2f
                goto L67
            L2f:
                r10 = move-exception
                goto L6d
            L31:
                kotlin.ResultKt.throwOnFailure(r10)
                android.graphics.Bitmap r10 = r9.$bitmap
                com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager r2 = r9.this$0
                if (r10 == 0) goto L3f
                android.graphics.Bitmap$Config r7 = r10.getConfig()     // Catch: java.lang.Throwable -> L2f
                goto L40
            L3f:
                r7 = r3
            L40:
                android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.HARDWARE     // Catch: java.lang.Throwable -> L2f
                if (r7 != r8) goto L4a
                android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L2f
                android.graphics.Bitmap r10 = r10.copy(r7, r6)     // Catch: java.lang.Throwable -> L2f
            L4a:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L2f
                r9.L$0 = r7     // Catch: java.lang.Throwable -> L2f
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L2f
                r9.L$1 = r7     // Catch: java.lang.Throwable -> L2f
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Throwable -> L2f
                r9.L$2 = r7     // Catch: java.lang.Throwable -> L2f
                r9.I$0 = r6     // Catch: java.lang.Throwable -> L2f
                r9.label = r5     // Catch: java.lang.Throwable -> L2f
                java.lang.Object r10 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.blurAndSetBackground$default(r2, r10, r9)     // Catch: java.lang.Throwable -> L2f
                if (r10 != r1) goto L67
                goto La3
            L67:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2f
                kotlin.Result.m10817constructorimpl(r10)     // Catch: java.lang.Throwable -> L2f
                goto L74
            L6d:
                java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
                kotlin.Result.m10817constructorimpl(r10)
            L74:
                kotlin.jvm.functions.Function1 r10 = r9.$onBlurredFinish
                if (r10 == 0) goto La4
                com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager r2 = r9.this$0
                com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$copyViewAndBlur$3$2$1 r5 = new com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$copyViewAndBlur$3$2$1
                r5.<init>()
                r5.$it = r10
                r5.this$0 = r2
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r9.L$0 = r0
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r9.L$1 = r10
                r9.L$2 = r3
                r9.I$0 = r6
                r9.label = r4
                com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$Companion r10 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.Companion
                r2.getClass()
                java.lang.Object r9 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.runOnMainImmediately(r5, r9)
                if (r9 != r1) goto La4
            La3:
                return r1
            La4:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.C23223.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$onCompressedFinish$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23231 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $compressedBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23231(Bitmap bitmap, Continuation continuation) {
            super(2, continuation);
            this.$compressedBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StaticBlurManager.this.new C23231(this.$compressedBitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23231) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            List<BlurStepsObserver> list = CollectionsKt___CollectionsKt.toList(StaticBlurManager.this.blurStepObservers);
            Bitmap bitmap = this.$compressedBitmap;
            for (BlurStepsObserver blurStepsObserver : list) {
                if (blurStepsObserver != null) {
                    blurStepsObserver.onCompressedFinish(bitmap);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$removeStaticBlurDrawable$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C23241 implements Predicate {
        public /* synthetic */ StaticBlurDrawable $drawable;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Intrinsics.areEqual(((WeakReference) obj).get(), this.$drawable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$runOnMainImmediately$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23252 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23252(Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$action = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23252(this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23252) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$action.run();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$startBlurJobWithUx$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23261 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23261(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23261 c23261 = StaticBlurManager.this.new C23261(this.$block, continuation);
            c23261.L$0 = obj;
            return c23261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23261) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StaticBlurManager.this.setThreadUxFlag(true);
                Function2 function2 = this.$block;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$startScreenShotBlur$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23272 extends SuspendLambda implements Function2 {
        final /* synthetic */ IBinder[] $excludedWindowTokens;
        final /* synthetic */ Function1 $finishedCallback;
        final /* synthetic */ String $from;
        final /* synthetic */ Function0 $requireDefaultDrawable;
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$startScreenShotBlur$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements ScreenshotsCallback {
            public /* synthetic */ Function1 $finishedCallback;
            public /* synthetic */ StaticBlurManager this$0;

            /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00fb A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // com.oplusos.systemui.common.blurability.screenshot.ScreenshotsCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object onFinished(android.graphics.Bitmap r12, kotlin.coroutines.Continuation r13) {
                /*
                    Method dump skipped, instructions count: 267
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.C23272.AnonymousClass1.onFinished(android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23272(IBinder[] iBinderArr, Function0 function0, String str, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$excludedWindowTokens = iBinderArr;
            this.$requireDefaultDrawable = function0;
            this.$from = str;
            this.$finishedCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StaticBlurManager.this.new C23272(this.$excludedWindowTokens, this.$requireDefaultDrawable, this.$from, this.$finishedCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23272) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CaptureParams captureParams = new CaptureParams(StaticBlurManager.this.getStaticBlurParams().getCompressRatioOfScreenSize(), this.$excludedWindowTokens, this.$requireDefaultDrawable);
                OplusScreenshotHelper oplusScreenshotHelper = OplusScreenshotHelper.INSTANCE;
                Context context = StaticBlurManager.this.context;
                String str = this.$from;
                StaticBlurManager staticBlurManager = StaticBlurManager.this;
                Function1 function1 = this.$finishedCallback;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = staticBlurManager;
                anonymousClass1.$finishedCallback = function1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(captureParams);
                this.label = 1;
                if (oplusScreenshotHelper.start(context, str, captureParams, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static WindowManager $r8$lambda$fTTJvFEq_wyoEvS0ltw0bwGa7O4(StaticBlurManager staticBlurManager) {
        return (WindowManager) staticBlurManager.context.getSystemService("window");
    }

    public static Unit $r8$lambda$fTVw8FmTkXLprD_4Y7ZTshagdnE(StaticBlurManager staticBlurManager) {
        staticBlurManager.setThreadUxFlag(false);
        return Unit.INSTANCE;
    }

    public StaticBlurManager(Context context, StaticBlurParams staticBlurParams) {
        this.context = context;
        this.staticBlurParams = staticBlurParams;
        StaticBlurManager$$ExternalSyntheticLambda1 staticBlurManager$$ExternalSyntheticLambda1 = new StaticBlurManager$$ExternalSyntheticLambda1();
        staticBlurManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowManager$delegate = LazyKt__LazyJVMKt.lazy(staticBlurManager$$ExternalSyntheticLambda1);
        Float fValueOf = Float.valueOf(0.0f);
        this.scalePair = new Pair<>(fValueOf, fValueOf);
    }

    public static final Pair access$convertBitmapSizeToScreenSize(StaticBlurManager staticBlurManager, Bitmap bitmap) {
        staticBlurManager.getClass();
        Float fValueOf = Float.valueOf(0.0f);
        if (bitmap == null || bitmap.isRecycled()) {
            return new Pair(fValueOf, fValueOf);
        }
        WindowMetrics currentWindowMetrics = staticBlurManager.getWindowManager().getCurrentWindowMetrics();
        int iWidth = currentWindowMetrics.getBounds().width();
        int iHeight = currentWindowMetrics.getBounds().height();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("[convertBitmapSizeToScreenSize] screenWidth:", iWidth, iHeight, " screenHeight: ", "StaticBlurManager-->"));
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if ((iWidth > iHeight && width < height) || (iWidth < iHeight && width > height)) {
            iWidth = currentWindowMetrics.getBounds().height();
            iHeight = currentWindowMetrics.getBounds().width();
        }
        return new Pair(Float.valueOf((bitmap.getWidth() * 1.0f) / iWidth), Float.valueOf((bitmap.getHeight() * 1.0f) / iHeight));
    }

    public static /* synthetic */ Object blurAndSetBackground$default(StaticBlurManager staticBlurManager, Bitmap bitmap, ContinuationImpl continuationImpl) {
        return staticBlurManager.blurAndSetBackground(bitmap, staticBlurManager.staticBlurParams.getCompressRatioOfScreenSize(), continuationImpl);
    }

    private final CoroutineScope getBlurScope() {
        return (CoroutineScope) this.blurScope$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowManager getWindowManager() {
        return (WindowManager) this.windowManager$delegate.getValue();
    }

    public static Object runOnMainImmediately(Runnable runnable, ContinuationImpl continuationImpl) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new C23252(runnable, null), continuationImpl);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScreenBlurredBitmap(Bitmap bitmap) {
        if (Intrinsics.areEqual(this.screenBlurredBitmap, bitmap)) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "StaticBlurManager-->".concat("[setScreenBlurredBitmap] set " + bitmap));
        }
        if (bitmap != null && bitmap.isRecycled()) {
            LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "[setScreenBlurredBitmap] set " + bitmap + " is recycled.", null, 8);
            return;
        }
        this.screenBlurredBitmap = bitmap;
        for (BlurStepsObserver blurStepsObserver : CollectionsKt___CollectionsKt.toList(this.blurStepObservers)) {
            if (blurStepsObserver != null) {
                blurStepsObserver.onBlurredFinish(this.screenBlurredBitmap, this.scalePair);
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(this.staticBlurDrawables).iterator();
        while (it.hasNext()) {
            StaticBlurDrawable staticBlurDrawable = (StaticBlurDrawable) ((WeakReference) it.next()).get();
            if (staticBlurDrawable != null) {
                staticBlurDrawable.setBitmapAndScale(this.screenBlurredBitmap, this.scalePair);
            }
        }
        this.staticBlurDrawables.removeIf(StaticBlurManager$clearNullRef$1.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTempDegree(Integer num) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "StaticBlurManager-->".concat("[rotateDisplay] setTempRotate:" + num));
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(this.staticBlurDrawables).iterator();
        while (it.hasNext()) {
            StaticBlurDrawable staticBlurDrawable = (StaticBlurDrawable) ((WeakReference) it.next()).get();
            if (staticBlurDrawable != null) {
                staticBlurDrawable.setTempDegree(num);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setThreadUxFlag(boolean z) {
        Object objM10817constructorimpl;
        Trace.traceBegin(8L, "StaticBlurManager-setThreadUxFlag-" + z);
        int i = z ? AFConstants.DEVICE_BOND_STATE_NONE : 2;
        if (z) {
            this.workThreadId = Process.myTid();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "StaticBlurManager-->".concat("[setThreadUxFlag] pid=" + Process.myPid() + ", tid=" + this.workThreadId + ", enable=" + z));
        }
        try {
            OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0]).setUxThreadValue(Process.myPid(), this.workThreadId, String.valueOf(i));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "[setThreadUxFlag] to ", " has exception, ");
            sbM.append(thM10818exceptionOrNullimpl.getMessage());
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, sbM.toString(), null, 8);
        }
        Trace.traceEnd(8L);
    }

    public static /* synthetic */ void startScreenShotBlur$default(StaticBlurManager staticBlurManager, String str, IBinder[] iBinderArr, Function0 function0, ShutdownBlurManager$$ExternalSyntheticLambda4 shutdownBlurManager$$ExternalSyntheticLambda4, int i) {
        boolean z = (i & 2) == 0;
        if ((i & 4) != 0) {
            iBinderArr = null;
        }
        staticBlurManager.startScreenShotBlur(str, z, iBinderArr, function0, (i & 16) != 0 ? null : shutdownBlurManager$$ExternalSyntheticLambda4);
    }

    public final boolean addBlurredBitmapObserver(BlurStepsObserver blurStepsObserver) {
        if (this.blurStepObservers.contains(blurStepsObserver)) {
            return false;
        }
        this.blurStepObservers.add(blurStepsObserver);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (runOnMainImmediately(r15, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dc, code lost:
    
        if (runOnMainImmediately(r12, r0) != r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object blurAndSetBackground(android.graphics.Bitmap r13, float r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.blurAndSetBackground(android.graphics.Bitmap, float, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void copyViewAndBlur(android.widget.ImageView r10, kotlin.jvm.functions.Function1 r11) {
        /*
            r9 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "SystemUi--Common"
            java.lang.String r2 = "Common"
            if (r0 == 0) goto L15
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r0 == 0) goto L15
            java.lang.String r0 = "StaticBlurManager-->[copyViewAndBlur]"
            android.util.Log.d(r1, r0)
        L15:
            kotlinx.coroutines.Job r0 = r9.blurJob
            r3 = 0
            if (r0 == 0) goto L1f
            kotlinx.coroutines.Job$Key r4 = kotlinx.coroutines.Job.Key
            r0.cancel(r3)
        L1f:
            android.view.ViewParent r0 = r10.getParent()
            boolean r4 = r0 instanceof android.view.ViewGroup
            if (r4 == 0) goto L2a
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L2b
        L2a:
            r0 = r3
        L2b:
            if (r0 != 0) goto L30
        L2d:
            r10 = r3
            goto Laa
        L30:
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$StaticBlurParams r4 = r9.staticBlurParams     // Catch: java.lang.Throwable -> L9a
            float r4 = r4.getCompressRatioOfScreenSize()     // Catch: java.lang.Throwable -> L9a
            android.graphics.Matrix r5 = new android.graphics.Matrix     // Catch: java.lang.Throwable -> L9a
            r5.<init>()     // Catch: java.lang.Throwable -> L9a
            int r6 = r0.getScrollX()     // Catch: java.lang.Throwable -> L9a
            int r6 = -r6
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L9a
            int r7 = r0.getScrollY()     // Catch: java.lang.Throwable -> L9a
            int r7 = -r7
            float r7 = (float) r7     // Catch: java.lang.Throwable -> L9a
            r5.setTranslate(r6, r7)     // Catch: java.lang.Throwable -> L9a
            r10.transformMatrixToGlobal(r5)     // Catch: java.lang.Throwable -> L9a
            r0.transformMatrixToLocal(r5)     // Catch: java.lang.Throwable -> L9a
            android.graphics.RectF r0 = new android.graphics.RectF     // Catch: java.lang.Throwable -> L9a
            int r6 = r10.getWidth()     // Catch: java.lang.Throwable -> L9a
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L9a
            int r7 = r10.getHeight()     // Catch: java.lang.Throwable -> L9a
            float r7 = (float) r7     // Catch: java.lang.Throwable -> L9a
            r8 = 0
            r0.<init>(r8, r8, r6, r7)     // Catch: java.lang.Throwable -> L9a
            r5.mapRect(r0)     // Catch: java.lang.Throwable -> L9a
            r5.postTranslate(r8, r8)     // Catch: java.lang.Throwable -> L9a
            r5.postScale(r4, r4)     // Catch: java.lang.Throwable -> L9a
            int r0 = r10.getWidth()     // Catch: java.lang.Throwable -> L9a
            if (r0 <= 0) goto L2d
            int r0 = r10.getHeight()     // Catch: java.lang.Throwable -> L9a
            if (r0 <= 0) goto L2d
            android.graphics.Picture r0 = new android.graphics.Picture     // Catch: java.lang.Throwable -> L9a
            r0.<init>()     // Catch: java.lang.Throwable -> L9a
            int r6 = r10.getWidth()     // Catch: java.lang.Throwable -> L9a
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L9a
            float r6 = r6 * r4
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L9a
            int r7 = r10.getHeight()     // Catch: java.lang.Throwable -> L9a
            float r7 = (float) r7     // Catch: java.lang.Throwable -> L9a
            float r7 = r7 * r4
            int r4 = (int) r7     // Catch: java.lang.Throwable -> L9a
            android.graphics.Canvas r4 = r0.beginRecording(r6, r4)     // Catch: java.lang.Throwable -> L9a
            r4.concat(r5)     // Catch: java.lang.Throwable -> L9a
            r10.draw(r4)     // Catch: java.lang.Throwable -> L9a
            r0.endRecording()     // Catch: java.lang.Throwable -> L9a
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r0)     // Catch: java.lang.Throwable -> L9a
            goto Laa
        L9a:
            r10 = move-exception
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m10817constructorimpl(r10)
            boolean r0 = r10 instanceof kotlin.Result.Failure
            if (r0 == 0) goto La8
            r10 = r3
        La8:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
        Laa:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto Lcd
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r0 == 0) goto Lcd
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "[copyViewAndBlur] from view is "
            r0.<init>(r2)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "StaticBlurManager-->"
            java.lang.String r0 = r2.concat(r0)
            android.util.Log.d(r1, r0)
        Lcd:
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$copyViewAndBlur$3 r0 = new com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$copyViewAndBlur$3
            r0.<init>(r11, r10, r9, r3)
            kotlinx.coroutines.Job r10 = r9.startBlurJobWithUx(r0)
            r9.blurJob = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.copyViewAndBlur(android.widget.ImageView, kotlin.jvm.functions.Function1):void");
    }

    public final Pair<Float, Float> getScalePair() {
        return this.scalePair;
    }

    public final Bitmap getScreenBlurredBitmap() {
        return this.screenBlurredBitmap;
    }

    public final StaticBlurParams getStaticBlurParams() {
        return this.staticBlurParams;
    }

    public final void onCompressedFinish(Bitmap bitmap) {
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            BuildersKt.launch$default(getBlurScope(), null, null, new C23231(bitmap, null), 3);
            return;
        }
        for (BlurStepsObserver blurStepsObserver : CollectionsKt___CollectionsKt.toList(this.blurStepObservers)) {
            if (blurStepsObserver != null) {
                blurStepsObserver.onCompressedFinish(bitmap);
            }
        }
    }

    public final boolean registerStaticBlurDrawable(StaticBlurDrawable staticBlurDrawable) {
        this.staticBlurDrawables.removeIf(StaticBlurManager$clearNullRef$1.INSTANCE);
        HashSet<WeakReference<StaticBlurDrawable>> hashSet = this.staticBlurDrawables;
        if (hashSet == null || !hashSet.isEmpty()) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((WeakReference) it.next()).get(), staticBlurDrawable)) {
                    return false;
                }
            }
        }
        this.staticBlurDrawables.add(new WeakReference<>(staticBlurDrawable));
        return true;
    }

    public final boolean removeBlurredBitmapObserver(BlurStepsObserver blurStepsObserver) {
        return this.blurStepObservers.remove(blurStepsObserver);
    }

    public final boolean removeStaticBlurDrawable(StaticBlurDrawable staticBlurDrawable) {
        HashSet<WeakReference<StaticBlurDrawable>> hashSet = this.staticBlurDrawables;
        C23241 c23241 = new C23241();
        c23241.$drawable = staticBlurDrawable;
        VarHandle.storeStoreFence();
        return hashSet.removeIf(c23241);
    }

    public final void rotateBlurBitmap(int i, String str, IBinder[] iBinderArr, Function0 function0) {
        Job job = this.blurJob;
        if (job != null && job.isActive()) {
            startScreenShotBlur$default(this, str, iBinderArr, function0, null, 16);
            return;
        }
        Bitmap bitmap = this.screenBlurredBitmap;
        if (bitmap != null) {
            setTempDegree(Integer.valueOf(i));
            this.blurJob = startBlurJobWithUx(new StaticBlurManager$rotateBlurBitmap$1$1(this, i, bitmap, null));
        }
    }

    public final Job startBlurJobWithUx(Function2 function2) {
        Job jobLaunch$default = BuildersKt.launch$default(getBlurScope(), null, null, new C23261(function2, null), 3);
        StaticBlurManager$$ExternalSyntheticLambda3 staticBlurManager$$ExternalSyntheticLambda3 = new StaticBlurManager$$ExternalSyntheticLambda3();
        staticBlurManager$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        jobLaunch$default.invokeOnCompletion(staticBlurManager$$ExternalSyntheticLambda3);
        return jobLaunch$default;
    }

    public final void startScreenShotBlur(String str, boolean z, IBinder[] iBinderArr, Function0 function0, Function1 function1) {
        Job job;
        if (z || (((job = this.blurJob) == null || !job.isActive()) && this.screenBlurredBitmap == null)) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("[startScreenShotBlur] force=", z), null, 8);
            Job job2 = this.blurJob;
            if (job2 != null) {
                Job.Key key = Job.Key;
                job2.cancel(null);
            }
            this.blurJob = startBlurJobWithUx(new C23272(iBinderArr, function0, str, function1, null));
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            StringBuilder sb = new StringBuilder("[startScreenShotBlur] captureJob?.isActive=");
            Job job3 = this.blurJob;
            sb.append(job3 != null ? Boolean.valueOf(job3.isActive()) : null);
            sb.append(", screenBlurredBitmap=");
            sb.append(this.screenBlurredBitmap);
            Log.d("SystemUi--Common", "StaticBlurManager-->".concat(sb.toString()));
        }
    }

    public final void stopScreenShotBlur() {
        Float fValueOf = Float.valueOf(0.0f);
        Job job = this.blurJob;
        if ((job == null || !job.isActive()) && this.screenBlurredBitmap == null && Intrinsics.areEqual(this.scalePair, new Pair(fValueOf, fValueOf))) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "[stopScreenShotBlur] set null", null, 8);
        Job job2 = this.blurJob;
        if (job2 != null) {
            Job.Key key = Job.Key;
            job2.cancel(null);
        }
        this.scalePair = new Pair<>(fValueOf, fValueOf);
        setScreenBlurredBitmap(null);
        onCompressedFinish(null);
    }
}
