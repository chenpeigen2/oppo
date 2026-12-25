package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureTargetSelectorKt$$ExternalSyntheticLambda14 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ DrawableLoaderViewModel f$6;
    public /* synthetic */ RoundedCornerShape f$7;
    public /* synthetic */ MutableState f$8;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [androidx.compose.runtime.Composer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.android.systemui.screencapture.record.smallscreen.ui.compose.CaptureTargetSelectorKt$$ExternalSyntheticLambda15, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.jvm.functions.Function3] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        List list = this.f$0;
        Function3 function3 = this.f$1;
        int i = this.f$2;
        ?? r4 = this.f$3;
        float f = this.f$4;
        Function1 function1 = this.f$5;
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$6;
        RoundedCornerShape roundedCornerShape = this.f$7;
        MutableState mutableState = this.f$8;
        ?? r14 = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        Integer num = 0;
        if (r14.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-454808132, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.CaptureTargetSelector.<anonymous>.<anonymous> (CaptureTargetSelector.kt:114)");
            }
            if (list == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            int size = list.size();
            int i2 = 0;
            ?? r2 = function3;
            while (i2 < size) {
                Object obj5 = list.get(i2);
                String str = (String) r2.invoke(obj5, r14, num);
                boolean z = i2 == i;
                boolean zBooleanValue = ((Boolean) r4.invoke(obj5, r14, num)).booleanValue();
                List list2 = list;
                Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(Modifier.Companion, f);
                boolean zChanged = r14.changed(function1) | r14.changed(i2);
                ?? RememberedValue = r14.rememberedValue();
                if (zChanged) {
                    obj4 = r2;
                } else {
                    obj4 = r2;
                    if (RememberedValue == Composer.Companion.getEmpty()) {
                    }
                    CaptureTargetSelectorKt.Item(str, z, zBooleanValue, (Function0) RememberedValue, drawableLoaderViewModel, roundedCornerShape, modifierM491height3ABfNKs, r14, 1572864);
                    i2++;
                    size = size;
                    num = num;
                    list = list2;
                    r2 = obj4;
                }
                RememberedValue = new CaptureTargetSelectorKt$$ExternalSyntheticLambda15();
                RememberedValue.f$0 = function1;
                RememberedValue.f$1 = i2;
                RememberedValue.f$2 = mutableState;
                VarHandle.storeStoreFence();
                r14.updateRememberedValue(RememberedValue);
                CaptureTargetSelectorKt.Item(str, z, zBooleanValue, (Function0) RememberedValue, drawableLoaderViewModel, roundedCornerShape, modifierM491height3ABfNKs, r14, 1572864);
                i2++;
                size = size;
                num = num;
                list = list2;
                r2 = obj4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            r14.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
