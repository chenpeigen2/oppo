package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationsKt$NestedScrollingNotificationPanel$4$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollState $contentScrollState;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ NestedScrollDispatcher $nestedScrollDispatcher;
    final /* synthetic */ MutableState $stackBoundsOnScreen;
    final /* synthetic */ NotificationScrollView $stackScrollView;
    final /* synthetic */ NotificationsPlaceholderViewModel $viewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.NotificationsKt$NestedScrollingNotificationPanel$4$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ ScrollState $contentScrollState;
        public /* synthetic */ CoroutineScope $coroutineScope;
        public /* synthetic */ NestedScrollDispatcher $nestedScrollDispatcher;
        public /* synthetic */ MutableState $stackBoundsOnScreen;
        public /* synthetic */ NotificationScrollView $stackScrollView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.notifications.ui.composable.NotificationsKt$NestedScrollingNotificationPanel$4$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C03241 extends SuspendLambda implements Function2 {
            final /* synthetic */ ScrollState $contentScrollState;
            final /* synthetic */ NestedScrollDispatcher $nestedScrollDispatcher;
            final /* synthetic */ float $scrollPosition;
            final /* synthetic */ float $targetScroll;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03241(float f, float f2, NestedScrollDispatcher nestedScrollDispatcher, ScrollState scrollState, Continuation continuation) {
                super(2, continuation);
                this.$targetScroll = f;
                this.$scrollPosition = f2;
                this.$nestedScrollDispatcher = nestedScrollDispatcher;
                this.$contentScrollState = scrollState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03241(this.$targetScroll, this.$scrollPosition, this.$nestedScrollDispatcher, this.$contentScrollState, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03241) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    float f = this.$targetScroll - this.$scrollPosition;
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
                    NestedScrollDispatcher nestedScrollDispatcher = this.$nestedScrollDispatcher;
                    ScrollState scrollState = this.$contentScrollState;
                    this.label = 1;
                    if (NotificationsKt.m6156scrollStackByM_7yMNQ(jFloatToRawIntBits, nestedScrollDispatcher, scrollState, this) == coroutine_suspended) {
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

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            int i;
            int iOrdinal = ((AccessibilityScrollEvent) obj).ordinal();
            if (iOrdinal != 0) {
                i = 1;
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
            } else {
                i = -1;
            }
            Rect rect = (Rect) this.$stackBoundsOnScreen.getValue();
            float fMax = Math.max(0.0f, (rect.getBottom() - rect.getTop()) - this.$stackScrollView.getStackBottomInset());
            float value = this.$contentScrollState.getValue();
            BuildersKt.launch$default(this.$coroutineScope, null, null, new C03241(RangesKt___RangesKt.coerceIn((i * fMax) + value, 0.0f, this.$contentScrollState.getMaxValue()), value, this.$nestedScrollDispatcher, this.$contentScrollState, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsKt$NestedScrollingNotificationPanel$4$1(NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, MutableState mutableState, NotificationScrollView notificationScrollView, ScrollState scrollState, CoroutineScope coroutineScope, NestedScrollDispatcher nestedScrollDispatcher, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = notificationsPlaceholderViewModel;
        this.$stackBoundsOnScreen = mutableState;
        this.$stackScrollView = notificationScrollView;
        this.$contentScrollState = scrollState;
        this.$coroutineScope = coroutineScope;
        this.$nestedScrollDispatcher = nestedScrollDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationsKt$NestedScrollingNotificationPanel$4$1(this.$viewModel, this.$stackBoundsOnScreen, this.$stackScrollView, this.$contentScrollState, this.$coroutineScope, this.$nestedScrollDispatcher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationsKt$NestedScrollingNotificationPanel$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.$viewModel;
                MutableState mutableState = this.$stackBoundsOnScreen;
                NotificationScrollView notificationScrollView = this.$stackScrollView;
                ScrollState scrollState = this.$contentScrollState;
                CoroutineScope coroutineScope = this.$coroutineScope;
                NestedScrollDispatcher nestedScrollDispatcher = this.$nestedScrollDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$stackBoundsOnScreen = mutableState;
                anonymousClass1.$stackScrollView = notificationScrollView;
                anonymousClass1.$contentScrollState = scrollState;
                anonymousClass1.$coroutineScope = coroutineScope;
                anonymousClass1.$nestedScrollDispatcher = nestedScrollDispatcher;
                VarHandle.storeStoreFence();
                notificationsPlaceholderViewModel.setAccessibilityScrollEventConsumer(anonymousClass1);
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
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            this.$viewModel.setAccessibilityScrollEventConsumer(null);
            throw th;
        }
    }
}
