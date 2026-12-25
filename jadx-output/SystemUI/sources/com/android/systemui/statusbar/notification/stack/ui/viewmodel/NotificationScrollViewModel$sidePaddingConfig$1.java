package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class NotificationScrollViewModel$sidePaddingConfig$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationScrollViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationScrollViewModel$sidePaddingConfig$1(NotificationScrollViewModel notificationScrollViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = notificationScrollViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationScrollViewModel$sidePaddingConfig$1 notificationScrollViewModel$sidePaddingConfig$1 = new NotificationScrollViewModel$sidePaddingConfig$1(this.this$0, (Continuation) obj3);
        notificationScrollViewModel$sidePaddingConfig$1.L$0 = (ShadeMode) obj;
        return notificationScrollViewModel$sidePaddingConfig$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Resources resources = this.this$0.context.getResources();
        int i2 = resources.getConfiguration().orientation;
        if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
            i = R.dimen.notification_side_paddings_single;
        } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
            i = R.dimen.notification_side_paddings_dual;
        } else {
            if (!Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i = R.dimen.notification_side_paddings_split;
        }
        return new NotificationScrollViewModel.SidePaddingConfig(resources.getDimensionPixelSize(i), (shadeMode instanceof ShadeMode.Single) && i2 == 2);
    }
}
