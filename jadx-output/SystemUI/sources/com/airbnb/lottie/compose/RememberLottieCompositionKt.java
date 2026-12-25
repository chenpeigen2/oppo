package com.airbnb.lottie.compose;

import android.content.Context;
import android.os.Looper;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieCompositionFactory$$ExternalSyntheticLambda3;
import com.airbnb.lottie.LottieTask;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RememberLottieCompositionKt {
    private static final String DefaultCacheKey = "__LottieInternalDefaultCacheKey__";

    /* JADX WARN: Removed duplicated region for block: B:37:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$lottieComposition(android.content.Context r17, com.airbnb.lottie.compose.LottieCompositionSpec r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.RememberLottieCompositionKt.access$lottieComposition(android.content.Context, com.airbnb.lottie.compose.LottieCompositionSpec, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final LottieTask lottieTask(Context context, LottieCompositionSpec lottieCompositionSpec, String str) {
        if (lottieCompositionSpec instanceof LottieCompositionSpec.RawRes) {
            return Intrinsics.areEqual(str, DefaultCacheKey) ? LottieCompositionFactory.fromRawRes(((LottieCompositionSpec.RawRes) lottieCompositionSpec).resId, context) : LottieCompositionFactory.fromRawRes(context, ((LottieCompositionSpec.RawRes) lottieCompositionSpec).resId, str);
        }
        if (!(lottieCompositionSpec instanceof LottieCompositionSpec.JsonString)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (Intrinsics.areEqual(str, DefaultCacheKey)) {
            str = String.valueOf(((LottieCompositionSpec.JsonString) lottieCompositionSpec).m4818unboximpl().hashCode());
        }
        String strM4818unboximpl = ((LottieCompositionSpec.JsonString) lottieCompositionSpec).m4818unboximpl();
        Map map = LottieCompositionFactory.taskCache;
        Looper mainLooper = context.getMainLooper();
        LottieCompositionFactory$$ExternalSyntheticLambda3 lottieCompositionFactory$$ExternalSyntheticLambda3 = new LottieCompositionFactory$$ExternalSyntheticLambda3(1);
        lottieCompositionFactory$$ExternalSyntheticLambda3.f$1 = strM4818unboximpl;
        lottieCompositionFactory$$ExternalSyntheticLambda3.f$0 = str;
        VarHandle.storeStoreFence();
        return LottieCompositionFactory.cache(mainLooper, str, lottieCompositionFactory$$ExternalSyntheticLambda3, null);
    }

    public static final LottieCompositionResult rememberLottieComposition(LottieCompositionSpec lottieCompositionSpec, String str, String str2, String str3, String str4, Function3 function3, Composer composer, int i, int i2) {
        Function3 function32;
        Object rememberLottieCompositionKt$rememberLottieComposition$3$1;
        MutableState mutableState;
        String str5 = (i2 & 2) != 0 ? null : str;
        String str6 = (i2 & 4) != 0 ? "fonts/" : str2;
        String str7 = (i2 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i2 & 16) != 0 ? DefaultCacheKey : str4;
        if ((i2 & 32) != 0) {
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new RememberLottieCompositionKt$rememberLottieComposition$1$1(3, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            function32 = (Function3) objRememberedValue;
        } else {
            function32 = function3;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1248473602, i, -1, "com.airbnb.lottie.compose.rememberLottieComposition (rememberLottieComposition.kt:82)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        int i3 = i & 14;
        int i4 = i3 ^ 6;
        boolean z = (i4 > 4 && composer.changed(lottieCompositionSpec)) || (i & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.mutableStateOf(new LottieCompositionResultImpl(), SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue2);
        }
        MutableState mutableState2 = (MutableState) objRememberedValue2;
        int i5 = (i & 57344) ^ 24576;
        boolean z2 = ((i5 > 16384 && composer.changed(str8)) || (i & 24576) == 16384) | ((i4 > 4 && composer.changed(lottieCompositionSpec)) || (i & 6) == 4);
        Object objRememberedValue3 = composer.rememberedValue();
        if (z2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
            composer.updateRememberedValue(lottieTask(context, lottieCompositionSpec, str8));
        }
        boolean zChanged = ((i5 > 16384 && composer.changed(str8)) || (i & 24576) == 16384) | ((i4 > 4 && composer.changedInstance(lottieCompositionSpec)) || (i & 6) == 4) | composer.changed(mutableState2) | composer.changedInstance(function32) | composer.changedInstance(context) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(str5)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composer.changed(str6)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(str7)) || (i & 3072) == 2048);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
            mutableState = mutableState2;
            rememberLottieCompositionKt$rememberLottieComposition$3$1 = new RememberLottieCompositionKt$rememberLottieComposition$3$1(function32, context, lottieCompositionSpec, str5, str6, str7, str8, mutableState, null);
            composer.updateRememberedValue(rememberLottieCompositionKt$rememberLottieComposition$3$1);
        } else {
            rememberLottieCompositionKt$rememberLottieComposition$3$1 = objRememberedValue4;
            mutableState = mutableState2;
        }
        EffectsKt.LaunchedEffect(lottieCompositionSpec, str8, (Function2) rememberLottieCompositionKt$rememberLottieComposition$3$1, composer, ((i >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | i3);
        LottieCompositionResultImpl lottieCompositionResultImpl = (LottieCompositionResultImpl) mutableState.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieCompositionResultImpl;
    }
}
