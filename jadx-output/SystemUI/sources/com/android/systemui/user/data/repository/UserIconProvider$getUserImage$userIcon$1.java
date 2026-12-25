package com.android.systemui.user.data.repository;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.internal.util.UserIcons;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class UserIconProvider$getUserImage$userIcon$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $iconSize;
    final /* synthetic */ int $userId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserIconProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserIconProvider$getUserImage$userIcon$1(UserIconProvider userIconProvider, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userIconProvider;
        this.$userId = i;
        this.$iconSize = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserIconProvider$getUserImage$userIcon$1 userIconProvider$getUserImage$userIcon$1 = new UserIconProvider$getUserImage$userIcon$1(this.this$0, this.$userId, this.$iconSize, continuation);
        userIconProvider$getUserImage$userIcon$1.L$0 = obj;
        return userIconProvider$getUserImage$userIcon$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserIconProvider$getUserImage$userIcon$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Bitmap bitmapScaleDownIfNecessary;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Bitmap userIcon = this.this$0.userManager.getUserIcon(this.$userId);
        if (userIcon != null && (bitmapScaleDownIfNecessary = Icon.scaleDownIfNecessary(userIcon, (i = this.$iconSize), i)) != null) {
            return bitmapScaleDownIfNecessary;
        }
        UserIconProvider userIconProvider = this.this$0;
        int i2 = this.$userId;
        int i3 = this.$iconSize;
        Drawable defaultUserIcon = UserIcons.getDefaultUserIcon(userIconProvider.appContext.getResources(), i2, false);
        defaultUserIcon.getClass();
        return DrawableKt.toBitmap$default(defaultUserIcon, i3, i3, 4);
    }
}
