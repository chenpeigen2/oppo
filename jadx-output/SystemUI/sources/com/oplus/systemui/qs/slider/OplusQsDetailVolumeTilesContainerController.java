package com.oplus.systemui.qs.slider;

import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import com.oplus.systemui.qs.slider.detail.tile.volume.MediaAudioMuteDetailTile;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailVolumeTilesContainerController extends OplusQsDetailTilesContainerController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsDetailVolumeTilesContainerController";
    private final OplusQsDetailVolumeSliderController detailVolumeSliderController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeTilesContainerController$onViewAttached$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeTilesContainerController$onViewAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C08781 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusQsDetailVolumeTilesContainerController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeTilesContainerController$onViewAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08791 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusQsDetailVolumeTilesContainerController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeTilesContainerController$onViewAttached$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C08801 implements FlowCollector {
                    public /* synthetic */ OplusQsDetailVolumeTilesContainerController this$0;

                    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            java.util.List r5 = (java.util.List) r5
                            com.oplus.systemui.qs.slider.OplusQsDetailVolumeTilesContainerController r4 = r4.this$0
                            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                            if (r5 == 0) goto L19
                            java.lang.String r5 = "QuickSettings"
                            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
                            if (r5 == 0) goto L19
                            java.lang.String r5 = "SystemUi--QuickSettings"
                            java.lang.String r6 = "OplusQsDetailVolumeTilesContainerController-->tiles changed"
                            android.util.Log.d(r5, r6)
                        L19:
                            java.util.ArrayList r5 = r4.getTiles()
                            int r6 = r5.size()
                            java.util.ArrayList r0 = r4.getDetailTiles()
                            int r0 = r0.size()
                            int r6 = r6 - r0
                            if (r6 != 0) goto L71
                            java.util.ArrayList r0 = r4.getDetailTiles()
                            kotlin.ranges.IntRange r0 = kotlin.collections.CollectionsKt__CollectionsKt.getIndices(r0)
                            boolean r1 = r0 instanceof java.util.Collection
                            if (r1 == 0) goto L42
                            r1 = r0
                            java.util.Collection r1 = (java.util.Collection) r1
                            boolean r1 = r1.isEmpty()
                            if (r1 == 0) goto L42
                            goto L88
                        L42:
                            java.util.Iterator r0 = r0.iterator()
                        L46:
                            boolean r1 = r0.hasNext()
                            if (r1 == 0) goto L88
                            r1 = r0
                            kotlin.collections.IntIterator r1 = (kotlin.collections.IntIterator) r1
                            int r1 = r1.nextInt()
                            java.lang.Object r2 = r5.get(r1)
                            com.oplus.systemui.qs.slider.detail.tile.QsDetailTile r2 = (com.oplus.systemui.qs.slider.detail.tile.QsDetailTile) r2
                            java.lang.String r2 = r2.getTileSpec()
                            java.util.ArrayList r3 = r4.getDetailTiles()
                            java.lang.Object r1 = r3.get(r1)
                            com.oplus.systemui.qs.slider.detail.tile.QsDetailTile r1 = (com.oplus.systemui.qs.slider.detail.tile.QsDetailTile) r1
                            java.lang.String r1 = r1.getTileSpec()
                            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
                            if (r1 != 0) goto L46
                        L71:
                            java.util.ArrayList r0 = r4.getDetailTiles()
                            r0.clear()
                            java.util.ArrayList r0 = r4.getDetailTiles()
                            r0.addAll(r5)
                            if (r6 != 0) goto L85
                            r4.setTiles()
                            goto L88
                        L85:
                            r4.setTilesChanged(r6)
                        L88:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.slider.OplusQsDetailVolumeTilesContainerController.AnonymousClass1.C08781.C08791.C08801.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08791(OplusQsDetailVolumeTilesContainerController oplusQsDetailVolumeTilesContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusQsDetailVolumeTilesContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08791(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow tiles = this.this$0.getSliderDetailTileRepository().getTiles();
                        OplusQsDetailVolumeTilesContainerController oplusQsDetailVolumeTilesContainerController = this.this$0;
                        C08801 c08801 = new C08801();
                        c08801.this$0 = oplusQsDetailVolumeTilesContainerController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (tiles.collect(c08801, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08781(OplusQsDetailVolumeTilesContainerController oplusQsDetailVolumeTilesContainerController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQsDetailVolumeTilesContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08781 c08781 = new C08781(this.this$0, continuation);
                c08781.L$0 = obj;
                return c08781;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08781) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C08791(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusQsDetailVolumeTilesContainerController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C08781 c08781 = new C08781(OplusQsDetailVolumeTilesContainerController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08781, this) == coroutine_suspended) {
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

    public OplusQsDetailVolumeTilesContainerController(OplusQsDetailTilesContainer oplusQsDetailTilesContainer, RelativeLayout relativeLayout, int i, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository, OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController) {
        super(oplusQsDetailTilesContainer, relativeLayout, i, oplusQsSliderDetailTileRepository);
        this.detailVolumeSliderController = oplusQsDetailVolumeSliderController;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailTilesContainerController
    public void handleClickTile(QsDetailTile qsDetailTile, QSTile.State state) {
        OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController;
        OplusQsVerticalSeekBar slider;
        super.handleClickTile(qsDetailTile, state);
        if (!Intrinsics.areEqual(state != null ? state.spec : null, MediaAudioMuteDetailTile.TILE_SPEC) || (oplusQsDetailVolumeSliderController = this.detailVolumeSliderController) == null) {
            return;
        }
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsDetailVolumeSliderController.mView;
        if (oplusQsBaseToggleSliderLayout != null && (slider = oplusQsBaseToggleSliderLayout.getSlider()) != null) {
            slider.stopPhysicsMove();
        }
        oplusQsDetailVolumeSliderController.setAllowProgressUpdate(0L);
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailTilesContainerController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass1(null), 3);
    }
}
