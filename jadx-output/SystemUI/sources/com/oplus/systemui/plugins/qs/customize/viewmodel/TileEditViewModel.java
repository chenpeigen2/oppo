package com.oplus.systemui.plugins.qs.customize.viewmodel;

import android.content.ComponentName;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.ViewModelKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QsPanelPlugin;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.Dumpable;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.exception.ExceptionHandler;
import com.oplus.systemui.plugins.qs.customize.data.exception.ExceptionInfo;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.TileViewModel;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewData;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileDataViewModelMapper;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffect;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileConfigRepoSwitcher;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor;
import com.oplus.systemui.qs.tiles.AliPayTile;
import com.oplus.systemui.qs.tiles.AliScanTile;
import com.oplus.systemui.qs.tiles.CalculatorTile;
import com.oplus.systemui.qs.tiles.ScreenshotTile;
import com.oplus.systemui.qs.tiles.SuperPowerSaveModeTile;
import com.oplus.systemui.qs.tiles.WeChatScanTile;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import com.oplusos.systemui.common.viewholder.GridViewHolderKt;
import com.oplusos.systemui.common.viewmodel.BaseViewModel;
import com.oplusos.systemui.qs.tiles.WeChatPayTile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileEditViewModel extends BaseViewModel implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String PREFIX = "custom(";
    private static final String TAG = "TileEditViewModel";
    private final Flow allSelectable;
    private final AllTilesInteractor allTilesInteractor;
    private final ContextInstance contextInstance;
    private final List<String> entryTile = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{AliPayTile.TILE_SPEC, AliScanTile.TILE_SPEC, CalculatorTile.TILE_SPEC, "clear", "lockscreen", ScreenshotTile.TILE_SPEC, SuperPowerSaveModeTile.TILE_SPEC, WeChatScanTile.TILE_SPEC, WeChatPayTile.TILE_SPEC, "QRCodeScanner"});
    private final PanelPluginInteractor panelPluginInteractor;
    private final SepQSHostAdapter separateQSHostAdapter;
    private final SeparateQsTileListLogBuffer separateQsTileLogger;
    private final StatisticHandler statisticHandler;
    private final TileConfigRepoSwitcher tileConfigRepoSwitcher;
    private final TileDataViewModelMapper tileDataViewModelMapper;
    private final TileEditInteractor tileEditInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C08131 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ TileEditViewModel this$0;

            public /* synthetic */ C08131(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object next;
                QSTile qsTile;
                QSTile qsTile2;
                switch (this.$r8$classId) {
                    case 0:
                        TileEditIntentWrapper tileEditIntentWrapper = (TileEditIntentWrapper) obj;
                        TileEditViewModel tileEditViewModel = this.this$0;
                        TileEditIntent intent = tileEditIntentWrapper.getIntent();
                        if (!(intent instanceof TileEditIntent.EnterEditIntent)) {
                            if (!(intent instanceof TileEditIntent.ExitEditIntent)) {
                                if (!(intent instanceof TileEditIntent.CustomTileClick)) {
                                    if (!(intent instanceof TileEditIntent.MoveTile)) {
                                        if (!(intent instanceof TileEditIntent.SwapTile)) {
                                            if (tileEditIntentWrapper.getTarget() != IntentTarget.PERSONAL_LIST) {
                                                TileEditIntent intent2 = tileEditIntentWrapper.getIntent();
                                                tileEditViewModel.getClass();
                                                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new TileEditViewModel$processIntentOfOthers$2(intent2, tileEditViewModel, null), continuation);
                                                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                                    objWithContext = Unit.INSTANCE;
                                                }
                                                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                                    break;
                                                }
                                            } else {
                                                TileEditIntent intent3 = tileEditIntentWrapper.getIntent();
                                                tileEditViewModel.getClass();
                                                break;
                                            }
                                        } else {
                                            Object objAccess$swapTile = TileEditViewModel.access$swapTile(tileEditViewModel, (TileEditIntent.SwapTile) tileEditIntentWrapper.getIntent(), continuation);
                                            if (objAccess$swapTile != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                                break;
                                            }
                                        }
                                    } else {
                                        Object objAccess$moveTile = TileEditViewModel.access$moveTile(tileEditViewModel, (TileEditIntent.MoveTile) tileEditIntentWrapper.getIntent(), continuation);
                                        if (objAccess$moveTile != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            break;
                                        }
                                    }
                                } else {
                                    ComponentName tile = ((TileEditIntent.CustomTileClick) tileEditIntentWrapper.getIntent()).getTile();
                                    List<GridData> otherAddedTiles = tileEditViewModel.getNormalState().getOtherAddedTiles();
                                    String strM = Bundler$$ExternalSyntheticOutline0.m(TileEditViewModel.PREFIX, tile.flattenToShortString(), ")");
                                    Iterator<T> it = otherAddedTiles.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            Object data = ((GridData) next).getData();
                                            TileViewModel tileViewModel = data instanceof TileViewModel ? (TileViewModel) data : null;
                                            if (Intrinsics.areEqual((tileViewModel == null || (qsTile2 = tileViewModel.getQsTile()) == null) ? null : qsTile2.getTileSpec(), strM)) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    GridData gridData = (GridData) next;
                                    Object data2 = gridData != null ? gridData.getData() : null;
                                    TileViewModel tileViewModel2 = data2 instanceof TileViewModel ? (TileViewModel) data2 : null;
                                    if (tileViewModel2 != null && (qsTile = tileViewModel2.getQsTile()) != null) {
                                        qsTile.click(null);
                                    }
                                    break;
                                }
                            } else {
                                Object objAccess$exitEdit = TileEditViewModel.access$exitEdit(tileEditViewModel, continuation);
                                if (objAccess$exitEdit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    break;
                                }
                            }
                        } else {
                            Object objAccess$enterEdit = TileEditViewModel.access$enterEdit(tileEditViewModel, continuation);
                            if (objAccess$enterEdit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        }
                        break;
                    case 1:
                        ExceptionInfo exceptionInfo = (ExceptionInfo) obj;
                        if (exceptionInfo.getExceptionId() != 100) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                                Log.d("SystemUi--QuickSettings", "TileEditViewModel-->".concat(String.valueOf(exceptionInfo)));
                            }
                            break;
                        } else {
                            TileEditViewModel tileEditViewModel2 = this.this$0;
                            Object objSendUiEffectToTarget = tileEditViewModel2.sendUiEffectToTarget(IntentTarget.PERSONAL_LIST, new TileEditViewModel$2$1$1(exceptionInfo, tileEditViewModel2, null), continuation);
                            if (objSendUiEffectToTarget != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        }
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("[enableShowTileName] ", "TileEditViewModel-->", "SystemUi--QuickSettings", zBooleanValue);
                        }
                        TileEditViewModel tileEditViewModel3 = this.this$0;
                        Object objSendUiState = tileEditViewModel3.sendUiState(TileEditState.Normal.copy$default(tileEditViewModel3.getNormalState(), null, null, null, zBooleanValue, false, 23), continuation);
                        if (objSendUiState != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileEditViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow intentFlow = TileEditViewModel.this.getIntentFlow();
                TileEditViewModel tileEditViewModel = TileEditViewModel.this;
                C08131 c08131 = new C08131(0);
                c08131.this$0 = tileEditViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (FlowExtKt.collectTraced(intentFlow, "TileEditViewModel-collect-intentFlow", c08131, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileEditViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow exceptionFlow = ExceptionHandler.INSTANCE.getExceptionFlow();
                TileEditViewModel tileEditViewModel = TileEditViewModel.this;
                AnonymousClass1.C08131 c08131 = new AnonymousClass1.C08131(i2);
                c08131.this$0 = tileEditViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (FlowExtKt.collectTraced(exceptionFlow, "TileEditViewModel-collect-exception", c08131, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileEditViewModel.this.new AnonymousClass3(continuation);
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
                StateFlow enableShowTileName = OplusSeparateTileNameState.Companion.getInstance().getEnableShowTileName();
                TileEditViewModel tileEditViewModel = TileEditViewModel.this;
                AnonymousClass1.C08131 c08131 = new AnonymousClass1.C08131(2);
                c08131.this$0 = tileEditViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (FlowExtKt.collectTraced(enableShowTileName, "TileEditViewModel-collect-enableShowTileName", c08131, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$4$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.L$0 = (List) obj;
                anonymousClass1.L$1 = (List) obj2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List list = (List) this.L$0;
                List list2 = (List) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return new Pair(list, list2);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$4$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
                anonymousClass2.L$0 = (Pair) obj;
                anonymousClass2.L$1 = (List) obj2;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                List list = (List) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return new Pair(pair, list);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$4$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ TileEditViewModel this$0;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, kotlin.Pair] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.Pair r26, kotlin.coroutines.Continuation r27) {
                /*
                    Method dump skipped, instructions count: 455
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.AnonymousClass4.AnonymousClass3.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileEditViewModel.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFlowCombine = FlowKt.flowCombine(FlowKt.flowCombine(TileEditViewModel.this.separateQSHostAdapter.m10392getCurrentTileAndUiConfig(), TileEditViewModel.this.allTilesInteractor.getTileTypeConfigFlow(), new AnonymousClass1(3, null)), TileEditViewModel.this.panelPluginInteractor.getDataFlow(), new AnonymousClass2(3, null));
                TileEditViewModel tileEditViewModel = TileEditViewModel.this;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = tileEditViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (FlowExtKt.collectTraced(flowFlowCombine, "TileEditViewModel-collect-separateQSHostAdapter", anonymousClass3, this) == coroutine_suspended) {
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
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$addOneTile$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21791 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21791(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileEditViewModel.this.addOneTile(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$addOneTile$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21803 extends SuspendLambda implements Function1 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C21803(1, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C21803) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new TileEditEffect.MaxTileCountEffect(50);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$addOneTile$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function1 {
        final /* synthetic */ GridData $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(GridData gridData, Continuation continuation) {
            super(1, continuation);
            this.$data = gridData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass6(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass6) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new TileEditEffect.TransformToSpecEffect(this.$data.getUniqueId(), false);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21811(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileEditViewModel.this.getAddedTileAndGoToTargetPage(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21823 extends SuspendLambda implements Function1 {
        final /* synthetic */ GridData $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21823(GridData gridData, Continuation continuation) {
            super(1, continuation);
            this.$data = gridData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C21823(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C21823) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new TileEditEffect.TransformToSpecEffect(this.$data.getUniqueId(), true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$4, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21834 extends SuspendLambda implements Function1 {
        final /* synthetic */ GridData $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21834(GridData gridData, Continuation continuation) {
            super(1, continuation);
            this.$data = gridData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C21834(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C21834) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CharSequence label;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Object data = this.$data.getData();
            BasePreviewData basePreviewData = data instanceof BasePreviewData ? (BasePreviewData) data : null;
            if (basePreviewData == null || (label = basePreviewData.getLabel()) == null) {
                label = "";
            }
            return new TileEditEffect.TileAlreadyAddedEffect(label);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$sendIntent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21841 extends SuspendLambda implements Function2 {
        final /* synthetic */ TileEditIntent $intent;
        final /* synthetic */ IntentTarget $target;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21841(TileEditIntent tileEditIntent, IntentTarget intentTarget, Continuation continuation) {
            super(2, continuation);
            this.$intent = tileEditIntent;
            this.$target = intentTarget;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileEditViewModel.this.new C21841(this.$intent, this.$target, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job jobSendIntent = TileEditViewModel.this.sendIntent(new TileEditIntentWrapper(this.$intent, this.$target));
                this.label = 1;
                if (jobSendIntent.join(this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$sendUiEffectToTarget$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21851 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21851(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileEditViewModel.this.sendUiEffectToTarget(null, null, this);
        }
    }

    public TileEditViewModel(PanelPluginInteractor panelPluginInteractor, TileEditInteractor tileEditInteractor, SepQSHostAdapter sepQSHostAdapter, TileDataViewModelMapper tileDataViewModelMapper, AllTilesInteractor allTilesInteractor, TileConfigRepoSwitcher tileConfigRepoSwitcher, StatisticHandler statisticHandler, ContextInstance contextInstance) {
        this.panelPluginInteractor = panelPluginInteractor;
        this.tileEditInteractor = tileEditInteractor;
        this.separateQSHostAdapter = sepQSHostAdapter;
        this.tileDataViewModelMapper = tileDataViewModelMapper;
        this.allTilesInteractor = allTilesInteractor;
        this.tileConfigRepoSwitcher = tileConfigRepoSwitcher;
        this.statisticHandler = statisticHandler;
        this.contextInstance = contextInstance;
        this.separateQsTileLogger = tileEditInteractor.getSeparateQsTileLogger();
        this.allSelectable = FlowKt.flowCombine(allTilesInteractor.getAllSelectableData(), getUiStateFlow(), new TileEditViewModel$allSelectable$1(3, null));
        CoroutineTracingKt.launchTraced$default(ViewModelKt.getViewModelScope(this), "TileEditViewModel-launch-for-intentFlow", null, null, new AnonymousClass1(null), 6);
        CoroutineTracingKt.launchTraced$default(ViewModelKt.getViewModelScope(this), "TileEditViewModel-launch-for-exception", null, null, new AnonymousClass2(null), 6);
        CoroutineTracingKt.launchTraced$default(ViewModelKt.getViewModelScope(this), "TileEditViewModel-launch-for-enableShowTileName", null, null, new AnonymousClass3(null), 6);
        CoroutineTracingKt.launchTraced$default(ViewModelKt.getViewModelScope(this), "TileEditViewModel-launch-for-separateQSHostAdapter", null, null, new AnonymousClass4(null), 6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b1, code lost:
    
        if (r14.startQueryTileByPM(r0) != r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$enterEdit(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r14, kotlin.coroutines.Continuation r15) {
        /*
            r14.getClass()
            boolean r0 = r15 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$enterEdit$1
            if (r0 == 0) goto L16
            r0 = r15
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$enterEdit$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$enterEdit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$enterEdit$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$enterEdit$1
            r0.<init>(r14, r15)
        L1b:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L49
            if (r2 == r6) goto L45
            if (r2 == r5) goto L41
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L36
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lb4
        L36:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
            r14 = 0
            return r14
        L3d:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L9a
        L41:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8f
        L45:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L84
        L49:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r15 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r15 == 0) goto L61
            java.lang.String r15 = "QuickSettings"
            boolean r15 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r15)
            if (r15 == 0) goto L61
            java.lang.String r15 = "SystemUi--QuickSettings"
            java.lang.String r2 = "TileEditViewModel-->[enterEdit]"
            android.util.Log.d(r15, r2)
        L61:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r15 = r14.getNormalState()
            boolean r15 = r15.isEditMode
            if (r15 == 0) goto L6c
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L6c:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r7 = r14.getNormalState()
            r12 = 1
            r13 = 15
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r15 = com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState.Normal.copy$default(r7, r8, r9, r10, r11, r12, r13)
            r0.label = r6
            java.lang.Object r15 = r14.sendUiState(r15, r0)
            if (r15 != r1) goto L84
            goto Lb3
        L84:
            com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter r15 = r14.separateQSHostAdapter
            r0.label = r5
            java.lang.Object r15 = r15.enterEditMode(r0)
            if (r15 != r1) goto L8f
            goto Lb3
        L8f:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor r15 = r14.tileEditInteractor
            r0.label = r4
            java.lang.Object r15 = r15.enterEditMode(r0)
            if (r15 != r1) goto L9a
            goto Lb3
        L9a:
            com.oplus.systemui.plugins.qs.customize.viewmodel.StatisticHandler r15 = r14.statisticHandler
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r2 = r14.getNormalState()
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor r4 = r14.panelPluginInteractor
            java.lang.String r2 = r15.getTilesMessage(r2, r4)
            r15.setBeforeTilesMessage(r2)
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor r14 = r14.allTilesInteractor
            r0.label = r3
            java.lang.Object r14 = r14.startQueryTileByPM(r0)
            if (r14 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.access$enterEdit(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r11.sendUiState(r12, r0) != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$exitEdit(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r11, kotlin.coroutines.Continuation r12) {
        /*
            r11.getClass()
            boolean r0 = r12 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$exitEdit$1
            if (r0 == 0) goto L16
            r0 = r12
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$exitEdit$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$exitEdit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$exitEdit$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$exitEdit$1
            r0.<init>(r11, r12)
        L1b:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L33
            kotlin.ResultKt.throwOnFailure(r12)
            goto La3
        L33:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L3a:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7b
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L70
        L42:
            kotlin.ResultKt.throwOnFailure(r12)
            boolean r12 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r12 == 0) goto L5a
            java.lang.String r12 = "QuickSettings"
            boolean r12 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r12)
            if (r12 == 0) goto L5a
            java.lang.String r12 = "SystemUi--QuickSettings"
            java.lang.String r2 = "TileEditViewModel-->[exitEdit]"
            android.util.Log.d(r12, r2)
        L5a:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r12 = r11.getNormalState()
            boolean r12 = r12.isEditMode
            if (r12 != 0) goto L65
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L65:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor r12 = r11.tileEditInteractor
            r0.label = r5
            java.lang.Object r12 = r12.exitEditMode(r0)
            if (r12 != r1) goto L70
            goto La2
        L70:
            com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter r12 = r11.separateQSHostAdapter
            r0.label = r4
            java.lang.Object r12 = r12.exitEditMode(r0)
            if (r12 != r1) goto L7b
            goto La2
        L7b:
            com.oplus.systemui.plugins.qs.customize.viewmodel.StatisticHandler r12 = r11.statisticHandler
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r2 = r11.getNormalState()
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor r4 = r11.panelPluginInteractor
            r12.uploadStatistic(r2, r4)
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor r12 = r11.allTilesInteractor
            r12.stopQueryTileByPM()
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r4 = r11.getNormalState()
            r9 = 0
            r10 = 15
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r12 = com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState.Normal.copy$default(r4, r5, r6, r7, r8, r9, r10)
            r0.label = r3
            java.lang.Object r11 = r11.sendUiState(r12, r0)
            if (r11 != r1) goto La3
        La2:
            return r1
        La3:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.access$exitEdit(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        if (r7.sendUiEffectToTarget(r2, r4, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bd, code lost:
    
        if (r7.moveTile(r9, r2, r3, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$moveTile(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r7, com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.MoveTile r8, kotlin.coroutines.Continuation r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$1
            if (r0 == 0) goto L16
            r0 = r9
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r7 = r0.L$0
            r8 = r7
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$MoveTile r8 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.MoveTile) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lc0
        L36:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3c:
            java.lang.Object r7 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r7 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState.Normal) r7
            java.lang.Object r7 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$MoveTile r7 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.MoveTile) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto La4
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r8.getDstPosition()
            if (r9 < 0) goto La7
            boolean r9 = r8.isFirstMoveTile
            if (r9 == 0) goto La7
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState$Normal r9 = r7.getNormalState()
            java.util.List r2 = r9.getOtherAddedTiles()
            int r2 = r2.size()
            r6 = 50
            if (r2 < r6) goto La7
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L7a
            java.lang.String r2 = "QuickSettings"
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L7a
            java.lang.String r2 = "SystemUi--QuickSettings"
            java.lang.String r4 = "TileEditViewModel-->[moveTile] A To B already reach max tile num"
            android.util.Log.d(r2, r4)
        L7a:
            kotlin.jvm.functions.Function1 r2 = r8.getMoveTileCallback()
            if (r2 == 0) goto L88
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            r2.invoke(r4)
        L88:
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r2 = com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget.OTHER_LIST
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$3 r4 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$moveTile$3
            r4.<init>(r5, r3)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r7 = r7.sendUiEffectToTarget(r2, r4, r0)
            if (r7 != r1) goto La4
            goto Lbf
        La4:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        La7:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor r7 = r7.tileEditInteractor
            java.lang.String r9 = r8.getSpec()
            int r2 = r8.getDstPosition()
            com.oplusos.systemui.common.model.Loc r3 = r8.getDstLoc()
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r7 = r7.moveTile(r9, r2, r3, r0)
            if (r7 != r1) goto Lc0
        Lbf:
            return r1
        Lc0:
            kotlin.jvm.functions.Function1 r7 = r8.getMoveTileCallback()
            if (r7 == 0) goto Lcd
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            r7.invoke(r8)
        Lcd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.access$moveTile(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel, com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$MoveTile, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object access$swapTile(TileEditViewModel tileEditViewModel, TileEditIntent.SwapTile swapTile, Continuation continuation) {
        Object objSwapTile = tileEditViewModel.tileEditInteractor.swapTile(swapTile.getSpecOfPersonalArea(), swapTile.getSpecOfOthersArea(), continuation);
        return objSwapTile == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSwapTile : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e8, code lost:
    
        if (sendUiEffectToTarget(r1, r4, r9) == r3) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e0, code lost:
    
        if (r4.addTile(r5, 0, r7, r10, r9) == r3) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01e4, code lost:
    
        r6 = r1;
        r1 = r2;
        r7 = r12;
        r4 = r14;
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x021a, code lost:
    
        if (r4.addTileNonLoc(r6, r7, r9) == r3) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0248, code lost:
    
        if (sendUiEffectToTarget(r1, r4, r9) == r3) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addOneTile(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.AddOneTileIntent r17, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.addOneTile(com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$AddOneTileIntent, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.tileEditInteractor.dump(printWriter, strArr);
    }

    public final List<SpanSize> getActualSupportSize(int i, List<SpanSize> list) {
        List<SpanSize> actualSupportSize = this.tileEditInteractor.getActualSupportSize(i);
        return actualSupportSize == null ? list : actualSupportSize;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        if (sendUiEffectToTarget(r13, r14, r0) != r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAddedTileAndGoToTargetPage(com.oplusos.systemui.common.viewholder.GridData r11, java.util.List r12, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.C21811
            if (r0 == 0) goto L13
            r0 = r14
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.C21811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L52
            if (r2 == r5) goto L40
            if (r2 != r4) goto L3a
            java.lang.Object r10 = r0.L$2
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r10 = (com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget) r10
            java.lang.Object r10 = r0.L$1
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r10 = r0.L$0
            com.oplusos.systemui.common.viewholder.GridData r10 = (com.oplusos.systemui.common.viewholder.GridData) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lbb
        L3a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r3
        L40:
            java.lang.Object r11 = r0.L$2
            r13 = r11
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r13 = (com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget) r13
            java.lang.Object r11 = r0.L$1
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r11 = r0.L$0
            com.oplusos.systemui.common.viewholder.GridData r11 = (com.oplusos.systemui.common.viewholder.GridData) r11
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9a
        L52:
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r12
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            boolean r2 = r14 instanceof java.util.Collection
            if (r2 == 0) goto L66
            r2 = r14
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L66
            goto Lba
        L66:
            java.util.Iterator r14 = r14.iterator()
        L6a:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto Lba
            java.lang.Object r2 = r14.next()
            com.oplusos.systemui.common.viewholder.GridData r2 = (com.oplusos.systemui.common.viewholder.GridData) r2
            long r6 = r2.getUniqueId()
            long r8 = r11.getUniqueId()
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 != 0) goto L6a
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$3 r14 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$3
            r14.<init>(r11, r3)
            r0.L$0 = r11
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$1 = r2
            r0.L$2 = r13
            r0.label = r5
            java.lang.Object r14 = r10.sendUiEffectToTarget(r13, r14, r0)
            if (r14 != r1) goto L9a
            goto Lb9
        L9a:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$4 r14 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$getAddedTileAndGoToTargetPage$4
            r14.<init>(r11, r3)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$1 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$2 = r11
            r0.label = r4
            java.lang.Object r10 = r10.sendUiEffectToTarget(r13, r14, r0)
            if (r10 != r1) goto Lbb
        Lb9:
            return r1
        Lba:
            r5 = 0
        Lbb:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.getAddedTileAndGoToTargetPage(com.oplusos.systemui.common.viewholder.GridData, java.util.List, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Flow getAllSelectable() {
        return this.allSelectable;
    }

    public final TileEditState.Normal getNormalState() {
        Object value = getUiStateFlow().getValue();
        TileEditState.Normal normal = value instanceof TileEditState.Normal ? (TileEditState.Normal) value : null;
        return normal == null ? new TileEditState.Normal(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false, false) : normal;
    }

    public final SeparateQsTileListLogBuffer getSeparateQsTileLogger() {
        return this.separateQsTileLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> getSpecSizeAndLoc(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.getSpecSizeAndLoc(java.lang.String):kotlin.Pair");
    }

    public final Object removeOneTile(TileEditIntent.RemoveOneTileIntent removeOneTileIntent, IntentTarget intentTarget, SuspendLambda suspendLambda) {
        Object next;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileEditViewModel-->".concat("[removeOneTile] " + removeOneTileIntent));
        }
        GridData gridTileInfo = removeOneTileIntent.getGridTileInfo();
        if (gridTileInfo.getData() == null) {
            Iterator it = ((Iterable) this.panelPluginInteractor.getDataFlow().getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (GridViewHolderKt.toUniqueLong(((QsPanelPlugin) next).getSpec()) == gridTileInfo.getUniqueId()) {
                    break;
                }
            }
            gridTileInfo = GridData.copy$default(gridTileInfo, null, next, 27);
        }
        TileDataViewModelMapper.Companion companion = TileDataViewModelMapper.Companion;
        this.statisticHandler.removeOneTile(companion.getSpecFromGridData(gridTileInfo), gridTileInfo.getSize(), intentTarget);
        Object objRemoveTiles = this.tileEditInteractor.removeTiles(CollectionsKt__CollectionsJVMKt.listOf(companion.getSpecFromGridData(gridTileInfo)), intentTarget, suspendLambda);
        return objRemoveTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveTiles : Unit.INSTANCE;
    }

    public final void sendIntent(TileEditIntent tileEditIntent, IntentTarget intentTarget) {
        BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C21841(tileEditIntent, intentTarget, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        if (sendUiEffect(r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendUiEffectToTarget(com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.C21851
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$sendUiEffectToTarget$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.C21851) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$sendUiEffectToTarget$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$sendUiEffectToTarget$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.L$2
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffect r5 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffect) r5
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r5 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r5 = (com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L87
        L38:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L3f:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r6 = (com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r8 = r7.invoke(r0)
            if (r8 != r1) goto L60
            goto L86
        L60:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffect r8 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffect) r8
            if (r8 == 0) goto L87
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffectWrapper r2 = new com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditEffectWrapper
            r2.<init>(r8, r6)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$2 = r6
            r6 = 0
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.sendUiEffect(r2, r0)
            if (r5 != r1) goto L87
        L86:
            return r1
        L87:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.sendUiEffectToTarget(com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplusos.systemui.common.viewmodel.BaseViewModel
    public TileEditState initUIState() {
        return TileEditState.Loading.INSTANCE;
    }
}
