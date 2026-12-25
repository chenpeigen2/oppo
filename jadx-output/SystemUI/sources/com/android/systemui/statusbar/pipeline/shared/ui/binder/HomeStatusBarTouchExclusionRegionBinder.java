package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HomeStatusBarTouchExclusionRegionBinder {
    public static final HomeStatusBarTouchExclusionRegionBinder INSTANCE = new HomeStatusBarTouchExclusionRegionBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarTouchExclusionRegionBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AppHandlesViewModel $appHandlesViewModel;
        final /* synthetic */ PhoneStatusBarView $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PhoneStatusBarView phoneStatusBarView, AppHandlesViewModel appHandlesViewModel, Continuation continuation) {
            super(3, continuation);
            this.$view = phoneStatusBarView;
            this.$appHandlesViewModel = appHandlesViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass1(this.$view, this.$appHandlesViewModel, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PhoneStatusBarView phoneStatusBarView = this.$view;
                AppHandlesViewModel appHandlesViewModel = this.$appHandlesViewModel;
                HomeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0 homeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0 = new HomeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0();
                homeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0.f$0 = phoneStatusBarView;
                homeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0.f$1 = appHandlesViewModel;
                VarHandle.storeStoreFence();
                SnapshotViewBindingKt.setSnapshotBinding(phoneStatusBarView, new SnapshotViewBindingKt$$ExternalSyntheticLambda1(), homeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0);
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarTouchExclusionRegionBinder$bind$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements View.OnLayoutChangeListener {
        public /* synthetic */ AppHandlesViewModel $appHandlesViewModel;
        public /* synthetic */ PhoneStatusBarView $view;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i2 == i6 && i == i5 && i3 == i7 && i4 == i8) {
                return;
            }
            HomeStatusBarTouchExclusionRegionBinder.access$updateTouchableRegion(HomeStatusBarTouchExclusionRegionBinder.INSTANCE, this.$view, this.$appHandlesViewModel.getTouchableExclusionRegion());
        }
    }

    public static final void access$updateTouchableRegion(HomeStatusBarTouchExclusionRegionBinder homeStatusBarTouchExclusionRegionBinder, PhoneStatusBarView phoneStatusBarView, Region region) {
        homeStatusBarTouchExclusionRegionBinder.getClass();
        Rect rect = new Rect();
        phoneStatusBarView.getBoundsOnScreen(rect);
        Region regionObtain = Region.obtain();
        regionObtain.set(rect);
        regionObtain.op(region, Region.Op.DIFFERENCE);
        phoneStatusBarView.mTouchableRegion.set(regionObtain);
        phoneStatusBarView.getViewRootImpl().setTouchableRegion(regionObtain);
        regionObtain.recycle();
    }

    public final DisposableHandle bind(PhoneStatusBarView phoneStatusBarView, AppHandlesViewModel appHandlesViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(phoneStatusBarView, null, new AnonymousClass1(phoneStatusBarView, appHandlesViewModel, null), 3);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$view = phoneStatusBarView;
        anonymousClass2.$appHandlesViewModel = appHandlesViewModel;
        VarHandle.storeStoreFence();
        return ViewExtKt.onLayoutChanged(phoneStatusBarView, anonymousClass2);
    }
}
