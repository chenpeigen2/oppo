package com.airbnb.lottie.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.airbnb.lottie.model.KeyPath;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LottieDynamicPropertiesKt {
    public static final LottieDynamicProperties rememberLottieDynamicProperties(LottieDynamicProperty[] lottieDynamicPropertyArr, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-395574495, i, -1, "com.airbnb.lottie.compose.rememberLottieDynamicProperties (LottieDynamicProperties.kt:27)");
        }
        boolean zChanged = composer.changed(Arrays.hashCode(lottieDynamicPropertyArr));
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new LottieDynamicProperties(ArraysKt___ArraysKt.toList(lottieDynamicPropertyArr));
            composer.updateRememberedValue(objRememberedValue);
        }
        LottieDynamicProperties lottieDynamicProperties = (LottieDynamicProperties) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieDynamicProperties;
    }

    public static final <T> LottieDynamicProperty rememberLottieDynamicProperty(T t, T t2, String[] strArr, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1788530187, i, -1, "com.airbnb.lottie.compose.rememberLottieDynamicProperty (LottieDynamicProperties.kt:46)");
        }
        boolean zChanged = composer.changed(strArr);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new KeyPath((String[]) Arrays.copyOf(strArr, strArr.length));
            composer.updateRememberedValue(objRememberedValue);
        }
        KeyPath keyPath = (KeyPath) objRememberedValue;
        boolean zChanged2 = composer.changed(keyPath) | ((((i & 14) ^ 6) > 4 && composer.changed(t)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(t2)) || (i & 48) == 32);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new LottieDynamicProperty(t, keyPath, t2);
            composer.updateRememberedValue(objRememberedValue2);
        }
        LottieDynamicProperty lottieDynamicProperty = (LottieDynamicProperty) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieDynamicProperty;
    }

    public static final <T> LottieDynamicProperty rememberLottieDynamicProperty(T t, String[] strArr, Function1 function1, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1331897370, i, -1, "com.airbnb.lottie.compose.rememberLottieDynamicProperty (LottieDynamicProperties.kt:69)");
        }
        boolean zChanged = composer.changed(Arrays.hashCode(strArr));
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new KeyPath((String[]) Arrays.copyOf(strArr, strArr.length));
            composer.updateRememberedValue(objRememberedValue);
        }
        KeyPath keyPath = (KeyPath) objRememberedValue;
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composer, (i >> 6) & 14);
        boolean zChanged2 = composer.changed(keyPath) | ((((i & 14) ^ 6) > 4 && composer.changed(t)) || (i & 6) == 4);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            LottieDynamicPropertiesKt$$ExternalSyntheticLambda0 lottieDynamicPropertiesKt$$ExternalSyntheticLambda0 = new LottieDynamicPropertiesKt$$ExternalSyntheticLambda0();
            lottieDynamicPropertiesKt$$ExternalSyntheticLambda0.f$0 = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            objRememberedValue2 = new LottieDynamicProperty((Object) t, keyPath, (Function1) lottieDynamicPropertiesKt$$ExternalSyntheticLambda0);
            composer.updateRememberedValue(objRememberedValue2);
        }
        LottieDynamicProperty lottieDynamicProperty = (LottieDynamicProperty) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieDynamicProperty;
    }
}
