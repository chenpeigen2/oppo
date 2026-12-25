package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.qs.panels.domain.interactor.LargeTileSpanInteractor;
import com.android.systemui.qs.panels.domain.interactor.QSColumnsInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSColumnsViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(QSColumnsViewModel.class, "maxSpan", "getMaxSpan()I", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, QSColumnsViewModel.class, "useExtraLargeTiles", "getUseExtraLargeTiles()Z", 0), new PropertyReference1Impl(QSColumnsViewModel.class, "columnsWithoutMedia", "getColumnsWithoutMedia()I", 0)};
    private final State columns$delegate;
    private final ReadOnlyProperty columnsWithoutMedia$delegate;
    private final LargeTileSpanInteractor largeTileSpanInteractor;
    private final ReadOnlyProperty maxSpan$delegate;
    private final MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel;
    private final ReadOnlyProperty useExtraLargeTiles$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QSColumnsViewModel create(Integer num, MediaUiBehavior mediaUiBehavior);

        default QSColumnsViewModel createWithoutMediaTracking() {
            return create(null, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.QSColumnsViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.QSColumnsViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSColumnsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QSColumnsViewModel qSColumnsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSColumnsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.mediaInRowInLandscapeViewModel;
                    if (mediaInRowInLandscapeViewModel == null) {
                        return Unit.INSTANCE;
                    }
                    this.label = 1;
                    if (mediaInRowInLandscapeViewModel.activate(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = QSColumnsViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(QSColumnsViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public static int $r8$lambda$CWcptA7sdlyv7PUpfkVnzJ54MqU(QSColumnsViewModel qSColumnsViewModel) {
        MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = qSColumnsViewModel.mediaInRowInLandscapeViewModel;
        return (mediaInRowInLandscapeViewModel == null || !mediaInRowInLandscapeViewModel.getShouldMediaShowInRow()) ? qSColumnsViewModel.getColumnsWithoutMedia() : qSColumnsViewModel.getColumnsWithoutMedia() / 2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public QSColumnsViewModel(QSColumnsInteractor qSColumnsInteractor, MediaInRowInLandscapeViewModel.Factory factory, LargeTileSpanInteractor largeTileSpanInteractor, Integer num, MediaUiBehavior mediaUiBehavior) {
        MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModelCreate = 0;
        mediaInRowInLandscapeViewModelCreate = 0;
        super(3, mediaInRowInLandscapeViewModelCreate, false);
        this.largeTileSpanInteractor = largeTileSpanInteractor;
        QSColumnsViewModel$$ExternalSyntheticLambda0 qSColumnsViewModel$$ExternalSyntheticLambda0 = new QSColumnsViewModel$$ExternalSyntheticLambda0();
        qSColumnsViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.columns$delegate = SnapshotStateKt.derivedStateOf(qSColumnsViewModel$$ExternalSyntheticLambda0);
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(largeTileSpanInteractor.getTileMaxWidth(), (Flow) Integer.valueOf(largeTileSpanInteractor.getDefaultTileMaxWidth()));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.maxSpan$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.useExtraLargeTiles$delegate = hydratedStateOf(largeTileSpanInteractor.getUseExtraLargeTiles(), (Flow) Boolean.FALSE).provideDelegate(this, kPropertyArr[1]);
        if (num != null && mediaUiBehavior != null) {
            mediaInRowInLandscapeViewModelCreate = factory.create(num.intValue(), mediaUiBehavior);
        }
        this.mediaInRowInLandscapeViewModel = mediaInRowInLandscapeViewModelCreate;
        this.columnsWithoutMedia$delegate = hydratedStateOf(qSColumnsInteractor.getColumns()).provideDelegate(this, kPropertyArr[2]);
    }

    private final int getColumnsWithoutMedia() {
        return ((Number) this.columnsWithoutMedia$delegate.getValue(this, $$delegatedProperties[2])).intValue();
    }

    private final int getMaxSpan() {
        return ((Number) this.maxSpan$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    private final boolean getUseExtraLargeTiles() {
        return ((Boolean) this.useExtraLargeTiles$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final int getColumns() {
        return ((Number) this.columns$delegate.getValue()).intValue();
    }

    public final int getLargeSpan() {
        if (!getUseExtraLargeTiles()) {
            return this.largeTileSpanInteractor.getDefaultTileMaxWidth();
        }
        int columns = getColumns();
        int maxSpan = getMaxSpan();
        int columns2 = getColumns();
        return columns > maxSpan ? columns2 / 2 : columns2;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
