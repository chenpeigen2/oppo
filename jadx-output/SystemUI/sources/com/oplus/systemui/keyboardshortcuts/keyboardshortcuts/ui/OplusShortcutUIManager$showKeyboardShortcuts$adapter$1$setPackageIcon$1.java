package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusShortcutUIManager$showKeyboardShortcuts$adapter$1$setPackageIcon$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $packageName;
    final /* synthetic */ ImageView $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusShortcutUIManager$showKeyboardShortcuts$adapter$1$setPackageIcon$1(String str, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.$packageName = str;
        this.$view = imageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusShortcutUIManager$showKeyboardShortcuts$adapter$1$setPackageIcon$1(this.$packageName, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusShortcutUIManager$showKeyboardShortcuts$adapter$1$setPackageIcon$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
            String str = this.$packageName;
            this.label = 1;
            obj = notificationResolverEx.getPackageIcon(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$view.setImageDrawable((Drawable) obj);
        return Unit.INSTANCE;
    }
}
