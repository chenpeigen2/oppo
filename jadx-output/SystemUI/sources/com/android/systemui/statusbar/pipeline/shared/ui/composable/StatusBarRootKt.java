package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StatusBarRootKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt$forwardDragAndSwipeToShadeRootView$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public /* synthetic */ Function3 $onDown;
        public /* synthetic */ float $touchSlop;
        public /* synthetic */ View $view;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt$forwardDragAndSwipeToShadeRootView$1$1, reason: invalid class name and collision with other inner class name */
        final class C05411 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function3 $onDown;
            final /* synthetic */ float $touchSlop;
            final /* synthetic */ View $view;
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05411(Function3 function3, View view, float f, Continuation continuation) {
                super(2, continuation);
                this.$onDown = function3;
                this.$view = view;
                this.$touchSlop = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05411 c05411 = new C05411(this.$onDown, this.$view, this.$touchSlop, continuation);
                c05411.L$0 = obj;
                return c05411;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05411) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
            
                if (r3 == r2) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
            
                if (r9 != r2) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x009c, code lost:
            
                return r2;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009a -> B:24:0x009d). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt.AnonymousClass1.C05411.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C05411(this.$onDown, this.$view, this.$touchSlop, null), continuation);
            return objAwaitEachGesture == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StatusBarRoot(android.view.ViewGroup r40, com.android.systemui.scene.ui.view.WindowRootView r41, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel.HomeStatusBarViewModelFactory r42, com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder r43, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder r44, com.android.systemui.statusbar.policy.ShouldShowForDisplay r45, com.android.systemui.notification.NotificationIconAreaBinder r46, com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.Factory r47, com.android.systemui.clock.ui.viewmodel.ClockViewModel.Factory r48, com.android.systemui.statusbar.phone.ui.DarkIconManager.Factory r49, com.android.systemui.statusbar.phone.ui.TintedIconManager.Factory r50, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel.Factory r51, com.android.systemui.headline.ui.compose.Headline r52, com.android.systemui.statusbar.phone.ui.StatusBarIconController r53, com.android.systemui.plugins.DarkIconDispatcher r54, com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor r55, com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.Factory r56, kotlin.jvm.functions.Function1 r57, androidx.compose.ui.Modifier r58, androidx.compose.runtime.Composer r59, int r60, int r61, int r62) {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt.StatusBarRoot(android.view.ViewGroup, com.android.systemui.scene.ui.view.WindowRootView, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel$HomeStatusBarViewModelFactory, com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder, com.android.systemui.statusbar.policy.ShouldShowForDisplay, com.android.systemui.notification.NotificationIconAreaBinder, com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$Factory, com.android.systemui.clock.ui.viewmodel.ClockViewModel$Factory, com.android.systemui.statusbar.phone.ui.DarkIconManager$Factory, com.android.systemui.statusbar.phone.ui.TintedIconManager$Factory, com.android.systemui.headline.ui.viewmodel.HeadlineViewModel$Factory, com.android.systemui.headline.ui.compose.Headline, com.android.systemui.statusbar.phone.ui.StatusBarIconController, com.android.systemui.plugins.DarkIconDispatcher, com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor, com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$Factory, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void access$dispatchAndConsume(PointerEvent pointerEvent, View view) {
        MotionEvent motionEvent = pointerEvent.getMotionEvent();
        if (motionEvent != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            try {
                view.dispatchTouchEvent(motionEventObtain);
            } finally {
                motionEventObtain.recycle();
            }
        }
        Iterator<T> it = pointerEvent.getChanges().iterator();
        while (it.hasNext()) {
            ((PointerInputChange) it.next()).consume();
        }
    }

    public static final float chipsMaxWidth(List<Rect> list, Rect rect, Rect rect2, Rect rect3, boolean z, float f) {
        int iMin;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Rect) obj).isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (Rect.intersects((Rect) obj2, rect)) {
                arrayList2.add(obj2);
            }
        }
        if (rect2.isEmpty()) {
            rect2 = rect3;
        }
        Integer numValueOf = null;
        if (z) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(((Rect) it.next()).right);
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((Rect) it.next()).right);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            }
            iMin = rect2.left - Math.max(numValueOf != null ? numValueOf.intValue() : Integer.MIN_VALUE, rect.left);
        } else {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((Rect) it2.next()).left);
                while (it2.hasNext()) {
                    Integer numValueOf3 = Integer.valueOf(((Rect) it2.next()).left);
                    if (numValueOf.compareTo(numValueOf3) > 0) {
                        numValueOf = numValueOf3;
                    }
                }
            }
            iMin = Math.min(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE, rect.right) - rect2.right;
        }
        return Dp.m4514constructorimpl((iMin >= 0 ? iMin : 0) / f);
    }

    public static final Modifier forwardDragAndSwipeToShadeRootView(Modifier modifier, View view, float f, Function3 function3) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onDown = function3;
        anonymousClass1.$view = view;
        anonymousClass1.$touchSlop = f;
        VarHandle.storeStoreFence();
        return SuspendingPointerInputFilterKt.pointerInput(modifier, view, anonymousClass1);
    }
}
