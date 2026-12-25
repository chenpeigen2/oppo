package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate;
import com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatableViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.QSColumnsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InfiniteGridViewModel extends ExclusiveActivatable implements PaginatableViewModel {
    private final QSColumnsViewModel columnsWithMediaViewModel;
    private final QSColumnsViewModel.Factory columnsWithMediaViewModelFactory;
    private final EditTopBarActionsViewModel.Factory editTopBarActionsViewModelFactory;
    private final Hydrator hydrator = new Hydrator("InfiniteGridViewModel.hydrator", null);
    private final DynamicIconTilesViewModel iconTilesViewModel;
    private final QSResetDialogDelegate.Factory resetDialogDelegateFactory;
    private final InfiniteGridSnapshotViewModel.Factory snapshotViewModelFactory;
    private final TileSquishinessViewModel squishinessViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends PaginatableViewModel.Factory {
        @Override // com.android.systemui.qs.panels.ui.viewmodel.PaginatableViewModel.Factory
        InfiniteGridViewModel create();

        @Override // com.android.systemui.qs.panels.ui.viewmodel.PaginatableViewModel.Factory
        /* synthetic */ PaginatableViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InfiniteGridViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ InfiniteGridViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InfiniteGridViewModel infiniteGridViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = infiniteGridViewModel;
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
                    DynamicIconTilesViewModel iconTilesViewModel = this.this$0.getIconTilesViewModel();
                    this.label = 1;
                    if (iconTilesViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03442 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ InfiniteGridViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03442(InfiniteGridViewModel infiniteGridViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = infiniteGridViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03442(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03442) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    QSColumnsViewModel columnsWithMediaViewModel = this.this$0.getColumnsWithMediaViewModel();
                    this.label = 1;
                    if (columnsWithMediaViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ InfiniteGridViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(InfiniteGridViewModel infiniteGridViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = infiniteGridViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Hydrator hydrator = this.this$0.hydrator;
                    this.label = 1;
                    if (hydrator.activate(this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = InfiniteGridViewModel.this.new AnonymousClass2(continuation);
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
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(InfiniteGridViewModel.this, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new C03442(InfiniteGridViewModel.this, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(InfiniteGridViewModel.this, null), 3);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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

    public InfiniteGridViewModel(DynamicIconTilesViewModel.Factory factory, QSColumnsViewModel.Factory factory2, TileSquishinessViewModel tileSquishinessViewModel, InfiniteGridSnapshotViewModel.Factory factory3, QSResetDialogDelegate.Factory factory4, EditTopBarActionsViewModel.Factory factory5) {
        this.columnsWithMediaViewModelFactory = factory2;
        this.squishinessViewModel = tileSquishinessViewModel;
        this.snapshotViewModelFactory = factory3;
        this.resetDialogDelegateFactory = factory4;
        this.editTopBarActionsViewModelFactory = factory5;
        this.iconTilesViewModel = factory.create();
        this.columnsWithMediaViewModel = factory2.create(0, QuickSettingsContainerViewModel.Companion.getMediaUiBehavior());
    }

    public final QSColumnsViewModel getColumnsWithMediaViewModel() {
        return this.columnsWithMediaViewModel;
    }

    public final QSColumnsViewModel.Factory getColumnsWithMediaViewModelFactory() {
        return this.columnsWithMediaViewModelFactory;
    }

    public final EditTopBarActionsViewModel.Factory getEditTopBarActionsViewModelFactory() {
        return this.editTopBarActionsViewModelFactory;
    }

    public final DynamicIconTilesViewModel getIconTilesViewModel() {
        return this.iconTilesViewModel;
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.PaginatableViewModel
    public Object[] getPageKeys() {
        return new Object[]{Integer.valueOf(this.columnsWithMediaViewModel.getColumns()), Integer.valueOf(this.columnsWithMediaViewModel.getLargeSpan()), this.iconTilesViewModel.getLargeTilesState().getValue()};
    }

    public final QSResetDialogDelegate.Factory getResetDialogDelegateFactory() {
        return this.resetDialogDelegateFactory;
    }

    public final InfiniteGridSnapshotViewModel.Factory getSnapshotViewModelFactory() {
        return this.snapshotViewModelFactory;
    }

    public final TileSquishinessViewModel getSquishinessViewModel() {
        return this.squishinessViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$2 r6 = new com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.PaginatableViewModel
    public List<List<TileViewModel>> splitIntoPages(List<TileViewModel> list, int i) {
        PaginatableViewModel.Companion companion = PaginatableViewModel.Companion;
        List<TileViewModel> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (TileViewModel tileViewModel : list2) {
            arrayList.add(new SizedTileImpl(tileViewModel, ((Set) this.iconTilesViewModel.getLargeTilesState().getValue()).contains(tileViewModel.getSpec()) ? this.columnsWithMediaViewModel.getLargeSpan() : 1));
        }
        List listChunked = CollectionsKt___CollectionsKt.chunked(companion.splitInRows(arrayList, this.columnsWithMediaViewModel.getColumns()), i);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            List listFlatten = CollectionsKt__IterablesKt.flatten((List) it.next());
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
            Iterator it2 = listFlatten.iterator();
            while (it2.hasNext()) {
                arrayList3.add((TileViewModel) ((SizedTile) it2.next()).getTile());
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }
}
