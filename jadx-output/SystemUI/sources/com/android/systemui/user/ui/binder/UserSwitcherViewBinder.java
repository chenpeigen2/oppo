package com.android.systemui.user.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.user.UserSwitcherPopupMenu;
import com.android.systemui.user.UserSwitcherRootView;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.ui.viewmodel.UserActionViewModel;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel;
import com.android.systemui.user.ui.viewmodel.UserViewModel;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitcherViewBinder {
    public static final UserSwitcherViewBinder INSTANCE = new UserSwitcherViewBinder();
    private static final String USER_VIEW_TAG = "user_view";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MenuAdapter extends BaseAdapter {
        private final LayoutInflater layoutInflater;
        private List<? extends List<UserActionViewModel>> sections = CollectionsKt__CollectionsKt.emptyList();

        public MenuAdapter(LayoutInflater layoutInflater) {
            this.layoutInflater = layoutInflater;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.sections.size();
        }

        @Override // android.widget.Adapter
        public List<UserActionViewModel> getItem(int i) {
            return this.sections.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            List<UserActionViewModel> item = getItem(i);
            Context context = viewGroup.getContext();
            LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
            int i2 = 2;
            if (linearLayout == null) {
                linearLayout = new LinearLayout(context, null);
                linearLayout.setOrientation(1);
                linearLayout.setBackground(viewGroup.getResources().getDrawable(R.drawable.bouncer_user_switcher_popup_bg, context.getTheme()));
                linearLayout.setShowDividers(2);
                linearLayout.setDividerDrawable(context.getDrawable(R.drawable.fullscreen_userswitcher_menu_item_divider));
            }
            linearLayout.removeAllViewsInLayout();
            int i3 = 0;
            for (Object obj : item) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                UserActionViewModel userActionViewModel = (UserActionViewModel) obj;
                View viewInflate = this.layoutInflater.inflate(R.layout.user_switcher_fullscreen_popup_item, (ViewGroup) null);
                ((ImageView) viewInflate.requireViewById(R.id.icon)).setImageResource(userActionViewModel.getIconResourceId());
                ((TextView) viewInflate.requireViewById(R.id.text)).setText(viewInflate.getResources().getString(userActionViewModel.getTextResourceId()));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
                anonymousClass2.$viewModel = userActionViewModel;
                VarHandle.storeStoreFence();
                viewInflate.setOnClickListener(anonymousClass2);
                linearLayout.addView(viewInflate);
                if (i3 == 0 && i == 0) {
                    UserSwitcherViewBinder$MenuAdapter$getView$1$2 userSwitcherViewBinder$MenuAdapter$getView$1$2 = new UserSwitcherViewBinder$MenuAdapter$getView$1$2();
                    userSwitcherViewBinder$MenuAdapter$getView$1$2.$view = viewInflate;
                    VarHandle.storeStoreFence();
                    viewInflate.postDelayed(userSwitcherViewBinder$MenuAdapter$getView$1$2, 200L);
                }
                i3 = i4;
            }
            return linearLayout;
        }

        public final void setItems(List<UserActionViewModel> list) {
            List<UserActionViewModel> list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                long viewKey = ((UserActionViewModel) obj).getViewKey();
                UserActionModel userActionModel = UserActionModel.ENTER_GUEST_MODE;
                if (viewKey != 3) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                long viewKey2 = ((UserActionViewModel) obj2).getViewKey();
                UserActionModel userActionModel2 = UserActionModel.ENTER_GUEST_MODE;
                if (viewKey2 == 3) {
                    arrayList2.add(obj2);
                }
            }
            this.sections = CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{arrayList, arrayList2});
            notifyDataSetChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements Gefingerpoken {
        public /* synthetic */ FalsingCollector $falsingCollector;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            this.$falsingCollector.onTouchEvent(motionEvent);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $viewModel;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    ((UserSwitcherViewModel) this.$viewModel).onOpenMenuButtonClicked();
                    break;
                case 1:
                    ((UserSwitcherViewModel) this.$viewModel).onCancelButtonClicked();
                    break;
                default:
                    ((UserActionViewModel) this.$viewModel).getOnClicked().invoke();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $addButton;
        final /* synthetic */ Flow $flowWidget;
        final /* synthetic */ UserSwitcherRootView $gridContainerView;
        final /* synthetic */ LayoutInflater $layoutInflater;
        final /* synthetic */ Function0 $onFinish;
        final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
        final /* synthetic */ MenuAdapter $popupMenuAdapter;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ UserSwitcherViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ Function0 $onFinish;
            final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
            final /* synthetic */ UserSwitcherViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1$1, reason: invalid class name and collision with other inner class name */
            final class C05951 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function0 $onFinish;
                final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
                final /* synthetic */ UserSwitcherViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C05961 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Function0 $onFinish;
                    final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$1$1$1$2, reason: invalid class name */
                    public final class AnonymousClass2 implements FlowCollector {
                        public /* synthetic */ Function0 $onFinish;
                        public /* synthetic */ Ref$ObjectRef $popupMenu;
                        public /* synthetic */ UserSwitcherViewModel $viewModel;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            ((Boolean) obj).getClass();
                            UserSwitcherPopupMenu userSwitcherPopupMenu = (UserSwitcherPopupMenu) this.$popupMenu.element;
                            if (userSwitcherPopupMenu != null) {
                                userSwitcherPopupMenu.dismiss();
                            }
                            this.$onFinish.invoke();
                            this.$viewModel.onFinished();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C05961(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$popupMenu = ref$ObjectRef;
                        this.$onFinish = function0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C05961(this.$viewModel, this.$popupMenu, this.$onFinish, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C05961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.Flow flowIsFinishRequested = this.$viewModel.isFinishRequested();
                            UserSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1 userSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1 = new UserSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1();
                            userSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flowIsFinishRequested;
                            VarHandle.storeStoreFence();
                            Ref$ObjectRef<UserSwitcherPopupMenu> ref$ObjectRef = this.$popupMenu;
                            Function0 function0 = this.$onFinish;
                            UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                            anonymousClass2.$popupMenu = ref$ObjectRef;
                            anonymousClass2.$onFinish = function0;
                            anonymousClass2.$viewModel = userSwitcherViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (userSwitcherViewBinder$bind$4$1$1$1$invokeSuspend$$inlined$filter$1.collect(anonymousClass2, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05951(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = userSwitcherViewModel;
                    this.$popupMenu = ref$ObjectRef;
                    this.$onFinish = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C05951 c05951 = new C05951(this.$viewModel, this.$popupMenu, this.$onFinish, continuation);
                    c05951.L$0 = obj;
                    return c05951;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05951) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05961(this.$viewModel, this.$popupMenu, this.$onFinish, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LifecycleOwner lifecycleOwner, UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = userSwitcherViewModel;
                this.$popupMenu = ref$ObjectRef;
                this.$onFinish = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$$this$repeatWhenAttached, this.$viewModel, this.$popupMenu, this.$onFinish, continuation);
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
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C05951 c05951 = new C05951(this.$viewModel, this.$popupMenu, this.$onFinish, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05951, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ View $addButton;
            final /* synthetic */ Flow $flowWidget;
            final /* synthetic */ UserSwitcherRootView $gridContainerView;
            final /* synthetic */ LayoutInflater $layoutInflater;
            final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
            final /* synthetic */ MenuAdapter $popupMenuAdapter;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ UserSwitcherViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $addButton;
                final /* synthetic */ Flow $flowWidget;
                final /* synthetic */ UserSwitcherRootView $gridContainerView;
                final /* synthetic */ LayoutInflater $layoutInflater;
                final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
                final /* synthetic */ MenuAdapter $popupMenuAdapter;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ UserSwitcherViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C05971 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $addButton;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C05981 implements FlowCollector {
                        public /* synthetic */ Object $addButton;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C05981(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    ((View) this.$addButton).setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                case 1:
                                    ((MenuAdapter) this.$addButton).setItems((List) obj);
                                    break;
                                default:
                                    ((Flow) this.$addButton).setMaxElementsWrap(((Number) obj).intValue());
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C05971(UserSwitcherViewModel userSwitcherViewModel, View view, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$addButton = view;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C05971(this.$viewModel, this.$addButton, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C05971) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.Flow flowIsOpenMenuButtonVisible = this.$viewModel.isOpenMenuButtonVisible();
                            View view = this.$addButton;
                            C05981 c05981 = new C05981(0);
                            c05981.$addButton = view;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowIsOpenMenuButtonVisible.collect(c05981, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2, reason: invalid class name and collision with other inner class name */
                final class C05992 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $addButton;
                    final /* synthetic */ Ref$ObjectRef<UserSwitcherPopupMenu> $popupMenu;
                    final /* synthetic */ MenuAdapter $popupMenuAdapter;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2$1, reason: invalid class name and collision with other inner class name */
                    public final class C06001 implements FlowCollector {
                        public /* synthetic */ View $addButton;
                        public /* synthetic */ Ref$ObjectRef $popupMenu;
                        public /* synthetic */ MenuAdapter $popupMenuAdapter;
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ UserSwitcherViewModel $viewModel;

                        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                        /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2$1$1, reason: invalid class name and collision with other inner class name */
                        public final class RunnableC06011 implements Runnable {
                            public /* synthetic */ View $addButton;
                            public /* synthetic */ Ref$ObjectRef $popupMenu;
                            public /* synthetic */ MenuAdapter $popupMenuAdapter;
                            public /* synthetic */ ViewGroup $view;
                            public /* synthetic */ UserSwitcherViewModel $viewModel;

                            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                            /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            final /* synthetic */ class C06021 extends FunctionReferenceImpl implements Function0 {
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    ((UserSwitcherViewModel) this.receiver).onMenuClosed();
                                    return Unit.INSTANCE;
                                }
                            }

                            /* JADX WARN: Type inference failed for: r12v1, types: [T, android.widget.ListPopupWindow, com.android.systemui.user.UserSwitcherPopupMenu] */
                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                Ref$ObjectRef ref$ObjectRef = this.$popupMenu;
                                UserSwitcherViewBinder userSwitcherViewBinder = UserSwitcherViewBinder.INSTANCE;
                                Context context = this.$view.getContext();
                                View view = this.$addButton;
                                MenuAdapter menuAdapter = this.$popupMenuAdapter;
                                C06021 c06021 = new C06021(0, this.$viewModel, UserSwitcherViewModel.class, "onMenuClosed", "onMenuClosed()V", 0);
                                userSwitcherViewBinder.getClass();
                                ?? userSwitcherPopupMenu = new UserSwitcherPopupMenu(context);
                                userSwitcherPopupMenu.setDropDownGravity(8388613);
                                userSwitcherPopupMenu.setAnchorView(view);
                                userSwitcherPopupMenu.setAdapter(menuAdapter);
                                UserSwitcherViewBinder$createAndShowPopupMenu$1$1 userSwitcherViewBinder$createAndShowPopupMenu$1$1 = new UserSwitcherViewBinder$createAndShowPopupMenu$1$1();
                                userSwitcherViewBinder$createAndShowPopupMenu$1$1.$onDismissed = c06021;
                                VarHandle.storeStoreFence();
                                userSwitcherPopupMenu.setOnDismissListener(userSwitcherViewBinder$createAndShowPopupMenu$1$1);
                                userSwitcherPopupMenu.show();
                                ref$ObjectRef.element = userSwitcherPopupMenu;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            UserSwitcherPopupMenu userSwitcherPopupMenu;
                            UserSwitcherPopupMenu userSwitcherPopupMenu2;
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            Ref$ObjectRef ref$ObjectRef = this.$popupMenu;
                            if (zBooleanValue && ((userSwitcherPopupMenu2 = (UserSwitcherPopupMenu) ref$ObjectRef.element) == null || !userSwitcherPopupMenu2.isShowing())) {
                                UserSwitcherPopupMenu userSwitcherPopupMenu3 = (UserSwitcherPopupMenu) ref$ObjectRef.element;
                                if (userSwitcherPopupMenu3 != null) {
                                    userSwitcherPopupMenu3.dismiss();
                                }
                                ViewGroup viewGroup = this.$view;
                                View view = this.$addButton;
                                MenuAdapter menuAdapter = this.$popupMenuAdapter;
                                UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                                RunnableC06011 runnableC06011 = new RunnableC06011();
                                runnableC06011.$popupMenu = ref$ObjectRef;
                                runnableC06011.$view = viewGroup;
                                runnableC06011.$addButton = view;
                                runnableC06011.$popupMenuAdapter = menuAdapter;
                                runnableC06011.$viewModel = userSwitcherViewModel;
                                VarHandle.storeStoreFence();
                                viewGroup.post(runnableC06011);
                            } else if (!zBooleanValue && (userSwitcherPopupMenu = (UserSwitcherPopupMenu) ref$ObjectRef.element) != null && userSwitcherPopupMenu.isShowing()) {
                                UserSwitcherPopupMenu userSwitcherPopupMenu4 = (UserSwitcherPopupMenu) ref$ObjectRef.element;
                                if (userSwitcherPopupMenu4 != null) {
                                    userSwitcherPopupMenu4.dismiss();
                                }
                                ref$ObjectRef.element = null;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C05992(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, ViewGroup viewGroup, View view, MenuAdapter menuAdapter, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$popupMenu = ref$ObjectRef;
                        this.$view = viewGroup;
                        this.$addButton = view;
                        this.$popupMenuAdapter = menuAdapter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C05992(this.$viewModel, this.$popupMenu, this.$view, this.$addButton, this.$popupMenuAdapter, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C05992) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.Flow flowIsMenuVisible = this.$viewModel.isMenuVisible();
                            Ref$ObjectRef<UserSwitcherPopupMenu> ref$ObjectRef = this.$popupMenu;
                            ViewGroup viewGroup = this.$view;
                            View view = this.$addButton;
                            MenuAdapter menuAdapter = this.$popupMenuAdapter;
                            UserSwitcherViewModel userSwitcherViewModel = this.$viewModel;
                            C06001 c06001 = new C06001();
                            c06001.$popupMenu = ref$ObjectRef;
                            c06001.$view = viewGroup;
                            c06001.$addButton = view;
                            c06001.$popupMenuAdapter = menuAdapter;
                            c06001.$viewModel = userSwitcherViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowIsMenuVisible.collect(c06001, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$3, reason: invalid class name */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ MenuAdapter $popupMenuAdapter;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(UserSwitcherViewModel userSwitcherViewModel, MenuAdapter menuAdapter, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$popupMenuAdapter = menuAdapter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.$viewModel, this.$popupMenuAdapter, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.Flow menu = this.$viewModel.getMenu();
                            MenuAdapter menuAdapter = this.$popupMenuAdapter;
                            C05971.C05981 c05981 = new C05971.C05981(i2);
                            c05981.$addButton = menuAdapter;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (menu.collect(c05981, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$4, reason: invalid class name and collision with other inner class name */
                final class C06034 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Flow $flowWidget;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C06034(UserSwitcherViewModel userSwitcherViewModel, Flow flow, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$flowWidget = flow;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C06034(this.$viewModel, this.$flowWidget, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C06034) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.Flow maximumUserColumns = this.$viewModel.getMaximumUserColumns();
                            Flow flow = this.$flowWidget;
                            C05971.C05981 c05981 = new C05971.C05981(2);
                            c05981.$addButton = flow;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (maximumUserColumns.collect(c05981, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$5, reason: invalid class name */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Flow $flowWidget;
                    final /* synthetic */ UserSwitcherRootView $gridContainerView;
                    final /* synthetic */ LayoutInflater $layoutInflater;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ UserSwitcherViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.user.ui.binder.UserSwitcherViewBinder$bind$4$2$1$5$1, reason: invalid class name and collision with other inner class name */
                    public final class C06041 implements FlowCollector {
                        public /* synthetic */ Flow $flowWidget;
                        public /* synthetic */ UserSwitcherRootView $gridContainerView;
                        public /* synthetic */ LayoutInflater $layoutInflater;
                        public /* synthetic */ ViewGroup $view;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                            View viewInflate;
                            List<UserViewModel> list = (List) obj;
                            UserSwitcherRootView userSwitcherRootView = this.$gridContainerView;
                            List<View> mutableList = SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.filter(ConvenienceExtensionsKt.getChildren(userSwitcherRootView), new UserSwitcherViewBinder$bind$4$2$1$5$1$$ExternalSyntheticLambda0()));
                            Flow flow = this.$flowWidget;
                            for (View view : mutableList) {
                                userSwitcherRootView.removeView(view);
                                flow.removeView(view);
                            }
                            LayoutInflater layoutInflater = this.$layoutInflater;
                            ViewGroup viewGroup = this.$view;
                            for (UserViewModel userViewModel : list) {
                                if (mutableList.isEmpty()) {
                                    viewInflate = layoutInflater.inflate(R.layout.user_switcher_fullscreen_item, viewGroup, false);
                                    viewInflate.setTag(UserSwitcherViewBinder.USER_VIEW_TAG);
                                } else {
                                    viewInflate = (View) mutableList.remove(0);
                                }
                                viewInflate.setId(View.generateViewId());
                                userSwitcherRootView.addView(viewInflate);
                                flow.addView(viewInflate);
                                UserViewBinder.INSTANCE.bind(viewInflate, userViewModel);
                            }
                            this.$view.setVisibility(0);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(UserSwitcherViewModel userSwitcherViewModel, UserSwitcherRootView userSwitcherRootView, ViewGroup viewGroup, Flow flow, LayoutInflater layoutInflater, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = userSwitcherViewModel;
                        this.$gridContainerView = userSwitcherRootView;
                        this.$view = viewGroup;
                        this.$flowWidget = flow;
                        this.$layoutInflater = layoutInflater;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$viewModel, this.$gridContainerView, this.$view, this.$flowWidget, this.$layoutInflater, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.Flow users = this.$viewModel.getUsers();
                            UserSwitcherRootView userSwitcherRootView = this.$gridContainerView;
                            ViewGroup viewGroup = this.$view;
                            Flow flow = this.$flowWidget;
                            LayoutInflater layoutInflater = this.$layoutInflater;
                            C06041 c06041 = new C06041();
                            c06041.$gridContainerView = userSwitcherRootView;
                            c06041.$view = viewGroup;
                            c06041.$flowWidget = flow;
                            c06041.$layoutInflater = layoutInflater;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (users.collect(c06041, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(UserSwitcherViewModel userSwitcherViewModel, View view, Ref$ObjectRef ref$ObjectRef, ViewGroup viewGroup, MenuAdapter menuAdapter, Flow flow, UserSwitcherRootView userSwitcherRootView, LayoutInflater layoutInflater, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = userSwitcherViewModel;
                    this.$addButton = view;
                    this.$popupMenu = ref$ObjectRef;
                    this.$view = viewGroup;
                    this.$popupMenuAdapter = menuAdapter;
                    this.$flowWidget = flow;
                    this.$gridContainerView = userSwitcherRootView;
                    this.$layoutInflater = layoutInflater;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05971(this.$viewModel, this.$addButton, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05992(this.$viewModel, this.$popupMenu, this.$view, this.$addButton, this.$popupMenuAdapter, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$popupMenuAdapter, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C06034(this.$viewModel, this.$flowWidget, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$gridContainerView, this.$view, this.$flowWidget, this.$layoutInflater, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LifecycleOwner lifecycleOwner, UserSwitcherViewModel userSwitcherViewModel, View view, Ref$ObjectRef ref$ObjectRef, ViewGroup viewGroup, MenuAdapter menuAdapter, Flow flow, UserSwitcherRootView userSwitcherRootView, LayoutInflater layoutInflater, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = userSwitcherViewModel;
                this.$addButton = view;
                this.$popupMenu = ref$ObjectRef;
                this.$view = viewGroup;
                this.$popupMenuAdapter = menuAdapter;
                this.$flowWidget = flow;
                this.$gridContainerView = userSwitcherRootView;
                this.$layoutInflater = layoutInflater;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$$this$repeatWhenAttached, this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, continuation);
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
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(UserSwitcherViewModel userSwitcherViewModel, Ref$ObjectRef ref$ObjectRef, Function0 function0, View view, ViewGroup viewGroup, MenuAdapter menuAdapter, Flow flow, UserSwitcherRootView userSwitcherRootView, LayoutInflater layoutInflater, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = userSwitcherViewModel;
            this.$popupMenu = ref$ObjectRef;
            this.$onFinish = function0;
            this.$addButton = view;
            this.$view = viewGroup;
            this.$popupMenuAdapter = menuAdapter;
            this.$flowWidget = flow;
            this.$gridContainerView = userSwitcherRootView;
            this.$layoutInflater = layoutInflater;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$viewModel, this.$popupMenu, this.$onFinish, this.$addButton, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, (Continuation) obj3);
            anonymousClass4.L$0 = (LifecycleOwner) obj;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(lifecycleOwner, this.$viewModel, this.$popupMenu, this.$onFinish, null), 7);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass2(lifecycleOwner, this.$viewModel, this.$addButton, this.$popupMenu, this.$view, this.$popupMenuAdapter, this.$flowWidget, this.$gridContainerView, this.$layoutInflater, null), 7);
            return Unit.INSTANCE;
        }
    }

    public final void bind(ViewGroup viewGroup, UserSwitcherViewModel userSwitcherViewModel, LayoutInflater layoutInflater, FalsingCollector falsingCollector, Function0 function0) {
        UserSwitcherRootView userSwitcherRootView = (UserSwitcherRootView) viewGroup.requireViewById(R.id.user_switcher_grid_container);
        Flow flow = (Flow) userSwitcherRootView.requireViewById(R.id.flow);
        View viewRequireViewById = viewGroup.requireViewById(R.id.add);
        View viewRequireViewById2 = viewGroup.requireViewById(R.id.cancel);
        MenuAdapter menuAdapter = new MenuAdapter(layoutInflater);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$falsingCollector = falsingCollector;
        VarHandle.storeStoreFence();
        userSwitcherRootView.setTouchHandler(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$viewModel = userSwitcherViewModel;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(anonymousClass2);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$viewModel = userSwitcherViewModel;
        VarHandle.storeStoreFence();
        viewRequireViewById2.setOnClickListener(anonymousClass22);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass4(userSwitcherViewModel, ref$ObjectRef, function0, viewRequireViewById, viewGroup, menuAdapter, flow, userSwitcherRootView, layoutInflater, null), 3);
    }
}
