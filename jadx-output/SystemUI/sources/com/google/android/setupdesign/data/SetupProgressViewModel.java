package com.google.android.setupdesign.data;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.setupcompat.restore.restoreprogress.ProgressUiType;
import com.google.android.setupcompat.restore.restoreprogress.RestoreProgressUiData;
import com.google.android.setupcompat.util.Logger;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SetupProgressViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    private static final Logger logger = new Logger("SetupProgressViewModel");
    private final Context applicationContext;
    public boolean persistToolTip;
    private final Lazy restoreProgressRepository$delegate;
    private final Lazy uiState$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SetupProgressViewModel getViewModel(Context context) {
            if (context == null) {
                SetupProgressViewModel.logger.e("Context is null. Not creating ViewModel.");
                return null;
            }
            ViewModelStoreOwner viewModelStoreOwner = null;
            for (Context baseContext = context; baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                if (baseContext instanceof ViewModelStoreOwner) {
                    viewModelStoreOwner = (ViewModelStoreOwner) baseContext;
                }
            }
            if (viewModelStoreOwner == null) {
                SetupProgressViewModel.logger.e("Failed to get ViewModelStoreOwner. Not creating ViewModel.");
                return null;
            }
            try {
                return (SetupProgressViewModel) new ViewModelProvider(viewModelStoreOwner, new SetupProgressViewModelFactory(context)).get(SetupProgressViewModel.class);
            } catch (Exception e) {
                SetupProgressViewModel.logger.e("Failed to create SetupProgressViewModel", e);
                return null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.data.SetupProgressViewModel$notifyProgressIndicatorClicked$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SetupProgressViewModel.this.new AnonymousClass1(continuation);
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
                RestoreProgressRepository restoreProgressRepository = SetupProgressViewModel.this.getRestoreProgressRepository();
                this.label = 1;
                if (restoreProgressRepository.notifyProgressIndicatorClicked(this) == coroutine_suspended) {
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
    /* renamed from: com.google.android.setupdesign.data.SetupProgressViewModel$notifyTooltipShown$1, reason: invalid class name and case insensitive filesystem */
    final class C19401 extends SuspendLambda implements Function2 {
        int label;

        public C19401(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SetupProgressViewModel.this.new C19401(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C19401) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RestoreProgressRepository restoreProgressRepository = SetupProgressViewModel.this.getRestoreProgressRepository();
                this.label = 1;
                if (restoreProgressRepository.notifyTooltipShown(this) == coroutine_suspended) {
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

    public static StateFlow $r8$lambda$NzOoSJbOOtpypDcxTOTFoj0YHfs(SetupProgressViewModel setupProgressViewModel) {
        Flow progressUiDataFlow = setupProgressViewModel.getRestoreProgressRepository().getProgressUiDataFlow();
        SetupProgressViewModel$uiState_delegate$lambda$2$$inlined$map$1 setupProgressViewModel$uiState_delegate$lambda$2$$inlined$map$1 = new SetupProgressViewModel$uiState_delegate$lambda$2$$inlined$map$1();
        setupProgressViewModel$uiState_delegate$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = progressUiDataFlow;
        setupProgressViewModel$uiState_delegate$lambda$2$$inlined$map$1.this$0 = setupProgressViewModel;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(setupProgressViewModel$uiState_delegate$lambda$2$$inlined$map$1, ViewModelKt.getViewModelScope(setupProgressViewModel), SharingStarted.Companion.WhileSubscribed(5000L, 0L), setupProgressViewModel.getDefaultProgressUiData());
    }

    /* renamed from: $r8$lambda$vWQjHq_nB4uCEgFl-q6LT1-lk64, reason: not valid java name */
    public static RestoreProgressRepository m8965$r8$lambda$vWQjHq_nB4uCEgFlq6LT1lk64(SetupProgressViewModel setupProgressViewModel) {
        return new RestoreProgressRepository(setupProgressViewModel.applicationContext);
    }

    public SetupProgressViewModel(Context context) {
        this.applicationContext = context;
        SetupProgressViewModel$$ExternalSyntheticLambda0 setupProgressViewModel$$ExternalSyntheticLambda0 = new SetupProgressViewModel$$ExternalSyntheticLambda0(0);
        setupProgressViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.restoreProgressRepository$delegate = LazyKt__LazyJVMKt.lazy(setupProgressViewModel$$ExternalSyntheticLambda0);
        SetupProgressViewModel$$ExternalSyntheticLambda0 setupProgressViewModel$$ExternalSyntheticLambda02 = new SetupProgressViewModel$$ExternalSyntheticLambda0(1);
        setupProgressViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.uiState$delegate = LazyKt__LazyJVMKt.lazy(setupProgressViewModel$$ExternalSyntheticLambda02);
    }

    public static final SetupProgressUiData access$toSetupProgressUiData(SetupProgressViewModel setupProgressViewModel, RestoreProgressUiData restoreProgressUiData) {
        return restoreProgressUiData == null ? setupProgressViewModel.getDefaultProgressUiData() : new SetupProgressUiData(restoreProgressUiData.getProgressUiType(), restoreProgressUiData.getProgressIndeterminate(), restoreProgressUiData.getProgressValue(), setupProgressViewModel.getBitmap(restoreProgressUiData.getProgressIcon()), setupProgressViewModel.getBitmap(restoreProgressUiData.getBottomSheetIcon()), restoreProgressUiData.getBottomSheetTitle(), restoreProgressUiData.getBottomSheetDescription(), restoreProgressUiData.getBottomSheetButtonText(), restoreProgressUiData.getBottomSheetProgressBarVisible(), restoreProgressUiData.getBottomSheetCardVisible(), restoreProgressUiData.getBottomSheetCardHighlighted(), restoreProgressUiData.getBottomSheetCardShowIndicator(), setupProgressViewModel.getBitmap(restoreProgressUiData.getBottomSheetCardIcon()), restoreProgressUiData.getBottomSheetCardTitle(), restoreProgressUiData.getBottomSheetCardDescription(), restoreProgressUiData.getToolTipVisible(), restoreProgressUiData.getToolTipTitle(), restoreProgressUiData.getToolTipDescription(), restoreProgressUiData.getToolTipButtonText());
    }

    private final SetupProgressUiData getDefaultProgressUiData() {
        return new SetupProgressUiData(ProgressUiType.NONE, false, 0, null, null, null, null, null, false, false, false, false, null, null, null, false, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RestoreProgressRepository getRestoreProgressRepository() {
        return (RestoreProgressRepository) this.restoreProgressRepository$delegate.getValue();
    }

    public final Bitmap getBitmap(int i) {
        if (i != 0) {
            try {
                Drawable drawable = this.applicationContext.getPackageManager().getDrawable(RestoreProgressRepository.SERVICE_PACKAGE, i, null);
                if (drawable != null) {
                    return DrawableKt.toBitmapOrNull(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
                }
            } catch (Exception e) {
                logger.e("Failed to get bitmap for resId " + i, e);
                return null;
            }
        }
        return null;
    }

    public final boolean getPersistToolTip() {
        return this.persistToolTip;
    }

    public final StateFlow getUiState() {
        return (StateFlow) this.uiState$delegate.getValue();
    }

    public final void notifyProgressIndicatorClicked() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3);
    }

    public final void notifyTooltipShown() {
        this.persistToolTip = true;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19401(null), 3);
    }
}
