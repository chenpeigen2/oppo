package com.android.systemui.shade.ui.composable;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.Clock;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                MotionTestValueScope motionTestValueScope = (MotionTestValueScope) obj;
                Float fCurrentAlpha = ((ContentScope) obj2).currentAlpha(ShadeHeader$Elements.INSTANCE.getClock());
                if (fCurrentAlpha != null) {
                    ((MotionTestValuesProviderNode.AnonymousClass1) motionTestValueScope).exportAs(Float.valueOf(fCurrentAlpha.floatValue()), ShadeHeaderMotionTestKeys.INSTANCE.getAlpha());
                }
                return Unit.INSTANCE;
            case 1:
                Function0 function0 = (Function0) obj2;
                Clock clock = new Clock(new ContextThemeWrapper((Context) obj, R.style.Theme_SystemUI_QuickSettings_Header), null);
                clock.setSingleLine(true);
                clock.setTextDirection(5);
                clock.setGravity(8388627);
                if (function0 != null) {
                    clock.setClickable(true);
                    clock.setFocusable(true);
                    clock.setImportantForAccessibility(1);
                    ShadeHeaderKt$Clock$2$1$3$1$1$1 shadeHeaderKt$Clock$2$1$3$1$1$1 = new ShadeHeaderKt$Clock$2$1$3$1$1$1(0);
                    shadeHeaderKt$Clock$2$1$3$1$1$1.$onClick = function0;
                    VarHandle.storeStoreFence();
                    clock.setOnClickListener(shadeHeaderKt$Clock$2$1$3$1$1$1);
                    clock.setAccessibilityDelegate(new ShadeHeaderKt$Clock$2$1$3$1$1$2());
                }
                return clock;
            default:
                Color color = (Color) obj2;
                Clock clock2 = (Clock) obj;
                if (color != null) {
                    clock2.setTextColor(ColorKt.m3041toArgb8_81llA(color.value));
                }
                return Unit.INSTANCE;
        }
    }
}
