package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.core.util.Consumer;
import androidx.window.WindowSdkExtensions;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.EngagementModeBackend;
import androidx.window.layout.adapter.WindowBackend;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowInfoTrackerImpl implements WindowInfoTracker {
    private final EngagementModeBackend engagementModeBackend;
    private final WindowBackend windowBackend;
    private final WindowMetricsCalculator windowMetricsCalculator;
    private final WindowSdkExtensions windowSdkExtensions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfoInternal$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = WindowInfoTrackerImpl.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (WindowLayoutInfo) obj;
            anonymousClass1.L$1 = (WindowLayoutInfo.EngagementMode) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return WindowInfoTrackerImpl.this.withEngagementMode$window((WindowLayoutInfo) this.L$0, (WindowLayoutInfo.EngagementMode) this.L$1);
        }
    }

    public WindowInfoTrackerImpl(WindowMetricsCalculator windowMetricsCalculator, WindowBackend windowBackend, WindowSdkExtensions windowSdkExtensions, EngagementModeBackend engagementModeBackend) {
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
        this.windowSdkExtensions = windowSdkExtensions;
        this.engagementModeBackend = engagementModeBackend;
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public WindowLayoutInfo getCurrentWindowLayoutInfo(Context context) {
        this.windowSdkExtensions.requireExtensionVersion$window(9);
        return withEngagementMode$window(this.windowBackend.getCurrentWindowLayoutInfo(context), this.engagementModeBackend.getCurrentEngagementLayoutMode(context));
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public List<SupportedPosture> getSupportedPostures() {
        this.windowSdkExtensions.requireExtensionVersion$window(6);
        return this.windowBackend.getSupportedPostures();
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public void registerWindowLayoutInfoListener(Context context, Executor executor, Consumer consumer) {
        this.windowBackend.registerLayoutChangeCallback(context, executor, consumer);
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public void unregisterWindowLayoutInfoListener(Consumer consumer) {
        this.windowBackend.unregisterLayoutChangeCallback(consumer);
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public Flow windowLayoutInfo(Context context) {
        return windowLayoutInfoInternal(context);
    }

    public final Flow windowLayoutInfoInternal(Context context) {
        return FlowKt.flowOn(FlowKt.combine(FlowKt.callbackFlow(new WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1(this, context, null)), FlowKt.callbackFlow(new WindowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1(this, context, null)), new AnonymousClass1(null)), Dispatchers.getMain());
    }

    public final WindowLayoutInfo withEngagementMode$window(WindowLayoutInfo windowLayoutInfo, WindowLayoutInfo.EngagementMode engagementMode) {
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(windowLayoutInfo.getEngagementModes());
        mutableSet.add(engagementMode);
        WindowLayoutInfo.EngagementMode engagementMode2 = WindowLayoutInfo.EngagementMode.ENGAGEMENT_PRECISE_POINTER;
        if (Intrinsics.areEqual(engagementMode, engagementMode2)) {
            mutableSet.remove(WindowLayoutInfo.EngagementMode.ENGAGEMENT_TOUCH);
        } else if (Intrinsics.areEqual(engagementMode, WindowLayoutInfo.EngagementMode.ENGAGEMENT_TOUCH)) {
            mutableSet.remove(engagementMode2);
        }
        return new WindowLayoutInfo(windowLayoutInfo.getDisplayFeatures(), mutableSet);
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public Flow windowLayoutInfo(Activity activity) {
        return windowLayoutInfoInternal(activity);
    }
}
