package com.android.systemui.screencapture.common.data.repository;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.icons.IconFactory;
import com.android.launcher3.util.UserIconInfo;
import com.android.users.UserType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureIconRepositoryImpl$badgeIcon$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Drawable $icon;
    final /* synthetic */ int $userId;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ScreenCaptureIconRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconRepositoryImpl$badgeIcon$2(int i, Drawable drawable, ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureIconRepositoryImpl;
        this.$userId = i;
        this.$icon = drawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureIconRepositoryImpl$badgeIcon$2 screenCaptureIconRepositoryImpl$badgeIcon$2 = new ScreenCaptureIconRepositoryImpl$badgeIcon$2(this.$userId, this.$icon, this.this$0, continuation);
        screenCaptureIconRepositoryImpl$badgeIcon$2.L$0 = obj;
        return screenCaptureIconRepositoryImpl$badgeIcon$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureIconRepositoryImpl$badgeIcon$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AutoCloseable autoCloseable;
        Drawable drawable;
        ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl;
        IconFactory iconFactory;
        BaseIconFactory.IconOptions iconOptions;
        BaseIconFactory.IconOptions iconOptions2;
        UserHandle userHandle;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, null, 3, new ScreenCaptureIconRepositoryImpl$badgeIcon$2$iconType$1(this.this$0, this.$userId, null));
                autoCloseable = (AutoCloseable) this.this$0.iconFactoryProvider.get();
                drawable = this.$icon;
                screenCaptureIconRepositoryImpl = this.this$0;
                int i2 = this.$userId;
                IconFactory iconFactory2 = (IconFactory) autoCloseable;
                BaseIconFactory.IconOptions iconOptions3 = new BaseIconFactory.IconOptions();
                UserHandle userHandle2 = new UserHandle(i2);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                this.L$2 = autoCloseable;
                this.L$3 = drawable;
                this.L$4 = screenCaptureIconRepositoryImpl;
                this.L$5 = iconFactory2;
                this.L$6 = iconOptions3;
                this.L$7 = SpillingKt.nullOutSpilledVariable(iconOptions3);
                this.L$8 = userHandle2;
                this.L$9 = iconOptions3;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iconFactory = iconFactory2;
                iconOptions = iconOptions3;
                iconOptions2 = iconOptions;
                userHandle = userHandle2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iconOptions = (BaseIconFactory.IconOptions) this.L$9;
                userHandle = (UserHandle) this.L$8;
                iconOptions2 = (BaseIconFactory.IconOptions) this.L$6;
                iconFactory = (IconFactory) this.L$5;
                screenCaptureIconRepositoryImpl = (ScreenCaptureIconRepositoryImpl) this.L$4;
                drawable = (Drawable) this.L$3;
                autoCloseable = (AutoCloseable) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            iconOptions.setUser(new UserIconInfo(userHandle, (UserType) obj, 0));
            FastBitmapDrawable fastBitmapDrawableNewIcon$default = BitmapInfo.newIcon$default(iconFactory.createBadgedIconBitmap(drawable, iconOptions2), screenCaptureIconRepositoryImpl.context, 0, 6);
            AutoCloseableKt.closeFinally(autoCloseable, null);
            return fastBitmapDrawableNewIcon$default;
        } finally {
        }
    }
}
