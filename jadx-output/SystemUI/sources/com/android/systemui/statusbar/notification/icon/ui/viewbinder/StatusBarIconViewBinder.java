package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.statusbar.StatusBarIconView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarIconViewBinder {
    public static final StatusBarIconViewBinder INSTANCE = new StatusBarIconViewBinder();

    public final Object bindAnimationsEnabled(StatusBarIconView statusBarIconView, Flow flow, Continuation continuation) {
        StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1(1);
        statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object bindColor(StatusBarIconView statusBarIconView, Flow flow, Continuation continuation) {
        StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1(0);
        statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object bindIconColors(StatusBarIconView statusBarIconView, Flow flow, ContrastColorUtil contrastColorUtil, Continuation continuation) {
        StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1();
        statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
        statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1.$contrastColorUtil$inlined = contrastColorUtil;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object bindTintAlpha(StatusBarIconView statusBarIconView, Flow flow, Continuation continuation) {
        StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1(2);
        statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
