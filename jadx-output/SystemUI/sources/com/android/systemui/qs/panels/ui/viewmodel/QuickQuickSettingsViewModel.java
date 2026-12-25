package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.qs.panels.domain.interactor.QuickQuickSettingsRowInteractor;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.shared.model.TileRowKt;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.QSColumnsViewModel;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickQuickSettingsViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(QuickQuickSettingsViewModel.class, "largeTiles", "getLargeTiles()Ljava/util/Set;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, QuickQuickSettingsViewModel.class, "rowsWithoutMedia", "getRowsWithoutMedia()I", 0), new PropertyReference1Impl(QuickQuickSettingsViewModel.class, "currentTiles", "getCurrentTiles()Ljava/util/List;", 0)};
    public static final Companion Companion = new Companion();
    private final ReadOnlyProperty currentTiles$delegate;
    private final ReadOnlyProperty largeTiles$delegate;
    private final MediaInRowInLandscapeViewModel mediaInRowViewModel;
    private final QSColumnsViewModel qsColumnsViewModel;
    private final ReadOnlyProperty rowsWithoutMedia$delegate;
    private final TileSquishinessViewModel squishinessViewModel;
    private final TileHapticsViewModel.Factory tileHapticsViewModelFactory;
    private final State tileViewModels$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getMediaUiBehavior$annotations() {
        }

        public final MediaUiBehavior getMediaUiBehavior() {
            return new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QuickQuickSettingsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickQuickSettingsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QuickQuickSettingsViewModel quickQuickSettingsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickQuickSettingsViewModel;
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
                    QSColumnsViewModel qSColumnsViewModel = this.this$0.qsColumnsViewModel;
                    this.label = 1;
                    if (qSColumnsViewModel.activate(this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03452 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickQuickSettingsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03452(QuickQuickSettingsViewModel quickQuickSettingsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickQuickSettingsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03452(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03452) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.mediaInRowViewModel;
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
            AnonymousClass2 anonymousClass2 = QuickQuickSettingsViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(QuickQuickSettingsViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C03452(QuickQuickSettingsViewModel.this, null), 3);
        }
    }

    public static List $r8$lambda$wL6muvaFH42ZrbiPTMke9TG2TH4(QuickQuickSettingsViewModel quickQuickSettingsViewModel) {
        List<TileModel> currentTiles = quickQuickSettingsViewModel.getCurrentTiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentTiles, 10));
        for (TileModel tileModel : currentTiles) {
            arrayList.add(new SizedTileImpl(new TileViewModel(tileModel.getTile(), tileModel.getSpec(), tileModel.getExpandable()), quickQuickSettingsViewModel.getLargeTiles().contains(tileModel.getSpec()) ? quickQuickSettingsViewModel.getLargeTilesSpan() : 1));
        }
        return CollectionsKt__IterablesKt.flatten(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(TileRowKt.splitInRowsSequence(arrayList, quickQuickSettingsViewModel.getColumns()), quickQuickSettingsViewModel.getRows())));
    }

    public QuickQuickSettingsViewModel(CurrentTilesInteractor currentTilesInteractor, QSColumnsViewModel.Factory factory, QuickQuickSettingsRowInteractor quickQuickSettingsRowInteractor, MediaInRowInLandscapeViewModel.Factory factory2, TileSquishinessViewModel tileSquishinessViewModel, IconTilesViewModel iconTilesViewModel, TileHapticsViewModel.Factory factory3) {
        super(3, null, false);
        this.squishinessViewModel = tileSquishinessViewModel;
        this.tileHapticsViewModelFactory = factory3;
        Companion companion = Companion;
        this.qsColumnsViewModel = factory.create(1, companion.getMediaUiBehavior());
        this.mediaInRowViewModel = factory2.create(1, companion.getMediaUiBehavior());
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(iconTilesViewModel.getLargeTiles());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.largeTiles$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.rowsWithoutMedia$delegate = hydratedStateOf(quickQuickSettingsRowInteractor.getRows(), (Flow) Integer.valueOf(quickQuickSettingsRowInteractor.getDefaultRows())).provideDelegate(this, kPropertyArr[1]);
        this.currentTiles$delegate = hydratedStateOf(currentTilesInteractor.getCurrentTiles()).provideDelegate(this, kPropertyArr[2]);
        QuickQuickSettingsViewModel$$ExternalSyntheticLambda0 quickQuickSettingsViewModel$$ExternalSyntheticLambda0 = new QuickQuickSettingsViewModel$$ExternalSyntheticLambda0();
        quickQuickSettingsViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.tileViewModels$delegate = SnapshotStateKt.derivedStateOf(quickQuickSettingsViewModel$$ExternalSyntheticLambda0);
    }

    private final List<TileModel> getCurrentTiles() {
        return (List) this.currentTiles$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final Set<TileSpec> getLargeTiles() {
        return (Set) this.largeTiles$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final int getLargeTilesSpan() {
        return this.qsColumnsViewModel.getLargeSpan();
    }

    private final int getRows() {
        return this.mediaInRowViewModel.getShouldMediaShowInRow() ? getRowsWithoutMedia() * 2 : getRowsWithoutMedia();
    }

    private final int getRowsWithoutMedia() {
        return ((Number) this.rowsWithoutMedia$delegate.getValue(this, $$delegatedProperties[1])).intValue();
    }

    public final int getColumns() {
        return this.qsColumnsViewModel.getColumns();
    }

    public final TileSquishinessViewModel getSquishinessViewModel() {
        return this.squishinessViewModel;
    }

    public final TileHapticsViewModel.Factory getTileHapticsViewModelFactory() {
        return this.tileHapticsViewModelFactory;
    }

    public final List<SizedTile> getTileViewModels() {
        return (List) this.tileViewModels$delegate.getValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
