package com.android.dream.lowlight;

import android.annotation.RequiresPermission;
import android.app.DreamManager;
import android.content.ComponentName;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LowLightDreamManager {
    private final CoroutineScope coroutineScope;
    private final DreamManager dreamManager;
    private final ComponentName lowLightDreamComponent;
    private final LowLightTransitionCoordinator lowLightTransitionCoordinator;
    public int mAmbientLightMode;
    public final long mLowLightTransitionTimeout;
    private Job mTransitionJob;
    public static final Companion Companion = new Companion();
    private static final String TAG = "LowLightDreamManager";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.dream.lowlight.LowLightDreamManager$setAmbientLightMode$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $shouldEnterLowLight;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$shouldEnterLowLight = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LowLightDreamManager.this.new AnonymousClass1(this.$shouldEnterLowLight, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LowLightTransitionCoordinator lowLightTransitionCoordinator = LowLightDreamManager.this.lowLightTransitionCoordinator;
                    long j = LowLightDreamManager.this.mLowLightTransitionTimeout;
                    boolean z = this.$shouldEnterLowLight;
                    this.label = 1;
                    if (lowLightTransitionCoordinator.m5117waitForLowLightTransitionAnimationKLykuaI(j, z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (TimeoutCancellationException e) {
                Log.e(LowLightDreamManager.TAG, "timed out while waiting for low light animation", e);
            } catch (CancellationException unused) {
                Log.w(LowLightDreamManager.TAG, "low light transition animation cancelled");
            }
            LowLightDreamManager.this.dreamManager.setSystemDreamComponent(this.$shouldEnterLowLight ? LowLightDreamManager.this.lowLightDreamComponent : null);
            return Unit.INSTANCE;
        }
    }

    public LowLightDreamManager(CoroutineScope coroutineScope, DreamManager dreamManager, LowLightTransitionCoordinator lowLightTransitionCoordinator, ComponentName componentName, long j) {
        this.coroutineScope = coroutineScope;
        this.dreamManager = dreamManager;
        this.lowLightTransitionCoordinator = lowLightTransitionCoordinator;
        this.lowLightDreamComponent = componentName;
        this.mLowLightTransitionTimeout = DurationKt.toDuration(j, DurationUnit.MILLISECONDS);
    }

    @RequiresPermission("android.permission.WRITE_DREAM_STATE")
    public final void setAmbientLightMode(int i) {
        ComponentName componentName = this.lowLightDreamComponent;
        boolean z = DEBUG;
        if (componentName == null) {
            if (z) {
                Log.d(TAG, "ignore ambient light mode change because low light dream component is empty");
                return;
            }
            return;
        }
        int i2 = this.mAmbientLightMode;
        if (i2 == i) {
            return;
        }
        if (z) {
            ExifInterface$$ExternalSyntheticOutline1.m("ambient light mode changed from ", i2, i, " to ", TAG);
        }
        this.mAmbientLightMode = i;
        boolean z2 = i == 2;
        Job job = this.mTransitionJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.mTransitionJob = BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(z2, null), 3);
    }
}
