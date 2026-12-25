package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RememberSaveableKt {
    public static final String generateCannotBeSavedErrorMessage(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final <T> Saver mutableStateSaver(Saver saver) {
        RememberSaveableKt$$ExternalSyntheticLambda0 rememberSaveableKt$$ExternalSyntheticLambda0 = new RememberSaveableKt$$ExternalSyntheticLambda0();
        rememberSaveableKt$$ExternalSyntheticLambda0.f$0 = saver;
        VarHandle.storeStoreFence();
        RememberSaveableKt$$ExternalSyntheticLambda1 rememberSaveableKt$$ExternalSyntheticLambda1 = new RememberSaveableKt$$ExternalSyntheticLambda1();
        rememberSaveableKt$$ExternalSyntheticLambda1.f$0 = saver;
        VarHandle.storeStoreFence();
        return SaverKt.Saver(rememberSaveableKt$$ExternalSyntheticLambda0, rememberSaveableKt$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    @kotlin.Deprecated
    /* renamed from: rememberSaveable, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T m2700rememberSaveable(java.lang.Object[] r7, androidx.compose.runtime.saveable.Saver r8, java.lang.String r9, kotlin.jvm.functions.Function0 r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            r0 = r13 & 2
            if (r0 == 0) goto L8
            androidx.compose.runtime.saveable.Saver r8 = androidx.compose.runtime.saveable.SaverKt.autoSaver()
        L8:
            r1 = r8
            r8 = r13 & 4
            r13 = 0
            if (r8 == 0) goto Lf
            r9 = r13
        Lf:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L1e
            r8 = -1
            java.lang.String r0 = "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)"
            r2 = 441892779(0x1a56bfab, float:4.440899E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r8, r0)
        L1e:
            r8 = 0
            long r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHashCode(r11, r8)
            if (r9 == 0) goto L2e
            int r0 = r9.length()
            if (r0 != 0) goto L2c
            goto L2e
        L2c:
            r3 = r9
            goto L38
        L2e:
            r9 = 36
            kotlin.text.CharsKt__CharJVMKt.checkRadix(r9)
            java.lang.String r9 = java.lang.Long.toString(r2, r9)
            goto L2c
        L38:
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            java.lang.Object r9 = r11.consume(r9)
            r2 = r9
            androidx.compose.runtime.saveable.SaveableStateRegistry r2 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r2
            java.lang.Object r9 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r6.getEmpty()
            if (r9 != r0) goto L6d
            if (r2 == 0) goto L5b
            java.lang.Object r9 = r2.consumeRestored(r3)
            if (r9 == 0) goto L5b
            java.lang.Object r13 = r1.restore(r9)
        L5b:
            if (r13 != 0) goto L61
            java.lang.Object r13 = r10.invoke()
        L61:
            r4 = r13
            androidx.compose.runtime.saveable.SaveableHolder r0 = new androidx.compose.runtime.saveable.SaveableHolder
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r11.updateRememberedValue(r0)
            r9 = r0
            goto L6e
        L6d:
            r5 = r7
        L6e:
            androidx.compose.runtime.saveable.SaveableHolder r9 = (androidx.compose.runtime.saveable.SaveableHolder) r9
            java.lang.Object r7 = r9.getValueIfInputsDidntChange(r5)
            if (r7 != 0) goto L7a
            java.lang.Object r7 = r10.invoke()
        L7a:
            boolean r10 = r11.changedInstance(r9)
            r13 = r12 & 112(0x70, float:1.57E-43)
            r13 = r13 ^ 48
            r0 = 32
            if (r13 <= r0) goto L8c
            boolean r13 = r11.changedInstance(r1)
            if (r13 != 0) goto L90
        L8c:
            r12 = r12 & 48
            if (r12 != r0) goto L92
        L90:
            r12 = 1
            goto L93
        L92:
            r12 = r8
        L93:
            r10 = r10 | r12
            boolean r12 = r11.changedInstance(r2)
            r10 = r10 | r12
            boolean r12 = r11.changed(r3)
            r10 = r10 | r12
            boolean r12 = r11.changedInstance(r7)
            r10 = r10 | r12
            boolean r12 = r11.changedInstance(r5)
            r10 = r10 | r12
            java.lang.Object r12 = r11.rememberedValue()
            if (r10 != 0) goto Lb4
            java.lang.Object r10 = r6.getEmpty()
            if (r12 != r10) goto Lcb
        Lb4:
            androidx.compose.runtime.saveable.RememberSaveableKt$$ExternalSyntheticLambda2 r12 = new androidx.compose.runtime.saveable.RememberSaveableKt$$ExternalSyntheticLambda2
            r12.<init>()
            r12.f$0 = r9
            r12.f$1 = r1
            r12.f$2 = r2
            r12.f$3 = r3
            r12.f$4 = r7
            r12.f$5 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r12)
        Lcb:
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            androidx.compose.runtime.EffectsKt.SideEffect(r12, r11, r8)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Ld9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.RememberSaveableKt.m2700rememberSaveable(java.lang.Object[], androidx.compose.runtime.saveable.Saver, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):java.lang.Object");
    }

    public static final <T> T rememberSaveable(Object[] objArr, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1564532345, i, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        T t = (T) m2700rememberSaveable(Arrays.copyOf(objArr, objArr.length), SaverKt.autoSaver(), (String) null, function0, composer, ((i << 6) & 7168) | 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return t;
    }

    /* renamed from: rememberSaveable, reason: collision with other method in class */
    public static final <T> T m2701rememberSaveable(Object[] objArr, Saver saver, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(674689872, i, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:175)");
        }
        T t = (T) m2700rememberSaveable(Arrays.copyOf(objArr, objArr.length), saver, (String) null, function0, composer, (i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 384 | ((i << 3) & 7168), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return t;
    }

    public static final <T> MutableState rememberSaveable(Object[] objArr, Saver saver, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-746165481, i, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:203)");
        }
        MutableState mutableState = (MutableState) m2700rememberSaveable(Arrays.copyOf(objArr, objArr.length), mutableStateSaver(saver), (String) null, function0, composer, ((i << 3) & 7168) | 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }

    @Deprecated
    public static final <T> MutableState rememberSaveable(Object[] objArr, Saver saver, String str, Function0 function0, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-202053668, i, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:243)");
        }
        MutableState mutableState = (MutableState) m2700rememberSaveable(Arrays.copyOf(objArr, objArr.length), mutableStateSaver(saver), str2, function0, composer, i & 8064, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }
}
