package com.oplus.systemui.media.seedling.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Trace;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplus.systemui.statusbar.util.OpImageUtils;
import com.oplus.wrapper.os.SystemProperties;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FileUtil {
    public static final FileUtil INSTANCE = new FileUtil();
    public static final boolean LOG_STACK = SystemProperties.getBoolean("persist.debug.mc_log_stack", false);
    private static final String TAG = "FileUtil";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.utils.FileUtil$convertDrawableToUri$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileUtil.convertDrawableToUri(null, null, null, 0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.utils.FileUtil$convertDrawableToUri$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $actionCount;
        final /* synthetic */ String $actionName;
        final /* synthetic */ Context $context;
        final /* synthetic */ Drawable $drawableSecond;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Drawable drawable, String str, int i, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$drawableSecond = drawable;
            this.$actionName = str;
            this.$actionCount = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, this.$drawableSecond, this.$actionName, this.$actionCount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return FileUtil.access$convertDrawableToBitmap(this.$context, this.$drawableSecond, this.$actionName, this.$actionCount, true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.utils.FileUtil$loadAppIconToIcon$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C20981 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<Icon> $icon;
        final /* synthetic */ String $packageName;
        final /* synthetic */ Integer $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20981(String str, Integer num, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$userId = num;
            this.$icon = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C20981(this.$packageName, this.$userId, this.$icon, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20981) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r6v8, types: [T, android.graphics.drawable.Icon] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
                String str = this.$packageName;
                Integer num = this.$userId;
                this.label = 1;
                obj = notificationResolverEx.getPackageIconWithUserId(str, num, this);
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
            Drawable drawable = (Drawable) obj;
            if (drawable == null) {
                return null;
            }
            this.$icon.element = Icon.createWithBitmap(OpImageUtils.drawableToBitmap(drawable));
            return Unit.INSTANCE;
        }
    }

    public static final Uri access$convertDrawableToBitmap(Context context, Drawable drawable, String str, int i, boolean z) {
        Bitmap bitmapDrawableToBitmap = BitmapUtils.drawableToBitmap(drawable);
        Bitmap bitmapAddPaddingToBitmap = bitmapDrawableToBitmap != null ? OpImageUtils.addPaddingToBitmap(bitmapDrawableToBitmap, (int) context.getResources().getDimension(R.dimen.device_icon_padding_width), (int) context.getResources().getDimension(R.dimen.device_icon_padding_height)) : null;
        String str2 = (z ? "second" : "default") + str + (i % 4) + ".png";
        if (bitmapAddPaddingToBitmap != null) {
            return convertBitmapToUri(context, bitmapAddPaddingToBitmap, str2);
        }
        return null;
    }

    public static final Bitmap blur(Bitmap bitmap, float f, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileUtil$$ExternalSyntheticLambda1 fileUtil$$ExternalSyntheticLambda1 = new FileUtil$$ExternalSyntheticLambda1();
        fileUtil$$ExternalSyntheticLambda1.f$0 = bitmap;
        fileUtil$$ExternalSyntheticLambda1.f$1 = i;
        fileUtil$$ExternalSyntheticLambda1.f$2 = f;
        fileUtil$$ExternalSyntheticLambda1.f$3 = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        return (Bitmap) runWithTracing("FileUtil.blur", fileUtil$$ExternalSyntheticLambda1);
    }

    @SuppressLint({"ResourceType"})
    public static final Object convertActionIconToUri(Context context, Icon icon, String str, int i, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        Drawable drawableLoadDrawableAsUser = icon.loadDrawableAsUser(context, OsBinderCacheUtils.getCurrentUserId());
        return drawableLoadDrawableAsUser == null ? new Pair(null, null) : convertDrawableToUri(context, drawableLoadDrawableAsUser, str, i, coroutineDispatcher, continuation);
    }

    @SuppressLint({"ResourceType"})
    public static final Uri convertBitmapToUri(Context context, Bitmap bitmap, String str) {
        FileUtil$$ExternalSyntheticLambda2 fileUtil$$ExternalSyntheticLambda2 = new FileUtil$$ExternalSyntheticLambda2(0);
        fileUtil$$ExternalSyntheticLambda2.f$0 = str;
        fileUtil$$ExternalSyntheticLambda2.f$1 = context;
        fileUtil$$ExternalSyntheticLambda2.f$2 = bitmap;
        VarHandle.storeStoreFence();
        return (Uri) runWithTracing("FileUtil.convertBitmapToUri", fileUtil$$ExternalSyntheticLambda2);
    }

    public static final Bitmap convertDrawableToBitmap(Context context, Drawable drawable) {
        INSTANCE.getClass();
        Drawable drawableCopyForIndependentTint = copyForIndependentTint(drawable);
        drawableCopyForIndependentTint.setColorFilter(context.getColor(R.color.media_seedling_button_color), PorterDuff.Mode.SRC_IN);
        Bitmap bitmapDrawableToBitmap = BitmapUtils.drawableToBitmap(drawableCopyForIndependentTint);
        if (bitmapDrawableToBitmap != null) {
            return OpImageUtils.addPaddingToBitmap(bitmapDrawableToBitmap, (int) context.getResources().getDimension(R.dimen.device_icon_padding_width), (int) context.getResources().getDimension(R.dimen.device_icon_padding_height));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @android.annotation.SuppressLint({"ResourceType"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object convertDrawableToUri(android.content.Context r14, android.graphics.drawable.Drawable r15, java.lang.String r16, int r17, kotlinx.coroutines.CoroutineDispatcher r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.utils.FileUtil.convertDrawableToUri(android.content.Context, android.graphics.drawable.Drawable, java.lang.String, int, kotlinx.coroutines.CoroutineDispatcher, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Drawable copyForIndependentTint(Drawable drawable) {
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
            drawable = drawableNewDrawable;
        }
        return drawable.mutate();
    }

    @SuppressLint({"DiscouragedPrivateApi"})
    public static final Bitmap getBitmapFromIcon(Icon icon) {
        Object objM10817constructorimpl;
        try {
            Class[] clsArr = new Class[0];
            Method declaredMethod = Class.forName("android.graphics.drawable.Icon").getDeclaredMethod("getBitmap", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(icon, null);
            objM10817constructorimpl = Result.m10817constructorimpl(objInvoke instanceof Bitmap ? (Bitmap) objInvoke : null);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "getBitmapFromIcon exception " + thM10818exceptionOrNullimpl.getClass() + " " + thM10818exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Icon loadAppIconToIcon(String str, Integer num) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C20981(str, num, ref$ObjectRef, null));
        return (Icon) ref$ObjectRef.element;
    }

    public static final Uri loadAppIconToUri(Context context, SeedlingMediaData seedlingMediaData) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(seedlingMediaData.getPackageName(), "_app_icon.png");
        String strConcat = "FileUtil.loadAppIconToUri ".concat(strM);
        FileUtil$$ExternalSyntheticLambda2 fileUtil$$ExternalSyntheticLambda2 = new FileUtil$$ExternalSyntheticLambda2(1);
        fileUtil$$ExternalSyntheticLambda2.f$2 = seedlingMediaData;
        fileUtil$$ExternalSyntheticLambda2.f$1 = context;
        fileUtil$$ExternalSyntheticLambda2.f$0 = strM;
        VarHandle.storeStoreFence();
        return (Uri) runWithTracing(strConcat, fileUtil$$ExternalSyntheticLambda2);
    }

    public static final Object runWithTracing(String str, Function0 function0) {
        String str2 = Trace.isTagEnabled(4096L) ? str : null;
        boolean z = str2 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str2);
        }
        try {
            if (LOG_STACK) {
                Log.d(TAG, str, new Throwable(TAG));
            }
            Object objInvoke = function0.invoke();
            if (z) {
                Trace.traceEnd(4096L);
            }
            return objInvoke;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public static final void saveBitmapToFile(Bitmap bitmap, File file) {
        FileUtil$$ExternalSyntheticLambda0 fileUtil$$ExternalSyntheticLambda0 = new FileUtil$$ExternalSyntheticLambda0();
        fileUtil$$ExternalSyntheticLambda0.f$0 = file;
        fileUtil$$ExternalSyntheticLambda0.f$1 = bitmap;
        VarHandle.storeStoreFence();
        runWithTracing("FileUtil.saveBitmapToFile", fileUtil$$ExternalSyntheticLambda0);
    }
}
