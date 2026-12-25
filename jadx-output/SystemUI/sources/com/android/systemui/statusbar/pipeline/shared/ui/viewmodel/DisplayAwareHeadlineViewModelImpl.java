package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.widget.ImageView;
import androidx.compose.ui.geometry.Rect;
import com.android.compose.animation.scene.HoistedSceneTransitionLayoutState;
import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemsAdapter;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import com.android.systemui.headline.ui.viewmodel.MutableHeadlineViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DisplayAwareHeadlineViewModelImpl extends HydratedActivatable implements HeadlineViewModel {
    private final HeadlineItemsAdapter adapter;
    private final MutableHeadlineViewModel delegateViewModel;
    private final ConnectedDisplaysStatusBarNotificationIconViewStore iconViewStore;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory extends HeadlineViewModel.Factory {
        @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel.Factory
        /* synthetic */ HeadlineViewModel create();

        @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel.Factory
        DisplayAwareHeadlineViewModelImpl create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.DisplayAwareHeadlineViewModelImpl$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.DisplayAwareHeadlineViewModelImpl$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DisplayAwareHeadlineViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DisplayAwareHeadlineViewModelImpl displayAwareHeadlineViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = displayAwareHeadlineViewModelImpl;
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
                    ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore = this.this$0.iconViewStore;
                    this.label = 1;
                    if (connectedDisplaysStatusBarNotificationIconViewStore.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.DisplayAwareHeadlineViewModelImpl$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C05502 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DisplayAwareHeadlineViewModelImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.DisplayAwareHeadlineViewModelImpl$onActivated$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ DisplayAwareHeadlineViewModelImpl this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.delegateViewModel.updateItems((List) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05502(DisplayAwareHeadlineViewModelImpl displayAwareHeadlineViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = displayAwareHeadlineViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05502(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05502) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow headlineItems = this.this$0.adapter.getHeadlineItems();
                    DisplayAwareHeadlineViewModelImpl displayAwareHeadlineViewModelImpl = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = displayAwareHeadlineViewModelImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (headlineItems.collect(anonymousClass1, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DisplayAwareHeadlineViewModelImpl.this.new AnonymousClass2(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(DisplayAwareHeadlineViewModelImpl.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C05502(DisplayAwareHeadlineViewModelImpl.this, null), 3);
        }
    }

    public DisplayAwareHeadlineViewModelImpl(int i, HeadlineItemsAdapter headlineItemsAdapter, ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory, MutableHeadlineViewModel mutableHeadlineViewModel) {
        super(3, null, false);
        this.adapter = headlineItemsAdapter;
        this.delegateViewModel = mutableHeadlineViewModel;
        this.iconViewStore = factory.create(i);
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public List<HeadlineItem> getItems() {
        return this.delegateViewModel.getItems();
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public HoistedSceneTransitionLayoutState getState() {
        return this.delegateViewModel.getState();
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public Rect getUiBounds() {
        return this.delegateViewModel.getUiBounds();
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public ImageView iconView(String str) {
        return this.iconViewStore.iconView(str);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public void onItemClicked(HeadlineItem headlineItem) {
        this.delegateViewModel.onItemClicked(headlineItem);
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineViewModel
    public void setUiBounds(Rect rect) {
        this.delegateViewModel.setUiBounds(rect);
    }
}
