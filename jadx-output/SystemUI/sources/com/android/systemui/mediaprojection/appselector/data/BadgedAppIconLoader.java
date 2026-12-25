package com.android.systemui.mediaprojection.appselector.data;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.icons.IconFactory;
import com.android.launcher3.util.UserIconInfo;
import com.android.users.UserType;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BadgedAppIconLoader {
    private final CoroutineDispatcher backgroundDispatcher;
    private final BasicAppIconLoader basicAppIconLoader;
    private final Context context;
    private final Provider iconFactoryProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader$loadIcon$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ComponentName $componentName;
        final /* synthetic */ int $userId;
        final /* synthetic */ UserType $userType;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, ComponentName componentName, UserType userType, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$componentName = componentName;
            this.$userType = userType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BadgedAppIconLoader.this.new AnonymousClass2(this.$userId, this.$componentName, this.$userType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BadgedAppIconLoader badgedAppIconLoader;
            Throwable th;
            AutoCloseable autoCloseable;
            int i;
            UserType userType;
            IconFactory iconFactory;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                AutoCloseable autoCloseable2 = (AutoCloseable) BadgedAppIconLoader.this.iconFactoryProvider.get();
                badgedAppIconLoader = BadgedAppIconLoader.this;
                int i3 = this.$userId;
                ComponentName componentName = this.$componentName;
                UserType userType2 = this.$userType;
                try {
                    IconFactory iconFactory2 = (IconFactory) autoCloseable2;
                    BasicAppIconLoader basicAppIconLoader = badgedAppIconLoader.basicAppIconLoader;
                    this.L$0 = autoCloseable2;
                    this.L$1 = badgedAppIconLoader;
                    this.L$2 = userType2;
                    this.L$3 = iconFactory2;
                    this.I$0 = i3;
                    this.I$1 = 0;
                    this.label = 1;
                    Object objLoadIcon = basicAppIconLoader.loadIcon(i3, componentName, this);
                    if (objLoadIcon == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objLoadIcon;
                    autoCloseable = autoCloseable2;
                    i = i3;
                    userType = userType2;
                    iconFactory = iconFactory2;
                } catch (Throwable th2) {
                    th = th2;
                    autoCloseable = autoCloseable2;
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                iconFactory = (IconFactory) this.L$3;
                userType = (UserType) this.L$2;
                badgedAppIconLoader = (BadgedAppIconLoader) this.L$1;
                autoCloseable = (AutoCloseable) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        AutoCloseableKt.closeFinally(autoCloseable, th);
                        throw th4;
                    }
                }
            }
            Drawable drawable = (Drawable) obj;
            if (drawable == null) {
                AutoCloseableKt.closeFinally(autoCloseable, null);
                return null;
            }
            UserHandle userHandleOf = UserHandle.of(i);
            BaseIconFactory.IconOptions iconOptions = new BaseIconFactory.IconOptions();
            userHandleOf.getClass();
            iconOptions.setUser(new UserIconInfo(userHandleOf, userType, userHandleOf.hashCode()));
            FastBitmapDrawable fastBitmapDrawableNewIcon$default = BitmapInfo.newIcon$default(iconFactory.createBadgedIconBitmap(drawable, iconOptions), badgedAppIconLoader.context, 0, 6);
            AutoCloseableKt.closeFinally(autoCloseable, null);
            return fastBitmapDrawableNewIcon$default;
        }
    }

    public BadgedAppIconLoader(BasicAppIconLoader basicAppIconLoader, CoroutineDispatcher coroutineDispatcher, Context context, Provider provider) {
        this.basicAppIconLoader = basicAppIconLoader;
        this.backgroundDispatcher = coroutineDispatcher;
        this.context = context;
        this.iconFactoryProvider = provider;
    }

    public final Object loadIcon(int i, UserType userType, ComponentName componentName, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(i, componentName, userType, null), continuation);
    }
}
