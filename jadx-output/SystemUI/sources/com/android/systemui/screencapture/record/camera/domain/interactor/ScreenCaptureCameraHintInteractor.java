package com.android.systemui.screencapture.record.camera.domain.interactor;

import android.content.SharedPreferences;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.domain.interactor.SharedPreferencesInteractor;
import com.android.systemui.screencapture.common.ScreenCaptureStartable;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordParametersInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCameraHintInteractor implements ScreenCaptureStartable {
    private final MutableState _shouldShowHint$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final CoroutineContext backgroundContext;
    private final CoroutineScope coroutineScope;
    private final Flow prefs;
    private final ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor;
    private final State shouldShowHint$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenCaptureCameraHintInteractor$onHintShown$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureCameraHintInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = ScreenCaptureCameraHintInteractor.this.prefs;
                this.label = 1;
                obj = FlowKt.first(flow, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ScreenCaptureCameraHintInteractor screenCaptureCameraHintInteractor = ScreenCaptureCameraHintInteractor.this;
            SharedPreferences sharedPreferences = (SharedPreferences) obj;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            screenCaptureCameraHintInteractor.getClass();
            editorEdit.putInt("hints_count", sharedPreferences.getInt("hints_count", 0) + 1);
            editorEdit.commit();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenCaptureCameraHintInteractor$start$2, reason: invalid class name and case insensitive filesystem */
    final class C15412 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public C15412(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15412 c15412 = ScreenCaptureCameraHintInteractor.this.new C15412(continuation);
            c15412.L$0 = obj;
            return c15412;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15412) create((SharedPreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SharedPreferences sharedPreferences = (SharedPreferences) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenCaptureCameraHintInteractor screenCaptureCameraHintInteractor = ScreenCaptureCameraHintInteractor.this;
            screenCaptureCameraHintInteractor.getClass();
            screenCaptureCameraHintInteractor.set_shouldShowHint(sharedPreferences.getInt("hints_count", 0) < 2);
            return Unit.INSTANCE;
        }
    }

    public static boolean $r8$lambda$mZB4F96KFhyZeYv1OcFFASGTIMc(ScreenCaptureCameraHintInteractor screenCaptureCameraHintInteractor) {
        return screenCaptureCameraHintInteractor.get_shouldShowHint() && screenCaptureCameraHintInteractor.screenCaptureRecordParametersInteractor.getShouldShowFrontCamera();
    }

    public ScreenCaptureCameraHintInteractor(SharedPreferencesInteractor sharedPreferencesInteractor, CoroutineContext coroutineContext, CoroutineScope coroutineScope, ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor) {
        this.backgroundContext = coroutineContext;
        this.coroutineScope = coroutineScope;
        this.screenCaptureRecordParametersInteractor = screenCaptureRecordParametersInteractor;
        this.prefs = FlowKt.filterNotNull(FlowKt.stateIn(FlowKt.flowOn(sharedPreferencesInteractor.sharedPreferences("screen_capture_prefs", 0), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null));
        ScreenCaptureCameraHintInteractor$$ExternalSyntheticLambda0 screenCaptureCameraHintInteractor$$ExternalSyntheticLambda0 = new ScreenCaptureCameraHintInteractor$$ExternalSyntheticLambda0();
        screenCaptureCameraHintInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowHint$delegate = SnapshotStateKt.derivedStateOf(screenCaptureCameraHintInteractor$$ExternalSyntheticLambda0);
    }

    private final boolean get_shouldShowHint() {
        return ((Boolean) this._shouldShowHint$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_shouldShowHint(boolean z) {
        this._shouldShowHint$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean getShouldShowHint() {
        return ((Boolean) this.shouldShowHint$delegate.getValue()).booleanValue();
    }

    public final Object onHintShown(Continuation continuation) {
        set_shouldShowHint(false);
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.screencapture.common.ScreenCaptureStartable
    public Object start(Continuation continuation) {
        FlowKt.launchIn(FlowKt.onEach(this.prefs, new C15412(null)), this.coroutineScope);
        return Unit.INSTANCE;
    }
}
