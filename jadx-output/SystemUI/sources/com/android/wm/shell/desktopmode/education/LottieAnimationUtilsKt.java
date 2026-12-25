package com.android.wm.shell.desktopmode.education;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.android.systemui.log.table.TableChange;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LottieAnimationUtilsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.LottieAnimationUtilsKt$getLottieDrawable$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $lottieRes;
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, int i, ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$lottieRes = i;
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, this.$lottieRes, this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            int i = this.$lottieRes;
            LottieComposition lottieComposition = (LottieComposition) LottieCompositionFactory.fromRawResSync(context, i, LottieCompositionFactory.rawResCacheKey(i, context)).getValue();
            LottieDrawable lottieDrawable = new LottieDrawable();
            Context context2 = this.$context;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
            lottieDrawable.setComposition(lottieComposition);
            lottieDrawable.setRepeatCount(-1);
            LottieAnimationUtilsKt.applyDynamicColors(lottieDrawable, context2, runningTaskInfo);
            lottieDrawable.playAnimation();
            return lottieDrawable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyDynamicColors(LottieDrawable lottieDrawable, Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
        for (Map.Entry<String, Color> entry : getMaterialColorMap(new DecorThemeUtil(context).getColorScheme(runningTaskInfo)).entrySet()) {
            String key = entry.getKey();
            final long j = entry.getValue().value;
            KeyPath keyPath = new KeyPath(TableChange.IS_INITIAL_PREFIX, key, TableChange.IS_INITIAL_PREFIX);
            ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
            final SimpleLottieValueCallback simpleLottieValueCallback = new SimpleLottieValueCallback() { // from class: com.android.wm.shell.desktopmode.education.LottieAnimationUtilsKt$applyDynamicColors$1$1
                @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
                public final ColorFilter getValue(LottieFrameInfo lottieFrameInfo) {
                    return new PorterDuffColorFilter(ColorKt.m3041toArgb8_81llA(j), PorterDuff.Mode.SRC_ATOP);
                }
            };
            lottieDrawable.getClass();
            lottieDrawable.addValueCallback(keyPath, colorFilter, new LottieValueCallback() { // from class: com.airbnb.lottie.LottieDrawable.1
                public AnonymousClass1() {
                }

                @Override // com.airbnb.lottie.value.LottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return simpleLottieValueCallback.getValue(lottieFrameInfo);
                }
            });
        }
    }

    public static final Object getLottieDrawable(int i, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, CoroutineContext coroutineContext, Continuation continuation) {
        return BuildersKt.withContext(coroutineContext, new AnonymousClass2(context, i, runningTaskInfo, null), continuation);
    }

    private static final Map<String, Color> getMaterialColorMap(ColorScheme colorScheme) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(".primary", Color.m2994boximpl(colorScheme.m1180getPrimary0d7_KjU())), TuplesKt.to(".onPrimary", Color.m2994boximpl(colorScheme.m1164getOnPrimary0d7_KjU())), TuplesKt.to(".tertiary", Color.m2994boximpl(colorScheme.m1199getTertiary0d7_KjU())), TuplesKt.to(".surface", Color.m2994boximpl(colorScheme.m1189getSurface0d7_KjU())), TuplesKt.to(".onSurface", Color.m2994boximpl(colorScheme.m1172getOnSurface0d7_KjU())), TuplesKt.to(".sContainerHighest", Color.m2994boximpl(colorScheme.m1193getSurfaceContainerHighest0d7_KjU())), TuplesKt.to(".inverseSurface", Color.m2994boximpl(colorScheme.m1160getInverseSurface0d7_KjU())));
    }
}
