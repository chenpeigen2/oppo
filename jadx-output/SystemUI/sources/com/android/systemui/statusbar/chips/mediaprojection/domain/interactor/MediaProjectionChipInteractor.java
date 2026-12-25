package com.android.systemui.statusbar.chips.mediaprojection.domain.interactor;

import android.content.pm.PackageManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionChipInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad("MediaProjection");
    private final LogBuffer logger;
    private final MediaProjectionRepository mediaProjectionRepository;
    private final PackageManager packageManager;
    private final StateFlow projection;
    private final Flow projectionStartedDuringCallAndActivePostCallEvent;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor$stopProjecting$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionChipInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaProjectionRepository mediaProjectionRepository = MediaProjectionChipInteractor.this.mediaProjectionRepository;
                this.label = 1;
                if (mediaProjectionRepository.stopProjecting(4, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor$stopProjectingByPackage$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C16251 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16251(String str, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionChipInteractor.this.new C16251(this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16251) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaProjectionRepository mediaProjectionRepository = MediaProjectionChipInteractor.this.mediaProjectionRepository;
                String str = this.$packageName;
                this.label = 1;
                if (mediaProjectionRepository.stopProjectingByPackage(str, 4, this) == coroutine_suspended) {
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

    public MediaProjectionChipInteractor(CoroutineScope coroutineScope, MediaProjectionRepository mediaProjectionRepository, PackageManager packageManager, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.mediaProjectionRepository = mediaProjectionRepository;
        this.packageManager = packageManager;
        this.logger = logBuffer;
        this.projectionStartedDuringCallAndActivePostCallEvent = mediaProjectionRepository.getProjectionStartedDuringCallAndActivePostCallEvent();
        Flow mediaProjectionState = mediaProjectionRepository.getMediaProjectionState();
        MediaProjectionChipInteractor$special$$inlined$map$1 mediaProjectionChipInteractor$special$$inlined$map$1 = new MediaProjectionChipInteractor$special$$inlined$map$1();
        mediaProjectionChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = mediaProjectionState;
        mediaProjectionChipInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.projection = FlowKt.stateIn(mediaProjectionChipInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), ProjectionChipModel.NotProjecting.INSTANCE);
    }

    public final StateFlow getProjection() {
        return this.projection;
    }

    public final Flow getProjectionStartedDuringCallAndActivePostCallEvent() {
        return this.projectionStartedDuringCallAndActivePostCallEvent;
    }

    public final void stopProjecting() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void stopProjectingByPackage(String str) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C16251(str, null), 7);
    }
}
